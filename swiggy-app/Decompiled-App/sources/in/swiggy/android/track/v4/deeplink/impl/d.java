package in.swiggy.android.track.v4.deeplink.impl;

import android.content.Context;
import android.os.Build;
import android.os.Parcelable;
import com.squareup.wire.AnyMessage;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.relayvendor.RelayVendorRequest;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.network.TrackDlmUpdateRequest;
import in.swiggy.android.track.v4.viewmodels.p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66796a;
    public final TrackOrderFragmentV4 b;

    public d(TrackOrderFragmentV4 trackOrderFragmentV4, int i2) {
        this.f66796a = i2;
        switch (i2) {
            case 3:
                trackOrderFragmentV4.getClass();
                this.b = trackOrderFragmentV4;
                break;
            default:
                trackOrderFragmentV4.getClass();
                this.b = trackOrderFragmentV4;
                break;
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        String str;
        String str2;
        String str3;
        int i2 = this.f66796a;
        trackDlmUpdateRequest = null;
        trackDlmUpdateRequest = null;
        trackDlmUpdateRequest = null;
        trackDlmUpdateRequest = null;
        TrackDlmUpdateRequest trackDlmUpdateRequest = null;
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.b;
        switch (i2) {
            case 0:
                ((p) trackOrderFragmentV4.u1()).p4(parcelable instanceof RelayVendorRequest ? (RelayVendorRequest) parcelable : null);
                break;
            case 1:
                p pVar = (p) trackOrderFragmentV4.u1();
                LinkedHashMap linkedHashMapJ = in.swiggy.android.mxn_common.helpers.b.J(g0Var);
                if (linkedHashMapJ != null && (str = (String) linkedHashMapJ.get("order_id")) != null) {
                    if (StringsKt.T(str)) {
                        str = null;
                    } else {
                        for (int i3 = 0; i3 < str.length(); i3++) {
                            if (!Character.isDigit(str.charAt(i3))) {
                                str = null;
                            }
                        }
                    }
                    if (str != null && (str2 = (String) linkedHashMapJ.get("issue_type")) != null && (str3 = (String) linkedHashMapJ.get("cta_selected")) != null) {
                        trackDlmUpdateRequest = new TrackDlmUpdateRequest(str, str2, str3);
                    }
                }
                pVar.U4(trackDlmUpdateRequest, g0Var.f31971a);
                break;
            case 2:
                Context f30397e = trackOrderFragmentV4.getF30397e();
                if (f30397e == null || (Build.VERSION.SDK_INT >= 33 && androidx.compose.ui.graphics.b.a(f30397e, "android.permission.POST_NOTIFICATIONS") != 0)) {
                    trackOrderFragmentV4.Z1.f62154d.invoke();
                } else {
                    ((p) trackOrderFragmentV4.u1()).x4(in.swiggy.android.permission.g.f62162a);
                }
                break;
            default:
                try {
                    HttpUrl httpUrl = g0Var.b;
                    String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("widgetId") : null;
                    if (strQueryParameter != null && strQueryParameter.length() != 0) {
                        ((p) trackOrderFragmentV4.u1()).M4(strQueryParameter);
                    }
                } catch (Exception e2) {
                    w.l("TrackScrollToWidgetDeeplinkProcessor", e2);
                    return;
                }
                break;
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        switch (this.f66796a) {
            case 0:
                return Intrinsics.e(CollectionsKt.W(1, g0Var.f31973d), "connect-to-doctor");
            case 1:
                return in.swiggy.android.mxn_common.helpers.b.J(g0Var) != null;
            case 2:
                return Intrinsics.e(CollectionsKt.W(0, g0Var.f31973d), "push_notification_permission");
            default:
                ArrayList arrayList = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "scrolltowidget");
        }
    }

    public d(TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.mxn_common.helpers.b bVar) {
        this.f66796a = 1;
        trackOrderFragmentV4.getClass();
        this.b = trackOrderFragmentV4;
    }

    public d(TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar) {
        this.f66796a = 2;
        trackOrderFragmentV4.getClass();
        this.b = trackOrderFragmentV4;
    }
}
