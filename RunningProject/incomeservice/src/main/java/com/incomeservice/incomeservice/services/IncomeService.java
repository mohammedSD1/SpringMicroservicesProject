package com.incomeservice.incomeservice.services;
import com.incomeservice.incomeservice.models.Income;
import com.incomeservice.incomeservice.repositories.IncomeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;


/**
 *
 * @author Mohammed
 */
@Service
public class IncomeService {
    
    @Autowired
    private IncomeRepository incomeRepository;
    
    public List<Income> GetAllincomes() {
        return this.incomeRepository.findAll();
    }

    public Income GetIncomeById(Long id) {
        return this.incomeRepository.findById(id).get();
    }

    public Income addIncome(Income income) {
        return this.incomeRepository.save(income);
    }

}
