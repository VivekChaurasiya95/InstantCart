package in.swiggy.swiggylytics.core.utils;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GeoHashUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f85711a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    public static final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f85712c = {16, 8, 4, 2, 1};

    static {
        int i2 = 0;
        while (true) {
            char[] cArr = f85711a;
            if (i2 >= 32) {
                return;
            }
            b.put(Character.valueOf(cArr[i2]), Integer.valueOf(i2));
            i2++;
        }
    }
}
