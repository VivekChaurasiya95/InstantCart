package in.swiggy.dls.do_component_kit.vouchercard.ui;

import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83349a;
    public final /* synthetic */ DetailHalfCardView b;

    public /* synthetic */ c(DetailHalfCardView detailHalfCardView, int i2) {
        this.f83349a = i2;
        this.b = detailHalfCardView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f83349a;
        DetailHalfCardView detailHalfCardView = this.b;
        switch (i2) {
            case 0:
                detailHalfCardView.s();
                break;
            default:
                FrameLayout frameLayout = detailHalfCardView.f83324a.Q;
                frameLayout.getClass();
                if (frameLayout.getVisibility() == 0) {
                    detailHalfCardView.m(true);
                }
                break;
        }
    }
}
