package in.swiggy.android.rive;

import app.rive.runtime.kotlin.RiveAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f62934a;
    public final /* synthetic */ float b;

    public m(n nVar, float f2) {
        this.f62934a = nVar;
        this.b = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f62934a;
        RiveAnimationView riveAnimationView = nVar.f62935a;
        String str = nVar.b;
        if (in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str)) {
            riveAnimationView.post(new l(riveAnimationView, str, kotlin.ranges.r.c(this.b, -30.0f, 30.0f), 0));
        }
    }
}
