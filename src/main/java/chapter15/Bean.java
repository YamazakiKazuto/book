package chapter15;

import java.io.IOException;
import java.io.PrintWriter;

import bean.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;

@WebServlet(urlPatterns={"/chapter15/bean"})
public class Bean extends HttpServlet {

	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		Page.header(out);
		// Prodauctクラス(Product.java)を実体化
		Product p=new Product();

		//セッターでそれぞれのフィールドに値設定
		p.setId(1);
		p.setName("まぐろ");
		p.setPrice(100);

		//ゲッターでフィールドの中身取得
		out.println(p.getId());
		out.println("：");
		out.println(p.getName());
		out.println("：");
		out.println(p.getPrice());

		Page.footer(out);
	}
}
