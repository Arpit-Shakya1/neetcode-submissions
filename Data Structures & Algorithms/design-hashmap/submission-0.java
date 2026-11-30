
class MyHashMap {

    int[] arr;

    public MyHashMap() {
        arr = new int[1000001];

        for(int i = 0; i < arr.length; i++) {
            arr[i] = -1;
        }
    }

    // Insert or Update
    public void put(int key, int value) {
        arr[key] = value;
    }

    // Get value
    public int get(int key) {
        return arr[key];
    }

    // Remove key
    public void remove(int key) {
        arr[key] = -1;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */