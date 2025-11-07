package com.dao;


import java.util.List;
import com.model.Province;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import com.util.DbManger;

public class ProvinceDAO {
    public static List<Province> getProvincesByCountryId(int countryId) {
        List<Province> provinces = null;
        try (SessionFactory factory = DbManger.getConnection();
             Session session = factory.openSession()) {
            Query<Province> query = session.createQuery(
                    "FROM Province WHERE country.id = :cid", Province.class);
            query.setParameter("cid", countryId);
            provinces = query.list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return provinces;
    }
}
