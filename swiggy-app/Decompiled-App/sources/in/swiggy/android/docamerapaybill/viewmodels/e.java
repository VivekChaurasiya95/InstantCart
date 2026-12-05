package in.swiggy.android.docamerapaybill.viewmodels;

import android.net.Uri;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.docamerapaybill.analytics.BillGenerationAnalyticsHelper$ClickAction;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFlowConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillPendingStateConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillPollingConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetStateConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.l;
import io.reactivex.s;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.n;
import kotlin.text.x;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ int V1 = 0;
    public final s A;
    public final String A0;
    public boolean A1;
    public String B;
    public boolean C;
    public final ObservableBoolean C0;
    public final Lazy C1;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public String J;
    public boolean K;
    public String L;
    public String M;
    public String N;
    public String O;
    public final ObservableBoolean P;
    public final ObservableBoolean Q;
    public final ObservableBoolean R;
    public final in.swiggy.android.doutils.viewmodels.b S;
    public final ObservableBoolean T;
    public final ObservableField T1;
    public final MutableLiveData U;
    public final d U1;
    public final MutableLiveData V;
    public final MutableLiveData W;
    public final MutableLiveData X;
    public final MutableLiveData Y;
    public final ObservableField Z;
    public final ObservableField c0;
    public final ObservableBoolean c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.docamerapaybill.repository.d f45447e;
    public String e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f45448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f45449g;
    public u1 g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.b f45450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.b f45451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.b f45452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.doutils.viewmodels.a f45453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.discovery.services.d f45454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f45455m;
    public k n;
    public in.swiggy.android.analytics.interfaces.a o;
    public in.swiggy.android.analytics.impl.a p;
    public long p0;
    public u1 p1;
    public in.swiggy.android.commons.utils.gson.c q;
    public in.swiggy.android.repositories.interfaces.a r;
    public in.swiggy.android.discovery.services.a s;
    public p t;
    public in.swiggy.android.analytics.newrelic.b u;
    public dagger.a v;
    public d0 w;
    public final ObservableBoolean x;
    public u1 x1;
    public final io.reactivex.disposables.a y;
    public boolean y1;
    public final io.reactivex.android.schedulers.e z;

    public e(String str, in.swiggy.android.docamerapaybill.repository.d dVar, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5, dagger.a aVar) {
        str.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        aVar.getClass();
        this.f45446d = str;
        this.f45447e = dVar;
        this.f45448f = bVar;
        this.f45449g = bVar2;
        this.f45450h = bVar3;
        this.f45451i = bVar4;
        this.f45452j = bVar5;
        this.x = new ObservableBoolean(false);
        this.y = new io.reactivex.disposables.a();
        this.z = io.reactivex.android.schedulers.b.a();
        s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.A = sVar;
        this.J = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.P = new ObservableBoolean(true);
        this.Q = new ObservableBoolean(false);
        this.R = new ObservableBoolean(false);
        this.S = new in.swiggy.android.doutils.viewmodels.b();
        this.T = new ObservableBoolean(false);
        this.U = new MutableLiveData();
        this.V = new MutableLiveData();
        Boolean bool = Boolean.FALSE;
        this.W = new MutableLiveData(bool);
        this.X = new MutableLiveData(bool);
        this.Y = new MutableLiveData();
        this.Z = new ObservableField();
        this.c0 = new ObservableField(Boolean.TRUE);
        this.A0 = "";
        this.C0 = new ObservableBoolean(true);
        this.c1 = new ObservableBoolean(false);
        this.C1 = LazyKt.lazy(new a(this, 0));
        this.T1 = new ObservableField();
        this.U1 = new d(this);
    }

    public static final String R3(e eVar, String str, String str2, String str3, String str4, String str5) {
        MatchGroup matchGroupA;
        Uri.Builder builderAppendQueryParameter = Uri.parse("swiggydiners://cart").buildUpon().appendPath(str).appendQueryParameter("lockedTotalBillAmount", str2).appendQueryParameter("totalBillAmount", str2).appendQueryParameter("state", str3).appendQueryParameter("cartType", str4);
        n nVarB = new Regex("posCtx=([^&]+)").b(str5);
        String str6 = (nVarB == null || (matchGroupA = nVarB.f87565c.a(1)) == null) ? null : matchGroupA.f87539a;
        if (str6 != null) {
            builderAppendQueryParameter.appendQueryParameter("posCtx", str6);
        }
        String string = builderAppendQueryParameter.build().toString();
        string.getClass();
        return string;
    }

    public static final void S3(e eVar) {
        String clickObjectName;
        String value;
        eVar.d4().a("scan-qr-success", Y3(eVar, null, null, null, 7));
        j jVar = (j) eVar.e4().f45465m.b;
        AnalyticsData analyticsData = jVar != null ? jVar.f45479a.getAnalyticsData() : null;
        in.swiggy.android.analytics.interfaces.a aVarB4 = eVar.b4();
        String str = eVar.f45446d;
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "scan-qr-page";
        }
        String str2 = clickObjectName;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "scanning_qr_code";
        }
        eVar.b4().d(aVarB4.f(0, str, str2, value, analyticsData != null ? analyticsData.getContext() : null));
    }

    public static final boolean T3(e eVar, in.swiggy.android.docamerapaybill.repository.b bVar, boolean z) {
        switch (c.f45444a[bVar.f45396a.ordinal()]) {
            case 1:
                String str = bVar.b;
                if (str != null) {
                    eVar.G = str;
                }
                eVar.i4();
                return true;
            case 2:
                if (!z) {
                    eVar.q4();
                }
                return false;
            case 3:
                u1 u1Var = eVar.x1;
                if (u1Var != null) {
                    in.swiggy.android.commons.utils.p.c(u1Var);
                }
                eVar.e4().X3(GenerateBillWidgetState.TakingLonger, null);
                if (!z) {
                    eVar.q4();
                    return false;
                }
                return false;
            case 4:
                eVar.p4();
                return true;
            case 5:
            case 6:
            case 7:
                u1 u1Var2 = eVar.x1;
                if (u1Var2 != null) {
                    in.swiggy.android.commons.utils.p.c(u1Var2);
                }
                eVar.e4().X3(bVar.f45396a, null);
                return true;
            default:
                androidx.work.impl.model.p.j();
                return false;
        }
    }

    public static final void U3(e eVar) {
        eVar.h4();
        j jVar = (j) eVar.e4().f45465m.b;
        AnalyticsData analyticsData = jVar != null ? jVar.f45479a.getAnalyticsData() : null;
        eVar.b4().a(eVar.b4().f(0, eVar.f45446d, "scan-qr-error-page", "scan-again-impression", analyticsData != null ? analyticsData.getContext() : null));
    }

    public static LinkedHashMap Y3(e eVar, String str, String str2, String str3, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        Pair pair = new Pair("screen-view", eVar.f45446d);
        Pair pair2 = new Pair("restaurantID", String.valueOf(eVar.B));
        Pair pair3 = new Pair("totalBillAmount", String.valueOf(eVar.p0));
        Pair pair4 = new Pair("cartType", String.valueOf(eVar.D));
        Pair pair5 = new Pair("dealCategory", String.valueOf(eVar.E));
        Pair pair6 = new Pair("ticketCtx", String.valueOf(eVar.I));
        Pair pair7 = new Pair("applicableWalkInOfferIds", "null");
        Pair pair8 = new Pair("source", eVar.J);
        String str4 = eVar.G;
        if (str4 == null) {
            str4 = "";
        }
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("parentOrderId", str4), new Pair("deeplink", String.valueOf(str2)), new Pair("errorMessage", String.valueOf(str3)));
        if (str != null) {
            linkedHashMapI.put("additional_params", str.toString());
        }
        return linkedHashMapI;
    }

    public static Uri l4(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = Uri.parse(str);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse(str);
        uri2.getClass();
        return uri2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        String str = this.f45446d;
        in.swiggy.android.analytics.gtm.b.d(str);
        b4().h(str);
        this.Q.f(true);
        this.O = null;
    }

    public final void V3() {
        u1 u1Var = this.p1;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        u1 u1Var2 = this.x1;
        if (u1Var2 != null) {
            in.swiggy.android.commons.utils.p.c(u1Var2);
        }
    }

    public final void W3() {
        ObservableBoolean observableBoolean = this.Q;
        observableBoolean.f(false);
        ObservableBoolean observableBoolean2 = this.T;
        observableBoolean2.f(true);
        u1 u1Var = this.g1;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        String str = this.B;
        if (str != null) {
            this.g1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1(this, str, null), 2);
            return;
        }
        observableBoolean2.f(false);
        observableBoolean.f(false);
        this.R.f(true);
        d4().a("rid_missing_exception", Y3(this, null, null, null, 7));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public final void X3(Bundle bundle, String str) {
        boolean z;
        if (bundle != null) {
            int i2 = PayBillDineoutActivity.f45372m;
            String strH = k.a.H(bundle, str);
            if (StringsKt.T(strH) || strH.equals("null")) {
                strH = null;
            }
            if (strH == null) {
                return;
            }
            Uri uri = Uri.parse(strH);
            boolean z2 = false;
            if (StringsKt.T(strH)) {
                z = false;
            } else {
                try {
                    String queryParameter = Uri.parse(strH).getQueryParameter("subPage");
                    if (queryParameter == null || !queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                        z = false;
                    } else {
                        z = true;
                    }
                } catch (Exception unused) {
                }
            }
            this.C = z;
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.getClass();
            this.B = (String) CollectionsKt.firstOrNull(pathSegments);
            this.D = uri.getQueryParameter("cartType");
            this.E = uri.getQueryParameter("dealCategory");
            this.F = uri.getQueryParameter(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID);
            this.G = uri.getQueryParameter("parentOrderId");
            this.I = uri.getQueryParameter("ticketCtx");
            String queryParameter2 = uri.getQueryParameter("source");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            this.J = queryParameter2;
            this.H = uri.getQueryParameter("scenesOrderId");
            this.x.f(x.q(this.J, "dineout_digital_menu", true));
            String queryParameter3 = uri.getQueryParameter("is_v2_config");
            if (queryParameter3 != null && Boolean.parseBoolean(queryParameter3)) {
                z2 = true;
            }
            this.K = z2;
            String queryParameter4 = uri.getQueryParameter("subPage");
            if (queryParameter4 == null) {
                queryParameter4 = "DINEOUT_RESTAURANT_PAYMENT";
            }
            this.L = queryParameter4;
            String queryParameter5 = uri.getQueryParameter("lockedTotalBillAmount");
            if (queryParameter5 == null) {
                queryParameter5 = "";
            }
            this.N = queryParameter5;
            String queryParameter6 = uri.getQueryParameter("partnerUserId");
            this.M = queryParameter6 != null ? queryParameter6 : "";
        }
    }

    public final in.swiggy.android.doutils.viewmodels.a Z3() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.f45453k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    public final in.swiggy.android.analytics.gtm.c a4(String str, HashMap map) {
        Map mapC;
        in.swiggy.android.commons.utils.gson.c cVar = this.q;
        if (cVar == null) {
            Intrinsics.l("gson");
            throw null;
        }
        String strC = cVar.c(map);
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        String str2 = this.B;
        if (this.F == null || (mapC = androidx.compose.ui.unit.a.q("source", "all-in-one-qr")) == null) {
            mapC = p0.c();
        }
        return aVarB4.s(this.f45446d, str, str2, 9999, strC, mapC);
    }

    public final in.swiggy.android.analytics.interfaces.a b4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a c4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final in.swiggy.android.analytics.newrelic.b d4() {
        in.swiggy.android.analytics.newrelic.b bVar = this.u;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicUtils");
        throw null;
    }

    public final f e4() {
        return (f) this.C1.getF87262a();
    }

    public final k f4() {
        k kVar = this.n;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void g4() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f45455m;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        boolean zJ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).J();
        int i2 = 1;
        in.swiggy.android.doutils.viewmodels.b bVar = this.S;
        if (zJ) {
            bVar.R3();
            Z3().f47375j.f(f4().getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong));
            Z3().f47377l.f(f4().getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong_desc));
        } else {
            d0 d0Var = this.w;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            bVar.T3(d0Var.i(), new a(this, i2));
            Z3().f47375j.f(f4().getString(l.dls_ck_connection_error_title));
            Z3().f47377l.f(f4().getString(l.dls_ck_network_not_available_message));
        }
        this.R.f(true);
        this.Q.f(false);
        d4().a(androidx.camera.camera2.internal.l.o(this.f45446d, "_empty_response"), Y3(this, null, null, null, 7));
    }

    public final void h4() {
        String string;
        String string2;
        String string3;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar2;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar3;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar4;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar5;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar6;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar7;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar8;
        this.c1.f(false);
        this.S.R3();
        ObservableField observableField = Z3().f47375j;
        j jVar = (j) e4().f45465m.b;
        String str = (jVar == null || (aVar8 = jVar.F0().b) == null) ? null : aVar8.f81929a.f79601a;
        if (str == null || StringsKt.T(str)) {
            string = f4().getString(l.dls_ck_qr_code_invalid);
        } else {
            j jVar2 = (j) e4().f45465m.b;
            string = (jVar2 == null || (aVar7 = jVar2.F0().b) == null) ? null : aVar7.f81929a.f79601a;
        }
        observableField.f(string);
        d4().a("scan_qr_resolution_error", Y3(this, null, null, (String) Z3().f47375j.b, 3));
        ObservableField observableField2 = Z3().f47377l;
        j jVar3 = (j) e4().f45465m.b;
        String str2 = (jVar3 == null || (aVar6 = jVar3.F0().b) == null) ? null : aVar6.b.f79601a;
        if (str2 == null || StringsKt.T(str2)) {
            string2 = f4().getString(l.dls_ck_qr_code_invalid_desc);
        } else {
            j jVar4 = (j) e4().f45465m.b;
            string2 = (jVar4 == null || (aVar5 = jVar4.F0().b) == null) ? null : aVar5.b.f79601a;
        }
        observableField2.f(string2);
        d4().a("scan_qr_resolution_error", Y3(this, null, null, (String) Z3().f47377l.b, 3));
        ObservableField observableField3 = Z3().q;
        j jVar5 = (j) e4().f45465m.b;
        String str3 = (jVar5 == null || (aVar3 = jVar5.F0().b) == null || (aVar4 = aVar3.f81930c) == null) ? null : aVar4.f80840a;
        if (str3 == null || StringsKt.T(str3)) {
            string3 = f4().getString(l.dls_ck_scan_again);
        } else {
            j jVar6 = (j) e4().f45465m.b;
            string3 = (jVar6 == null || (aVar = jVar6.F0().b) == null || (aVar2 = aVar.f81930c) == null) ? null : aVar2.f80840a;
        }
        observableField3.f(string3);
        d4().a("scan_qr_resolution_error", Y3(this, null, null, (String) Z3().q.b, 3));
        this.R.f(true);
        this.Q.f(false);
        d4().a(androidx.camera.camera2.internal.l.o(this.f45446d, "_empty_response"), Y3(this, null, null, null, 7));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006d A[PHI: r4
  0x006d: PHI (r4v7 java.lang.String) = (r4v2 java.lang.String), (r4v8 java.lang.String) binds: [B:39:0x0077, B:33:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    public final void i4() {
        String host;
        GenerateBillWidgetData data;
        Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> states;
        GenerateBillWidgetStateConfig generateBillWidgetStateConfig;
        CTA navigation;
        V3();
        GenerateBillWidgetEntity generateBillWidgetEntity = e4().A0;
        String str = null;
        String link = (generateBillWidgetEntity == null || (data = generateBillWidgetEntity.getData()) == null || (states = data.getStates()) == null || (generateBillWidgetStateConfig = states.get(GenerateBillWidgetState.Received)) == null || (navigation = generateBillWidgetStateConfig.getNavigation()) == null) ? null : navigation.getLink();
        if (link == null || StringsKt.T(link)) {
            e4().X3(GenerateBillWidgetState.Default, null);
            return;
        }
        Uri uriL4 = l4(link);
        Uri uriL5 = (x.x(link, RemoteSettings.FORWARD_SLASH_STRING, false) || (host = uriL4.getHost()) == null || StringsKt.T(host)) ? l4("https://swiggy.com/dineout/qr/bill-summary/") : uriL4;
        String queryParameter = uriL4.getQueryParameter("parentOrderId");
        if (queryParameter == null) {
            queryParameter = this.G;
            if (queryParameter != null && !StringsKt.T(queryParameter)) {
                str = queryParameter;
            }
        } else {
            if (StringsKt.T(queryParameter)) {
                queryParameter = null;
            }
            if (queryParameter == null) {
                queryParameter = this.G;
                if (queryParameter != null) {
                    str = queryParameter;
                }
            } else {
                str = queryParameter;
            }
        }
        Uri.Builder builderEncodedPath = new Uri.Builder().scheme(uriL5.getScheme()).encodedAuthority(uriL5.getEncodedAuthority()).encodedPath(uriL5.getEncodedPath());
        Set<String> queryParameterNames = uriL4.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str2 : queryParameterNames) {
            if (!Intrinsics.e(str2, "parentOrderId")) {
                String queryParameter2 = uriL4.getQueryParameter(str2);
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                builderEncodedPath.appendQueryParameter(str2, queryParameter2);
            }
        }
        if (str != null) {
            builderEncodedPath.appendQueryParameter("parentOrderId", str);
        }
        String string = builderEncodedPath.build().toString();
        string.getClass();
        if (Intrinsics.e(uriL5.getScheme(), "http") || Intrinsics.e(uriL5.getScheme(), "https")) {
            string = w.k("swiggy://webviewV2?webview_url=", Uri.encode(string));
        }
        this.Y.postValue(string);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("-", this.f45446d));
        W3();
    }

    public final void j4(String str, boolean z) {
        boolean zV0;
        int i2 = 0;
        if (!z) {
            boolean zV1 = com.google.android.play.core.appupdate.b.v0(this.e1);
            long j2 = this.p0;
            if (zV1) {
                zV0 = com.google.android.play.core.appupdate.b.v0(String.valueOf(j2));
            } else {
                zV0 = com.google.android.play.core.appupdate.b.v0(String.valueOf(j2)) && e4().W;
            }
            if (!zV0) {
                return;
            }
        }
        if (!((in.swiggy.android.repositories.saveablecontexts.f) c4()).T()) {
            b4().d(b4().t(this.f45446d, "logged_out_user_CTA", this.B, 9999));
            in.swiggy.android.discovery.services.a aVar = this.s;
            if (aVar == null) {
                Intrinsics.l("clickNavigatorService");
                throw null;
            }
            aVar.e("e", false);
            this.y.d(((in.swiggy.android.repositories.saveablecontexts.f) c4()).O.p(this.A).i(this.z).k(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new b(this, i2), 20)));
            return;
        }
        HashMap map = new HashMap();
        if (this.B != null && !StringsKt.K(str, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, false)) {
            map.put("restaurantID", String.valueOf(this.B));
        }
        if (!StringsKt.K(str, "totalBillAmount", false)) {
            map.put("totalBillAmount", String.valueOf(this.p0));
        }
        if (!StringsKt.K(str, "state", false)) {
            map.put("state", this.A0);
        }
        if (this.D != null && !StringsKt.K(str, "cartType", false)) {
            map.put("cartType", String.valueOf(this.D));
        }
        if (this.E != null && !StringsKt.K(str, "dealCategory", false)) {
            map.put("dealCategory", String.valueOf(this.E));
        }
        if (this.I != null && !StringsKt.K(str, "ticketCtx", false)) {
            map.put("ticketCtx", String.valueOf(this.I));
        }
        if (!StringsKt.T(this.M)) {
            map.put("partnerUserId", this.M);
        }
        DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) e4().A.b;
        String strValueOf = String.valueOf(doTextInfoV2 != null ? doTextInfoV2.f79601a : null);
        if (!com.google.android.play.core.appupdate.b.t0(strValueOf) && !StringsKt.K(str, "distanceFromRx", false)) {
            map.put("distanceFromRx", strValueOf);
        }
        if (map.isEmpty()) {
            map = null;
        }
        if (!z) {
            HashMap map2 = e4().V;
            map2.put("source", this.J);
            map2.put("amountEntered", Long.valueOf(this.p0));
            b4().d(a4("paybill", map2));
        }
        in.swiggy.android.discovery.services.a aVar2 = this.s;
        if (aVar2 != null) {
            aVar2.c(str, null, map);
        } else {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
    }

    public final void k4(String str) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new PayBillDineoutViewModel$onQRCodeScanned$1(this, str, null), 3);
    }

    public final void m4(boolean z) {
        String str = this.B;
        if (str == null) {
            return;
        }
        u1 u1Var = this.p1;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.p1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$requestGetBill$$inlined$ioScope$1(null, this, str, z), 2);
    }

    public final void n4() {
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        in.swiggy.android.commons.utils.gson.c cVar = this.q;
        if (cVar == null) {
            Intrinsics.l("gson");
            throw null;
        }
        aVarB4.d(aVarB4.f(9999, this.f45446d, "go-back", "back-click", cVar.c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.B)))));
    }

    public final void o4(BillGenerationAnalyticsHelper$ClickAction billGenerationAnalyticsHelper$ClickAction) {
        String clickObjectName;
        GenerateBillFloatingProgressButtonData floatingProgressButton;
        GenerateBillFloatingProgressButtonData floatingProgressButton2;
        AnalyticsData analytics;
        GenerateBillWidgetEntity generateBillWidgetEntity = e4().A0;
        in.swiggy.android.docamerapaybill.analytics.a aVar = new in.swiggy.android.docamerapaybill.analytics.a(this.K);
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        billGenerationAnalyticsHelper$ClickAction.getClass();
        String str = this.f45446d;
        str.getClass();
        AnalyticsData analytics2 = null;
        if (generateBillWidgetEntity != null) {
            int i2 = in.swiggy.android.docamerapaybill.analytics.b.f45380a[billGenerationAnalyticsHelper$ClickAction.ordinal()];
            if (i2 == 1) {
                GenerateBillWidgetStateConfig generateBillWidgetStateConfig = generateBillWidgetEntity.getData().getStates().get(GenerateBillWidgetState.Generate);
                if (generateBillWidgetStateConfig != null && (floatingProgressButton = generateBillWidgetStateConfig.getFloatingProgressButton()) != null) {
                    analytics2 = floatingProgressButton.getAnalytics();
                }
            } else if (i2 == 2) {
                GenerateBillWidgetStateConfig generateBillWidgetStateConfig2 = generateBillWidgetEntity.getData().getStates().get(GenerateBillWidgetState.Pending);
                if (generateBillWidgetStateConfig2 != null && (floatingProgressButton2 = generateBillWidgetStateConfig2.getFloatingProgressButton()) != null) {
                    analytics2 = floatingProgressButton2.getAnalytics();
                }
            } else {
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                GenerateBillWidgetStateConfig generateBillWidgetStateConfig3 = generateBillWidgetEntity.getData().getStates().get(GenerateBillWidgetState.Retry);
                if (generateBillWidgetStateConfig3 != null && (analytics = generateBillWidgetStateConfig3.getAnalytics()) != null) {
                    String clickObjectName2 = analytics.getClickObjectName();
                    analytics2 = (clickObjectName2 == null || StringsKt.T(clickObjectName2)) ? analytics.copyWithModifiedClickObjectName("bill-generate-state") : analytics;
                    String value = analytics.getValue();
                    if (value == null || StringsKt.T(value)) {
                        analytics2 = analytics2.copyWithModifiedValue("bill-generation-retry");
                    }
                }
            }
        }
        if (analytics2 == null || (clickObjectName = analytics2.getClickObjectName()) == null) {
            return;
        }
        aVarB4.d(in.swiggy.android.nux.fragments.b.u(aVarB4, analytics2, clickObjectName, aVar, str));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        V3();
        this.y.dispose();
    }

    public final void p4() {
        this.y1 = true;
        u1 u1Var = this.x1;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        e4().X3(GenerateBillWidgetState.Retry, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    public final void q4() {
        int iIntValue;
        int iIntValue2;
        GenerateBillWidgetData data;
        String str = this.B;
        if (str == null) {
            return;
        }
        GenerateBillWidgetEntity generateBillWidgetEntity = e4().A0;
        GenerateBillFlowConfig flowConfig = (generateBillWidgetEntity == null || (data = generateBillWidgetEntity.getData()) == null) ? null : data.getFlowConfig();
        GenerateBillPollingConfig billPollingConfig = flowConfig != null ? flowConfig.getBillPollingConfig() : null;
        if (billPollingConfig != null) {
            int maxAttempts = billPollingConfig.getMaxAttempts();
            Integer numValueOf = Integer.valueOf(maxAttempts);
            if (maxAttempts <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 10;
            }
        } else {
            iIntValue = 10;
        }
        int i2 = iIntValue;
        if (billPollingConfig != null) {
            int pollingIntervalSeconds = billPollingConfig.getPollingIntervalSeconds();
            Integer numValueOf2 = Integer.valueOf(pollingIntervalSeconds);
            if (pollingIntervalSeconds <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            } else {
                iIntValue2 = 3;
            }
        } else {
            iIntValue2 = 3;
        }
        long j2 = 1000 * ((long) iIntValue2);
        u1 u1Var = this.p1;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.p1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$startBillPolling$$inlined$ioScope$1(null, j2, i2, this, str, billPollingConfig), 2);
    }

    public final void r4() {
        GenerateBillWidgetData data;
        GenerateBillFlowConfig flowConfig;
        GenerateBillPendingStateConfig pendingStateConfig;
        u1 u1Var = this.x1;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        GenerateBillWidgetEntity generateBillWidgetEntity = e4().A0;
        if (generateBillWidgetEntity == null || (data = generateBillWidgetEntity.getData()) == null || (flowConfig = data.getFlowConfig()) == null || (pendingStateConfig = flowConfig.getPendingStateConfig()) == null) {
            return;
        }
        int takingLongerStateAfterSeconds = pendingStateConfig.getTakingLongerStateAfterSeconds();
        Integer numValueOf = Integer.valueOf(takingLongerStateAfterSeconds);
        if (takingLongerStateAfterSeconds <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.x1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1(null, numValueOf.intValue(), this), 2);
        }
    }
}
