/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kitchenservice.kitchenservice.services;

import com.kitchenservice.kitchenservice.VO.Order;
import com.kitchenservice.kitchenservice.VO.ResponseTemplateVO;
import com.kitchenservice.kitchenservice.models.Kitchen;
import com.kitchenservice.kitchenservice.repositories.KitchenRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author Ahmed
 */
@Service
public class KitchenService {

    @Autowired
    private KitchenRepository kitchenRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Kitchen> getAllKitchens() {
        return this.kitchenRepository.findAll();
    }

    public Kitchen getKitchenById(Long id) {
        return this.kitchenRepository.findById(id).get();
    }

    public Kitchen addKitchen(Kitchen kitchen) {
        return this.kitchenRepository.save(kitchen);
    }

    public ResponseTemplateVO getKitchenWithOrderByKitchenId(Long kitchenId) {
        Kitchen kitchen = this.getKitchenById(kitchenId);
        Order order = this.restTemplate.getForObject("http://localhost:9003/orders/id/" + kitchen.getOrder_id(), Order.class);
        ResponseTemplateVO vo = new ResponseTemplateVO();
        vo.setKitchen(kitchen);
        vo.setOrder(order);
        return vo;
    }
}
