package com.devEseed.dto;

public class DbObjectDto {

	 private String catalog;
	    private String schema;
	    private String name;
	    private String type;
	    

	    public DbObjectDto() {
	    	
	    }
	    
	    public DbObjectDto(String catalog, String schema, String name, String type) {
	        this.catalog = catalog;
	        this.schema = schema;
	        this.name = name;
	        this.type = type;}
	        
		public String getCatalog() {
			return catalog;
		}
		public void setCatalog(String catalog) {
			this.catalog = catalog;
		}
		public String getSchema() {
			return schema;
		}
		public void setSchema(String schema) {
			this.schema = schema;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		
	    
	   
	
}
