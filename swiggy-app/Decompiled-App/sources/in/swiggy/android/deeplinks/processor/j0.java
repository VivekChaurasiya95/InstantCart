package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinkactivity.CollectionComposeKillSwitchReason;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SwiggyApplication f41450a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.deeplinkactivity.d f41451c;

    public j0(SwiggyApplication swiggyApplication, dagger.a aVar, in.swiggy.android.deeplinkactivity.d dVar) {
        swiggyApplication.getClass();
        aVar.getClass();
        this.f41450a = swiggyApplication;
        this.b = aVar;
        this.f41451c = dVar;
    }

    public static Boolean c(in.swiggy.android.commons.utils.g0 g0Var) {
        String lowerCase;
        String strD = d(g0Var, "collectionComparisonRenderMode");
        if (strD != null) {
            lowerCase = strD.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (Intrinsics.e(lowerCase, "view")) {
            return Boolean.FALSE;
        }
        if (Intrinsics.e(lowerCase, "compose")) {
            return Boolean.TRUE;
        }
        return null;
    }

    public static String d(in.swiggy.android.commons.utils.g0 g0Var, String str) {
        HttpUrl httpUrl = g0Var.b;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter(str) : null;
        if (strQueryParameter != null) {
            return StringsKt.u0(strQueryParameter).toString();
        }
        return null;
    }

    public static String e(in.swiggy.android.commons.utils.g0 g0Var) {
        Object next;
        String strD = d(g0Var, "extra_mro_cart_scope");
        HttpUrl httpUrl = g0Var.b;
        Object obj = null;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter(AuthorizationResponseParser.SCOPE) : null;
        Iterator it = kotlin.sequences.s.l(kotlin.sequences.s.g(kotlin.collections.x.r(new String[]{strD, strQueryParameter != null ? StringsKt.u0(strQueryParameter).toString() : null})), new SwiggyCollectionComposeNavigationDelegate$resolveCartScopeForRoute$1(MroCartScope.INSTANCE)).iterator();
        do {
            androidx.core.view.f0 f0Var = (androidx.core.view.f0) it;
            if (f0Var.hasNext()) {
                next = f0Var.next();
            }
            return (String) obj;
        } while (MroCartScope.INSTANCE.fromScopeValue((String) next) == null);
        obj = next;
        return (String) obj;
    }

    public final Intent a(f fVar) {
        LandingCollectionRoute landingCollectionRouteB = b(fVar);
        if (landingCollectionRouteB == null) {
            return null;
        }
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("", "compose-collection"));
        Intent intent = new Intent(this.f41450a, (Class<?>) ComposeHostActivity.class);
        intent.setAction(fVar.a());
        intent.setData(fVar.c());
        Bundle bundleW = kc.w(landingCollectionRouteB);
        kc.s(bundleW, landingCollectionRouteB);
        intent.putExtras(bundleW);
        if (kotlin.text.x.q(d(fVar.g(), "flag_no_history"), "true", true)) {
            intent.addFlags(1073741824);
        }
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0349 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x034b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0352  */
    /* JADX WARN: Code duplicated, block: B:201:0x0355  */
    /* JADX WARN: Code duplicated, block: B:202:0x035e  */
    /* JADX WARN: Code duplicated, block: B:207:0x036b  */
    public final LandingCollectionRoute b(f fVar) {
        CollectionComposeKillSwitchReason collectionComposeKillSwitchReason;
        boolean zBooleanValue;
        Boolean boolC;
        String strQueryParameter;
        String string;
        boolean z;
        String strD;
        in.swiggy.android.commons.utils.g0 g0VarG = fVar.g();
        HttpUrl httpUrl = g0VarG.b;
        in.swiggy.android.commons.utils.g0 g0VarG2 = fVar.g();
        boolean zE = Intrinsics.e(d(g0VarG2, "flow"), CTAData.TYPE_PREORDER);
        boolean zE2 = Intrinsics.e(e(g0VarG2), MroCartScope.AIP.getScopeValue());
        in.swiggy.android.deeplinkactivity.b bVar = in.swiggy.android.deeplinkactivity.c.Companion;
        dagger.a aVar = this.f41451c.f41422a;
        String value = ((IFeatureFlags) aVar.get()).getValue("collection_compose_kill_switch");
        bVar.getClass();
        in.swiggy.android.deeplinkactivity.c cVarA = in.swiggy.android.deeplinkactivity.b.a(value);
        boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) aVar.get()).getValue("food_compose_migration_m1"), false);
        if (cVarA.b()) {
            collectionComposeKillSwitchReason = CollectionComposeKillSwitchReason.ALL;
        } else if (cVarA.c()) {
            collectionComposeKillSwitchReason = CollectionComposeKillSwitchReason.LANDING;
        } else if (!zO) {
            collectionComposeKillSwitchReason = CollectionComposeKillSwitchReason.XP_M1;
        } else if (cVarA.d() && zE) {
            collectionComposeKillSwitchReason = CollectionComposeKillSwitchReason.PREORDER;
        } else {
            collectionComposeKillSwitchReason = (cVarA.a() && zE2) ? CollectionComposeKillSwitchReason.AIP : null;
        }
        boolean z2 = true;
        if (collectionComposeKillSwitchReason != null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = (fVar.h() || fVar.i() || (boolC = c(g0VarG2)) == null) ? true : boolC.booleanValue();
        }
        if (!zBooleanValue) {
            return null;
        }
        String strD2 = d(g0VarG, "show_location");
        String strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter("pageType") : null;
        String string2 = strQueryParameter2 != null ? StringsKt.u0(strQueryParameter2).toString() : null;
        if (string2 == null) {
            String strQueryParameter3 = httpUrl != null ? httpUrl.queryParameter("page_type") : null;
            string2 = strQueryParameter3 != null ? StringsKt.u0(strQueryParameter3).toString() : null;
        }
        String str = string2;
        String strQueryParameter4 = httpUrl != null ? httpUrl.queryParameter("header_title") : null;
        String string3 = strQueryParameter4 != null ? StringsKt.u0(strQueryParameter4).toString() : null;
        String strQueryParameter5 = httpUrl != null ? httpUrl.queryParameter("source_page") : null;
        String string4 = strQueryParameter5 != null ? StringsKt.u0(strQueryParameter5).toString() : null;
        if (string4 == null) {
            string4 = fVar.f();
        }
        String str2 = string4;
        String strB = fVar.b();
        String strB2 = fVar.b();
        boolean z3 = (fVar.h() || fVar.i()) ? false : true;
        boolean zH = fVar.h();
        boolean zI = fVar.i();
        String strQueryParameter6 = httpUrl != null ? httpUrl.queryParameter("layout_type") : null;
        String string5 = strQueryParameter6 != null ? StringsKt.u0(strQueryParameter6).toString() : null;
        String strD3 = com.facebook.appevents.j.O(((IFeatureFlags) this.b.get()).getValue("enable_dark_theme_for_collection"), true) ? d(g0VarG, CollectionLinkProcessor.THEME) : null;
        boolean zE3 = fVar.e();
        String strD4 = fVar.d();
        String strQueryParameter7 = httpUrl != null ? httpUrl.queryParameter("source_widget_type") : null;
        String string6 = strQueryParameter7 != null ? StringsKt.u0(strQueryParameter7).toString() : null;
        String strQueryParameter8 = httpUrl != null ? httpUrl.queryParameter("source_banner_id") : null;
        String string7 = strQueryParameter8 != null ? StringsKt.u0(strQueryParameter8).toString() : null;
        String strQueryParameter9 = httpUrl != null ? httpUrl.queryParameter("showAsRootController") : null;
        String string8 = strQueryParameter9 != null ? StringsKt.u0(strQueryParameter9).toString() : null;
        boolean zEqualsIgnoreCase = string8 != null ? string8.equalsIgnoreCase("true") : false;
        String strQueryParameter10 = httpUrl != null ? httpUrl.queryParameter("post_payment_redirection_link") : null;
        String string9 = strQueryParameter10 != null ? StringsKt.u0(strQueryParameter10).toString() : null;
        String strQueryParameter11 = httpUrl != null ? httpUrl.queryParameter("half_card_open") : null;
        String string10 = strQueryParameter11 != null ? StringsKt.u0(strQueryParameter11).toString() : null;
        String strQueryParameter12 = httpUrl != null ? httpUrl.queryParameter("type") : null;
        String string11 = strQueryParameter12 != null ? StringsKt.u0(strQueryParameter12).toString() : null;
        String strQueryParameter13 = httpUrl != null ? httpUrl.queryParameter("tags") : null;
        String string12 = strQueryParameter13 != null ? StringsKt.u0(strQueryParameter13).toString() : null;
        String strQueryParameter14 = httpUrl != null ? httpUrl.queryParameter(CollectionLinkProcessor.QUERY_PARAM_ANCHOR_REST_ID) : null;
        String string13 = strQueryParameter14 != null ? StringsKt.u0(strQueryParameter14).toString() : null;
        if (string13 == null) {
            String strQueryParameter15 = httpUrl != null ? httpUrl.queryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID) : null;
            string13 = strQueryParameter15 != null ? StringsKt.u0(strQueryParameter15).toString() : null;
        }
        String str3 = string13;
        String strQueryParameter16 = httpUrl != null ? httpUrl.queryParameter("menu_item_id") : null;
        String string14 = strQueryParameter16 != null ? StringsKt.u0(strQueryParameter16).toString() : null;
        String strQueryParameter17 = httpUrl != null ? httpUrl.queryParameter("menu_scroll_identifier_id") : null;
        String string15 = strQueryParameter17 != null ? StringsKt.u0(strQueryParameter17).toString() : null;
        String strQueryParameter18 = httpUrl != null ? httpUrl.queryParameter("delivery_date") : null;
        String string16 = strQueryParameter18 != null ? StringsKt.u0(strQueryParameter18).toString() : null;
        String strQueryParameter19 = httpUrl != null ? httpUrl.queryParameter("bg_color") : null;
        String string17 = strQueryParameter19 != null ? StringsKt.u0(strQueryParameter19).toString() : null;
        String strQueryParameter20 = httpUrl != null ? httpUrl.queryParameter("bl_id") : null;
        String string18 = strQueryParameter20 != null ? StringsKt.u0(strQueryParameter20).toString() : null;
        String strQueryParameter21 = httpUrl != null ? httpUrl.queryParameter("aan") : null;
        String string19 = strQueryParameter21 != null ? StringsKt.u0(strQueryParameter21).toString() : null;
        String strQueryParameter22 = httpUrl != null ? httpUrl.queryParameter("category") : null;
        String string20 = strQueryParameter22 != null ? StringsKt.u0(strQueryParameter22).toString() : null;
        if (c(g0VarG) == null && ((strD = d(g0VarG, LandingCollectionDeeplinkProcessor.COLLECTION_COMPARISON_FIXTURE_FILE)) == null || StringsKt.T(strD))) {
            String strQueryParameter23 = httpUrl != null ? httpUrl.queryParameter(LandingCollectionDeeplinkProcessor.COLLECTION_COMPARISON_FIXTURE_ID) : null;
            String string21 = strQueryParameter23 != null ? StringsKt.u0(strQueryParameter23).toString() : null;
            if (string21 != null && !StringsKt.T(string21)) {
                if (httpUrl != null) {
                    strQueryParameter = httpUrl.queryParameter("collectionComparisonChrome");
                } else {
                    strQueryParameter = null;
                }
                if (strQueryParameter != null) {
                    string = StringsKt.u0(strQueryParameter).toString();
                } else {
                    string = null;
                }
                if (string == null) {
                    z = false;
                } else {
                    z = false;
                }
                z2 = true ^ z;
            }
        } else {
            if (httpUrl != null) {
                strQueryParameter = httpUrl.queryParameter("collectionComparisonChrome");
            } else {
                strQueryParameter = null;
            }
            if (strQueryParameter != null) {
                string = StringsKt.u0(strQueryParameter).toString();
            } else {
                string = null;
            }
            if (string == null && string.equalsIgnoreCase(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                z = true;
            } else {
                z = false;
            }
            z2 = true ^ z;
        }
        boolean z4 = z2;
        String strD5 = fVar.d();
        String strQueryParameter24 = httpUrl != null ? httpUrl.queryParameter("disableScreenshot") : null;
        String string22 = strQueryParameter24 != null ? StringsKt.u0(strQueryParameter24).toString() : null;
        boolean zEqualsIgnoreCase2 = string22 != null ? string22.equalsIgnoreCase("true") : false;
        String strQueryParameter25 = httpUrl != null ? httpUrl.queryParameter("flow") : null;
        String string23 = strQueryParameter25 != null ? StringsKt.u0(strQueryParameter25).toString() : null;
        String strQueryParameter26 = httpUrl != null ? httpUrl.queryParameter("start_time") : null;
        String string24 = strQueryParameter26 != null ? StringsKt.u0(strQueryParameter26).toString() : null;
        Long lS0 = string24 != null ? StringsKt.s0(10, string24) : null;
        String strQueryParameter27 = httpUrl != null ? httpUrl.queryParameter("end_time") : null;
        String string25 = strQueryParameter27 != null ? StringsKt.u0(strQueryParameter27).toString() : null;
        Long lS1 = string25 != null ? StringsKt.s0(10, string25) : null;
        String strQueryParameter28 = httpUrl != null ? httpUrl.queryParameter("offset_time") : null;
        String string26 = strQueryParameter28 != null ? StringsKt.u0(strQueryParameter28).toString() : null;
        return new LandingCollectionRoute(strD2, str, string3, str2, strB, strB2, z3, zH, zI, string5, strD3, zE3, strD4, string6, string7, zEqualsIgnoreCase, string9, string10, string11, string12, str3, string14, string15, string16, string17, string18, string19, string20, z4, strD5, zEqualsIgnoreCase2, string23, lS0, lS1, string26 != null ? StringsKt.s0(10, string26) : null, e(g0VarG), 128);
    }
}
