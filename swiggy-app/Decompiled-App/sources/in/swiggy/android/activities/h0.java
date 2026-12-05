package in.swiggy.android.activities;

import android.view.View;
import dagger.android.support.DaggerAppCompatActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29845a;
    public final /* synthetic */ DaggerAppCompatActivity b;

    public /* synthetic */ h0(DaggerAppCompatActivity daggerAppCompatActivity, int i2) {
        this.f29845a = i2;
        this.b = daggerAppCompatActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f29845a;
        DaggerAppCompatActivity daggerAppCompatActivity = this.b;
        switch (i2) {
            case 0:
                QuickOverlayActivity quickOverlayActivity = (QuickOverlayActivity) daggerAppCompatActivity;
                int i3 = QuickOverlayActivity.L;
                if (((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).A1 == PDPLaunchType.HALFCARD || ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).A1 == PDPLaunchType.HALFCARD_WITH_TRANSITION) {
                    quickOverlayActivity.finishAfterTransition();
                }
                break;
            default:
                int i4 = SettingsActivity.G;
                ((SettingsActivity) daggerAppCompatActivity).finish();
                break;
        }
    }
}
