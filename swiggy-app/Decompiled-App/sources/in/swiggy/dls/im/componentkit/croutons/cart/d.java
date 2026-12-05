package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f83487a;

    public d(ValueAnimator valueAnimator) {
        this.f83487a = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f83487a.start();
    }
}
