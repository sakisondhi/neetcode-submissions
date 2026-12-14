/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode root = null;
        if(list1==null){
            return list2;
        }else if(list2==null){
            return list1;
        }else if(list1.val<=list2.val){
            root=list1;
        }else{
            root=list2;
        }

        ListNode traverse1=list1, traverse2 = list2;
        ListNode temp = null;
        while(traverse1!=null || traverse2!=null){
            if(traverse1==null){
                if(temp!=null){
                    temp.next=traverse2;
                    break;
                }
                
            }else if(traverse2==null){
                if(temp!=null){
                    temp.next=traverse1;
                    break;
                }
            }
            else{
                if(traverse1.val<=traverse2.val){
                    if(temp!=null){
                        temp.next = traverse1;
                    }
                    temp = traverse1;
                    traverse1 = traverse1.next;
                    // traverse1 = temp;
                    // traverse2 = traverse2.next;
                }else{
                    if(temp!=null){
                        temp.next = traverse2;
                    }
                    temp = traverse2;
                    traverse2 = traverse2.next;
                    // traverse1 = traverse1.next;
                }
            }
        }
        return root;
    }
}