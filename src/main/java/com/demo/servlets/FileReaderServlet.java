package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;

import com.demo.service.ProductService;
import com.demo.service.ProductServiceImpl;

@WebServlet("/getDataFromfile/*")
public class FileReaderServlet extends HttpServlet {
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		String fname=request.getPathInfo();
		System.out.println(fname);
		String path=this.getServletContext().getRealPath(fname);
		ProductService pservice=new ProductServiceImpl();
		JSONArray parr=pservice.getFileData(path); 
		out.println(parr.toJSONString()); //converting json array to json object works with js as well
	}

}
