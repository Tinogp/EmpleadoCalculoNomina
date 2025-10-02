package test;

import pkg.*;
import pkg.Empleado.TipoEmpleado;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EmpleadoTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void test() {
		Empleado e = new Empleado();
		assertEquals(2500+0+0,e.calculoNominaBruta(TipoEmpleado.Encargado, 900, 0));
		assertEquals(2000+0+0,e.calculoNominaBruta(TipoEmpleado.Vendedor, 900, 0));
		assertEquals(2500+100+0,e.calculoNominaBruta(TipoEmpleado.Encargado, 1100, 0));
		assertEquals(2000+100+0,e.calculoNominaBruta(TipoEmpleado.Vendedor, 1100, 0));
		assertEquals(2500+0+1*30,e.calculoNominaBruta(TipoEmpleado.Encargado, 900, 1));
		assertEquals(2000+0+2*30,e.calculoNominaBruta(TipoEmpleado.Vendedor, 900, 2));
		assertEquals(2500+100+3*30,e.calculoNominaBruta(TipoEmpleado.Encargado, 1100, 3));
		assertEquals(2000+100+4*30,e.calculoNominaBruta(TipoEmpleado.Vendedor, 1100, 4));
		assertEquals(2500+200+0,e.calculoNominaBruta(TipoEmpleado.Encargado, 1600, 0));
		assertEquals(2000+200+0,e.calculoNominaBruta(TipoEmpleado.Vendedor, 1600, 0));
		assertEquals(2500+200+0,e.calculoNominaBruta(TipoEmpleado.Encargado, 1600, 0));
		assertEquals(2000+200+0,e.calculoNominaBruta(TipoEmpleado.Vendedor, 1600, 0));
		assertEquals(2500+200+1*30,e.calculoNominaBruta(TipoEmpleado.Encargado, 1600, 1));
		assertEquals(2000+200+2*30,e.calculoNominaBruta(TipoEmpleado.Vendedor, 1600, 2));
		assertEquals(2500+200+3*30,e.calculoNominaBruta(TipoEmpleado.Encargado, 1600, 3));
		assertEquals(2000+200+4*30,e.calculoNominaBruta(TipoEmpleado.Vendedor, 1600, 4));
	
		assertEquals(2101*(0.85), e.calculoNominaNetas(2101));
		assertEquals(100, e.calculoNominaNetas(100));
		assertEquals(2600*(0.82), e.calculoNominaNetas(2600));
	}
	
	

}
