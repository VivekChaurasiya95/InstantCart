package in.swiggy.android.track.v4.deeplink.impl;

import android.os.Parcelable;
import com.squareup.wire.AnyMessage;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.track.activities.TrackOrderActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackOrderActivity f66801a;
    public final in.swiggy.android.track.v4.repository.e b;

    public g(TrackOrderActivity trackOrderActivity, in.swiggy.android.track.v4.repository.e eVar) {
        trackOrderActivity.getClass();
        eVar.getClass();
        this.f66801a = trackOrderActivity;
        this.b = eVar;
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        HttpUrl httpUrl = g0Var.b;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("orderId") : null;
        if (strQueryParameter == null) {
            strQueryParameter = this.b.f66964a;
        }
        TrackOrderActivity trackOrderActivity = this.f66801a;
        trackOrderActivity.getClass();
        strQueryParameter.getClass();
        ((in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0()).U3(strQueryParameter);
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        ArrayList arrayList = g0Var.f31973d;
        return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "cancel-order");
    }
}
