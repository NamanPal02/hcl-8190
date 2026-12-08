package com.hcl.basicMockito;

import com.hcl.basicMockito.entity.Student;
import com.hcl.basicMockito.repository.studentRepository;
import com.hcl.basicMockito.service.studentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BasicMockitoApplicationTests {

	@Mock
	private studentRepository studentRepository;

	@InjectMocks
	private studentService studentService;

	@Test
	void testAddEmp() {
		Student student = new Student("Ravi", 212, "rahul212@gmail.com");
		when(studentRepository.existsByEmail("rahul212@gmail.com")).thenReturn(Optional.empty());
		when(studentRepository.save(student)).thenReturn(student);

		Student savedStudent = studentService.createStudent(student);

		assertEquals(212, savedStudent.getId());
		verify(studentRepository).existsByEmail("rahul212@gmail.com");
		verify(studentRepository).save(student);
	}

}
