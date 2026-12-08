package linked_list


class Node(val data: Int, var next: Node? = null)


class LinkedList(var head: Node? = null, var tail: Node? = null,var size:Int =0) {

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


    fun insertAtEnd(data: Int) {
        val temp = Node(data)
        if (head == null) {
            insertAtHead(data)
        } else {
            tail?.next = temp;
            tail = temp
            size++
        }

    }

    fun insertAtBeginning(data: Int){
        val temp = Node(data)
        if (head == null) {
            insertAtHead(data)
        } else {
            temp.next =head
            head=temp
            size++
        }
    }

    fun insertAtPosition(data: Int,position: Int){
        val length = size
        when (position) {
            0 -> {
                insertAtHead(data)
                return
            }
            !in 0..length -> {
                println("Wrong index")
                return
            }
            length -> {
                insertAtEnd(data)
                return
            }
            else -> {
                val temp = Node(data)
                var tempHead = head

                for (i in 1 until position) {
                    tempHead = tempHead?.next
                }
                temp.next = tempHead?.next
                tempHead?.next = temp

            }
        }
        size++

    }

    fun getElementPosition(position: Int): Int?{
        var tempHead = head
        for (i in 0 until position){
            tempHead = tempHead?.next
        }
        return tempHead?.data
    }

    fun deleteAtPosition(position: Int){
        var tempHead = head
        if (position==size-1){
            tail=tempHead
        }
        for (i in 0 until position-1){
            tempHead = tempHead?.next
        }
        tempHead?.next =tempHead.next?.next
        size--

    }

    private fun insertAtHead(data: Int) {
        val temp = Node(data)
        head = temp
        tail = temp
        size++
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
    linkedList.insertAtPosition(10,1)

//    linkedList.display()
    linkedList.display()

//    println(linkedList.length())

//    println(linkedList.tail?.data)

    linkedList.deleteAtPosition(3)
    linkedList.display()
//    println(linkedList.getElementPosition(0))
//    println(linkedList.size)
    println(linkedList.tail?.data)


}