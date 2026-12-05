package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f717a;
    public final /* synthetic */ m b;

    public j(m mVar, h hVar) {
        this.b = mVar;
        this.f717a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.appcompat.view.menu.l lVar;
        m mVar = this.b;
        androidx.appcompat.view.menu.n nVar = mVar.f742c;
        if (nVar != null && (lVar = nVar.f480e) != null) {
            lVar.n(nVar);
        }
        View view = (View) mVar.f747h;
        if (view != null && view.getWindowToken() != null) {
            h hVar = this.f717a;
            if (hVar.b()) {
                mVar.s = hVar;
            } else if (hVar.f514e != null) {
                hVar.d(0, 0, false, false);
                mVar.s = hVar;
            }
        }
        mVar.u = null;
    }
}
