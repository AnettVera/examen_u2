package exu.demo.dis_server.controller;

import exu.demo.dis_server.dto.Dto;
import exu.demo.dis_server.servicio.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/controller")
@CrossOrigin("*")
public class Controller {
    private final Service service;

    public Controller(Service service) {
        this.service = service;
    }

    @PostMapping("/")
    public String descuento(@RequestBody Dto dto) {
        return "El total con descuento es: " + service.descuento(dto);
    }

}
