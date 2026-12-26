#!/usr/bin/env bash
# Une seule fois, avec l'utilisateur vagrant, Minikube démarré
set -euo pipefail
sudo usermod -aG docker jenkins
kubectl config view --flatten --minify > /tmp/kubeconfig
sudo install -D -o jenkins -g jenkins -m 600 /tmp/kubeconfig /var/lib/jenkins/.kube/config
rm /tmp/kubeconfig
sudo apt-get install -y prometheus-node-exporter
sudo systemctl restart jenkins
sudo -u jenkins -H kubectl get nodes
sudo -u jenkins docker info --format 'Docker {{.ServerVersion}} accessible par jenkins'
