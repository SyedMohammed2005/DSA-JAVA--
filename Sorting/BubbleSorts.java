import java.util.*;
import java.lang.*;
import java.io.*;

class CodeJ
{
    public static void main (String[] args) throws java.lang.Exception
    {
        def bubbleSort(arr):
        n = len(arr)
        for i in range(n):
        for j in range(n - i - 1):
        if arr[j] > arr[j + 1]:
        arr[j], arr[j + 1] = arr[j + 1], arr[j]
        return arr

    }
}
