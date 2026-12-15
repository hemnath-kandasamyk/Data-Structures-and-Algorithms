'''
641. Design Circular Deque
'''
class MyCircularDeque(object):

    class Node:
        
        def __init__(self,val):
            self.val = val
            self.next = None
            self.prev = None


    def __init__(self, k):
        
        self.head = None
        self.tail = None

        self.size = 0
        self.maxsize = k
        

    def insertFront(self, value):
        
        if self.size >=self.maxsize:
            return False
        
        self.size+=1

        curr = self.Node(value)

        if self.head is None:
            self.head = curr
            self.tail = curr

        else :
            curr.next = self.head
            self.head.prev = curr
            self.head = curr
        
        return True
        
    def insertLast(self, value):
        
        if self.size >= self.maxsize :
            return False
        
        self.size += 1
        curr = self.Node(value)

        if self.tail is None:
            self.tail = curr
            self.head = curr
        else :
            self.tail.next = curr
            curr.prev = self.tail
            self.tail = curr
        
        return True
        

    def deleteFront(self):
        
        if self.head is None :
            return False
        
        self.size -=1

        if self.head.next is None:
            self.head = None
            self.tail = None

        else :
            self.head = self.head.next
            self.head.prev = None
        
        return True
        

    def deleteLast(self):

        if self.tail is None :
            return False
        
        self.size -=1
        
        if self.tail.prev is None :
            self.tail = None
            self.head = None

        else :
            self.tail = self.tail.prev
            self.tail.next = None

        return True


    def getFront(self):
        
        if self.head is None :
            return -1
        return self.head.val
        

    def getRear(self):
        
        if self.tail is None :
            return -1
        return self.tail.val
        

    def isEmpty(self):

        return self.size == 0    

    def isFull(self):
       
       return self.size == self.maxsize
        
