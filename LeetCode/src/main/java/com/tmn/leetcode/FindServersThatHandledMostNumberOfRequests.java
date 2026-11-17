package com.tmn.leetcode;

import java.util.ArrayList;
import java.util.List;

/*
You have k servers numbered from 0 to k-1 
that are being used to handle multiple requests simultaneously. 
Each server has infinite computational capacity but cannot handle more than one request at a time. 
The requests are assigned to servers according to a specific algorithm:

The ith (0-indexed) request arrives.

If all servers are busy, the request is dropped (not handled at all).

If the (i % k)th server is available, assign the request to that server.

Otherwise, assign the request to the next available server 
(wrapping around the list of servers and starting from 0 if necessary). 
For example, if the ith server is busy, try to assign the request 
to the (i+1)th server, then the (i+2)th server, and so on.

You are given a strictly increasing array arrival of positive integers, 
where arrival[i] represents the arrival time of the ith request, 
and another array load, where load[i] represents the load of the ith request (the time it takes to complete). 
Your goal is to find the busiest server(s). 
A server is considered busiest if it handled the most number of requests successfully among all the servers.

Return a list containing the IDs (0-indexed) of the busiest server(s). You may return the IDs in any order.
 */
public class FindServersThatHandledMostNumberOfRequests {

    public static List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        int[] availableUntil = new int[k];
        int max = 0;
        int[] count = new int[k];
        for (int i = 0; i < arrival.length; i++) {
            int arrivalTime = arrival[i];
            int requestLoad = load[i];
            int server = i % k;
            if (arrivalTime >= availableUntil[server]) {
                availableUntil[server] = arrivalTime + requestLoad;
                count[server]++;
                if (count[server] > max) {
                    max = count[server];
                }
            } else {
                for (int j = 1; j < k; j++) {
                    int nextServer = (i + j) % k;
                    if (arrivalTime >= availableUntil[nextServer]) {
                        availableUntil[nextServer] = arrivalTime + requestLoad;
                        count[nextServer]++;
                        if (count[nextServer] > max) {
                            max = count[nextServer];
                        }
                        break;
                    }
                }
            }
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < count.length; i++) {
            if (count[i] >= max) {
                list.add(i);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        int k = 10000;
        int[] arrival = new int[100000];
        for (int i = 0; i < arrival.length; i++) {
            arrival[i] = i + 1;
        }
        int[] load = new int[100000];
        for (int i = 0; i < 9999; i++) {
            arrival[i] = 1000000000;
        }
        for (int i = 9999; i < load.length; i++) {
            arrival[i] = 1;
        }
        var list = busiestServers(k, arrival, load);
        System.out.println(list);
    }
}
