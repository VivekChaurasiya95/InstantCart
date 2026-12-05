package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.compose.foundation.text.input.internal.n;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f15174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f15175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f15176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f15177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f15178h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f15179a = new g(1);
    public final n b = new n(6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f15180c = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f15174d = configArr;
        f15175e = configArr;
        f15176f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f15177g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f15178h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i2, Bitmap.Config config) {
        return "[" + i2 + "](" + config + ")";
    }

    public final void a(Bitmap bitmap, Integer num) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
        sb.append(num);
        String strC = c(com.bumptech.glide.util.n.c(bitmap), bitmap.getConfig());
        sb.append(", removed: ");
        sb.append(strC);
        sb.append(", this: ");
        sb.append(this);
        throw new NullPointerException(sb.toString());
    }

    public final Bitmap b(int i2, int i3, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iD = com.bumptech.glide.util.n.d(config) * i2 * i3;
        g gVar = this.f15179a;
        j jVarA0 = (j) ((ArrayDeque) gVar.f7738a).poll();
        if (jVarA0 == null) {
            jVarA0 = gVar.a0();
        }
        l lVar = (l) jVarA0;
        lVar.b = iD;
        lVar.f15173c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i4 = k.f15171a[config.ordinal()];
            if (i4 == 1) {
                configArr = f15174d;
            } else if (i4 == 2) {
                configArr = f15176f;
            } else if (i4 != 3) {
                configArr = i4 != 4 ? new Bitmap.Config[]{config} : f15178h;
            } else {
                configArr = f15177g;
            }
        } else {
            configArr = f15175e;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iD));
            if (num != null && num.intValue() <= iD * 8) {
                if (num.intValue() == iD && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                gVar.Y(lVar);
                int iIntValue = num.intValue();
                j jVarA1 = (j) ((ArrayDeque) gVar.f7738a).poll();
                if (jVarA1 == null) {
                    jVarA1 = gVar.a0();
                }
                lVar = (l) jVarA1;
                lVar.b = iIntValue;
                lVar.f15173c = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.b.a(lVar);
        if (bitmap != null) {
            a(bitmap, Integer.valueOf(lVar.b));
            bitmap.reconfigure(i2, i3, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.f15180c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iC = com.bumptech.glide.util.n.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        g gVar = this.f15179a;
        j jVarA0 = (j) ((ArrayDeque) gVar.f7738a).poll();
        if (jVarA0 == null) {
            jVarA0 = gVar.a0();
        }
        l lVar = (l) jVarA0;
        lVar.b = iC;
        lVar.f15173c = config;
        this.b.d(lVar, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(lVar.b));
        navigableMapD.put(Integer.valueOf(lVar.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("SizeConfigStrategy{groupedMap=");
        sbY.append(this.b);
        sbY.append(", sortedSizes=(");
        HashMap map = this.f15180c;
        for (Map.Entry entry : map.entrySet()) {
            sbY.append(entry.getKey());
            sbY.append('[');
            sbY.append(entry.getValue());
            sbY.append("], ");
        }
        if (!map.isEmpty()) {
            sbY.replace(sbY.length() - 2, sbY.length(), "");
        }
        sbY.append(")}");
        return sbY.toString();
    }
}
