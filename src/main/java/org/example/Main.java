package org.example;
import java.util.*;


interface Tradable {
    void trade();
}
class testStock implements Tradable{// 接口
    double ubRate;
    public testStock(double ubRateVal){
        this.ubRate = ubRateVal;
    }
    public void testStockFloat(double ubFloateRate) {
        this.ubRate += ubFloateRate;
    }
    public void trade() {
        System.out.println("执行股票交易");
    }
}
class testStockFromSECC extends testStock implements Tradable{// 接口多态和继承
    int iNumber;
    public testStockFromSECC(double ubRateVal, int iNum){
        super(ubRateVal);
        this.iNumber=iNum;
    }
    public void trade() {
        System.out.println("执行SECC板块股票交易");
    }
}

public class Main {
    public static void main(String[] args) {
//        System.out.println("Hello world!");
//        testStock myTestStock = new testStock(100);
//        System.out.println("Now My Stock Value is " + myTestStock.ubRate);
//        myTestStock.testStockFloat(10);
//        myTestStock.trade();
//        System.out.println("After 1 days float my stock value is " + myTestStock.ubRate);
//        System.out.println("Then i bought a stock from SECC");
//        testStockFromSECC myTestStockSECC = new testStockFromSECC(100, 2233);
//        myTestStockSECC.testStockFloat(20);// 沿用父类的函数
//        myTestStockSECC.trade();
//        System.out.println("Now My New Stock Value is " + myTestStockSECC.ubRate + " and the rate number is " + myTestStockSECC.iNumber);



        List<String> LSOrders = new ArrayList<>();
        LSOrders.add("买入100股");
        LSOrders.add("卖出50股");

        Map<String, Double> MSDPrices = new HashMap<>();
        MSDPrices.put("STOCK-001", 100.5);// key => Number of stock and Val => value of stock
        System.out.println("订单: " + LSOrders);
        System.out.println("股票价格: " + MSDPrices.get("STOCK-001"));
//        try{ // 错误处理， 有时还需要加上系统的日志系统
//            int i;
//            i = 10/0;
//        }catch(Exception e){
//            System.out.println("除数不能为0: " + e.getMessage());
//        }
    }
}