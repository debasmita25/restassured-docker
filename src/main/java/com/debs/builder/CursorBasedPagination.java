package com.debs.builder;

import java.util.HashMap;
import java.util.Map;

public class CursorBasedPagination {
	
	/*
	 * 
	 * {
  "data": [
    { "id": 1, "name": "Item 1" },
    { "id": 2, "name": "Item 2" }
  ],
  "page_info": {
    "end_cursor": "abc123",
    "has_next_page": true
  }
}
/items?limit=2&after=abc123
	 * 
	 */
	
	private Map<String,Object> params = new HashMap<>();
	
	public CursorBasedPagination limit(int limit)
	{
		params.put("limit", limit);
		return this;
	}
	
	public CursorBasedPagination after(int after)
	{
		params.put("after", after);
		return this;
	}
	
	public CursorBasedPagination before(String before)
	{
		params.put("before", before);
		return this;
	}
	
	public Map<String,Object> build()
	{
		return params;
	}

}
