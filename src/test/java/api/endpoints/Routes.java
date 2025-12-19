package api.endpoints;

import api.utilities.ReadConfig;

public class Routes {

    public static String base_url = ReadConfig.getProperty("base_url");

    public static String auth = ReadConfig.getProperty("auth");
    public static String create_booking = ReadConfig.getProperty("create_booking");
    public static String get_booking = ReadConfig.getProperty("get_booking");
    public static String get_booking_by_filter = ReadConfig.getProperty("get_all_booking");
    public static String get_all_booking = ReadConfig.getProperty("get_all_booking");
    public static String update_booking = ReadConfig.getProperty("update_booking");
    public static String partial_update_booking = ReadConfig.getProperty("partial_update_booking");
    public static String delete_booking = ReadConfig.getProperty("delete_booking");
    

  

	public static String health= ReadConfig.getProperty("health");;
	
}
