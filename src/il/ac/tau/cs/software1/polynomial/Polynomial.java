package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

private double[] coefficients;
	
	public Polynomial() {
	this.coefficients=new double[]{0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients=coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int deg=0;
		for (int i=0;i<this.coefficients.length;i++)
		{
			if (this.coefficients[i]!=0)
				deg=i;
		}
		return deg;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (this.coefficients.length<=n+1)
			return 0.0;
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		int deg=this.getDegree();
		if (this.coefficients.length>n)
			this.coefficients[n]=c;
		else
		{
			if (c==0.0)
				return;
			double[] temp =new double[n+1];
			for (int i=0;i<n;i++)
			{
				double co=this.getCoefficient(i);
					temp[i]=co;
			}
			temp[n]=c;
			this.coefficients=temp;
		}

	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxdeg=Math.max(this.getDegree(), polynomial.getDegree());
		double[] temp= new double[maxdeg+1];
		for (int i=0;i<maxdeg+1;i++)
		{
			temp[i]=this.getCoefficient(i)+polynomial.getCoefficient(i);
		}
		return new Polynomial(temp);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double [] temp=new double[this.getDegree()+1];
		for (int i=0;i<temp.length;i++)
			temp[i]=this.getCoefficient(i)*a;
		return new Polynomial(temp);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double ans=0;
		int deg=this.getDegree();
		for (int i=0;i<deg+1;i++)
			ans+=this.getCoefficient(i)*(Math.pow(x, i));
		return ans;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int deg=this.getDegree();
		if (deg==0)
			return new Polynomial();
		else
		{
		double [] temp=new double[deg];
		for (int i=0;i<deg;i++)
			temp[i]=this.getCoefficient(i+1)*(i+1);
		return new Polynomial(temp);
		}
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
	Polynomial firstD= this.getFirstDerivation();
	if (firstD.computePolynomial(x)==0.0)
	{
		return (firstD.getFirstDerivation().computePolynomial(x)!=0.0);
	}
	return false;
	}
}
