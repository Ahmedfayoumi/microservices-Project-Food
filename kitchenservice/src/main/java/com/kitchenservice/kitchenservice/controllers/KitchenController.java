/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kitchenservice.kitchenservice.controllers;

import com.kitchenservice.kitchenservice.VO.ResponseTemplateVO;
import com.kitchenservice.kitchenservice.models.Kitchen;
import com.kitchenservice.kitchenservice.services.KitchenService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Ahmed
 */
@RestController
@RequestMapping("/kitchens")
public class KitchenController {

    @Autowired
    private KitchenService kitchenService;

    @GetMapping("/")
    public ResponseEntity<List<Kitchen>> showAllKitchens() {
        List<Kitchen> kitchens = this.kitchenService.getAllKitchens();
        return new ResponseEntity(kitchens, HttpStatus.OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Kitchen> getKitchenById(@PathVariable Long id) {
        Kitchen retrievedkitchen = this.kitchenService.getKitchenById(id);
        return new ResponseEntity<>(retrievedkitchen, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplateVO> getKitchenWithOrderByKitchenId(@PathVariable("id") Long kitchenId) {
        ResponseTemplateVO vo = this.kitchenService.getKitchenWithOrderByKitchenId(kitchenId);
        return new ResponseEntity<>(vo, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Kitchen> addItem(@RequestBody Kitchen kitchen) {
        Kitchen newKitchen = this.kitchenService.addKitchen(kitchen);
        return new ResponseEntity<>(newKitchen, HttpStatus.CREATED);
    }
}
