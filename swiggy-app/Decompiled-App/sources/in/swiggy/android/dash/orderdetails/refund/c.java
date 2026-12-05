package in.swiggy.android.dash.orderdetails.refund;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends in.swiggy.android.dash.utils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f40845a;

    public c(d dVar) {
        this.f40845a = dVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        d dVar = this.f40845a;
        in.swiggy.android.tejas.feature.order.refund.b.a.C0120a lastUpdatedCopy = dVar.b.getLastUpdatedCopy();
        dVar.f40849e.e(lastUpdatedCopy != null ? lastUpdatedCopy.getRrn() : null);
    }
}
