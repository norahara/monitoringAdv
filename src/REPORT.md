
## 1-qism. Metrikalar va jurnallarni olish *
 
  - Birinchi loyihadan Docker Swarmdan foydalaning.
     > men bu loyida vagrant ishlatish imkonim bo`lmagnligi sababli vmlarni netplan configuratsiyasi orqali bog'ladim va docker swarmni shunday ishga tushurdim

  ```
    network:
    version: 2
    ethernets:
      enp0s8:
        dhcp4: no
        addresses:
          - 192.168.56.11/24
        gateway4: 192.168.56.1
        nameservers:
          addresses: [8.8.8.8]

 boshqa ikkita nodning iplari:
  - 192.168.56.12
  - 192.168.56.13
  - 192.168.56.14 -> leader


  ```
  ![image](./images/T11.png)
  ![image](./images/T12.png)

  - Quyidagi amaliy metrik to'plovchilarni yozish uchun Micrometer kutubxonasidan foydalaning:

        1. rabbitmq ga yuborilgan xabarlar soni;
        2. rabbitmq da qayta ishlangan xabarlar soni;
        3. buyurtmalar soni;
        4. shlyuzda qabul qilingan so'rovlar soni;
        5. foydalanuvchi avtorizatsiyasi bo'yicha olingan so'rovlar soni.
    
  ![image](./images/T13.png)
  ![image](./images/T14.png)
  ![image](./images/T15.png)
  ![image](./images/T16.png)
  ![image](./images/T17.png)
  ![image](./images/T18.png)
  

    - Add application logs using Loki.

    - Create a new stack for the Docker Swarm of services with Prometheus Server, Loki, node_exporter, blackbox_exporter, cAdvisor. Check receiving metrics on port 9090 via a browser.
 
  ![image](./images/T19.png)
  ![image](./images/T191.png)
  ![image](./images/192.png)

## 2-qism. Vizualizatsiya
  
   
  - Grafana’ni monitoring stekida yangi xizmat sifatida joylashtiring.

  - Grafana-ga quyidagi ko'rsatkichlarga ega boshqaruv panelini qo'shing:

 1. tugunlar soni;
 2. konteynerlar soni;
 3. ustunlar soni;
 4. Xizmatlar uchun protsessordan foydalanish;
 5. Yadro va tugunlar uchun protsessor sarfi;
 6. dastur jurnallari.

  ![image](./images/T21.png)
  ![image](./images/T22.png)
  ![image](./images/T23.png)

## 3-qism. Muhim hodisalarni monitoring qilish

  - Kuzatilayotgan stekda Alert Manager’ni yangi xizmat sifatida joylashtiring.

  - Quyidagi muhim voqealarni qo'shing:

    1. mavjud xotira hajmi 100 MB dan kam;
    2. ishlatilgan operativ xotira 1 GB dan ortiq;
    3. Xizmat uchun protsessor sarfi 10% dan oshadi.
    4. Shaxsiy elektron pochta va Telegram orqali bildirishnomalarni sozlang.

     ![image](./images/T31.jpg)




