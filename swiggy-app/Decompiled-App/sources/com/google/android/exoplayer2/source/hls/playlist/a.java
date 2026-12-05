package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.SystemClock;
import androidx.compose.foundation.gestures.k0;
import com.google.android.exoplayer2.upstream.c0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f18495a;

    public a(c cVar) {
        this.f18495a = cVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.q
    public final boolean a(Uri uri, k0 k0Var, boolean z) {
        b bVar;
        c cVar = this.f18495a;
        HashMap map = cVar.f18508d;
        if (cVar.f18516l == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m mVar = cVar.f18514j;
            int i2 = x.f19759a;
            List list = mVar.f18556e;
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                b bVar2 = (b) map.get(((l) list.get(i4)).f18550a);
                if (bVar2 != null && jElapsedRealtime < bVar2.f18502h) {
                    i3++;
                }
            }
            c0 c0Var = new c0(1, 0, cVar.f18514j.f18556e.size(), i3, 0);
            cVar.f18507c.getClass();
            com.caverock.androidsvg.n nVarB = w.b(c0Var, k0Var);
            if (nVarB != null && nVarB.f15795a == 2 && (bVar = (b) map.get(uri)) != null) {
                b.a(bVar, nVarB.b);
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.q
    public final void f() {
        this.f18495a.f18509e.remove(this);
    }
}
