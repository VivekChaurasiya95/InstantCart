package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.messaging.Constants;
import com.google.gson.JsonObject;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q, in.swiggy.swiggy.mxn_kit.interfaces.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.criticalcomms.model.e f67770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f67771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f67772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f67774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f67775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f67776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.flow.b0 f67777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f67778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThemeColorMode f67779m;
    public in.swiggy.android.analytics.interfaces.a n;
    public u1 o;
    public u1 p;
    public String q;
    public Long r;
    public List s;
    public final MutableLiveData t;
    public final MutableLiveData u;

    public q(in.swiggy.android.track.v4.data.criticalcomms.model.e eVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.track.v4.navigation.a aVar, int i2, String str, String str2, j0 j0Var, ThemeColorMode themeColorMode) {
        String strT3;
        Long l2;
        in.swiggy.android.track.v4.service.a0 a0Var = new in.swiggy.android.track.v4.service.a0(5);
        eVar.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar.getClass();
        str2.getClass();
        j0Var.getClass();
        themeColorMode.getClass();
        this.f67770d = eVar;
        this.f67771e = iVar;
        this.f67772f = jVar;
        this.f67773g = aVar;
        this.f67774h = i2;
        this.f67775i = str;
        this.f67776j = str2;
        this.f67777k = j0Var;
        this.f67778l = a0Var;
        this.f67779m = themeColorMode;
        this.t = new MutableLiveData(U3());
        in.swiggy.android.track.v4.data.criticalcomms.model.c cVar = this.f67770d.f66457f;
        if (cVar == null || (l2 = cVar.f66443d) == null) {
            strT3 = null;
        } else {
            long jLongValue = l2.longValue() - ((Number) a0Var.invoke()).longValue();
            strT3 = T3(S3(jLongValue < 0 ? 0L : jLongValue));
        }
        this.u = new MutableLiveData(strT3);
    }

    public static long S3(long j2) {
        return (j2 / 1000) + ((long) (j2 % 1000 == 0 ? 0 : 1));
    }

    public static String T3(long j2) {
        long j3 = j2 / 60;
        if (j3 < 0) {
            j3 = 0;
        }
        return String.format(Locale.ROOT, "%02dm %02ds", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j2 % 60)}, 2));
    }

    public final in.swiggy.android.dls.imageloading.e R3(String str, boolean z) {
        return new in.swiggy.android.dls.imageloading.e(str, in.swiggy.android.commonsui.utils.dls.j.b(this.f67772f, false, null, null, z, false, in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL), in.swiggy.android.commonsui.utils.dls.i.c(this.f67771e, 0, false, null, false, 30));
    }

    public final in.swiggy.android.track.v4.data.criticalcomms.model.f U3() {
        in.swiggy.android.track.v4.data.criticalcomms.model.d dVar;
        String str;
        String str2 = this.f67770d.b;
        in.swiggy.android.dls.imageloading.e eVarR3 = str2 != null ? R3(str2, false) : null;
        in.swiggy.android.track.v4.data.criticalcomms.model.c cVar = this.f67770d.f66457f;
        in.swiggy.android.dls.imageloading.e eVarR4 = (cVar == null || (str = cVar.f66441a) == null) ? null : R3(str, true);
        in.swiggy.android.track.v4.data.criticalcomms.model.e eVar = this.f67770d;
        in.swiggy.android.track.v4.data.criticalcomms.model.d dVar2 = eVar.f66453a;
        in.swiggy.android.dls.compose.superbutton.y yVarV3 = V3(eVar.f66454c);
        in.swiggy.android.dls.compose.superbutton.y yVarV4 = V3(this.f67770d.f66455d);
        in.swiggy.android.track.v4.data.criticalcomms.model.e eVar2 = this.f67770d;
        in.swiggy.android.track.v4.data.criticalcomms.model.b bVar = eVar2.f66458g;
        Padding padding = eVar2.f66459h;
        in.swiggy.android.track.v4.data.criticalcomms.model.a aVar = eVar2.f66456e;
        in.swiggy.android.track.v4.data.criticalcomms.model.c cVar2 = eVar2.f66457f;
        if (cVar2 != null) {
            String str3 = cVar2.b;
            String str4 = str3 == null ? "" : str3;
            String str5 = cVar2.f66444e;
            LabelFont labelFont = cVar2.f66445f;
            String str6 = cVar2.f66442c;
            if (str6 == null) {
                str6 = "";
            }
            dVar = new in.swiggy.android.track.v4.data.criticalcomms.model.d(str4, str5, str6, cVar2.f66446g, labelFont, cVar2.f66447h);
        } else {
            dVar = null;
        }
        return new in.swiggy.android.track.v4.data.criticalcomms.model.f(eVarR3, eVarR4, dVar2, yVarV3, yVarV4, bVar, padding, aVar, this.f67779m, dVar);
    }

    public final in.swiggy.android.dls.compose.superbutton.y V3(in.swiggy.android.tejas.feature.superbutton.model.a aVar) {
        if (aVar == null) {
            return null;
        }
        in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
        in.swiggy.android.foodcartcommons.services.c cVarB = in.swiggy.android.mxn.utils.a.b(aVar.f());
        String str = this.q;
        in.swiggy.android.dls.compose.superbutton.f fVarA = (str == null || str.equals(aVar.b().getLink())) ? in.swiggy.android.mxn.utils.a.a(aVar.e()) : in.swiggy.android.dls.compose.superbutton.d.f44487a;
        in.swiggy.android.dls.compose.superbutton.x xVarC = Intrinsics.e(this.q, aVar.b().getLink()) ? in.swiggy.android.dls.compose.superbutton.v.f44518a : in.swiggy.android.mxn.utils.a.c(aVar.d());
        ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
        String text = aVar.b().getText();
        if (text == null) {
            text = "";
        }
        return new in.swiggy.android.dls.compose.superbutton.y(oVar, cVarB, in.swiggy.android.dls.compose.superbutton.b.f44479c, fVarA, xVarC, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, text, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, new in.swiggy.android.referral.y(15, this, aVar.a(), aVar.b()), 1792);
    }

    public final void W3(long j2) {
        Long l2 = this.r;
        if (l2 != null && l2.longValue() == j2) {
            return;
        }
        this.r = Long.valueOf(j2);
        u1 u1Var = this.p;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.p = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TrackCriticalCommsWidgetViewModel$refreshForExpiryOnce$1(this, null), 3);
    }

    public final void X3() {
        String context;
        Long l2;
        CTA ctaB;
        CTA ctaB2;
        CTA ctaB3;
        CTA ctaB4;
        AnalyticsData analyticsData = this.f67770d.f66460i;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = p0.c();
        }
        String[] strArr = new String[13];
        strArr[0] = extraData.get("flow");
        strArr[1] = extraData.get("state");
        strArr[2] = extraData.get("ica_ticket_id");
        strArr[3] = extraData.get("session_id");
        in.swiggy.android.track.v4.data.criticalcomms.model.e eVar = this.f67770d;
        in.swiggy.android.track.v4.data.criticalcomms.model.d dVar = eVar.f66453a;
        strArr[4] = dVar.f66448a;
        strArr[5] = dVar.f66450d;
        strArr[6] = eVar.b;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar = eVar.f66454c;
        strArr[7] = (aVar == null || (ctaB4 = aVar.b()) == null) ? null : ctaB4.getText();
        in.swiggy.android.tejas.feature.superbutton.model.a aVar2 = this.f67770d.f66454c;
        strArr[8] = (aVar2 == null || (ctaB3 = aVar2.b()) == null) ? null : ctaB3.getLink();
        in.swiggy.android.tejas.feature.superbutton.model.a aVar3 = this.f67770d.f66455d;
        strArr[9] = (aVar3 == null || (ctaB2 = aVar3.b()) == null) ? null : ctaB2.getText();
        in.swiggy.android.tejas.feature.superbutton.model.a aVar4 = this.f67770d.f66455d;
        strArr[10] = (aVar4 == null || (ctaB = aVar4.b()) == null) ? null : ctaB.getLink();
        in.swiggy.android.track.v4.data.criticalcomms.model.e eVar2 = this.f67770d;
        in.swiggy.android.track.v4.data.criticalcomms.model.c cVar = eVar2.f66457f;
        strArr[11] = cVar != null ? cVar.b : null;
        in.swiggy.android.track.v4.data.criticalcomms.model.b bVar = eVar2.f66458g;
        strArr[12] = bVar != null ? bVar.f66438a : null;
        List listJ = kotlin.collections.a0.j(strArr);
        if (Intrinsics.e(listJ, this.s)) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar5 = this.n;
        if (aVar5 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (aVar5 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        AnalyticsData analyticsData2 = this.f67770d.f66460i;
        if (analyticsData2 == null || (context = analyticsData2.getContext()) == null) {
            context = "-";
        }
        String str = context;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        AnalyticsData analyticsData3 = this.f67770d.f66460i;
        Map<String, String> extraData2 = analyticsData3 != null ? analyticsData3.getExtraData() : null;
        if (extraData2 == null) {
            extraData2 = p0.c();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : extraData2.entrySet()) {
            String key = entry.getKey();
            if (!Intrinsics.e(key, "timer") && !Intrinsics.e(key, "colour") && !Intrinsics.e(key, "color")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        in.swiggy.android.track.v4.data.criticalcomms.model.c cVar2 = this.f67770d.f66457f;
        if (cVar2 != null && (l2 = cVar2.f66443d) != null) {
            long jLongValue = l2.longValue() - ((Number) this.f67778l.invoke()).longValue();
            if (jLongValue < 0) {
                jLongValue = 0;
            }
            long jS3 = S3(jLongValue);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("visibility", jS3 > 0 ? "active" : "expired");
            jsonObject.addProperty("visible", Boolean.TRUE);
            jsonObject.addProperty("total_seconds", Long.valueOf(jS3));
            jsonObject.addProperty("remaining_seconds", Long.valueOf(jS3));
            String str2 = cVar2.b;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            jsonObject.addProperty(Constants.ScionAnalytics.PARAM_LABEL, CollectionsKt.b0(kotlin.collections.x.v(new String[]{str2, T3(jS3)}), " ", null, null, null, 62));
            linkedHashMap2.put("timer", jsonObject.toString());
        }
        aVar6.getClass();
        aVar5.a(aVar5.s("track_v4", "impression-nba-critical-widget", this.f67776j, this.f67774h, str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67775i, null, linkedHashMap2)));
        this.s = listJ;
    }

    public final void Y3(String str) {
        if (Intrinsics.e(this.q, str)) {
            return;
        }
        this.q = str;
        this.t.setValue(U3());
    }

    public final void Z3() {
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
        in.swiggy.android.track.v4.data.criticalcomms.model.c cVar = this.f67770d.f66457f;
        Long l2 = cVar != null ? cVar.f66443d : null;
        if (!Intrinsics.e(this.r, l2)) {
            u1 u1Var2 = this.p;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.p = null;
            this.r = null;
        }
        MutableLiveData mutableLiveData = this.u;
        if (l2 == null) {
            mutableLiveData.setValue(null);
            return;
        }
        long jLongValue = l2.longValue() - ((Number) this.f67778l.invoke()).longValue();
        if (jLongValue < 0) {
            jLongValue = 0;
        }
        String strT3 = T3(S3(jLongValue));
        if (!Intrinsics.e(mutableLiveData.getValue(), strT3)) {
            mutableLiveData.setValue(strT3);
        }
        if (jLongValue == 0) {
            W3(l2.longValue());
        } else {
            this.o = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TrackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1(l2, this, null), 3);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Z3();
        X3();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        onDestroy();
        super.onCleared();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.o = null;
        u1 u1Var2 = this.p;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.u.setValue(null);
        this.t.setValue(U3());
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.criticalcomms.model.e) {
            in.swiggy.android.track.v4.data.criticalcomms.model.e eVar = (in.swiggy.android.track.v4.data.criticalcomms.model.e) obj;
            boolean zEquals = eVar.equals(this.f67770d);
            this.f67770d = eVar;
            if (!zEquals) {
                this.t.setValue(U3());
                X3();
            }
            Z3();
        }
    }
}
