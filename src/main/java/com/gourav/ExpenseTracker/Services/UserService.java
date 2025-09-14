package com.gourav.ExpenseTracker.Services;

import com.gourav.ExpenseTracker.Domain.Dtos.RegisterRequest;
import com.gourav.ExpenseTracker.Domain.Entity.User;

public interface UserService {

    User registerUser(RegisterRequest request);
}
