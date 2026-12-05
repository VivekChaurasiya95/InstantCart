package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81289a;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        switch (this.f81289a) {
            case 0:
                int i10 = OrderTrackingStatusCardView.N;
                view.invalidateOutline();
                break;
            default:
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight());
                break;
        }
    }
}
