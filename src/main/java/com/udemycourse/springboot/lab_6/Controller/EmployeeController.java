package com.udemycourse.springboot.lab_6.Controller;

import com.udemycourse.springboot.lab_6.ApiResponse.ApiResponse;
import com.udemycourse.springboot.lab_6.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/employee")
public class EmployeeController {

    ArrayList<Employee> employees = new ArrayList<>();

    //1
    @GetMapping("/get")
    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    //2
    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@Valid @RequestBody Employee employee, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("Employee added successfully"));
    }


    //3
    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEmployee(@PathVariable int index, @Valid @RequestBody Employee employee, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (index < 0 || index >= employees.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }

        employees.set(index, employee);

        return ResponseEntity.status(200)
                .body(new ApiResponse("Employee updated successfully"));
    }


    // 4

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int index) {
        if(index < 0 || index >= employees.size()){
            return ResponseEntity.status(400).body("Invalid index");
        }
        employees.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));

    }


// 5
    @PutMapping("/apply-leave/{index}/{days}")
    public ResponseEntity<?> applyLeave(@PathVariable int index, @PathVariable int days) {

        if (index < 0 || index >= employees.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }
        Employee e = employees.get(index);

        if (e.isOnLeave()) {
            return ResponseEntity.status(400).body("Employee is already on leave");
        }

        if (e.getAnnualLeave() < days) {
            return ResponseEntity.status(400).body("Requested days exceed annual leave balance");
        }

        e.setAnnualLeave(e.getAnnualLeave() - days);
        e.setOnLeave(true);

        return ResponseEntity.status(200)
                .body(new ApiResponse("Leave applied successfully"));
    }


    //6
    @GetMapping("/no-leave")
    public ArrayList<Employee> getEmployeesWithNoLeave() {
        ArrayList<Employee> result = new ArrayList<>();
      for (Employee e : employees) {
          if (e.getAnnualLeave() == 0){
              result.add(e);
          }
      }
     return result;

    }

// 7

    @GetMapping("/position/{position}")
    public ArrayList<Employee> getEmployeesByPosition(@PathVariable String position) {

        ArrayList<Employee> result = new ArrayList<>();

        for (Employee e : employees) {
            if (e.getPosition().equalsIgnoreCase(position)) {
                result.add(e);
            }
        }

        return result;
    }

    // 8
    @GetMapping("/age-range")
    public ArrayList<Employee> getEmployeesByAgeRange(@RequestParam int minAge, @RequestParam int maxAge) {
        ArrayList<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getAge() >= minAge && e.getAge() <= maxAge) {
                result.add(e);
            }
        }
        return result;
    }

   // 9
   @PutMapping("/promote/{employeeId}/{requesterId}")
   public ResponseEntity<?> promoteEmployee(@PathVariable int employeeId,
                                            @PathVariable int requesterId) {

       Employee employee = null;
       Employee requester = null;

       // search
       for (Employee e : employees) {
           if (e.getId() == employeeId) {
               employee = e;
           }
           if (e.getId() == requesterId) {
               requester = e;
           }
       }

       // found or not
       if (employee == null) {
           return ResponseEntity.status(400).body("Employee not found");
       }

       if (requester == null) {
           return ResponseEntity.status(400).body("Requester not found");
       }

       //  requester
       if (!requester.getPosition().equalsIgnoreCase("supervisor")) {
           return ResponseEntity.status(400).body("Requester must be a supervisor");
       }

       //  Age
       if (employee.getAge() < 30) {
           return ResponseEntity.status(400).body("Employee must be at least 30 years old");
       }

       // onleave
       if (employee.isOnLeave()) {
           return ResponseEntity.status(400).body("Employee is currently on leave");
       }

       // supervisor
       employee.setPosition("supervisor");

       return ResponseEntity.status(200)
               .body(new ApiResponse("Employee promoted successfully"));
   }





    }



































