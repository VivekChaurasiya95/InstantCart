package com.google.android.exoplayer2.drm;

import android.os.Looper;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements g {
    @Override // com.google.android.exoplayer2.drm.g
    public final int a(o0 o0Var) {
        return o0Var.o != null ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final void c(Looper looper, x xVar) {
    }

    @Override // com.google.android.exoplayer2.drm.g
    public final i.c d(j jVar, o0 o0Var) {
        if (o0Var.o == null) {
            return null;
        }
        return new i.c(new DrmSession$DrmSessionException(6001, new UnsupportedDrmException()), 26);
    }
}
