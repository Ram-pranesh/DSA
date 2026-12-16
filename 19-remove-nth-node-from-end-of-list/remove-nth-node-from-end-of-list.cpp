/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */

class Solution {
    public:
    int length(ListNode* head){
        int len = 0;
        ListNode* temp = head;
        while(temp!=NULL){
            len++;
            temp = temp->next;
        }
        return len;
    }
    public:
    ListNode* removeElement(ListNode* head, int n){
        if(head == nullptr) return nullptr;
        if(n == 1){
            ListNode* temp = head;
            head = head->next;
            delete(temp);
            return head;
        }
        ListNode* temp = head;
        int cnt = 0;
        ListNode* prev = nullptr;

        while(temp!=NULL){
            cnt+=1;
            if(cnt == n){
                prev->next = temp->next;
                delete temp;
                break;
            }
            prev = temp;
            temp = temp->next;
        }
        return head;
    }
public:
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        int len = length(head);
        return removeElement(head, len-n+1);
    }
};