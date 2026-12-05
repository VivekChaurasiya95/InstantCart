package in.swiggy.android.dls.tilt;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f45243a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.dls.tilt.model.b f45244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f45245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.facebook.shimmer.a f45246e;

    public b(View view) {
        view.getClass();
        this.f45243a = view;
    }

    public final void a(in.swiggy.android.dls.tilt.model.b bVar, float f2) {
        if (this.b != null) {
            return;
        }
        View view = this.f45243a;
        Context context = view.getContext();
        context.getClass();
        c cVar = new c(context, view, bVar, f2);
        if (cVar.f45250e != null) {
            cVar.b();
        }
        this.b = cVar;
        this.f45244c = null;
        this.f45245d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        com.facebook.shimmer.a aVar = this.f45246e;
        if (aVar != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
        }
        this.f45246e = null;
    }
}
