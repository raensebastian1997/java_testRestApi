<p>
  <img src="https://www.dijure.com/images/labs/spring-boot-logo.png" width="200" height="120" alt="Warehouse Icon"/>
</p>

# Warehouse Management System  
Spring Boot REST API for managing shop warehouse inventory with item variants and stock control.

## How to Run 🫶


### Prerequisites 🫶
- Docker and Docker Compose
- Postgree using pgadmin
- Java 17 (optional, if you want to run without Docker)

### Using Docker Compose (Recommended)

1. Clone this repository and then run teh sh file.


<p>
  <img src="https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/Docker_%28container_engine%29_logo.svg/1280px-Docker_%28container_engine%29_logo.svg.png" width="200" height="120" alt="Warehouse Icon"/>
</p>


## Perintah	Fungsi
   ```
1. ./run.sh start	Membangun JAR dengan Maven, lalu menjalankan semua container (PostgreSQL, pgAdmin, aplikasi) di background.
2. ./run.sh stop	Menghentikan semua container yang sedang berjalan.
3. ./run.sh restart	Menghentikan, lalu menjalankan ulang container (termasuk rebuild JAR).
4 ./run.sh logs	Menampilkan log live dari semua container (Ctrl+C untuk keluar).
5 ./run.sh clean	Menghapus container, volume (termasuk data database), dan image aplikasi. Cocok untuk reset total.
6 ./run.sh build	Hanya membangun JAR tanpa menjalankan container.
```
