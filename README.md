# Docker

Docker es una plataforma que permite a los desarrolladores crear, empaquetar y ejecutar aplicaciones en contenedores.

## Instalación de Docker

### Añadir la clave GPG oficial de Docker
```bash
sudo apt-get update
sudo apt-get install ca-certificates curl
sudo install -m 0755 -d /etc/apt/keyrings
sudo curl -fsSL https://download.docker.com/linux/ubuntu/gpg -o /etc/apt/keyrings/docker.asc
sudo chmod a+r /etc/apt/keyrings/docker.asc
```

## Añadir el respositorio a las fuentes de APT
```bash
echo \
  "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.asc] https://download.docker.com/linux/ubuntu \
  $(. /etc/os-release && echo "${UBUNTU_CODENAME:-$VERSION_CODENAME}") stable" | \
  sudo tee /etc/apt/sources.list.d/docker.list > /dev/null
sudo apt-get update

```

## Comandos de Docker
```bash
docker images            # ver las imágenes descargadas
docker pull hello-world   # instalar una imagen de docker
docker run hello-world    # iniciar una imagen (en este caso hello-world)
docker stop hello-world   # parar una imagen
docker kill hello-world   # fuerza la detención de una imagen
docker rmi <imagen>       # borra una imagen
docker ps -a             # ver contenedores activos y no activos (-a)
docker start -a a64      # iniciar por id del contenedor, muestra su salida (-a)
docker rm <id>           # borra un contenedor
docker rm $(docker ps -aq) # borra todos los contenedores
docker run -d nginx       # inicia un servidor web (nginx) en segundo plano (-d)
docker run -d -p puertoHost:puertoContenedor # inicia "" abriendo el puerto host al puerto del contenedor
docker exec -it <id> /bin/bash # entrar al contenedor para editar la página web de manera interactiva
```


## Ruta de la pagina de web nginx: /usr/share/nginx/html
```bash
docker run -d -p 80:8080 tsongpon/pon   # inicia tsongpon/pingpong en el puerto 80:8080 en segundo plano
docker run -d -p 443:8080 tsongpon/pon  # inicia tsongpon/pingpong en el puerto 443:8080 en segundo plano para tener los 2 a la vez
sudo curl localhost/ping                 # devuelve "pong" con tsongpon/pon
docker inspect <id> -f "{{NetworkSettings.IPAddress}}"  # para sacar toda la información de un contenedor (IP)
docker run -d ubuntu sleep infinity     # para que ubuntu no se apague solo al no tener nada
docker run -d -p 80:80 -v /home/ainhoa/vol_practica:/usr/share/nginx/html nginx:latest
```

