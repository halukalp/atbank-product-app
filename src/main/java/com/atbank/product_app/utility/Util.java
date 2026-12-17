package com.atbank.product_app.utility;

import javax.swing.*;

public final class Util
{
	private static final int TCKN_HANE = 11;
	
    private Util() {}

 // kaynak: Ahmet Butun
 	public static boolean isValidTCKN(String TCKN)
 	{
 		if (null != TCKN && TCKN.matches("^([1-9]{1}[0-9]{10})$")) 
 		{
 			return isValidTCKN(Long.valueOf(TCKN));
 		}

 		return false;
 	}

	private static boolean isValidTCKN(Long TCKN) 
	{
		String tmp = TCKN.toString();

		if (tmp.length() == TCKN_HANE) 
		{
			int totalOdd = 0;

			int totalEven = 0;

			for (int i = 0; i < 9; i++) 
			{
				int val = Integer.valueOf(tmp.substring(i, i + 1));

				if (i % 2 == 0) 
				{
					totalOdd += val;
				} 
				else 
				{
					totalEven += val;
				}
			}

			int total = totalOdd + totalEven + Integer.valueOf(tmp.substring(9, 10));

			int lastDigit = total % 10;

			if (tmp.substring(10).equals(String.valueOf(lastDigit))) 
			{
				int check = (totalOdd * 7 - totalEven) % 10;

				if (tmp.substring(9, 10).equals(String.valueOf(check))) 
				{
					return true;
				}
			}
		}

		return false;
	}
    
    public static void showGeneralExceptionInfo(Exception e)
    {
        showWarningMessage(createGeneralExceptionInfo(e));
    }

    public static String createGeneralExceptionInfo(Exception e)
    {
        return e.getClass().getSimpleName() + " has been occured. Exception message: " + e.getMessage();
    }
    
    public static void showQuestionMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message, "Question Message", JOptionPane.QUESTION_MESSAGE);
    }

    public static void showErrorMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message, "Error Message", JOptionPane.ERROR_MESSAGE);
    }

    public static void showWarningMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message, "Warning Message", JOptionPane.WARNING_MESSAGE);
    }

    public static void showInfoMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message, "Info Message", JOptionPane.INFORMATION_MESSAGE);
		
    }
	
	public static void showMatrix(int[][] matris)
	{
		for (int i = 0; i < matris.length; i++) 
		{
			for (int j = 0; j < matris[0].length; j++) 
			{
				if(j == matris[0].length-1)
				{
					System.out.print(matris[i][j]);
				}
				else
				{
					System.out.print(matris[i][j] + ", ");
				}
			}
			
			System.out.println();
		}
	}
}
