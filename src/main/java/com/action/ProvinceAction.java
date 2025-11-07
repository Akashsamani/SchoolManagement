package com.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.ServletActionContext;
import org.hibernate.Query;
import org.hibernate.Session;

import com.google.gson.Gson;
import com.opensymphony.xwork2.ActionSupport;
import com.util.DbManger;

import com.model.Province;

public class ProvinceAction extends ActionSupport {
    private int countryId;

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public String execute() throws IOException {
        List<Province> provinces;

        try (Session session = DbManger.getConnection().openSession()) {
            Query<Province> query = session.createQuery(
                "FROM Province WHERE country.id = :cid", Province.class);
            query.setParameter("cid", countryId);
            provinces = query.list();
            for(Province province: provinces) {
            	System.out.println("in server side "+province.getName());
            }
        }

        HttpServletResponse response = ServletActionContext.getResponse();
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String json = new Gson().toJson(provinces);
        response.getWriter().write(json);

        return null;
    }
}
