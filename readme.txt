# Loyalty Lite Application

Spring Boot ile geliştirilmiş, Docker üzerinde çalışan örnek bir Loyalty uygulamasıdır.


## Docker Image

Uygulama Docker Hub üzerinde yayınlanmıştır:
https://hub.docker.com/r/akingrn/repo

---

## Docker ile Çalıştırma

Docker yüklü değilse:
https://www.docker.com/get-started

### Image'ı çek
docker pull akingrn/repo:latest


Container’ı çalıştır
docker run -p 8080:8080 --name loyalty-lite akingrn/repo:latest


Uygulamaya Erişim
http://localhost:8080/swagger-ui/index.html

H2 Database Console
http://localhost:8080/h2-console
docker da H2 Console açılmayabilir.

Kısa Mimari Notu
Katmanlar: Controller -> Dto/Validator -> Service -> Repository -> Entity
getBalance ile Bakiye kontrol edilir.
record: record kullandık çünkü sadece veri taşımak için, getter–constructor yazmadan kısa ve temiz kod olsun diye.


Tüm testler Maven ile çalıştırılmıştır:
mvn -q -DskipTests=false test
Hata çıkmamıştır.

