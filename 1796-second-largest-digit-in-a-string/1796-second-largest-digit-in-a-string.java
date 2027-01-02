class Solution {
    public int secondHighest(String s) 
    {int arr[]=new int[s.length()];
    int c=0;
    for(int i=0;i<s.length();i++)
     {char ch=s.charAt(i);
     if(Character.isDigit(ch))
     {arr[c]=ch-'0';
      c++;
     }
     }int l=Integer.MIN_VALUE;
     int sl=Integer.MIN_VALUE;
     for(int i=0;i<c;i++)
     {if(l<arr[i])l=arr[i];
     }
     for(int i=0;i<c;i++)
     {if(sl<arr[i]&&l>arr[i])sl=arr[i];
     } 
     if(sl<0)return -1;
     else return sl;        
    }
}