package linked_list


class Node(val data: Int, var next: Node? = null)


class LinkedList(var head: Node? = null, var tail: Node? = null) {

    fun display() {
        var temp: Node? = head
        while (temp != null) {

            // printing data
            print(temp.data)

            //printing arrow
            if (temp.next != null) print(" -> ")

            temp = temp.next
        }
        println()
    }

    fun displayRecursion(temp: Node? = head) {
        if (temp == null) {
            println()
            return
        }
        print(temp.data)
        if (temp.next != null) print(" -> ")
        displayRecursion(temp.next)
    }

    fun length(): Int {
        var temp: Node? = head
        var count = 0

        while (temp != null) {
            count++
            temp = temp.next
        }
        return count

    }

    fun insertAtEnd(data: Int) {
        val temp = Node(data)
        if (head == null) {
            insertAtHead(data)
        } else {
            tail?.next = temp;
            tail = temp
        }

    }

    fun insertAtBeginning(data: Int){
        val temp = Node(data)
        if (head == null) {
            insertAtHead(data)
        } else {
            temp.next =head
            head=temp
        }
    }

    fun insertAtPosition(data: Int,position: Int){
        if (position==0){
            insertAtHead(data)
            return
        }else if (position<0 || position>length()){
            println("Wrong index")
            return
        }
        else if(position ==length()){
           insertAtEnd(data)
            return
        }
        val temp = Node(data)
        var tempHead = head

        for (i in 1 until position){
            tempHead=tempHead?.next
        }
        temp.next =tempHead?.next
        tempHead?.next =temp

    }

    private fun insertAtHead(data: Int) {
        val temp = Node(data)
        head = temp
        tail = temp

    }
}

fun main()
{

    // Create Node
    /*    val a = Node(13)
        val b = Node(22)
        val c = Node(31)
        val d = Node(42)
        val e = Node(25)

        // Connect Node
        a.next=b
        b.next=c
        c.next=d
        d.next=e*/

    val linkedList = LinkedList()
    linkedList.insertAtEnd(2)
    linkedList.insertAtEnd(4)
    linkedList.insertAtBeginning(5)
    linkedList.insertAtPosition(10,-1)

//    linkedList.display()
    linkedList.display()

//    println(linkedList.length())

    println(linkedList.tail?.data)


}