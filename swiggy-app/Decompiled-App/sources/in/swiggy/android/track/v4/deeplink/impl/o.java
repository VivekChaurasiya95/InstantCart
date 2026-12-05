package in.swiggy.android.track.v4.deeplink.impl;

import android.os.Parcelable;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.HalfCardInfo;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.relay.RelayInfo;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f66819a;
    public final in.swiggy.android.commonsui.ui.arch.navigation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f66820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f66821d;

    public o(in.swiggy.android.track.v4.repository.e eVar, in.swiggy.android.commonsui.ui.arch.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        eVar.getClass();
        aVar.getClass();
        cVar.getClass();
        cVar2.getClass();
        this.f66819a = eVar;
        this.b = aVar;
        this.f66820c = cVar;
        this.f66821d = cVar2;
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        String text;
        if (anyMessage != null) {
            try {
                ProtoAdapter<HalfCardInfo> protoAdapter = HalfCardInfo.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter) != null) {
                    HalfCardInfo halfCardInfo = (HalfCardInfo) anyMessage.unpack(protoAdapter);
                    in.swiggy.android.commons.utils.contextservice.c cVar = this.f66820c;
                    String icon = halfCardInfo.getIcon();
                    String strF = in.swiggy.android.commons.utils.contextservice.c.f(cVar, -1, -1, icon == null ? " " : icon, null, p0.e(new Pair("id", halfCardInfo.getId())), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    String title = halfCardInfo.getTitle();
                    String str = title == null ? " " : title;
                    String body = halfCardInfo.getBody();
                    String str2 = body == null ? " " : body;
                    Cta cta = halfCardInfo.getCta();
                    String str3 = (cta == null || (text = cta.getText()) == null) ? " " : text;
                    in.swiggy.android.tejas.commons.transformers.c cVar2 = this.f66821d;
                    Analytics analytics = halfCardInfo.getAnalytics();
                    if (analytics == null) {
                        analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                    }
                    this.b.a(new in.swiggy.android.orderdetails.viewmodel.account.c(26, this, new RelayInfo(str, str2, strF, str3, (AnalyticsData) cVar2.transform(analytics))));
                }
            } catch (Exception e2) {
                w.l("TrackRelayDelayDeeplinkProcessor", e2);
            }
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        ArrayList arrayList = g0Var.f31973d;
        return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "relay-delay");
    }
}
