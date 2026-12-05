package coil.size;

import android.view.ViewTreeObserver;
import kotlin.Result;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13401a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f13402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f13403d;

    public h(e eVar, ViewTreeObserver viewTreeObserver, m mVar) {
        this.b = eVar;
        this.f13402c = viewTreeObserver;
        this.f13403d = mVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        e eVar = this.b;
        f fVarP = in.swiggy.android.feature.fingerprint.e.P(eVar);
        if (fVarP != null) {
            ViewTreeObserver viewTreeObserver = this.f13402c;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                eVar.b.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.f13401a) {
                this.f13401a = true;
                k kVar = Result.b;
                this.f13403d.resumeWith(fVarP);
            }
        }
        return true;
    }
}
