package chapter16;

import java.io.IOException;

import bean.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/chapter16/attribute"})
public class Attribute extends HttpServlet {

	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		//Productクラスを実体化する
		Product p=new Product();
		//セッターを使って属性を初期化
		p.setId(1);
		p.setName("まぐろ");
		p.setPrice(100);
		//setAttribute でリクエスト属性に
		//オブジェクトpを設定する（ほかのオブジェクトでこのデータpを使える）
		request.setAttribute("product", p);

		request.getRequestDispatcher("attribute.jsp")
			.forward(request, response);
	}
}
