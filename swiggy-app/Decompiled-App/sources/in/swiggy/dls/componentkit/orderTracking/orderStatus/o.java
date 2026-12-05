package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81358a;
    public final /* synthetic */ OrderTrackingStatusCardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f81359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.span.e f81360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.c f81361e;

    public /* synthetic */ o(OrderTrackingStatusCardView orderTrackingStatusCardView, DlsTextView dlsTextView, in.swiggy.android.dls.span.e eVar, androidx.camera.core.c cVar, int i2) {
        this.f81358a = i2;
        this.b = orderTrackingStatusCardView;
        this.f81359c = dlsTextView;
        this.f81360d = eVar;
        this.f81361e = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f81358a;
        androidx.camera.core.c cVar = this.f81361e;
        in.swiggy.android.dls.span.e eVar = this.f81360d;
        DlsTextView dlsTextView = this.f81359c;
        OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
        Drawable drawable = (Drawable) obj;
        switch (i2) {
            case 0:
                int i3 = OrderTrackingStatusCardView.N;
                drawable.getClass();
                orderTrackingStatusCardView.t = drawable;
                in.swiggy.android.dls.span.e eVarR = OrderTrackingStatusCardView.r(orderTrackingStatusCardView, drawable, orderTrackingStatusCardView.u, eVar, ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h) cVar).f81322e);
                Context context = dlsTextView.getContext();
                context.getClass();
                dlsTextView.setText(eVarR.a(context));
                break;
            case 1:
                int i4 = OrderTrackingStatusCardView.N;
                drawable.getClass();
                orderTrackingStatusCardView.u = drawable;
                in.swiggy.android.dls.span.e eVarR2 = OrderTrackingStatusCardView.r(orderTrackingStatusCardView, orderTrackingStatusCardView.t, drawable, eVar, ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h) cVar).f81322e);
                Context context2 = dlsTextView.getContext();
                context2.getClass();
                dlsTextView.setText(eVarR2.a(context2));
                break;
            default:
                int i5 = OrderTrackingStatusCardView.N;
                drawable.getClass();
                orderTrackingStatusCardView.r = drawable;
                orderTrackingStatusCardView.p(drawable, eVar, (ImageSpan) ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h) cVar).f81322e.invoke(drawable), orderTrackingStatusCardView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                Context context3 = dlsTextView.getContext();
                context3.getClass();
                dlsTextView.setText(eVar.a(context3));
                break;
        }
        return Unit.f87273a;
    }
}
