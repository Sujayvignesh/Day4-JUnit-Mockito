package com.example.Day4_JUnit_Mockito;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void testGetAllEmployees() {
        when(repository.findAll()).thenReturn(
                List.of(new Employee(1L, "Sujay", 30000))
        );

        assertEquals(1, service.getAllEmployees().size());
    }

    @Test
    void testGetEmployeeById() {
        Employee employee = new Employee(1L, "Sujay", 30000);
        when(repository.findById(1L)).thenReturn(Optional.of(employee));

        assertEquals("Sujay", service.getEmployeeById(1L).getName());
    }

    @Test
    void testEmployeeNotFound() {
        when(repository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.getEmployeeById(10L));
    }

    @Test
    void testSaveEmployee() {
        Employee employee = new Employee(1L, "Sujay", 30000);
        when(repository.save(employee)).thenReturn(employee);

        assertEquals(employee, service.saveEmployee(employee));
        verify(repository, times(1)).save(employee);
    }

    @Test
    void testInvalidEmployeeName() {
        Employee employee = new Employee(2L, "", 30000);

        assertThrows(IllegalArgumentException.class,
                () -> service.saveEmployee(employee));

        verify(repository, never()).save(any());
    }

    @Test
    void testInvalidSalary() {
        Employee employee = new Employee(3L, "Sujay", 0);

        assertThrows(IllegalArgumentException.class,
                () -> service.saveEmployee(employee));

        verify(repository, never()).save(any());
    }
}