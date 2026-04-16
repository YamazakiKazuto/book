package chapter3;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/chapter3/hello"})
// HttpServlet を継承させる
public class Hello extends HttpServlet {
//	親クラスであるHttpServeltが持つ
	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
//		レスポンスを出力するストリームを生成
		PrintWriter out=response.getWriter();
//		オブジェクトoutのprintln()メソッド
		out.println("yamazakikazuto");
		out.println(new java.util.Date());
	}
}