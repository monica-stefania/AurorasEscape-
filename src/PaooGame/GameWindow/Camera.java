package PaooGame.GameWindow;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class Camera {
    private Rectangle bounds; //limitele vizibile ale camerei
    private double x; //coordonata x a camerei
    private double y; //coordonata y a camerei
    private double scale; //factorul de scalare a camerei

    //starea camerei; pozitie si dimensiune
    public Camera(double x, double y, double width, double height){
        this.bounds=new Rectangle((int) x, (int) y, (int) width, (int) height);
        this.x=x;
        this.y=y;
        this.scale=2.0;
    }

    //metoda prin care se seteaza pozitia camerei
    public void setPosition(double x, double y){
        this.x=x;
        this.y=y;
    }

    //metoda prin care se seteaza factorul de scalare
    public void setScale(double scale) {
        this.scale = scale;
    }
    public double getScale() {
        return scale;
    }

    //metoda de aplicare a matricei de vizualizare a cemerei
    public void apply(Graphics2D g2d){
        AffineTransform transform = new AffineTransform();
        transform.translate(-x,-y); //translaeea pozitiei camerei
        transform.scale(scale, scale); //apliarea factorului de scala
        g2d.setTransform(transform);
    }

    //metoda returneaza limitele vizibile ale camerei
    public Rectangle getBounds(){
        return bounds;
    }
    /// metoda returneaza coordonata x a camerei
    public double GetX(){
        return x;
    }
    /// metoda returneaza coordonata y a camerei
    public double GetY(){
        return y;
    }

    // metodă pentru limitarea camerei
    public void clampToMap(int mapWidthPixels, int mapHeightPixels) {
        double scaledWidth = bounds.width / scale;
        double scaledHeight = bounds.height / scale;

        x = Math.max(0, Math.min(x, mapWidthPixels - scaledWidth));
        y = Math.max(0, Math.min(y, mapHeightPixels - scaledHeight));
    }
}
