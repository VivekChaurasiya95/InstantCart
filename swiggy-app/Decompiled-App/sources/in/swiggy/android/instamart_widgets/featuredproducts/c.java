package in.swiggy.android.instamart_widgets.featuredproducts;

import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f54536a;

    public c(d dVar) {
        this.f54536a = dVar;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        playbackException.getClass();
        d dVar = this.f54536a;
        if (dVar.s || !dVar.b()) {
            return;
        }
        dVar.s = true;
        try {
            dVar.f54541f.invoke();
        } catch (Throwable th) {
            w.i("FPDwVideo", "DW video error report failed", th);
        }
    }
}
