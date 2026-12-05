package in.swiggy.android.tejas.commons.oldapi.utils;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private static final String SHA1 = "SHA-1";
    private static final String TAG = "b";
    private static final String UTF8 = "UTF-8";

    public static String a(Map map, String str, Map map2) {
        StringBuilder sbY = l.y(str);
        if (map != null && !map.isEmpty()) {
            TreeMap treeMap = new TreeMap();
            treeMap.putAll(map);
            Iterator it = treeMap.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = new ArrayList((List) it.next());
                Collections.sort(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    sbY.append(((Addon) it2.next()).mName);
                }
            }
        }
        if (map2 != null && !map2.isEmpty()) {
            TreeMap treeMap2 = new TreeMap();
            treeMap2.putAll(map2);
            Iterator it3 = treeMap2.values().iterator();
            while (it3.hasNext()) {
                sbY.append(((Variation) it3.next()).mName);
            }
        }
        try {
            return sbY.toString().trim().equals(str) ? str : b(sbY.toString());
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e2) {
            w.l(TAG, e2);
            return "";
        }
    }

    public static String b(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance(SHA1);
        byte[] bytes = str.getBytes("UTF-8");
        messageDigest.update(bytes, 0, bytes.length);
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            int i2 = (b >>> 4) & 15;
            int i3 = 0;
            while (true) {
                sb.append((char) ((i2 < 0 || i2 > 9) ? i2 + 87 : i2 + 48));
                i2 = b & 15;
                int i4 = i3 + 1;
                if (i3 >= 1) {
                    break;
                }
                i3 = i4;
            }
        }
        return sb.toString();
    }
}
