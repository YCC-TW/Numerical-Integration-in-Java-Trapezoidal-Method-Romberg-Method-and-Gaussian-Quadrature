/**
 * Trapezoidal method class.
 *
 * @Yu-Cheng Chang
 * @04-11-2022
 */
public class Trapezoidal
{
    double x0;
    double xn;
    double n;

    public Trapezoidal(double x0, double xn, double n) {
        this.x0 = x0;
        this.xn = xn;
        this.n = n;
    }

    /*
     * @param x value
     * @return the value of f(x)
     */
    public double f(double x) {
        return Math.pow(Math.pow(Math.tan(x), 2) + 2*Math.tan(x) + 2, 0.5);
    }

    /*
     * @return the value by applying Trapezoidal method
     */
    public double trapezoidal() {
        double h = (xn - x0) / n;
        double integration = f(x0) + f(xn);
        for (int i = 1; i < n; i++) {
            double k = x0 + i * h;
            integration = integration + 2 * f(k);
        }
        integration = integration * h / 2;
        return integration;
    }
}