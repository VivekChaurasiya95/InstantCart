package com.google.android.exoplayer2.text.cea;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.camera.core.b0;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.model.p;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.ui.u;
import com.google.android.exoplayer2.ui.z0;
import com.google.android.exoplayer2.video.n;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.internal.base.zac;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.snackbar.j;
import com.google.android.material.textfield.TextInputEditText;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.swiggy.android.dw.schema.model.v1.f1;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.l;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.wibmo.threeds2.sdk.cfg.ErrorMessage;
import com.wibmo.threeds2.sdk.pojo.ErrorMessages;
import com.wibmo.threeds2.sdk.ui.ChallengeHtmlActivity;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import com.wibmo.threeds2.sdk.ui.q;
import com.wibmo.threeds2.sdk.ui.t;
import defpackage.w;
import in.juspay.hyperpayu.PayUBridge;
import in.swiggy.android.accounts.servicelines.r;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.commonapp.databinding.d6;
import in.swiggy.android.commonapp.databinding.e4;
import in.swiggy.android.compose.screen.host.ce;
import in.swiggy.android.compose.search.result.filters.SearchResultFacetType;
import in.swiggy.android.compose.search.result.filters.a0;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.dls.filterchip.inline.InlineChip;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.searchpagecommons.o;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.PopUpClickEvent;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetViewType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetSelectionType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.flow.q0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.google.android.exoplayer2.text.f, z0, n, s, x, j, com.google.android.play.core.splitinstall.testing.g, com.google.android.play.core.splitinstall.internal.n, com.google.maps.android.compose.b, rx.e, r, androidx.databinding.i, in.swiggy.android.dls.imageloading.f, in.swiggy.android.menucommons.intefaces.d, in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.overlays.i, in.swiggy.android.dls.imageloading.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19051a;
    public Object b;

    public i(Context context) {
        this.f19051a = 8;
        com.bumptech.glide.manager.n nVar = new com.bumptech.glide.manager.n(context);
        com.google.android.play.integrity.internal.h hVarB = com.google.android.play.integrity.internal.h.b(new in.swiggy.android.web.intentChooser.a(nVar, com.google.android.play.integrity.internal.h.b(com.google.android.play.core.integrity.n.f22697a), new com.moengage.pushbase.a(25, nVar, com.google.android.play.core.integrity.n.b)));
        this.b = com.google.android.play.integrity.internal.h.b(new in.swiggy.android.mndutils.n(hVarB, com.google.android.play.integrity.internal.h.b(new com.google.android.material.snackbar.e(hVarB, 1)), false, 10));
    }

    public void A(String str, String str2, String str3) {
        HashMap map = (HashMap) this.b;
        if (!map.containsKey(str2)) {
            map.put(str2, new HashMap());
        }
        ((Map) map.get(str2)).put(str, str3);
    }

    public com.google.android.gms.dynamic.d B() {
        HashMap map = new HashMap();
        for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
            map.put((String) entry.getKey(), Collections.unmodifiableMap(new HashMap((Map) entry.getValue())));
        }
        return new com.google.android.gms.dynamic.d(Collections.unmodifiableMap(map), 6);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ((ShimmerFrameLayout) this.b).stopShimmer();
    }

    @Override // in.swiggy.android.overlays.i
    public int a(int i2) {
        return ((h1) this.b).f42832d.a(i2);
    }

    @Override // com.google.android.gms.common.api.internal.s
    public void accept(Object obj, Object obj2) throws RemoteException {
        com.google.android.gms.common.moduleinstall.internal.b bVar = new com.google.android.gms.common.moduleinstall.internal.b(0, (com.google.android.gms.tasks.i) obj2);
        com.google.android.gms.common.moduleinstall.internal.a aVar = (com.google.android.gms.common.moduleinstall.internal.a) ((com.google.android.gms.common.moduleinstall.internal.d) obj).getService();
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) this.b;
        Parcel parcelZaa = aVar.zaa();
        zac.zac(parcelZaa, bVar);
        zac.zab(parcelZaa, apiFeatureRequest);
        aVar.zac(1, parcelZaa);
    }

    @Override // androidx.databinding.i
    public void b() {
        q0 q0Var;
        ObservableField observableField;
        ObservableField observableField2;
        switch (this.f19051a) {
            case 20:
                in.swiggy.android.commonapp.databinding.n nVar = (in.swiggy.android.commonapp.databinding.n) this.b;
                String strS = com.bumptech.glide.d.S(nVar.x);
                in.swiggy.android.mvvm.viewmodels.account.i iVar = nVar.y;
                if (iVar != null && (q0Var = iVar.Y1) != null) {
                    q0Var.k(strS);
                    break;
                }
                break;
            case 21:
                e4 e4Var = (e4) this.b;
                String strS2 = com.bumptech.glide.d.S(e4Var.y);
                o oVar = e4Var.H;
                if (oVar != null && (observableField = oVar.V) != null) {
                    observableField.f(strS2);
                    break;
                }
                break;
            default:
                d6 d6Var = (d6) this.b;
                String strS3 = com.bumptech.glide.d.S((TextInputEditText) d6Var.D);
                in.swiggy.android.feature.rating.viewmodel.i iVar2 = (in.swiggy.android.feature.rating.viewmodel.i) d6Var.F;
                if (iVar2 != null && (observableField2 = iVar2.y) != null) {
                    observableField2.f(strS3);
                    break;
                }
                break;
        }
    }

    @Override // rx.e
    public void d() {
        switch (this.f19051a) {
            case 17:
                ((ChallengeHtmlActivity) this.b).y.f17312a = 0L;
                break;
            default:
                ((ChallengeNativeActivity) this.b).A1.f17312a = 0L;
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        in.swiggy.android.commons.rxjava.d.f31917a.onNext(new PopUpClickEvent(true));
        ((FragmentActivity) this.b).finish();
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // in.swiggy.android.overlays.i
    public String getString(int i2) {
        return ((h1) this.b).f42832d.getString(i2);
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        AppBarLayout appBarLayout = (AppBarLayout) this.b;
        WeakHashMap weakHashMap = x0.f10008a;
        k2 k2Var2 = appBarLayout.getFitsSystemWindows() ? k2Var : null;
        if (!Objects.equals(appBarLayout.f21844g, k2Var2)) {
            appBarLayout.f21844g = k2Var2;
            appBarLayout.setWillNotDraw(!(appBarLayout.p != null && appBarLayout.getTopInset() > 0));
            appBarLayout.requestLayout();
        }
        return k2Var;
    }

    @Override // com.google.android.exoplayer2.video.n
    public void i(b0 b0Var) {
        b0Var.i(((WindowManager) this.b).getDefaultDisplay());
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.b;
        shimmerFrameLayout.stopShimmer();
        shimmerFrameLayout.setVisibility(8);
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        return j2 >= 0 ? (List) this.b : Collections.EMPTY_LIST;
    }

    @Override // in.swiggy.android.accounts.servicelines.r
    public void l(in.swiggy.android.accounts.servicelines.s sVar) {
        sVar.getClass();
        m.r4((m) this.b, sVar);
    }

    @Override // in.swiggy.android.accounts.servicelines.r
    public void m(in.swiggy.android.accounts.servicelines.s sVar) {
        sVar.getClass();
        sVar.f29677m = true;
        m mVar = (m) this.b;
        if (sVar.equals(mVar.q3)) {
            mVar.p0.A = 2;
        }
        m.r4(mVar, sVar);
    }

    @Override // com.google.maps.android.compose.b
    public void n(com.google.android.gms.maps.g gVar) {
        if (gVar != null) {
            gVar.i((com.google.android.exoplayer2.text.pgs.c) this.b);
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        com.google.android.exoplayer2.util.c.e(i2 == 0);
        return 0L;
    }

    @Override // rx.e
    public void onError(Throwable th) {
        q qVar;
        q qVar2;
        switch (this.f19051a) {
            case 17:
                ChallengeHtmlActivity challengeHtmlActivity = (ChallengeHtmlActivity) this.b;
                if (!challengeHtmlActivity.s) {
                    if (challengeHtmlActivity.C.booleanValue() && (qVar = challengeHtmlActivity.q) != null && qVar.isShowing()) {
                        t.f(challengeHtmlActivity.q);
                    } else {
                        com.wibmo.threeds2.sdk.ui.r rVar = challengeHtmlActivity.p;
                        if (rVar != null && rVar.isShowing()) {
                            t.g(challengeHtmlActivity.p);
                        }
                    }
                }
                LogInstrumentation.e("wibmo.3dssdk.ChHtml", "We have error: " + th, th);
                break;
            default:
                ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) this.b;
                if (!challengeNativeActivity.Y1.booleanValue() || (qVar2 = challengeNativeActivity.q) == null || !qVar2.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
                    com.wibmo.threeds2.sdk.ui.r rVar2 = challengeNativeActivity.p;
                    if (rVar2 != null && rVar2.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                        t.g(challengeNativeActivity.p);
                    }
                } else {
                    t.f(challengeNativeActivity.q);
                }
                LogInstrumentation.e("wibmo.3dssdk.CllNative", "We have error: " + th, th);
                break;
        }
    }

    @Override // rx.e
    public void onNext(Object obj) throws JSONException {
        q qVar;
        q qVar2;
        switch (this.f19051a) {
            case 17:
                ChallengeHtmlActivity challengeHtmlActivity = (ChallengeHtmlActivity) this.b;
                com.wibmo.threeds2.sdk.impl.e eVar = com.wibmo.threeds2.sdk.ui.a.w;
                challengeHtmlActivity.f27239i = eVar.f27234i;
                challengeHtmlActivity.f27240j = eVar.f27235j;
                if (!challengeHtmlActivity.s) {
                    if (challengeHtmlActivity.C.booleanValue() && (qVar = challengeHtmlActivity.q) != null && qVar.isShowing()) {
                        t.f(challengeHtmlActivity.q);
                    } else {
                        com.wibmo.threeds2.sdk.ui.r rVar = challengeHtmlActivity.p;
                        if (rVar != null && rVar.isShowing()) {
                            t.g(challengeHtmlActivity.p);
                        }
                    }
                }
                ErrorMessages errorMessages = challengeHtmlActivity.f27240j;
                if (errorMessages == null) {
                    challengeHtmlActivity.J0();
                } else if (!errorMessages.getErrorCode().equalsIgnoreCase("302")) {
                    challengeHtmlActivity.f27240j.getAcsTransID();
                    challengeHtmlActivity.f27240j.getErrorCode();
                    String errorDescription = challengeHtmlActivity.f27240j.getErrorDescription();
                    challengeHtmlActivity.f27240j.getErrorDetail();
                    ErrorMessage errorMessage = new ErrorMessage(errorDescription);
                    challengeHtmlActivity.f27240j.getErrorComponent();
                    challengeHtmlActivity.f27240j.getErrorMessageType();
                    challengeHtmlActivity.f27240j.getMessageType();
                    com.wibmo.threeds2.sdk.ui.a.w.f27232g.U(new com.google.android.gms.dynamic.d(errorMessage, 11));
                    challengeHtmlActivity.finish();
                } else {
                    in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = com.wibmo.threeds2.sdk.ui.a.w.f27232g;
                    String string = challengeHtmlActivity.getResources().getString(com.wibmo.threeds2.sdk.h.we_could_not_decrypt_cres);
                    PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
                    Ref$LongRef ref$LongRef = (Ref$LongRef) aVar.f73383c;
                    Activity activity = (Activity) aVar.b;
                    if (string == null || string.length() == 0) {
                        com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
                        anonymousClass1.onError(6, "Something went wrong, please try again");
                    } else {
                        com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, string));
                        anonymousClass1.onError(6, string);
                    }
                    challengeHtmlActivity.finish();
                }
                break;
            default:
                ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) this.b;
                com.wibmo.threeds2.sdk.impl.e eVar2 = com.wibmo.threeds2.sdk.ui.a.w;
                challengeNativeActivity.f27239i = eVar2.f27234i;
                challengeNativeActivity.f27240j = eVar2.f27235j;
                challengeNativeActivity.J0();
                if (challengeNativeActivity.Y1.booleanValue() && (qVar2 = challengeNativeActivity.q) != null && qVar2.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                    t.f(challengeNativeActivity.q);
                    break;
                } else {
                    com.wibmo.threeds2.sdk.ui.r rVar2 = challengeNativeActivity.p;
                    if (rVar2 != null && rVar2.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                        t.g(challengeNativeActivity.p);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    public String p(o0 o0Var) {
        String displayName;
        String str = o0Var.f18080c;
        String str2 = o0Var.b;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            displayName = "";
        } else {
            int i2 = com.google.android.exoplayer2.util.x.f19759a;
            Locale localeForLanguageTag = i2 >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
            Locale locale = i2 >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
            displayName = localeForLanguageTag.getDisplayName(locale);
            if (TextUtils.isEmpty(displayName)) {
                displayName = "";
            } else {
                try {
                    int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
                    String strValueOf = String.valueOf(displayName.substring(0, iOffsetByCodePoints).toUpperCase(locale));
                    String strSubstring = displayName.substring(iOffsetByCodePoints);
                    displayName = strSubstring.length() != 0 ? strValueOf.concat(strSubstring) : new String(strValueOf);
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        String strT = t(displayName, r(o0Var));
        if (!TextUtils.isEmpty(strT)) {
            return strT;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    @Override // in.swiggy.android.menucommons.intefaces.d
    public void q(int i2, String str) {
        str.getClass();
        ((ce) this.b).invoke(str, Integer.valueOf(i2));
    }

    public String r(o0 o0Var) {
        Resources resources = (Resources) this.b;
        int i2 = o0Var.f18082e;
        String string = (i2 & 2) != 0 ? resources.getString(u.exo_track_role_alternate) : "";
        if ((i2 & 4) != 0) {
            string = t(string, resources.getString(u.exo_track_role_supplementary));
        }
        if ((i2 & 8) != 0) {
            string = t(string, resources.getString(u.exo_track_role_commentary));
        }
        return (i2 & 1088) != 0 ? t(string, resources.getString(u.exo_track_role_closed_captions)) : string;
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        ((InlineChip) this.b).setLogoAsFixedSizeIcon(drawable);
    }

    public String t(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : ((Resources) this.b).getString(u.exo_item_list, string, str);
            }
        }
        return string;
    }

    public in.swiggy.android.compose.search.result.filters.b v(in.swiggy.android.tejas.feature.listing.facets.model.d dVar, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, UIType uIType, String str, int i2, AnalyticsData analyticsData) {
        Map mapL;
        SearchResultFacetType searchResultFacetType;
        DiscoveryFacetSelectionType discoveryFacetSelectionType;
        in.swiggy.android.dls.compose.filterchip.model.f fVar;
        TextColor textColorG;
        String strP;
        Facet facetA = dVar.a();
        String strI = eVar.i();
        boolean z = (strI == null || strI.length() == 0 || (strP = eVar.p()) == null || strP.length() == 0) ? false : true;
        AnalyticsData analyticsData2 = analyticsData == null ? dVar.getAnalyticsData() : analyticsData;
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            mapL = p0.o(extraData);
        } else {
            AnalyticsData analyticsData3 = dVar.getAnalyticsData();
            Map<String, String> extraData2 = analyticsData3 != null ? analyticsData3.getExtraData() : null;
            if (extraData2 == null) {
                extraData2 = p0.c();
            }
            mapL = p0.l(p0.o(extraData2), new Pair("parent_facet_id", eVar.j()));
        }
        Map map = mapL;
        String strJ = eVar.j();
        String strF = facetA.getId();
        String strO = facetA.getValue();
        String strN = facetA.getTitle();
        String strH = facetA.getOperator();
        String strM = facetA.getSubtitle();
        boolean zJ = facetA.getSelected();
        boolean zG = facetA.getOpenFilter();
        int i3 = in.swiggy.android.commonapp.search.compose.result.filters.f.f31527a[facetA.getFacetType().ordinal()];
        if (i3 == 1) {
            searchResultFacetType = SearchResultFacetType.Fixed;
        } else {
            if (i3 != 2) {
                p.j();
                return null;
            }
            searchResultFacetType = SearchResultFacetType.Quick;
        }
        a0 a0Var = new a0(strF, strO, strN, strH, strM, zJ, zG, searchResultFacetType, facetA.getIcon(), facetA.getSelectedIcon(), facetA.getRanking());
        String strN2 = facetA.getTitle();
        String strJ2 = eVar.j();
        String strF2 = facetA.getId();
        int i4 = in.swiggy.android.commonapp.search.compose.result.filters.f.b[eVar.r().ordinal()];
        if (i4 == 1) {
            discoveryFacetSelectionType = DiscoveryFacetSelectionType.SingleSelect;
        } else if (i4 == 2) {
            discoveryFacetSelectionType = DiscoveryFacetSelectionType.MultiSelect;
        } else {
            if (i4 != 3) {
                p.j();
                return null;
            }
            discoveryFacetSelectionType = DiscoveryFacetSelectionType.Range;
        }
        DiscoveryFacetSelectionType discoveryFacetSelectionType2 = discoveryFacetSelectionType;
        boolean z2 = uIType == UIType.SWIGGY_AI;
        if (z) {
            String strP2 = eVar.p();
            if (strP2 == null) {
                com.google.gson.internal.c.t("Required value was null.");
                return null;
            }
            fVar = new in.swiggy.android.dls.compose.filterchip.model.f(strP2, in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) this.b, false, null, null, false, false, 511), new in.swiggy.android.analytics.thirdparty.moengage.a(25), 52);
        } else {
            fVar = null;
        }
        if (z) {
            String strF3 = in.swiggy.android.commons.utils.p.f(eVar.q());
            if (strF3 == null) {
                strF3 = "text_color_high_emphasis";
            }
            textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        } else {
            textColorG = null;
        }
        return new in.swiggy.android.compose.search.result.filters.b(str, strJ, a0Var, i2, new in.swiggy.android.widget.discovery.facets.compose.kit.b(str, strN2, strJ2, strF2, null, true, false, null, discoveryFacetSelectionType2, null, null, z2, null, null, null, null, false, new in.swiggy.android.widget.discovery.facets.compose.kit.e(null, null, null, null, null, null, null, null, null, false, false, textColorG, null, 6143), analyticsData2 != null ? new in.swiggy.android.widget.discovery.facets.compose.kit.a(Integer.valueOf(i2), analyticsData2.getScreenName(), analyticsData2.getImpressionObjectName(), analyticsData2.getClickObjectName(), analyticsData2.getValue(), analyticsData2.getContext(), map) : null, null, null, null, false, fVar, null, 49540816));
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return 1;
    }

    public List x(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, List list) {
        i iVar;
        bVar.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList(list);
        for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar : bVar.a().d()) {
            if (eVar.w() == FacetViewType.VIEW_TYPE_FLATTENED) {
                int i2 = 0;
                for (Object obj : eVar.e()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
                    String string = Facet.b(dVar.a(), false, 2015).toString();
                    int size = arrayList.size() + i2 + 1;
                    if (arrayList.isEmpty()) {
                        iVar = this;
                        arrayList.add(iVar.v(dVar, eVar, bVar.a().o(), string, size, null));
                        break;
                    }
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            iVar = this;
                            arrayList.add(iVar.v(dVar, eVar, bVar.a().o(), string, size, null));
                            break;
                            break;
                        }
                        if (((in.swiggy.android.compose.search.result.filters.b) it.next()).f36676a.equals(string)) {
                            iVar = this;
                            break;
                        }
                    }
                    this = iVar;
                    i2 = i3;
                }
            }
            this = this;
        }
        return CollectionsKt.E0(arrayList);
    }

    public void y(Drawable drawable) {
        ViewGroup viewGroup = (ViewGroup) this.b;
        viewGroup.setBackgroundDrawable(drawable);
        if (drawable == null) {
            viewGroup.setPadding(0, 0, 0, 0);
            return;
        }
        Rect rect = new Rect();
        drawable.getPadding(rect);
        viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public l z(Map map) {
        com.swiggy.android.dw.schema.model.v2.state.c cVar;
        h0 h0Var;
        com.swiggy.android.dw.schema.model.v2.i iVar;
        String strM;
        l lVar = (l) this.b;
        map.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (true) {
            cVar = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            m1 m1VarL = value instanceof m1 ? (m1) value : value instanceof f1 ? in.swiggy.android.widget.list.label.di.a.L((f1) value) : null;
            Pair pair = m1VarL != null ? new Pair(str, m1VarL) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapN = p0.n(arrayList);
        LinkedHashMap linkedHashMapS = p0.s(mapN);
        m1 m1Var = (m1) mapN.get("vendor_rating");
        String str2 = "rating-icon";
        if (m1Var == null) {
            h0Var = null;
        } else {
            a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
            if (a1Var == null) {
                h0Var = null;
            } else {
                h0Var = new h0(str2, in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var.f25993d), 22);
            }
        }
        if (h0Var != null) {
        }
        m1 m1Var2 = (m1) mapN.get("vendor_coupon_color");
        if (m1Var2 == null) {
            iVar = null;
        } else {
            a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
            if (a1Var2 == null || (strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2.f25993d)) == null) {
                iVar = null;
            } else {
                iVar = new com.swiggy.android.dw.schema.model.v2.i("coupon-container", new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new com.swiggy.android.dw.schema.properties.a0(strM), null, null, null, null, null, null, 2088959), 4);
            }
        }
        if (iVar != null) {
            linkedHashMapS.put("coupon-container", iVar);
        }
        com.swiggy.android.dw.schema.mutator.property.a aVar = new com.swiggy.android.dw.schema.mutator.property.a(linkedHashMapS);
        m1 m1VarV = aVar.a(lVar.f26066d).v();
        com.swiggy.android.dw.schema.model.v2.state.c cVar2 = lVar.f26067e;
        if (cVar2 != null) {
            Map map2 = cVar2.b;
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map2.size()));
            for (Map.Entry entry2 : map2.entrySet()) {
                linkedHashMap.put(entry2.getKey(), aVar.a((m1) entry2.getValue()).v());
            }
            String str3 = cVar2.f26104a;
            List list = cVar2.f26105c;
            str3.getClass();
            list.getClass();
            cVar = new com.swiggy.android.dw.schema.model.v2.state.c(str3, linkedHashMap, list);
        }
        return l.a(lVar, m1VarV, cVar, 39);
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public Object mo238zza() {
        com.google.android.play.core.splitinstall.p pVarB = com.google.android.play.core.splitinstall.p.b(((com.amazon.android.apay.commonlibrary.browsinglib.browsing.c) this.b).f14618a);
        if (pVarB != null) {
            return pVarB;
        }
        com.google.gson.internal.c.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // com.google.android.play.core.splitinstall.testing.g
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo236zza() {
        com.google.android.play.core.splitinstall.testing.b bVar = (com.google.android.play.core.splitinstall.testing.b) this.b;
        bVar.a("split-install-errors", new com.google.android.material.snackbar.e(bVar, 2));
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
    }

    @Override // com.google.maps.android.compose.b
    public void f() {
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
    }

    @Override // com.google.android.exoplayer2.video.n
    public void unregister() {
    }

    public /* synthetic */ i(Object obj, int i2) {
        this.f19051a = i2;
        this.b = obj;
    }

    public i(int i2) {
        this.f19051a = i2;
        switch (i2) {
            case 13:
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public /* synthetic */ i(com.google.android.gms.common.moduleinstall.internal.c cVar, ApiFeatureRequest apiFeatureRequest) {
        this.f19051a = 4;
        this.b = apiFeatureRequest;
    }

    public i(ExpandedImageFragment expandedImageFragment) {
        this.f19051a = 26;
        expandedImageFragment.getClass();
        this.b = expandedImageFragment;
    }

    public i(l lVar) {
        this.f19051a = 16;
        lVar.getClass();
        this.b = lVar;
    }

    public i(com.moengage.core.internal.logger.g gVar) {
        this.f19051a = 15;
        gVar.getClass();
        this.b = gVar;
    }

    public i(in.swiggy.android.commonsui.utils.dls.j jVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar, Context context) {
        this.f19051a = 23;
        jVar.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        context.getClass();
        this.b = jVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        sharedPreferences.getClass();
        applicationContext.getClass();
        cVar.getClass();
    }

    public i(Resources resources) {
        this.f19051a = 1;
        resources.getClass();
        this.b = resources;
    }

    public i(com.mixpanel.android.mpmetrics.m mVar) {
        this.f19051a = 14;
        JSONObject jSONObject = mVar.b;
        this.b = jSONObject == null ? new JSONObject() : jSONObject;
    }
}
