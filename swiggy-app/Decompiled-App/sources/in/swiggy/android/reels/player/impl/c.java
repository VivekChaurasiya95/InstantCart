package in.swiggy.android.reels.player.impl;

import android.view.View;
import com.google.android.exoplayer2.r;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f62482a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62483c;

    public c(d dVar, int i2, int i3) {
        this.f62482a = dVar;
        this.b = i2;
        this.f62483c = i3;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        d dVar = this.f62482a;
        dVar.l(this.b, true);
        ((r) dVar.x.get(this.f62483c)).v(true);
    }
}
