package com.google.android.exoplayer2.extractor.flv;

import androidx.compose.animation.core.v1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f17281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f17282e;

    public static Serializable w(int i2, com.bumptech.glide.util.a aVar) {
        if (i2 == 0) {
            return Double.valueOf(Double.longBitsToDouble(aVar.k()));
        }
        if (i2 == 1) {
            return Boolean.valueOf(aVar.q() == 1);
        }
        if (i2 == 2) {
            return y(aVar);
        }
        if (i2 != 3) {
            if (i2 == 8) {
                return x(aVar);
            }
            if (i2 != 10) {
                if (i2 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(aVar.k()));
                aVar.B(2);
                return date;
            }
            int iT = aVar.t();
            ArrayList arrayList = new ArrayList(iT);
            for (int i3 = 0; i3 < iT; i3++) {
                Serializable serializableW = w(aVar.q(), aVar);
                if (serializableW != null) {
                    arrayList.add(serializableW);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strY = y(aVar);
            int iQ = aVar.q();
            if (iQ == 9) {
                return map;
            }
            Serializable serializableW2 = w(iQ, aVar);
            if (serializableW2 != null) {
                map.put(strY, serializableW2);
            }
        }
    }

    public static HashMap x(com.bumptech.glide.util.a aVar) {
        int iT = aVar.t();
        HashMap map = new HashMap(iT);
        for (int i2 = 0; i2 < iT; i2++) {
            String strY = y(aVar);
            Serializable serializableW = w(aVar.q(), aVar);
            if (serializableW != null) {
                map.put(strY, serializableW);
            }
        }
        return map;
    }

    public static String y(com.bumptech.glide.util.a aVar) {
        int iV = aVar.v();
        int i2 = aVar.b;
        aVar.B(iV);
        return new String(aVar.f15602a, i2, iV);
    }
}
