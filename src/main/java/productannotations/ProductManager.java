package productannotations;

import jdbc.DbConnection;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.*;
@Component
public class ProductManager implements ProductManagerDao {


    @Override
    public void save(ProductEntity product) {
        try(Connection con= DbConnection.getConnection()){
            PreparedStatement ps=con.prepareStatement("insert into products(pname,cost,brand,category,rating,disper) values(?,?,?,?,?,?) ");
       ps.setString(1, product.getPname());
       ps.setDouble(2,product.getCost());
       ps.setString(3,product.getBrand());
       ps.setString(4,product.getCategory());
       ps.setDouble(5, product.getRating());
       ps.setDouble(6, product.getDisper());
       ps.executeUpdate();
            System.out.println("inserted");
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductEntity> findAll() {
        List<ProductEntity> products=new ArrayList<>();
        try(Connection con= DbConnection.getConnection()){
            PreparedStatement ps=con.prepareStatement("select * from products");
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                ProductEntity p=mapToProuduct(rs);
                products.add(p);
            }
            return products;
        }catch (SQLException e)
            {
            throw new RuntimeException(e);
        }
    }

    private ProductEntity mapToProuduct(ResultSet rs) throws SQLException{
        int id=rs.getInt("id");
        String pname=rs.getString("pname");
        Double Cost=rs.getDouble("cost");
        String brand=rs.getString("brand");
        String Category=rs.getString("category");
        Double rating=rs.getDouble("rating");
        Double disper=rs.getDouble("disper");
        return new ProductEntity(id, pname, Cost, brand, Category, rating, disper);
    }

    @Override
    public ProductEntity findById(int id) {
        try(Connection con= DbConnection.getConnection())
        { PreparedStatement ps=con.prepareStatement("select * from products where id=?");
            ResultSet rs=ps.executeQuery();
            if(rs.next()) {
                return mapToProuduct(rs);
            }
            else
                return null;
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateById(ProductEntity product) {
        try(Connection con=DbConnection.getConnection())
        {
PreparedStatement ps=con.prepareStatement("update products set pname=?, cost=?, brand=?, category=?, rating=?, disper=? where id=?");
ps.setString(1,product.getPname());
ps.setDouble(2, product.getCost());
ps.setString(3, product.getBrand());
ps.setString(4, product.getCategory());
ps.setDouble(5, product.getRating());
ps.setDouble(6, product.getDisper());
ps.setInt(7, product.getId());
            System.out.println("rows affected: "+ps.executeUpdate());
        }catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(int id) {
try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("delete from products where id=?");
            ps.setInt(1,id);
            System.out.println("rows deleted: "+ps.executeUpdate());
        }catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductEntity> sortByCostAsc() {
        List<ProductEntity> products=new ArrayList<>();
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from products order by cost asc");
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                ProductEntity p=mapToProuduct(rs);

                products.add(p);
            }
            return products;
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

//sortbycost desc if cost same rating desc    @Override
    public List<ProductEntity> sortByCostDesc() {
        List<ProductEntity> products=new ArrayList<>();
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from products order by cost desc");
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                ProductEntity p=mapToProuduct(rs);

                products.add(p);
            }
            return (products.stream().sorted((a,b)->{
                if(Double.compare(a.getCost(), b.getCost())==0)
                {
                    return Double.compare(b.getRating(),a.getRating());
                }
                else
                return Double.compare(b.getCost(), a.getCost());
            }).toList());
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductEntity> costBetween(int min, int max) {
        List<ProductEntity> products=new ArrayList<>();
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from products where cost between ? and ?");
            ps.setInt(1,min);
            ps.setInt(2,max);
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                ProductEntity p=mapToProuduct(rs);

                products.add(p);
            }
            return products;
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductEntity> findByName(String name) {
        List<ProductEntity> products=new ArrayList<>();
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from products where pname=?");
            ps.setString(1, name);
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                ProductEntity p=mapToProuduct(rs);
                products.add(p);
            }
            return products;
        }catch(SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductEntity> findByBrand(String brand) {

        List<ProductEntity> products=new ArrayList<>();
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from products where brand=?");
            ps.setString(1, brand);
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                ProductEntity p=mapToProuduct(rs);
                products.add(p);
            }
            return products;
        }catch(SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductEntity> sortByRatingDesc() {
        List<ProductEntity> products=new ArrayList<>();
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from products order by rating desc");
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                ProductEntity p=mapToProuduct(rs);

                products.add(p);
            }
            return products;
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean exists(int id) {
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from products where id=?");
            ps.setInt(1, id);
            ResultSet rs=ps.executeQuery();
            return rs.next();
        }catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }
}