#include<iostream>
//using namespace std;

namespace myname{
    int n = 5;
}

int main(){
    using std :: cout;
    cout << "hello ";

    cout << myname :: n << " ";

    namespace num = myname; //change namespace name
    cout << myname :: n << " ";
}