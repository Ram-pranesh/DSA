class Solution {
public:
    int len(ListNode* head) {
        int l = 0;
        ListNode* tmp = head;
        while(tmp) {
            tmp = tmp->next;
            l++;
        }
        return l;
    }

    ListNode* rotateRight(ListNode* head, int k) {

        if(head == nullptr || head->next == nullptr || k == 0)
            return head;

        int n = len(head);
        k = k%n;

        if(k == 0) return head;
        ListNode* temp = head;

        for(int i = 0; i < n-k-1; i++) {
            temp = temp->next;
        }
        ListNode* curr = temp->next;
        ListNode* back = curr;

        while(back->next != nullptr) back = back->next;

        back->next = head;
        temp->next = nullptr;
        return curr;
    }
};