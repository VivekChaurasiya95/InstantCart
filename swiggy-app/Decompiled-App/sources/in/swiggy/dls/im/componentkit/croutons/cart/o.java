package in.swiggy.dls.im.componentkit.croutons.cart;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f83573a;

    public o(q qVar) {
        this.f83573a = qVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        in.swiggy.dls.im.componentkit.databinding.c cVar = this.f83573a.b;
        cVar.f83625i.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false);
        cVar.f83625i.c(1, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
        MultiSegmentProgressBar multiSegmentProgressBar = cVar.f83625i;
        multiSegmentProgressBar.f83477k = q.f83575h;
        multiSegmentProgressBar.f83478l = -1;
        multiSegmentProgressBar.f83479m = -1;
        multiSegmentProgressBar.n = -1;
        multiSegmentProgressBar.a();
        cVar.f83625i.setCompletedSegmentCount(0);
    }
}
