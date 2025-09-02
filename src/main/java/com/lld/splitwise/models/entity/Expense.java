package com.lld.splitwise.models.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "expenses")
@Builder(toBuilder = true)
public class Expense extends BaseModel {
    @ManyToOne
    private Group group;
    @ManyToOne
    private User created_by;
    private double expenseAmount;
    @OneToMany(mappedBy = "expense")
    private List<ExpenseUser> expenseUser;
}
