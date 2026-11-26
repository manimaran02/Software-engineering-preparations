#include <iostream>
#include <vector>
using namespace std;

int maxArray(vector <int> &nums){
    int n = nums.size();
    int max = 0;
    for(int i =0;i<n;i++){
        if(max < nums[i]){
            max = nums[i];
        }
    }   
    return max;
}   

int main(){
    vector <int> num= {10,4,5,2,14,3};
    cout << maxArray(num);
}