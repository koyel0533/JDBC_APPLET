package com.example.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.example.congfig.Helper;
import com.example.entity.client;

public class ClientServiceImpl implements ClientService {

	@Override
	public boolean addclient(client cl) {
		boolean status = false;
		try {
			Connection conn = Helper.getConnection();
			final PreparedStatement pst = conn.prepareStatement("insert into register values(?,?,?)");
			pst.setString(1, cl.getName());
			pst.setString(2, cl.getAddress());
			pst.setString(3, cl.getEmail());
			final int noofrowsAffected = pst.executeUpdate();
			if (noofrowsAffected > 0) {
				status = true;
			} else {
				status = false;
			}

		} catch (final SQLException ex) {
			System.out.println(ex.getMessage());
		} catch (final Exception ex) {
			System.out.println(ex.getMessage());
		}
		return status;

	}

}
