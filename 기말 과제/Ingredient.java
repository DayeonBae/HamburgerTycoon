import java.awt.Image;

// 햄버거 재료 정의
public enum Ingredient {
    // 기본 재료
    BUN("빵", 2, "bun_bottom.png", "bun_top.png"), 
    PATTY("패티", 5, "patty.png", null), 
    TOMATO("토마토", 3, "tomato.png", null), 
    LETTUCE("양상추", 3, "lettuce.png", null),
    
    // 해금 재료
    CHEESE("치즈", 4, "cheese.png", null),
    CHICKEN("치킨", 7, "chicken.png", null),
    MUSHROOM("버섯", 4, "mushroom.png", null),
    ONION("양파", 2, "onion.png", null),
    SHRIMP("새우", 8, "shrimp.png", null),
    POTATO("감자", 3, "potato.png", null),
    PORK_CUTLET("돈가스", 9, "pork_cutlet.png", null);

    private final String name;
    private final int cost;
    private Image image;
    private Image topImage; 

    Ingredient(String name, int cost, String imagePath, String topImagePath) {
        this.name = name;
        this.cost = cost;
        
        this.image = ImageIngredient.loadImage(imagePath);
        this.topImage = ImageIngredient.loadImage(topImagePath);
    }

    public String getName() { return name; }
    public int getCost() { return cost; }
    public Image getImage() { return image; }
    public Image getTopImage() { return topImage; }
}