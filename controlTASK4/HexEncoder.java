package ru.itis.inf601.my_labs.controlTASK4;

public class HexEncoder extends AbstractCoder {
    @Override
    public String encode(byte[] array){
        String res = "";
        for (int i = 0; i < array.length; i++) {
            String hex = Integer.toHexString(array[i]);
            if (hex.length() == 1) {
                hex = "0"+hex;
            }
            res+=hex;
        }
        return res;
    }

    @Override
    public byte[] decode(String str) throws NotGoodLengthOfArray{
        if (str.length()%2!=0) {
            throw new NotGoodLengthOfArray("массив нельзя декодировать");
        }
        byte[] res = new byte[str.length()/2];
        int size = 0;
        for (int i = 0; i < str.length()-1; i += 2) {
            res[size] = (byte)Integer.parseInt(str.substring(i, i+2), 16);
            size++;
        }
        return res;
    }

    public String toString(byte[] a) {
        String r = "";
        for (byte x : a){
            r += x + " ";
        }
        return r;
    }

}
