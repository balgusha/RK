package org.example.service;

public class Service {
    private final int serviceId;
    private final String serviceName;
    private final double price;

    public Service(int serviceId, String serviceName, double price) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.price = price;
    }

    public int getServiceId() { return serviceId; }
    public String getServiceName() { return serviceName; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "ID: " + serviceId + " | Service: " + serviceName + " | Price: " + price;
    }
}
