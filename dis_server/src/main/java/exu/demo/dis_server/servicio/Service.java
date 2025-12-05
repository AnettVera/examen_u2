package exu.demo.dis_server.servicio;

import exu.demo.dis_server.dto.Dto;

@org.springframework.stereotype.Service
public class Service {

    public Double descuento(Dto dto){
        Double desc=dto.getA();
        Double total=dto.getB();
        Double resultado= total - (total * desc / 100);
        return resultado;
    }
}
