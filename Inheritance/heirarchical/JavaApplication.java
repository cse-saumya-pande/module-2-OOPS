class JavaApplication{
	public static void execution(){
		Oracle oracle = new Oracle();
		oracle.url = "www.oracledb.com";
		oracle.username = "raja";
		oracle.password = "raja@123";
		oracle.displayOracleDBInfo();
		oracle.connection();
		oracle.crudOperation();
		oracle.disconnection();

		MySQL mySQL = new MySQL();
		mySQL.url = "www.myswldb.com";
		mySQL.username = "rani";
		mySQL.password = "rani@123";
		mySQL.displayMySQLDBInfo();
		mySQL.connection();
		mySQL.crudOperation();
		mySQL.disconnection();
	}
}