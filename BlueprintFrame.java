import java.awt.*;

public class BlueprintFrame extends Frame {
    public BlueprintFrame() {
        setSize(300,300);
        setVisible(true);
    }
    public void paint(Graphics g) {
        g.drawRect(50,50,150,100);   // Room
        g.drawOval(100,170,50,50);   // Vent
        g.drawLine(50,50,200,50);    
        g.drawLine(50,50,50,150);
        g.drawLine(200,50,200,150);
    }
    public static void main(String[] args){
        new BlueprintFrame();
    }
}