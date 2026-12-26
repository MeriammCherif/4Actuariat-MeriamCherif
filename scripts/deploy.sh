#!/usr/bin/env bash
# Usage : bash scripts/deploy.sh <image_backend:tag> <image_frontend:tag>
set -euo pipefail
cd "$(dirname "$0")/.."
BACK=${1:?image backend manquante}
FRONT=${2:?image frontend manquante}
kubectl apply -f k8s/00-namespace.yaml
kubectl apply -f k8s/01-mysql.yaml
kubectl rollout status deployment/mysql -n devops --timeout=300s
sed "s#__BACKEND_IMAGE__#$BACK#" k8s/02-backend.yaml | kubectl apply -f -
kubectl rollout status deployment/backend -n devops --timeout=400s
sed "s#__FRONTEND_IMAGE__#$FRONT#" k8s/03-frontend.yaml | kubectl apply -f -
kubectl rollout status deployment/frontend -n devops --timeout=200s
kubectl get pods,svc -n devops
