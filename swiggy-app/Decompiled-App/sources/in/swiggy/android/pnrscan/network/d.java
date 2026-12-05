package in.swiggy.android.pnrscan.network;

import android.graphics.Bitmap;
import in.swiggy.android.pnrscan.e;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f62216a;

    public d(a aVar) {
        this.f62216a = aVar;
    }

    public final Object a(Bitmap bitmap, int i2, long j2, e eVar, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new PnrServerExtractor$extractPnr$2(this, bitmap, i2, eVar, j2, null), dVar);
    }
}
