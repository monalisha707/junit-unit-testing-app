package com.ait;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class TestContractManager {

	private ContractManager cm;

	//will execute before all test methods
	@BeforeEach
	public void createContractObj() {
		System.out.println("will execute before each test methods....");
		cm = new ContractManager();
	}

	// create contract method
	@Test
	@DisplayName("Test case for creating contract")
	public void createContract() {

		cm.addContract("mona", "lisa", "0123456789");
		cm.addContract("lipsa", "rani", "0123456789");

		// Assertions.assertEquals(1, cm.getAllContract().size()); //only for one entry
		Assertions.assertEquals(false, cm.getAllContract().isEmpty());
	}

	// valid fname contract

	@Test
	@DisplayName("Test case for null fname")
	public void fnameValidTest() {

		Assertions.assertThrows(RuntimeException.class, () -> {
			cm.addContract(null, "lisa", "0123456789");
		});
	}

	// valid Lname contract

	@Test
	@DisplayName("Test case for null lname")
	public void lnameValidTest() {

		Assertions.assertThrows(RuntimeException.class, () -> {
			cm.addContract("mona", null, "0123456789");
		});
	}

	// valid contract no(size not equal to 10)
	@Test
	@DisplayName("Test case for cno size not 10")
	public void contractNoSize() {

		Assertions.assertThrows(RuntimeException.class, () -> {
			cm.addContract("mona", "lisha", "1234567812345");
		});
	}

	// valid contract no not starts from 0
	@Test
	@DisplayName("Test case for cno not start from 0")
	public void contractNoStart() {

		Assertions.assertThrows(RuntimeException.class, () -> {
			cm.addContract("mona", "lisha", "1234567890");
		});
	}
	

	
	@DisplayName(" paramererized Test case for cno ")
	@ParameterizedTest
	@ValueSource(strings ={"0123456789","0234516789"})
	public void parameterizeTest(String no) {

		cm.addContract("mona", "lisha", no);
		Assertions.assertEquals(false, cm.getAllContract().isEmpty());
	}
	

//	@DisplayName("Csv file Test case for cno")
//	@ParameterizedTest
//	@CsvFileSource(resources = "/data.csv",numLinesToSkip = 1)
//	public void csvFileTest(String no) {
//
//		cm.addContract("mona", "lisha", no);
//		Assertions.assertEquals(false, cm.getAllContract().isEmpty());
//	}
	
	
	@DisplayName(" Method source Test case for cno ")
	@ParameterizedTest
	@MethodSource("phoneNumList")
	public void testUsingMethodSource(String no) {

		cm.addContract("mona", "lisha", no);
		Assertions.assertEquals(false, cm.getAllContract().isEmpty());
	}
	
	
	private static List<String> phoneNumList(){
		return Arrays.asList("0123654789","0789456123");
	}
	
	
	// beforeAll execute when class started and this method is always static and run
	// only one time
	@BeforeAll
	public static void executeBeforeAll() {
		System.out.println("BeforeAll method....");
	}

	// AfterAll for termination and will execute only one time
	@BeforeAll
	public static void executeAfterAll() {
		System.out.println("AfterAll method....");
	}
}
