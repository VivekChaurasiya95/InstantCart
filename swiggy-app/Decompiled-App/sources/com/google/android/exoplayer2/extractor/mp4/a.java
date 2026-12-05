package com.google.android.exoplayer2.extractor.mp4;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.google.android.exoplayer2.decoder.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f17377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f17378e;

    public a(int i2, long j2) {
        super(i2);
        this.f17376c = j2;
        this.f17377d = new ArrayList();
        this.f17378e = new ArrayList();
    }

    public final a e(int i2) {
        ArrayList arrayList = this.f17378e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            a aVar = (a) arrayList.get(i3);
            if (aVar.b == i2) {
                return aVar;
            }
        }
        return null;
    }

    public final b f(int i2) {
        ArrayList arrayList = this.f17377d;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = (b) arrayList.get(i3);
            if (bVar.b == i2) {
                return bVar;
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public final String toString() {
        String strB = com.google.android.exoplayer2.decoder.a.b(this.b);
        String string = Arrays.toString(this.f17377d.toArray());
        String string2 = Arrays.toString(this.f17378e.toArray());
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(strB.length() + 22, string), string2));
        sb.append(strB);
        sb.append(" leaves: ");
        sb.append(string);
        sb.append(" containers: ");
        sb.append(string2);
        return sb.toString();
    }
}
