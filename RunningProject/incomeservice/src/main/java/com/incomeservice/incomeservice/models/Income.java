
package com.incomeservice.incomeservice.models;
import jakarta.persistence.*; // ÅÐÇ Spring Boot 3+
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;



/**
 *
 * @author Mohammed
 */

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Income {
     @Id
    @GeneratedValue(Strategy = GenerationType.AUTO)
    private long id;
    private String user_id;
    private double monthlyIncome;
    private String commit;
}
