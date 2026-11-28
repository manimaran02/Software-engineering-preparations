# O(log n) => Logarithimic Time

         Execution time is cut of into half of an input size 

##         eg :- Binary Search
            int[] arr = {1,2,3,4,5} Return index of value 5
                low = 0 , high = arr.length-1 ,
                while(low <= high) => loop run until i and j collide
                {
                     mid = low + (high-low)/2 it give the mid value
                     if(arr[mid] == value){
                        return mid
                     }
                     else if(arr[mid] < value ){ // If value is greater it eliminate first half
                        low = mid+1 
                     }
                     else{ // If value is lower it elimate second half
                        hign = mid-1
                     }
                }      

            The number of halvings is logarithmic.

            For example:
##            Input size  	Maximum halvings
                8	            3
                16	            4
                32	            5
                64	            6
                1,024	        10
                1,048,576	    20

##          Examples:
            - Binary Search
            - Searching in a balanced Binary Search Tree
            - Finding an element in a sorted structure with logarithmic search
            - Repeatedly dividing a problem into smaller equal parts