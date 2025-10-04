package com.incomeservice.incomeservice.controllers;

import com.incomeservice.incomeservice.models.Income;
import com.incomeservice.incomeservice.services.IncomeService;
import java.util.List;

/**
 *
 * @author Mohammed
 */
@RestController
@RequestMapping("/Income")
public class IncomeController {

    @Autowired
    private IncomeService incomeService;

    @GetMapping("/")
    public ResponseEntity<List<Income>> showAllIncomes() {
        List<Income> Icomes = this.incomeService.GetAllincomes();
        return new ResponseEntity(Icomes, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Income> addIncome(Income income) {
        Income NewIncome = this.incomeService.addIncome(income);
        return new ResponseEntity<>(NewIncome, HttpStatus.CREATED);
    }
}
