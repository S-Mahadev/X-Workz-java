class Ecommerce {
    public static void main(String[] args) {

        String name = "Flipkart";
        String owner = "Sachin";
        String address = "Bangalore";

        String warehouses[] = {"BLR","HYD","DEL","MUM","CHE","KOL","PUN","NOI","GUR","AMD"};
        String managers[] = {"Ravi","Anil","Suresh","Kiran","Mahesh","Arjun","Nikhil","Prakash","Rohit","Vikas"};

        System.out.println("Ecommerce Details :");
        System.out.println("Name :" + name);
        System.out.println("Owner :" + owner);
        System.out.println("Address :" + address);

        for(String WarehouseNames : warehouses){
            System.out.println(WarehouseNames);
            System.out.println("Warehouse Managers :");

            for(String ManagerNames : managers){
                System.out.println(ManagerNames);
            }
        }
    }
}
