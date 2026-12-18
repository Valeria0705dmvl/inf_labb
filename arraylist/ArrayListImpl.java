package ru.itis.inf601.my_labs.arraylist;

public class ArrayListImpl implements ILinkedList{
    int[] array = new int[10];
    int size = 0;

    public int size(){
        return size;
    }
    public int get(int position) throws IndexOutOfBoundsException{
        if(position < 0 || position >= size){
            throw new IndexOutOfBoundsException("такого индекса в массиве нет");
        }
        return array[position];
    }
    public void add(int value, int position) throws IndexOutOfBoundsException {
        if (position < 0 || position > size){
            throw new IndexOutOfBoundsException("такого индекса в массиве нет");
        }
        if (size == array.length) {
            int[] newArray = new int[size * 2];
            for (int i = 0; i < size; ++i) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
        for (int i = size; i > position; --i) {
            array[i] = array[i - 1];
        }
        array[position] = value;
        size++;

    } // добавление в указанную позицию
    public void delete(int position) throws IndexOutOfBoundsException, EmptyListException {
        if (size == 0) {
            throw new EmptyListException("список пуст");
        }
        if (position <0 || position> size-1) {
            throw new IndexOutOfBoundsException("такого индекса в массиве нет");
        }

        for (int i=position; i<size-1; i++) {
            array[i]=array[i+1];
        }
        size--;
    }

    public int pop() throws EmptyListException {
        if (size <= 0) {
            throw new EmptyListException("список пуст");
        }
        int last = array[size - 1];
        array[size-1]=0;
        size--;
        return last;

    } // вернуть последний элемент, и удалить его из списка
    public void add(int value){
          if (size == array.length) {
              int[] newArray = new int[size * 2];
              for (int i = 0; i < size; i++) {
                  newArray[i] = array[i];
              }
              array = newArray;
          }

          array[size] = value;
          size++;

    } // добавление в конец
    @Override
    public String toString() {
        String r = "";
        for (int i =0; i < size; i++) {
            r += array[i] + " ";
        }
        return r;
    }

}