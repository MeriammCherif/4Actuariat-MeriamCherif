#!/usr/bin/env bash
# À lancer avant le passage : redémarre tout et ouvre les accès depuis Windows
cd "$(dirname "$0")/.."
sudo systemctl start jenkins prometheus-node-exporter
docker start sonarqube 2>/dev/null || echo "SonarQube : conteneur absent"
minikube start --driver=docker --cpus=2 --memory=3072
kubectl wait --for=condition=available deployment --all -n devops --timeout=400s
kubectl wait --for=condition=available deployment --all -n monitoring --timeout=200s
pkill -f "kubectl port-forward" || true
forward() { # namespace service port_local port_service
  nohup kubectl port-forward --address 0.0.0.0 -n "$1" "svc/$2" "$3:$4" > "/tmp/pf-$2.log" 2>&1 &
}
forward devops frontend-service 30080 80
forward devops backend-service 30081 8080
forward monitoring grafana 30030 3000
forward monitoring prometheus 30090 9090
forward monitoring alertmanager 30093 9093
sleep 3
kubectl get pods -A | grep -E 'NAMESPACE|devops|monitoring'
IP=192.168.33.10
printf '\nFrontend   http://%s:30080\nBackend    http://%s:30081/entreprise/all\nGrafana    http://%s:30030\nPrometheus http://%s:30090/targets\nAlertes    http://%s:30093\nJenkins    http://%s:8080\nSonarQube  http://%s:9000\n' $IP $IP $IP $IP $IP $IP $IP
