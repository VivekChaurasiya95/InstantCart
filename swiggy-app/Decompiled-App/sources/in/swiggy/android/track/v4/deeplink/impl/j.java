package in.swiggy.android.track.v4.deeplink.impl;

import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwnerKt;
import com.squareup.wire.AnyMessage;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.track.activities.TrackOrderActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f66806a;
    public final TrackOrderActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.track.addressUpdate.usecase.a f66807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.service.d f66808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f66809e;

    public j(TrackOrderActivity trackOrderActivity, in.swiggy.android.track.v4.repository.e eVar) {
        eVar.getClass();
        trackOrderActivity.getClass();
        this.f66806a = eVar;
        this.b = trackOrderActivity;
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        HttpUrl httpUrl = g0Var.b;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("addressId") : null;
        String strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE) : null;
        Double dValueOf = strQueryParameter2 != null ? Double.valueOf(Double.parseDouble(strQueryParameter2)) : null;
        String strQueryParameter3 = httpUrl != null ? httpUrl.queryParameter(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE) : null;
        Double dValueOf2 = strQueryParameter3 != null ? Double.valueOf(Double.parseDouble(strQueryParameter3)) : null;
        boolean zO = com.facebook.appevents.j.O(httpUrl != null ? httpUrl.queryParameter("isDeAssigned") : null, false);
        if (strQueryParameter == null || dValueOf == null || dValueOf2 == null) {
            return;
        }
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.b), null, null, new TrackDeliveryAddressUpdateDeeplinkProcessor$process$1$1(this, strQueryParameter, dValueOf.doubleValue(), dValueOf2.doubleValue(), zO, null), 3);
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        ArrayList arrayList = g0Var.f31973d;
        return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "modify-address");
    }
}
