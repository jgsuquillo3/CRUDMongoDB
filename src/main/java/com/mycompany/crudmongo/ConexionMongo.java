/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudmongo;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 *
 * @author labesp
 */
public class ConexionMongo {

private static MongoClient client;

public static MongoDatabase getDatabase() {
	if (client == null) {
		client = MongoClients.create("mongodb://localhost:27017");
	}
		return client.getDatabase("Tienda");
	}
}

