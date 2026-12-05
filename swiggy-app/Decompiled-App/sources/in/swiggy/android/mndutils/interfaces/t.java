package in.swiggy.android.mndutils.interfaces;

import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.trackkit.models.TrackFTUEToolTipData;
import in.swiggy.android.trackkit.models.TrackOrderStatusPnData;

/* JADX INFO: loaded from: classes.dex */
public interface t extends in.swiggy.android.crosspollination.feature.bottommediasheet.b, in.swiggy.android.crosspollination.b, in.swiggy.android.crosspollination.feature.bottommediasheet.a, x {
    static void p0(t tVar, String str, TrackOrderStatusPnData trackOrderStatusPnData, TrackFTUEToolTipData trackFTUEToolTipData) {
        in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) tVar;
        oVar.getClass();
        int i2 = TrackOrderActivity.N;
        in.swiggy.android.mxn.feature.floatingwidget.view.a.i(oVar.f57674a, str, trackOrderStatusPnData, trackFTUEToolTipData);
    }
}
