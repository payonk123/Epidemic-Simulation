public class Vector2D implements IVector{
    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double[] getComponents(){
        return new double[]{x,y};
    }
    public double abs(){
        return Math.sqrt(x*x+y*y);
    }
    public double cdot(IVector param){
        double x_2 = param.getComponents()[0];
        double y_2 = param.getComponents()[1];
        return x*x_2+y*y_2;
    }
    public double distance(IVector param){
        double x_2 = param.getComponents()[0];
        double y_2 = param.getComponents()[1];
        return Math.sqrt(Math.pow(x - x_2, 2)+Math.pow(y-y_2, 2));
    }
}
