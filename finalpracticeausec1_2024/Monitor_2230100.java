package com.example.finalpracticeausec1_2024;

import java.io.Serializable;

public class   Monitor_2230100 implements Serializable {
    private String model;
    private String resolution;
    private int diagonal;
    private float price;
    private int ppi;

    public Monitor_2230100(float price, String model, String resolution, int diagonal) {
        this.price = price;
        this.model = model;
        this.resolution = resolution;
        this.diagonal = diagonal;

    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public int getDiagonal() {
        return diagonal;
    }

    public void setDiagonal(int diagonal) {
        this.diagonal = diagonal;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }




    public void setPpi(int ppi) {
        this.ppi = ppi;
    }
    public int getPPI(){
        if(this.resolution.equals("HD")) {
            if (this.diagonal == 17) {
                return 86;
            }else if (this.diagonal == 19){
                return 77;

            } else if (this.diagonal == 22) {
                return 67;


            } else if (this.diagonal== 24) {
                return 61;

            }

        }else{
            return 90;
        }
        return 0;
    };


    @Override
    public String toString() {
        return "Monitor_2230100{" +
                "model='" + model + '\'' +
                ", resolution='" + resolution + '\'' +
                ", diagonal=" + diagonal +
                ", price=" + price +
                ", ppi=" + ppi +
                '}';
    }
}
