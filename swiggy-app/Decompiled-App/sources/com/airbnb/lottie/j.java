package com.airbnb.lottie;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.collection.a1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f14291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f14292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f14293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f14294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f14295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a1 f14296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.collection.u f14297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f14298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f14299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f14301m;
    public float n;
    public boolean o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f14290a = new e0();
    public final HashSet b = new HashSet();
    public int p = 0;

    public final void a(String str) {
        com.airbnb.lottie.utils.d.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.f14301m - this.f14300l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = com.airbnb.lottie.utils.k.c();
        if (fC != this.f14293e) {
            for (Map.Entry entry : this.f14292d.entrySet()) {
                HashMap map = this.f14292d;
                String str = (String) entry.getKey();
                y yVar = (y) entry.getValue();
                float f2 = this.f14293e / fC;
                int i2 = (int) (yVar.f14606a * f2);
                int i3 = (int) (yVar.b * f2);
                y yVar2 = new y(yVar.f14607c, yVar.f14608d, i2, i3, yVar.f14609e);
                Bitmap bitmap = yVar.f14610f;
                if (bitmap != null) {
                    yVar2.f14610f = Bitmap.createScaledBitmap(bitmap, i2, i3, true);
                }
                map.put(str, yVar2);
            }
        }
        this.f14293e = fC;
        return this.f14292d;
    }

    public final com.airbnb.lottie.model.h d(String str) {
        int size = this.f14295g.size();
        for (int i2 = 0; i2 < size; i2++) {
            com.airbnb.lottie.model.h hVar = (com.airbnb.lottie.model.h) this.f14295g.get(i2);
            String str2 = hVar.f14421a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f14298j.iterator();
        while (it.hasNext()) {
            sb.append(((com.airbnb.lottie.model.layer.f) it.next()).a("\t"));
        }
        return sb.toString();
    }
}
