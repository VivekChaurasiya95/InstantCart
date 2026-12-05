package in.swiggy.android.swiggylynx.usecase;

import android.widget.FrameLayout;
import in.swiggy.android.swiggylynx.ui.LynxActivity;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66042a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f66042a = i2;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f66042a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.f66043a.startPostponedEnterTransition();
                break;
            default:
                FrameLayout frameLayoutB = fVar.b();
                LynxActivity lynxActivity = fVar.f66043a;
                if (frameLayoutB != null) {
                    frameLayoutB.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                FrameLayout frameLayoutB2 = fVar.b();
                if (frameLayoutB2 != null) {
                    frameLayoutB2.setVisibility(8);
                }
                FrameLayout frameLayout = (FrameLayout) lynxActivity.findViewById(in.swiggy.android.swiggylynx.e.webContainer);
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                com.facebook.appevents.c.b0(lynxActivity.getWindow(), true);
                in.swiggy.android.swiggylynx.utils.e.f66058a.remove("brand_of_the_day");
                break;
        }
    }
}
