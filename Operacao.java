package controller;

public class Operacao {
	public Operacao()
	{
		super();
	}
	public int divisao(int dividendo,int divisor)
	{
		int res;
		res = dividendo - divisor;
		if (res < 0) 
		{
			return dividendo;
		}
		else
		{
			if (res < divisor) //condiçao de parada
			{
				return res;
			}
			else
			{
				return divisao(dividendo - divisor, divisor); //chamada de passo
			}
		}
		
	}

}
