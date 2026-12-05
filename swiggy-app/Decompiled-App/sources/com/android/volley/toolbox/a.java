package com.android.volley.toolbox;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.animation.graphics.vector.d f14921e = new androidx.compose.animation.graphics.vector.d(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14922a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14924d;

    public a() {
        this.b = new ArrayList();
        this.f14924d = new ArrayList(64);
        this.f14922a = 0;
        this.f14923c = 4096;
    }

    public synchronized byte[] a(int i2) {
        for (int i3 = 0; i3 < ((ArrayList) this.f14924d).size(); i3++) {
            byte[] bArr = (byte[]) ((ArrayList) this.f14924d).get(i3);
            if (bArr.length >= i2) {
                this.f14922a -= bArr.length;
                ((ArrayList) this.f14924d).remove(i3);
                this.b.remove(bArr);
                return bArr;
            }
        }
        return new byte[i2];
    }

    public synchronized void b(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f14923c) {
                this.b.add(bArr);
                int iBinarySearch = Collections.binarySearch((ArrayList) this.f14924d, bArr, f14921e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                ((ArrayList) this.f14924d).add(iBinarySearch, bArr);
                this.f14922a += bArr.length;
                synchronized (this) {
                    while (this.f14922a > this.f14923c) {
                        byte[] bArr2 = (byte[]) this.b.remove(0);
                        ((ArrayList) this.f14924d).remove(bArr2);
                        this.f14922a -= bArr2.length;
                    }
                }
            }
        }
    }

    public a(int i2, ArrayList arrayList, int i3, e eVar) {
        this.f14922a = i2;
        this.b = arrayList;
        this.f14923c = i3;
        this.f14924d = eVar;
    }
}
