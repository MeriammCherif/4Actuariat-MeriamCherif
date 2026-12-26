#!/usr/bin/env bash
# À lancer DANS la VM Ubuntu : bash verifier_installation.sh
ok=0; ko=0
check() { # nom, commande
  if out=$(bash -o pipefail -c "$2" 2>&1); then
    printf '[OK]     %-28s %s\n' "$1" "$(echo "$out" | grep -v '^$' | head -1)"; ok=$((ok+1))
  else
    printf '[ECHEC]  %-28s\n' "$1"; ko=$((ko+1))
  fi
}
echo "=== Atelier 1 : VM Ubuntu ==="
check "Ubuntu" "lsb_release -ds"
check "IP 192.168.33.10" "ip -4 addr | grep -o '192.168.33.10'"
echo "Ressources : RAM=$(free -h | awk '/^Mem/{print $2}')  swap=$(free -h | awk '/^Swap/{print $2}')  CPU=$(nproc)  disque libre=$(df -h / | awk 'NR==2{print $4}')"
echo "=== Atelier 3 : JDK, Maven, Git, Jenkins ==="
check "Java 21" "java -version 2>&1 | grep 'version \"21'"
check "JAVA_HOME" "test -x \"\$JAVA_HOME/bin/javac\" && echo \$JAVA_HOME"
check "Maven" "mvn -version"
check "M2_HOME" "test -d \"\$M2_HOME\" && echo \$M2_HOME"
check "Git" "git --version"
check "Jenkins (service)" "systemctl is-active jenkins"
check "Jenkins (port 8080)" "curl -sf -o /dev/null http://localhost:8080/login && echo accessible"
echo "=== Atelier 4 / 5 : Docker et images ==="
check "Docker" "docker --version"
check "Docker (service)" "systemctl is-active docker"
check "Docker sans sudo" "docker info --format '{{.ServerVersion}}'"
check "jenkins dans groupe docker" "id -nG jenkins | grep -w docker"
check "Docker Compose" "docker compose version"
for img in sonarqube sonatype/nexus3 prom/prometheus grafana/grafana; do
  check "Image $img" "docker images --format '{{.Repository}}:{{.Tag}}' | grep -E '^$img:'"
done
check "vm.max_map_count >= 524288" "v=\$(cat /proc/sys/vm/max_map_count); test \$v -ge 524288 && echo \$v"
echo "=== Atelier 7 / 8 : Kubernetes ==="
check "kubectl" "kubectl version --client"
check "Minikube" "minikube version"
echo; echo "Résultat : $ok OK, $ko en échec"
