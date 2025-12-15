package com.devEseed.controller;

import java.io.BufferedWriter;


import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
//import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import com.devEseed.dto.DbObjectDto;
import com.devEseed.dto.QueryRequestDto;
import com.devEseed.service.DbMetaService;

@RestController
@RequestMapping("/api")
public class DbMetaController {
	
	@Autowired
	private DbMetaService dbMetaService;

//	public DbMetaController(DbMetaService dbMetaService) {
//		this.dbMetaService = dbMetaService;
//	}

	@GetMapping("/objects")
	public ResponseEntity<List<DbObjectDto>> listObjects(@RequestParam(defaultValue = "ALL") String type,
			@RequestParam(required = false) String schema, @RequestParam(defaultValue = "ALL") String category) {

		System.out.println("type------>  " + type + " schema------>  " + schema + " category------>  " + category);
		List<DbObjectDto> list = dbMetaService.listDbObjects(type, schema);

		if ("MASTER".equalsIgnoreCase(category)) {
			list = list.stream().filter(t -> t.getName().toLowerCase().endsWith("_mst")).collect(Collectors.toList());
		}

		if ("TRANSACTION".equalsIgnoreCase(category)) {
			list = list.stream().filter(t -> t.getName().toLowerCase().endsWith("_txn")).collect(Collectors.toList());
		}

		return ResponseEntity.ok(list);
	}

	
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@PostMapping("/execute")
	public Object executeQuery(@RequestBody QueryRequestDto request) {

		String sql = request.getQuery();
		System.err.println("Single query: " + sql);
		Map<String, Object> response = new HashMap<>();
		long start = System.currentTimeMillis();

		try {
			if (sql != null && sql.trim().toLowerCase().startsWith("select")) {
				List<Map<String, Object>> data = jdbcTemplate.queryForList(sql);
				response.put("data", data);
			} else if (sql.trim().toLowerCase().startsWith("insert") || sql.trim().toLowerCase().startsWith("update")) {

				int rows = jdbcTemplate.update(sql);
				response.put("message", rows + " rows affected");

			} else {
				response.put("status", "error");
				response.put("message", "No query provided");
				return response;
			}
			response.put("status", "success");

		} catch (BadSqlGrammarException e) {
			response.put("status", "error");
			response.put("message", "SQL Error: " + e.getSQLException().getMessage());

		} catch (DataAccessException e) {
			response.put("status", "error");
			response.put("message", "Database error: " + e.getMessage());

		} catch (Exception e) {
			response.put("status", "error");
			response.put("message", e.getMessage());
			System.err.println("Single query error: " + e.getMessage());
		}

		response.put("query", sql);
		response.put("time", (System.currentTimeMillis() - start) + " ms");

		return response;
	}
	
	
		
//	@PostMapping("/savecsv") 	
//	public Map<String, Object> saveCsv(@RequestBody Map<String, Object> body) {
//		System.out.println("body-------------> " + body);
//		@SuppressWarnings("unchecked")
//		List<Map<String, Object>> data = (List<Map<String, Object>>) body.get("fullCSV");
//
//		String folderPath = "C:/sql-editor/csv/";
//		File directory = new File(folderPath);
//		if (!directory.exists()) {
//			directory.mkdirs();
//		}
//
//		String fileName = "query_result_" + System.currentTimeMillis() + ".csv";
//		File file = new File(folderPath + fileName);
//
//		Map<String, Object> response = new HashMap<String, Object>();
//
//		try {
//			BufferedWriter writer = new BufferedWriter(new FileWriter(file));
//
//			if (data.size() > 0) {
//				Map<String, Object> firstRow = data.get(0);
//				Set<String> headers = firstRow.keySet();
//
//				writer.write(String.join(",", headers));
//				writer.newLine();
//
//				for (Map<String, Object> row : data) {
//					StringBuilder line = new StringBuilder();
//					for (String key : headers) {
//						Object val = row.get(key);
//						line.append("\"").append(val).append("\"").append(",");
//					}
//					line.deleteCharAt(line.length() - 1);
//
//					writer.write(line.toString());
//					writer.newLine();
//				}
//			}
//
//			writer.close();
//
//			response.put("status", "success");
//			response.put("filePath", file.getAbsolutePath());
//			return response;
//
//		} catch (Exception e) {
//			response.put("status", "error");
//			response.put("message", e.getMessage());
//			return response;
//		}
//	}
}
