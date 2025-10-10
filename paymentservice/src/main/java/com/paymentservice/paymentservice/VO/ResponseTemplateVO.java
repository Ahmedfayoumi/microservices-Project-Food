package com.paymentservice.paymentservice.VO;

import com.paymentservice.paymentservice.models.Payment;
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

    private Payment payment;
    private Order order;
}
