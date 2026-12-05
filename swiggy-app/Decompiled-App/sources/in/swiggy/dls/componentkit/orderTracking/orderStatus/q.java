package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81363a;
    public final /* synthetic */ OrderTrackingStatusCardView b;

    public /* synthetic */ q(OrderTrackingStatusCardView orderTrackingStatusCardView, int i2) {
        this.f81363a = i2;
        this.b = orderTrackingStatusCardView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i2 = this.f81363a;
        OrderTrackingStatusCardView orderTrackingStatusCardView = this.b;
        switch (i2) {
            case 0:
                view.getClass();
                outline.getClass();
                if (view.getWidth() == 0 || orderTrackingStatusCardView.getWidth() == 0) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                } else {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr);
                    orderTrackingStatusCardView.getLocationInWindow(iArr2);
                    int i3 = iArr2[0] - iArr[0];
                    int i4 = iArr2[1] - iArr[1];
                    outline.setRoundRect(i3, i4, orderTrackingStatusCardView.getWidth() + i3, orderTrackingStatusCardView.getHeight() + i4, orderTrackingStatusCardView.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_large));
                }
                break;
            case 1:
                if (view != null && outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), orderTrackingStatusCardView.n);
                    break;
                }
                break;
            case 2:
                if (view != null && outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), orderTrackingStatusCardView.f81260m);
                    break;
                }
                break;
            default:
                if (view != null && outline != null) {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    int i5 = orderTrackingStatusCardView.f81260m;
                    outline.setRoundRect(0, 0, width, height + i5, i5);
                    break;
                }
                break;
        }
    }
}
