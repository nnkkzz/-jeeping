package ru.sfedu.anaskuzmi;

import static org.junit.jupiter.api.Assertions.*;
import ru.sfedu.anaskuzmi.config.*;
import org.junit.jupiter.api.Test;
import ru.sfedu.anaskuzmi.model.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

class MyProjectClientTest {

	@Test
	void test() {
		MyProjectClient client = new MyProjectClient();
        client.logBasicSystemInfo();
	}
	
	@Test
    public void testCreateDriver() {
        MyProjectClient client = new MyProjectClient();
        Driver driver = client.createDriver("ivan_88", "ivan@mail.ru", "LIC-12345", "B");
        assertNotNull(driver);
        assertEquals("LIC-12345", driver.getLicenseNumber());
        assertEquals(UserEnums.UserRole.DRIVER, driver.getUser().getRole());
 
    }
	
	@Test
    public void testPrintAndFilterDrivers() {
        MyProjectClient client = new MyProjectClient();
        Driver d1 = client.createDriver("driver1", "d1@mail.ru", "LIC-111", "B");
        d1.setCurrentShiftStatus(UserEnums.ShiftStatus.ACTIVE);
        Driver d2 = client.createDriver("driver2", "d2@mail.ru", "LIC-222", "C");
        List<Driver> allDrivers = Arrays.asList(d1, d2);
        client.printCollection(allDrivers, "Все водители");
        List<Driver> active = client.getActiveDrivers(allDrivers);
        assertEquals(1, active.size());
        assertEquals("driver1", active.get(0).getUser().getLogin());
    }
	
	  @Test
	    public void testProperties() {
	        PropertiesUtil config = new PropertiesUtil("application.properties");
	        assertEquals("Jeeping Application", config.getString("app.name"));
	        assertEquals(18, config.getInt("driver.minAge"));
	  }
	  
	  @Test
	  public void testYaml() {
	      YamlUtil config = new YamlUtil("application.yml");
	      assertEquals("Jeeping Application", config.getString("app", "name"));
	      assertEquals(18, config.getInt("driver", "minAge"));
	      assertEquals(4, config.getList("locations").size());
	  }
	  
	  @Test
	  public void testXml() {
	      XmlUtil config = new XmlUtil("application.xml");
	      assertEquals("Jeeping Application", config.getString(Constants.APP_NAME));
	      assertEquals(18, config.getInt(Constants.DRIVER_MIN_AGE));
	      assertEquals(4, config.getList(Constants.LOCATIONS).size());
	  }
	  
	  @Test
	  public void testPropertiesMap() {
	      PropertiesUtil config = new PropertiesUtil("application.properties");
	      Map<Integer, String> months = config.getMap("months");
	      assertEquals(12, months.size());
	      assertEquals("Январь", months.get(1));
	      assertEquals("Декабрь", months.get(12));
	  }
	  
	  @Test
	  public void testYamlMap() {
	      YamlUtil config = new YamlUtil("application.yml");
	      Map<Integer, String> months = config.getMap("months");
	      assertEquals(12, months.size());
	      assertEquals("Январь", months.get(1));
	      assertEquals("Декабрь", months.get(12));
	  }
	  
	  @Test
	  public void testXmlMap() {
	      XmlUtil config = new XmlUtil("application.xml");
	      Map<Integer, String> months = config.getMap("month");
	      assertEquals(12, months.size());
	      assertEquals("Январь", months.get(1));
	      assertEquals("Декабрь", months.get(12));
	  }
	 
}
