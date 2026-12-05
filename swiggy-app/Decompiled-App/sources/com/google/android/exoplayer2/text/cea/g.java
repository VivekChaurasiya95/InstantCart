package com.google.android.exoplayer2.text.cea;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.google.android.exoplayer2.text.i implements Comparable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f19045j;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        if (c(4) != gVar.c(4)) {
            return c(4) ? 1 : -1;
        }
        long j2 = this.f17158f - gVar.f17158f;
        if (j2 == 0) {
            j2 = this.f19045j - gVar.f19045j;
            if (j2 == 0) {
                return 0;
            }
        }
        return j2 > 0 ? 1 : -1;
    }
}
