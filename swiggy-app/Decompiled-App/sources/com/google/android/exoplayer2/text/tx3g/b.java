package com.google.android.exoplayer2.text.tx3g;

import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.util.c;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements f {
    public static final b b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f19193a;

    public b(com.google.android.exoplayer2.text.b bVar) {
        this.f19193a = Collections.singletonList(bVar);
    }

    @Override // com.google.android.exoplayer2.text.f
    public final int g(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.f
    public final List k(long j2) {
        return j2 >= 0 ? this.f19193a : Collections.EMPTY_LIST;
    }

    @Override // com.google.android.exoplayer2.text.f
    public final long o(int i2) {
        c.e(i2 == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.f
    public final int w() {
        return 1;
    }

    public b() {
        this.f19193a = Collections.EMPTY_LIST;
    }
}
