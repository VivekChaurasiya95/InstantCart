package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.google.android.exoplayer2.offline.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18881a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f18884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f18885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18887h;

    public c(int i2, int i3, long j2, long j3, int i4, boolean z, a aVar, b[] bVarArr) {
        this.f18881a = i2;
        this.b = i3;
        this.f18886g = j2;
        this.f18887h = j3;
        this.f18882c = i4;
        this.f18883d = z;
        this.f18884e = aVar;
        this.f18885f = bVarArr;
    }

    @Override // com.google.android.exoplayer2.offline.a
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i2);
            b bVar2 = this.f18885f[streamKey.b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.a((o0[]) arrayList3.toArray(new o0[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f18877j[streamKey.f18098c]);
            i2++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.a((o0[]) arrayList3.toArray(new o0[0])));
        }
        return new c(this.f18881a, this.b, this.f18886g, this.f18887h, this.f18882c, this.f18883d, this.f18884e, (b[]) arrayList2.toArray(new b[0]));
    }
}
