package in.swiggy.android.track.v4.deeplink.impl;

import android.net.Uri;
import android.os.Parcelable;
import com.squareup.wire.AnyMessage;
import defpackage.w;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.track.activities.TrackOrderActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f66813a;
    public final TrackOrderActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.irctc.a f66814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.service.d f66815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f66816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.deliveryInstructions.usecase.a f66817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f66818g;

    public m(in.swiggy.android.track.v4.repository.e eVar, TrackOrderActivity trackOrderActivity, in.swiggy.android.tejas.feature.irctc.a aVar, in.swiggy.android.track.v4.service.d dVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.deliveryInstructions.usecase.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3) {
        eVar.getClass();
        trackOrderActivity.getClass();
        aVar.getClass();
        dVar.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.f66813a = eVar;
        this.b = trackOrderActivity;
        this.f66814c = aVar;
        this.f66815d = dVar;
        this.f66816e = kVar;
        this.f66817f = aVar2;
        this.f66818g = aVar3;
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        HttpUrl httpUrl = g0Var.b;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("coach") : null;
        String strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter("berth") : null;
        String strQueryParameter3 = httpUrl != null ? httpUrl.queryParameter("phone_no") : null;
        String strQueryParameter4 = httpUrl != null ? httpUrl.queryParameter("type") : null;
        this.f66814c.h(new l(this, 0));
        in.swiggy.android.tejas.feature.irctc.a.i(this.f66814c, null, strQueryParameter3, null, strQueryParameter2, strQueryParameter, null, 997);
        boolean zE = Intrinsics.e(strQueryParameter4, EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
        in.swiggy.android.track.v4.service.d dVar = this.f66815d;
        if (zE) {
            dVar.b.e(w.k("swiggy://externalWidget?banner_type=WEBVIEW&card_type=HALF_CARD&url=", Uri.encode("https://webviews.swiggy.com/portal-static-page/irctc_address_change/?ctaType=".concat("contactNo"))), dVar.f67141a, false);
        } else if (Intrinsics.e(strQueryParameter4, "coach")) {
            dVar.b.e(w.k("swiggy://externalWidget?banner_type=WEBVIEW&card_type=HALF_CARD&url=", Uri.encode("https://webviews.swiggy.com/portal-static-page/irctc_address_change/?ctaType=".concat("coachNo"))), dVar.f67141a, false);
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        ArrayList arrayList = g0Var.f31973d;
        return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "irctc-modify-order");
    }

    public final void c() {
        String string = this.f66816e.getString(in.swiggy.android.track.n.details_update_error);
        in.swiggy.android.track.v4.service.d dVar = this.f66815d;
        dVar.getClass();
        string.getClass();
        dVar.f67141a.T0(string);
    }
}
