# O(n) — Linear Time

        It depends on the size of an imput size
        if size grows proportionally increse the  execution time

        eg :- Find elemment in an unsoterd array 
           arr =  {3,2,5,7,1,8} retturn index of 1
           for(int i =0;i<arr.length;i++){
            if(arr[i] == 1) { // It check all element until it found value 1 
                return i;
            }
           }

            This loop almost check every element 
            In Best case scenario value might be 3 it stop at 1st iteration
            In worst case scenario value might be 8 it run through out all the element in array 

##            Input size       Operations

                n = 10              10
                n = 100             100
                n = 1000            1000
                n = 10000           10000

        Therefore:
        - Time complexity: O(n)
        - Auxiliary space complexity: O(1)
        examples:
            - Linear Search
            - Finding minimum/maximum
            - Array traversal
            - Calculating sum of array elements
            - Counting occurrences of an element

        Key takeaway: O(n) means the execution time grows linearly as the input size grows.