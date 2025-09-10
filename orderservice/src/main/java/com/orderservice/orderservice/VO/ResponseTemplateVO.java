package com.orderservice.orderservice.VO;

import com.orderservice.orderservice.models.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Ahmed
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseTemplateVO {

    private Order order;
    private Customer customer;
}
