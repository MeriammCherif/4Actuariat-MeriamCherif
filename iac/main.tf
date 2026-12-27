terraform {
  required_providers {
    docker = { source = "kreuzwerker/docker" }
  }
}
provider "docker" {}
resource "docker_image" "grafana" {
  name = "grafana/grafana:latest"
}
resource "docker_container" "grafana" {
  name  = "grafana-tf"
  image = docker_image.grafana.image_id
  ports {
    internal = 3000
    external = 3000
  }
}
