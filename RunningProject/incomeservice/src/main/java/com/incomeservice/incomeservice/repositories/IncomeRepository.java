
package com.incomeservice.incomeservice.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Mohammed
 */
@Repository
public interface IncomeRepository  extends JpaRepository<Income, Long> {
    
}
