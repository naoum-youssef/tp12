package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import jakarta.xml.ws.Endpoint;

public class Server {
    public static void main(String[] args) {


        Endpoint.publish("http://localhost:8080/services/ws", new HelloServiceImpl());
    }
}