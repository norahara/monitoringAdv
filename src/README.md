## Part 1. Getting Metrics and Logs *

- Use Docker Swarm from the first project.
> I didn't have the option to use vagrant in this project so I connected the vms via netplan configuration and started docker swarm like this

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

other two node ips:
- 192.168.56.12
- 192.168.56.13
- 192.168.56.14 -> leader

```
![image](./images/T11.png)
![image](./images/T12.png)

- Use the Micrometer library to write the following practical metric collectors:

1. number of messages sent to rabbitmq;
2. number of messages processed in rabbitmq;
3. number of orders;
4. number of requests received in the gateway;
5. number of requests received by user authorization.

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

## Part 2. Visualization

- Deploy Grafana as a new service in the monitoring stack.

- Add a dashboard to Grafana with the following metrics:

1. Number of nodes;

2. Number of containers;

3. Number of columns;

4. CPU usage for services;

5. CPU consumption for cores and nodes;

6. Application logs.

![image](./images/T21.png)
![image](./images/T22.png)
![image](./images/T23.png)

## Part 3. Monitoring critical events

- Deploy Alert Manager as a new service in the monitoring stack.

- Add the following important events:

1. Available memory is less than 100 MB;

2. Used RAM is more than 1 GB;

3. CPU usage for the service is more than 10%.

4. Configure notifications via personal email and Telegram.

![image](./images/T31.jpg)