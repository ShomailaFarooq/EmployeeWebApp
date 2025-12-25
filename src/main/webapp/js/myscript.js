//function to validate name
   validateName=function()
   {
	   var n=document.getElementById("nm").value;
	   var ptag=document.getElementById("nmerr");
       var flag=true;
       
		if(n.trim().length<=0)
	    {
					ptag.innerHTML="Name cannot be blank!";
					flag=false;			
	    }
         else if(n.length>3)
	     {				
					for(var i=0;i<n.length;i++)
					{
						if(!(n.charCodeAt(i)>=65 && n.charCodeAt(i)<=90) && !(n.charCodeAt(i)>=97 && n.charCodeAt(i)<=122) && !(n.charCodeAt(i)==32))
						{
							ptag.innerHTML="Name should contain only alphabets!";
							flag= false;						
						}
					}				
	     }
        else if(n.length<3)
	    {
					ptag.innerHTML="Length should be greater than 3!";
						flag= false;					
	    }	
		else 
	    {		
			flag= true;	    
	    }
         
        if(flag==true)
        {
	     ptag.innerHTML="";
        }
        return flag;			
   }

//function to validate department				
   function validateDept()
   {
				var d = document.getElementById("dept").value;
                var dtag=document.getElementById("derr");
				if(d.trim().length<=0)
			   {
			      dtag.innerHTML="Department is mandatory field!";
                  
	              return false;
               }
                  dtag.innerHTML="";
			      return true;
   }
	
//function to validate age				
   function validateAge()
   {
				var a=document.getElementById("age").value;
	            //var a=parseInt(agestring);
				var atag=document.getElementById("aerr");
				var flag=true;
				    
			      //if(agestring.trim().length<=0)
                    if(a== null || a=="")
					{
					atag.innerHTML="Age is mandatory field!";
					
	                flag= false;
                    }
                    else if(a!=null){
	                   for(var i=0;i<a.length;i++)
					   {
						  if(!(a.charCodeAt(i)>=48 && a.charCodeAt(i)<=57))
						  {
							atag.innerHTML="Age should contain only numbers!";
							
							flag= false;						
						  }
					   }
	
                    }
                    else
                    {
					flag= true;
					}
					if(flag==true)
					{
					atag.innerHTML="";
					}
					
					return flag;
   }

//function to validate id
   function validateId()
   {
				var i = document.getElementById("id").value;
				var itag=document.getElementById("iderr");
			    if(i== null || i=="")
					{
					itag.innerHTML="Id is mandatory field!";
					
	                flag= false;
                    }
               else{
					flag= true;
					}
					if(flag==true)
					{
					itag.innerHTML="";
					}
					
					return flag;
               
   }
//function to check validation
   function validateData()
   {
	   var nmflag=validateName();
	   var dflag=validateDept();
       var aflag=validateAge();
       var iflag=validateId();

	   if(nmflag && dflag&& aflag&& iflag)
       {
	      
	      return true;
	   
	   }
	    return false;
   }
  
