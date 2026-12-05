package in.swiggy.android.dovoucher.fragments;

import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47390a = 1;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ b(FrameLayout frameLayout) {
        this.b = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f47390a;
        FrameLayout frameLayout = this.b;
        switch (i2) {
            case 0:
                VoucherDetailCardFragment.M1(frameLayout);
                frameLayout.requestLayout();
                break;
            default:
                frameLayout.setVisibility(8);
                break;
        }
    }

    public /* synthetic */ b(VoucherDetailCardFragment voucherDetailCardFragment, FrameLayout frameLayout) {
        this.b = frameLayout;
    }
}
