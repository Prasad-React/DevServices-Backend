package com.devEseed.dto;

import java.util.List;

public class QueryRequestDto {

	private String query;
	private List<String> queries;
	private String queryId;
	public String getQuery() {
		return query;
	}
	public void setQuery(String query) {
		this.query = query;
	}
	public List<String> getQueries() {
		return queries;
	}
	public void setQueries(List<String> queries) {
		this.queries = queries;
	}
	public String getQueryId() {
		return queryId;
	}
	public void setQueryId(String queryId) {
		this.queryId = queryId;
	}
	 
	

}