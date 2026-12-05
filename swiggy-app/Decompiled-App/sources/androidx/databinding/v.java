package androidx.databinding;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f10135a;

    public v(z zVar) {
        this.f10135a = zVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        this.f10135a.b.run();
    }
}
