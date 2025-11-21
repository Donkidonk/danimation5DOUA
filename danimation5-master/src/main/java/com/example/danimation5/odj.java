package com.example.danimation5;

import java.awt.geom.Point2D;

public class odj {
   private Point2D position;
   private Point2D velocite;
   private Point2D acc;
   private Point2D taille;


    public odj(Point2D position, Point2D velocite, Point2D acc, Point2D taille) {
        this.position = position;
        this.velocite = velocite;
        this.acc = acc;
        this.taille = taille;
    }


    public Point2D getPosition() {
        return position;
    }

    public void setPosition(Point2D position) {
        this.position = position;
    }

    public Point2D getVelocite() {
        return velocite;
    }

    public void setVelocite(Point2D velocite) {
        this.velocite = velocite;
    }

    public Point2D getAcc() {
        return acc;
    }

    public void setAcc(Point2D acc) {
        this.acc = acc;
    }

    public Point2D getTaille() {
        return taille;
    }

    public void setTaille(Point2D taille) {
        this.taille = taille;
    }
}
