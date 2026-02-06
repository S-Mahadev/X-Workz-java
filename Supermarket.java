class Supermarket {
    public static void main(String[] args) {

        String vegetables[] = {"Potato","Tomato","Onion","Carrot","Cabbage","Cauliflower","Brinjal","Lady Finger","Spinach","Beans","Peas","Beetroot","Radish","Pumpkin","Bottle Gourd","Bitter Gourd","Ridge Gourd","Drumstick","Cucumber","Capsicum","Broccoli","Sweet Corn","Mushroom","Turnip","Ash Gourd"};

        String fruits[] = {"Apple","Banana","Mango","Orange","Grapes","Pineapple","Papaya","Watermelon","Guava","Pomegranate","Strawberry","Kiwi","Pear","Peach","Plum","Cherry","Blueberry","Custard Apple","Litchi","Fig","Dragon Fruit","Avocado","Apricot","Jackfruit","Mulberry"};

        String dairyProducts[] = {"Milk","Curd","Butter","Cheese","Paneer","Ghee","Cream","Ice Cream","Yogurt","Milk Powder","Condensed Milk","Flavored Milk","Cheddar","Mozzarella","Khoya","Lassi","Buttermilk","Milk Shake","Whey","Sour Cream","Butter Milk","Probiotic Yogurt","Frozen Yogurt","Clotted Cream","Custard"};

        String groceries[] = {"Rice","Wheat","Sugar","Salt","Cooking Oil","Jaggery","Rava","Maida","Atta","Poha","Vermicelli","Corn Flour","Besan","Oats","Barley","Millets","Quinoa","Brown Rice","Rock Salt","Palm Sugar","Flour Mix","Rice Flour","Wheat Flour","Semolina","Pearl Millet"};

        String bakeryItems[] = {"Bread","Bun","Cake","Cookies","Pastry","Donut","Brownie","Muffin","Croissant","Puff","Rusk","Toast","Cupcake","Swiss Roll","Fruit Cake","Garlic Bread","Pizza Base","Burger Bun","Tea Cake","Plum Cake","Sponge Cake","Cheese Cake","Chocolate Cake","Bread Loaf","Dry Cake"};

        String beverages[] = {"Tea","Coffee","Green Tea","Black Tea","Milk Shake","Fruit Juice","Soft Drink","Energy Drink","Lemon Juice","Buttermilk","Lassi","Cold Coffee","Hot Chocolate","Mocktail","Mineral Water","Coconut Water","Iced Tea","Herbal Tea","Soda","Flavored Water","Apple Juice","Orange Juice","Mango Juice","Grape Juice","Sugarcane Juice"};

        String snacks[] = {"Chips","Namkeen","Biscuits","Popcorn","Peanuts","Roasted Chana","Mixture","Murukku","Khara Sev","Banana Chips","Aloo Bhujia","Corn Chips","Nachos","Crackers","Trail Mix","Samosa","Kachori","Spring Roll","Veg Puff","Fried Peas","Cheese Balls","Salted Cashews","Salted Almonds","Puffed Rice","Roasted Corn"};

        String frozenFoods[] = {"Frozen Peas","Frozen Corn","Frozen French Fries","Frozen Pizza","Frozen Nuggets","Frozen Paratha","Frozen Samosa","Frozen Veg Mix","Frozen Idli","Frozen Dosa","Frozen Chapati","Frozen Paneer","Frozen Momos","Frozen Cutlets","Frozen Patties","Frozen Spring Rolls","Frozen Biryani","Frozen Curry","Frozen Dessert","Frozen Bread","Frozen Cheese","Frozen Burger Patty","Frozen Waffles","Frozen Pancakes","Frozen Fries"};

        String spices[] = {"Turmeric","Red Chilli Powder","Coriander Powder","Cumin","Pepper","Mustard Seeds","Fenugreek","Cloves","Cinnamon","Cardamom","Bay Leaf","Star Anise","Fennel","Nutmeg","Mace","Asafoetida","Garam Masala","Chaat Masala","Sambar Powder","Rasam Powder","Dry Ginger","White Pepper","Black Salt","Rock Salt","Curry Leaves"};

        String pulses[] = {"Toor Dal","Moong Dal","Masoor Dal","Chana Dal","Urad Dal","Rajma","Chickpeas","Black Gram","Green Gram","Lentils","Cow Peas","Horse Gram","Dry Peas","Soybeans","Pigeon Peas","White Peas","Red Lentils","Split Peas","Bengal Gram","Field Beans","Green Peas","Yellow Peas","Brown Lentils","Kidney Beans","Black Eyed Peas"};

        String oils[] = {"Sunflower Oil","Groundnut Oil","Coconut Oil","Mustard Oil","Olive Oil","Palm Oil","Rice Bran Oil","Sesame Oil","Soybean Oil","Canola Oil","Corn Oil","Cottonseed Oil","Avocado Oil","Walnut Oil","Flaxseed Oil","Safflower Oil","Refined Oil","Blended Oil","Butter Oil","Ghee","Peanut Oil","Hazelnut Oil","Pumpkin Seed Oil","Grapeseed Oil","Almond Oil"};

        String sweets[] = {"Ladoo","Jalebi","Gulab Jamun","Rasgulla","Mysore Pak","Kaju Katli","Halwa","Barfi","Peda","Kalakand","Soan Papdi","Modak","Shrikhand","Basundi","Rabri","Payasam","Kesari","Rasmalai","Malpua","Chikki","Milk Cake","Balushahi","Imarti","Cham Cham","Sandesh"};

        String electronics[] = {"Television","Refrigerator","Washing Machine","Microwave Oven","Mixer Grinder","Electric Kettle","Rice Cooker","Induction Stove","Ceiling Fan","Table Fan","Air Conditioner","Water Purifier","Vacuum Cleaner","Iron Box","Hair Dryer","Laptop","Desktop Computer","Printer","Router","Mobile Phone","Power Bank","Smart Watch","Bluetooth Speaker","Earphones","Extension Box"};

        String personalCare[] = {"Soap","Shampoo","Conditioner","Toothpaste","Toothbrush","Face Wash","Face Cream","Body Lotion","Hand Wash","Sanitizer","Deodorant","Perfume","Hair Oil","Face Scrub","Sunscreen","Shaving Cream","Razor","Lip Balm","Talcum Powder","Face Mask","Hair Gel","Hair Serum","Body Spray","Foot Cream","Hand Cream"};

        String householdItems[] = {"Detergent","Dish Wash","Floor Cleaner","Toilet Cleaner","Broom","Mop","Dustbin","Scrubber","Cleaning Cloth","Garbage Bags","Insect Spray","Room Freshener","Phenyl","Bleach","Sponge","Bucket","Wiper","Laundry Bar","Mosquito Repellent","Gloves","Soap Stand","Dust Pan","Doormat","Plastic Box","Storage Container"};

        System.out.println("The Names of Vegetables are :");
        for(String vegetable : vegetables){ System.out.println(vegetable); }

        System.out.println("The Names of Fruits are :");
        for(String fruit : fruits){ System.out.println(fruit); }

        System.out.println("The Names of Dairy Products are :");
        for(String dairyProduct : dairyProducts){ System.out.println(dairyProduct); }

        System.out.println("The Names of Groceries are :");
        for(String grocery : groceries){ System.out.println(grocery); }

        System.out.println("The Names of Bakery Items are :");
        for(String bakeryItem : bakeryItems){ System.out.println(bakeryItem); }

        System.out.println("The Names of Beverages are :");
        for(String beverage : beverages){ System.out.println(beverage); }

        System.out.println("The Names of Snacks are :");
        for(String snack : snacks){ System.out.println(snack); }

        System.out.println("The Names of Frozen Foods are :");
        for(String frozenFood : frozenFoods){ System.out.println(frozenFood); }

        System.out.println("The Names of Spices are :");
        for(String spice : spices){ System.out.println(spice); }

        System.out.println("The Names of Pulses are :");
        for(String pulse : pulses){ System.out.println(pulse); }

        System.out.println("The Names of Oils are :");
        for(String oil : oils){ System.out.println(oil); }

        System.out.println("The Names of Sweets are :");
        for(String sweet : sweets){ System.out.println(sweet); }

        System.out.println("The Names of Electronics Items are :");
        for(String electronic : electronics){ System.out.println(electronic); }

        System.out.println("The Names of Personal Care Items are :");
        for(String personalCareItem : personalCare){ System.out.println(personalCareItem); }

        System.out.println("The Names of Household Items are :");
        for(String householdItem : householdItems){ System.out.println(householdItem); }
    }
}
