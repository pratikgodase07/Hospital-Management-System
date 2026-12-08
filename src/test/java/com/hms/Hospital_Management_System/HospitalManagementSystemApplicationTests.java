//package com.hms.Hospital_Management_System;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.ActiveProfiles;
//
//@SpringBootTest
//@ActiveProfiles("test")
//class HospitalManagementSystemApplicationTests {
//
//	@Test
//	void contextLoads() {
//	}
//
//}

package com.hms.Hospital_Management_System;

import org.junit.jupiter.api.Test;

import com.hms.Hospital_Management_System.DTO.DepartmentDTO;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HospitalManagementSystemApplicationTests {

	@Test
	void testDepartmentDTO() {

		DepartmentDTO department =
				new DepartmentDTO(1, "General Medicine", 4);

		assertEquals(1, department.getDepartmentId());
		assertEquals("General Medicine", department.getName());
		assertEquals(4, department.getHead());
	}
}
