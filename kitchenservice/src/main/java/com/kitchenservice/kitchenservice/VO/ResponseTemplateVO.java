package com.kitchenservice.kitchenservice.VO;

import com.kitchenservice.kitchenservice.models.Kitchen;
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

    private Kitchen kitchen;
    private Order order;
}
