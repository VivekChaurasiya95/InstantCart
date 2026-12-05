package com.google.android.exoplayer2.upstream.cache;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        q qVar = (q) obj;
        q qVar2 = (q) obj2;
        long j2 = qVar.f19560f;
        long j3 = qVar2.f19560f;
        if (j2 - j3 == 0) {
            return qVar.compareTo(qVar2);
        }
        return j2 < j3 ? -1 : 1;
    }
}
