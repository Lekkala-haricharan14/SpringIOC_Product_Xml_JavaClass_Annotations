package productannotations;

public class ProductEntity {
    private Integer id;
    private String pname;
    private Double cost;
    private String brand;
    private String category;
    private Double rating;
    private Double disper;

    public ProductEntity() {
    }

    public ProductEntity(Integer id, String pname, Double cost, String brand, String category, Double rating, Double disper)
    {
         this.id=id;
        this.pname = pname;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.disper = disper;
    }
    public ProductEntity(String pname, Double cost, String brand, String category, Double rating, Double disper) {
        this.pname = pname;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.disper = disper;
    }
    //getters and setters for aLL data members
    public String getPname() {
        return pname;
    }
    public void setPname(String pname) {
        this.pname = pname;
    }
    public Double getCost() {
        return cost;
    }
    public void setCost(Double cost) {
            this.cost=cost;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
            this.brand=brand;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public Double getRating() {
        return rating;
    }
    public void setRating(Double rating) {
        this.rating = rating;
    }
    public Double getDisper() {
        return disper;
    }
    public void setDisper(Double disper) {
        this.disper = disper;
    }
    public Integer getId() {
        return this.id;
    }
    public void setId(Integer id) {
        this.id = id;
    }


    @Override
    public String toString() {
        return
                  "pname='" + this.pname + '\'' +
                ", cost=" + this.cost +
                ", brand='" + this.brand + '\'' +
                ", category='" + this.category + '\'' +
                ", rating=" + this.rating +
                ", disper=" + this.disper;
    }
}
