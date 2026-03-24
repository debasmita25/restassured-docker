package com.debs.builder;

import java.util.HashMap;
import java.util.Map;

public class QueryParamsBuilder {
	
	//concerns separated - https://api.github.com/search/repositories?q=selenium+language:JAVA+stars:>100&sort=stars&order=asc&page=1&per_page=62
	//best approach : https://api.github.com/search/repositories?q=selenium language:JAVA stars:>100&sort=stars&order=asc&page=1&per_page=62
	
	private Map<String,Object> params=new HashMap<>();
	
	public QueryParamsBuilder search(String q)
	{
		params.put("q", q);
		return this;
	}
	
	public QueryParamsBuilder page(int page)
	{
		params.put("page", page);
		return this;
	}
	
	public QueryParamsBuilder order(String order)
	{
		params.put("order", order);
		return this;
	}
	
	public QueryParamsBuilder perPage(int perPage)
	{
		params.put("per_page", perPage);
		return this;
	}
	
	public QueryParamsBuilder sort(String sort)
	{
		params.put("sort", sort);
		return this;
	}
	
	public Map<String,Object> build()
	{
		return params;
	}

}
