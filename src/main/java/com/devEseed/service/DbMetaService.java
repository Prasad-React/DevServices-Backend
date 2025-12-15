package com.devEseed.service;

import java.sql.Connection;

import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.stereotype.Service;

import com.devEseed.dto.DbObjectDto;


@Service
public class DbMetaService {

	private final DataSource dataSource;

	public DbMetaService(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public List<DbObjectDto> listDbObjects(String type, String schemaPattern) {

		List<DbObjectDto> result = new ArrayList<>();

		try (Connection conn = dataSource.getConnection()) {

			DatabaseMetaData meta = conn.getMetaData();
			String catalog = conn.getCatalog();

			if (schemaPattern == null || schemaPattern.isEmpty()) {
				schemaPattern = "public";
			}

			if ("TABLE".equalsIgnoreCase(type) || "ALL".equalsIgnoreCase(type)) {
				try (ResultSet rs = meta.getTables(catalog, schemaPattern, "%", new String[] { "TABLE" })) {
					while (rs.next()) {
						result.add(new DbObjectDto(catalog, rs.getString("TABLE_SCHEM"), rs.getString("TABLE_NAME"),
								"TABLE"));
					}
				}
			}

			if ("VIEW".equalsIgnoreCase(type) || "ALL".equalsIgnoreCase(type)) {
				try (ResultSet rs = meta.getTables(catalog, schemaPattern, "%", new String[] { "VIEW" })) {
					while (rs.next()) {
						result.add(new DbObjectDto(catalog, rs.getString("TABLE_SCHEM"), rs.getString("TABLE_NAME"),
								"VIEW"));
					}
				}
			}

			if ("FUNCTION".equalsIgnoreCase(type) || "ALL".equalsIgnoreCase(type)) {
				try (ResultSet rs = meta.getFunctions(catalog, schemaPattern, "%")) {
					while (rs.next()) {
						result.add(new DbObjectDto(catalog, rs.getString("FUNCTION_SCHEM"),
								rs.getString("FUNCTION_NAME"), "FUNCTION"));
					}
				}
			}

		} catch (Exception e) {
			throw new RuntimeException("Failed to read DB metadata", e);
		}

		return result;
	}
}
