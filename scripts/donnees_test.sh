#!/usr/bin/env bash
URL=${1:-http://192.168.33.10:30081}
curl -sf -X POST "$URL/entreprise/add" -H 'Content-Type: application/json' -d '{"nom":"Esprit","adresse":"Ariana"}'; echo
curl -sf "$URL/entreprise/all"; echo
