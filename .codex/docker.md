# Docker

## MySQL

Docker Compose levanta MySQL 8:

- Servicio: `mysql`
- Contenedor: `futmanager_mysql`
- Base de datos: `futmanager`
- Usuario: `futmanager_user`
- Password: `futmanager_pass`
- Root password: `root`
- Puerto: `3310:3306`

## Comandos

```bash
docker compose up -d
docker compose down
```

El backend se ejecuta fuera de Docker y conecta a `localhost:3310`.
