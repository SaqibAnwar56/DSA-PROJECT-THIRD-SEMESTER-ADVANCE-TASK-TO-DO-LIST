public class HashMap {

    int size;
    Entry[] entries;
    final double loadFactor=0.7;
    final Entry Nil=new Entry(null,null);

    HashMap(int capacity){
        entries=new Entry[capacity];
    }

    public void put(Object key,Task task){
        if((double)size/entries.length>=loadFactor){
            rehash();
        }

        int h=hash(key);

        for(int i=0; i<entries.length; i++){
           int j=(h+i)%entries.length;

           Entry entry=entries[j];

           if(entry==null || entry==Nil){
               entries[j]=new Entry(key, task);
               size++;
               return;
           }
        }

    }


    public Task get(Object key){
        int h=hash(key);

        for(int i=0; i<entries.length; i++){
            int j=(h+i)%entries.length;

            Entry entry=entries[j];

            if(entry==null){
                return null;
            }

            if (entry!=Nil && entry.key.equals(key)){
                return entry.task;
            }
        }
        return null;
    }

    public Task remove(Object key){
        int h=hash(key);

        for(int i=0; i<entries.length; i++){
            int j=(h+i)%entries.length;

            Entry entry=entries[j];

            if(entry==null){
                return null;
            }

            if (entry != Nil && entry.key.equals(key)) {
                Task temp=entry.task;
                entries[j]=Nil;
                size--;
                return temp;
            }
        }
        return null;
    }



    public void rehash(){
        Entry[] oldEntries=entries;

        entries=new Entry[entries.length*2+1];
        size=0;

        for(int i=0; i< oldEntries.length; i++){
            Entry entry=oldEntries[i];

            if(entry!=null && entry!=Nil){
                put(entry.key, entry.task);
            }
        }
    }


    public int hash(Object key){
        return (key.hashCode()&0x7FFFFFFF)%entries.length;
    }






    class Entry{
        Object key;
        Task task;

        Entry(Object key, Task task){
            this.key=key;
            this.task=task;
        }
    }
}
