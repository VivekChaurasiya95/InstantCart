package in.swiggy.android.feature.egregiouscart;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.work.ExistingWorkPolicy;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.u;
import com.google.android.exoplayer2.util.x;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.e;
import in.swiggy.android.dls.compose.superbutton.h0;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.instamart_base.store.l;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.services.WebAssetBackupWorker;
import in.swiggy.android.services.WebResourceDownloadWorker;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.widget.compose.kit.c2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.zip.Inflater;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f48648a;
    public static in.swiggy.android.dls.icon.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f48649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f48650d;

    public static int A(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    public static long B() {
        return androidx.compose.ui.input.key.a.f7464a;
    }

    public static long C() {
        return androidx.compose.ui.input.key.a.s;
    }

    public static long D(SharedPreferences sharedPreferences, String str) {
        try {
            Queue<EgregiousCartFrequencyCapping> queue = (Queue) m.t().b(sharedPreferences.getString("egregiousFrequencyCappedRestIds", ""), new EgregiousCartUtils$getCappedRestIdTimestamp$type$1().getType());
            if (queue != null && !queue.isEmpty()) {
                for (EgregiousCartFrequencyCapping egregiousCartFrequencyCapping : queue) {
                    if (Intrinsics.e(egregiousCartFrequencyCapping.f48644a, str)) {
                        return egregiousCartFrequencyCapping.b;
                    }
                }
            }
            return 0L;
        } catch (Exception e2) {
            w.e("k", e2.toString());
            return 0L;
        }
    }

    public static final PointF E(RectF rectF) {
        return new PointF((rectF.width() / 2.0f) + rectF.left, rectF.bottom);
    }

    public static long F() {
        return androidx.compose.ui.input.key.a.f7470h;
    }

    public static long G() {
        return androidx.compose.ui.input.key.a.f7467e;
    }

    public static long H() {
        return androidx.compose.ui.input.key.a.f7468f;
    }

    public static long I() {
        return androidx.compose.ui.input.key.a.f7469g;
    }

    public static long J() {
        return androidx.compose.ui.input.key.a.f7466d;
    }

    public static final in.swiggy.android.tejas.feature.egregiouscart.model.a K(SharedPreferences sharedPreferences) {
        try {
            in.swiggy.android.tejas.feature.egregiouscart.model.a aVar = (in.swiggy.android.tejas.feature.egregiouscart.model.a) m.t().a("{ \"isEnabled\" : true, \"dataExpiryPeriodInHour\" : 3, \"maxSizeOfRxList\" : 10}", in.swiggy.android.tejas.feature.egregiouscart.model.a.class);
            aVar.getClass();
            return aVar;
        } catch (Exception e2) {
            w.e("k", e2.toString());
            return new in.swiggy.android.tejas.feature.egregiouscart.model.a(0);
        }
    }

    public static long L() {
        return androidx.compose.ui.input.key.a.r;
    }

    public static long M() {
        return androidx.compose.ui.input.key.a.u;
    }

    public static void N() {
        int i2 = LoginLimitErrorActivity.J;
    }

    public static final ItemBackground O(int i2, int i3) {
        if (i2 == 0 && i3 == 1) {
            return ItemBackground.ALL_ROUNDED;
        }
        if (i2 == 0) {
            return ItemBackground.TOP_ROUNDED;
        }
        return i2 == i3 - 1 ? ItemBackground.BOTTOM_ROUNDED : ItemBackground.CENTER;
    }

    public static void P() {
        int i2 = LoginLimitErrorActivity.J;
    }

    public static long Q() {
        return androidx.compose.ui.input.key.a.f7465c;
    }

    public static long R() {
        return androidx.compose.ui.input.key.a.b;
    }

    public static long S() {
        return androidx.compose.ui.input.key.a.E;
    }

    public static long T() {
        return androidx.compose.ui.input.key.a.D;
    }

    public static long U() {
        return androidx.compose.ui.input.key.a.C;
    }

    public static long V() {
        return androidx.compose.ui.input.key.a.q;
    }

    public static long W() {
        return androidx.compose.ui.input.key.a.p;
    }

    public static boolean X(in.swiggy.android.instamart_base.store.m mVar, in.swiggy.android.instamart_base.store.m mVar2) {
        mVar2.getClass();
        return mVar != null && mVar.f54253c.size() < mVar2.f54253c.size();
    }

    public static boolean Y(in.swiggy.android.instamart_base.store.m mVar, in.swiggy.android.instamart_base.store.m mVar2) {
        mVar.getClass();
        ArrayList arrayList = mVar.f54253c;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((l) it.next()).f54244a);
        }
        ArrayList arrayList3 = mVar2.f54253c;
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((l) it2.next()).f54244a);
        }
        return in.swiggy.android.discovery.b.C(arrayList2, arrayList4);
    }

    public static boolean Z(MotionEvent motionEvent, int i2) {
        return (motionEvent.getSource() & i2) == i2;
    }

    public static final void a(in.swiggy.android.widget.menu.category.footer.compose.kit.a aVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(910090653);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            n nVar = n.b;
            q qVarG = n2.g(k.n(n2.e(nVar, 1.0f), aVar.f74891d, aVar.f74892e, aVar.f74893f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), aVar.f74894g);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            r.a(p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(aVar, qVar, i2, 29);
        }
    }

    public static void a0(int i2, Context context, String str, String str2) {
        context.getClass();
        str2.getClass();
        Intent intent = new Intent(context, (Class<?>) LoginLimitErrorActivity.class);
        int i3 = LoginLimitErrorActivity.J;
        intent.putExtra("source_screen", str);
        intent.putExtra("swiggy_one_device_limit", str2);
        if (context instanceof LoginActivityV2) {
            ((LoginActivityV2) context).startActivityForResult(intent, i2, null);
        } else if (context instanceof ForgotPasswordOTPActivityV2) {
            ((ForgotPasswordOTPActivityV2) context).startActivityForResult(intent, i2, null);
        } else if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, i2);
        }
    }

    public static final void b(in.swiggy.android.widget.menu.category.footer.compose.kit.c cVar, q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        q qVar2;
        cVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(748443217);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarE);
            g.N0.getClass();
            Function0 function1 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            in.swiggy.android.instamart_widgets.di.b.i(new y(new o(null), new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c), in.swiggy.android.dls.compose.superbutton.a.f44472c, e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, cVar.f74900d, (String) null, (i) null, function0, 1792), k.n(n2.e(nVar, 1.0f), cVar.f74901e, cVar.f74902f, cVar.f74903g, cVar.f74904h), null, null, null, null, i0Var, 0, 60);
            q qVarG = n2.g(k.n(n2.e(nVar, 1.0f), cVar.f74906j, cVar.f74907k, cVar.f74908l, cVar.f74909m), cVar.f74905i);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            r.a(p.d(qVarG, wVar.r0(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a((c2) cVar, qVar2, (kotlin.f) function0, i2, 2);
        }
    }

    public static void b0(AppCompatActivity appCompatActivity, String str, SharedPreferences sharedPreferences, boolean z, IFeatureFlags iFeatureFlags) {
        appCompatActivity.getClass();
        boolean zE = Intrinsics.e(sharedPreferences.getString("android_web_download_enabled_v3", "true"), "true");
        if ("2G".equalsIgnoreCase(str) || !zE) {
            q0(appCompatActivity, "web_asset_backup", false, z, iFeatureFlags);
            return;
        }
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_feature_flag_segmented_asset_aggregator_instamart"), true);
        String value = iFeatureFlags.getValue("android_segmented_asset_aggregator_instamart");
        if (value == null) {
            value = "true";
        }
        boolean zEquals = value.equals("true");
        if (zO && com.facebook.appevents.j.C(Boolean.valueOf(zEquals))) {
            androidx.work.multiprocess.p.c(appCompatActivity).a("web_instamart_resource_download_v2");
        }
        if (z) {
            q0(appCompatActivity, "web_instamart_resource_download_v2", true, true, iFeatureFlags);
        } else {
            q0(appCompatActivity, "web_resource_download", true, false, iFeatureFlags);
        }
    }

    public static final void c(in.swiggy.android.composer.feature.pockethero.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        Function0 function1 = function0;
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1668951078);
        int i3 = i2 | (i0Var2.i(aVar) ? 4 : 2) | (i0Var2.i(function1) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarD = p.d(k.k(n2.w(n2.f3607c, null, 3), 24.0f), androidx.compose.ui.graphics.i0.c(4294967295L), androidx.compose.foundation.shape.g.b(20.0f));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarD);
            g.N0.getClass();
            Function0 function2 = f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
            Function2 function4 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            String str = aVar.f38128a;
            int iIntValue = in.swiggy.android.composer.c.brown_placeholder_composer;
            Integer num = com.bumptech.glide.d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            coil.compose.j jVarI = coil.compose.b.i(str, com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var2, 0), i0Var2);
            n nVar = n.b;
            p.a(jVarI, "Pocket Hero Offer Image", n2.g(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), androidx.compose.foundation.shape.g.c(20.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), 160.0f), androidx.compose.ui.b.b, androidx.compose.ui.layout.o.f7681d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 27696, 96);
            q qVarO = k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.f38131e ? 150.0f : 100.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD3 = j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function7);
            q qVarE = n2.e(nVar, 1.0f);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD4 = j.d(i0Var2, qVarE);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function7);
            q qVarO2 = k.o(n2.e(nVar, 1.0f), 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            boolean zI = i0Var2.i(aVar);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new in.swiggy.android.commonsui.ui.arch.c(aVar, 16);
                i0Var2.t0(objU);
            }
            s.a(qVarO2, null, null, null, null, null, false, null, (Function1) objU, i0Var2, 6, 510);
            r.a(p.c(k.o(n2.g(n2.e(nVar, 1.0f), 1.0f), 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(637534208)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(16777215))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.POSITIVE_INFINITY, 8), null, 6), i0Var2, 6);
            String str2 = aVar.f38129c;
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jM1 = wVar.M1();
            i0Var2.j0(1076531830);
            g0 g0Var = (g0) i0Var2.k(l0.f44793a);
            i0Var2.s(false);
            in.swiggy.android.commons.utils.c.p(str2, k.o(nVar, 20.0f, 8.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), jM1, 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 2, false, 1, 0, null, in.swiggy.android.composer.common.g.k(g0Var.o, i0Var2), false, i0Var2, 0, 3120, 185848);
            o oVar = new o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String str3 = aVar.f38130d;
            boolean z = (i3 & 112) == 32;
            Object objU2 = i0Var2.U();
            if (z || objU2 == w0Var) {
                function1 = function0;
                objU2 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(3, function1);
                i0Var2.t0(objU2);
            } else {
                function1 = function0;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, (String) null, (i) null, (Function0) objU2, 1792), k.k(nVar, 20.0f), null, null, null, null, i0Var2, 48, 60);
            i0Var = i0Var2;
            a1.x(i0Var, true, true, true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(aVar, function1, i2, 13);
        }
    }

    public static void c0(Activity activity, PostableMenuRequest postableMenuRequest, String str, HashMap map) {
        String string;
        String string2;
        activity.getClass();
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        h.b(new in.swiggy.android.perfmetrics.g(localClassName, "menu"));
        Intent intent = new Intent(activity, (Class<?>) MenuV2Activity.class);
        intent.putExtra("postable_data", postableMenuRequest);
        intent.putExtra("launchReferrer", str);
        Object obj = map.get(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        Boolean bool2 = Boolean.TRUE;
        intent.putExtra(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Intrinsics.e(bool, bool2));
        Object obj2 = map.get("restaurant_meta_data");
        String str2 = "";
        if (obj2 == null || (string = obj2.toString()) == null) {
            string = "";
        }
        intent.putExtra("restaurant_meta_data", string);
        Object obj3 = map.get("restaurant_request_context");
        ArrayList<String> arrayList = obj3 instanceof ArrayList ? (ArrayList) obj3 : null;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        intent.putStringArrayListExtra("restaurant_request_context", arrayList);
        Object obj4 = map.get("nav_search_meta_map");
        intent.putExtra("nav_search_meta_map", obj4 instanceof HashMap ? (HashMap) obj4 : null);
        Object obj5 = map.get("is_seo_flow");
        intent.putExtra("is_seo_flow", Intrinsics.e(obj5 instanceof Boolean ? (Boolean) obj5 : null, bool2));
        Object obj6 = map.get("resolveMenuRestaurantName");
        if (obj6 != null && (string2 = obj6.toString()) != null) {
            str2 = string2;
        }
        intent.putExtra("resolveMenuRestaurantName", str2);
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, activity);
        intent.putExtra("menu_nav_start_uptime_ms", SystemClock.uptimeMillis());
        activity.startActivityForResult(intent, 289);
    }

    public static final void d(in.swiggy.android.composer.feature.pockethero.b bVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-381693003);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2);
        if (!i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.c0();
        } else if (bVar == null) {
            i0Var.j0(2057256463);
            i0Var.s(false);
        } else {
            i0Var.j0(2057256464);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            n nVar = n.b;
            q qVarE = n2.e(n2.w(nVar, fVar, 2), 1.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarE);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            String str = bVar.b;
            int iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
            Integer num = com.bumptech.glide.d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            p.a(coil.compose.b.i(str, com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var, 0), i0Var), null, n2.s(n2.g(nVar, 40.0f), 40.0f).then(new v2(fVar)), null, androidx.compose.ui.layout.o.f7680c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24624, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            n1.a(i0Var, n2.s(nVar, 12.0f));
            String str2 = bVar.f38132a;
            if (str2 == null) {
                str2 = "";
            }
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jF = wVar.f();
            i0Var.j0(1076531830);
            g0 g0Var = (g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(str2, new v2(fVar), jF, 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 2, false, 3, 0, null, in.swiggy.android.composer.common.g.k(g0Var.p, i0Var), false, i0Var, 0, 3120, 185848);
            i0Var = i0Var;
            x0.u(i0Var, true, nVar, 16.0f, i0Var);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(bVar, i2, 21);
        }
    }

    public static void d0(Activity activity, String str, PostableMenuRequest postableMenuRequest, String str2, String str3, String str4, String str5, long j2, HashMap map, FlowContext flowContext, String str6, Long l2) {
        String string;
        String string2;
        Object obj;
        String string3;
        Object obj2;
        Object obj3;
        activity.getClass();
        str2.getClass();
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        h.b(new in.swiggy.android.perfmetrics.g(localClassName, "menu"));
        Intent intent = new Intent(activity, (Class<?>) MenuV2Activity.class);
        intent.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
        intent.putExtra("postable_data", postableMenuRequest);
        intent.putExtra("source", str3);
        if (Intrinsics.e(str3, "irctc_food_screen")) {
            intent.putExtra("screen_source", str3);
        }
        intent.putExtra("launchReferrer", str2);
        Object obj4 = map != null ? map.get(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED) : null;
        Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
        Boolean bool2 = Boolean.TRUE;
        intent.putExtra(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Intrinsics.e(bool, bool2));
        intent.putExtra("delivery_date", String.valueOf(j2));
        String str7 = "";
        if (map == null || (obj3 = map.get("restaurant_meta_data")) == null || (string = obj3.toString()) == null) {
            string = "";
        }
        intent.putExtra("restaurant_meta_data", string);
        if (map == null || (obj2 = map.get("source-widget-id")) == null || (string2 = obj2.toString()) == null) {
            string2 = "";
        }
        intent.putExtra("source-widget-id", string2);
        Object obj5 = map != null ? map.get("sourceWidgetCached") : null;
        intent.putExtra("sourceWidgetCached", Intrinsics.e(obj5 instanceof Boolean ? (Boolean) obj5 : null, bool2));
        intent.putExtra("group_cart_id", str4);
        intent.putExtra("host_name", str5);
        intent.putExtra("flowContext", flowContext);
        Object obj6 = map != null ? map.get("restaurant_request_context") : null;
        ArrayList<String> arrayList = obj6 instanceof ArrayList ? (ArrayList) obj6 : null;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        intent.putStringArrayListExtra("restaurant_request_context", arrayList);
        Object obj7 = map != null ? map.get("nav_search_meta_map") : null;
        intent.putExtra("nav_search_meta_map", obj7 instanceof HashMap ? (HashMap) obj7 : null);
        Object obj8 = map != null ? map.get("category_tab") : null;
        String[] strArrJ = obj8 instanceof String[] ? (String[]) obj8 : null;
        if (strArrJ == null) {
            strArrJ = postableMenuRequest.getPreSelectedTabs();
        }
        if (strArrJ != null) {
            intent.putExtra("category_tab", strArrJ);
        }
        Object obj9 = map != null ? map.get("is_seo_flow") : null;
        intent.putExtra("is_seo_flow", Intrinsics.e(obj9 instanceof Boolean ? (Boolean) obj9 : null, bool2));
        if (map != null && (obj = map.get("resolveMenuRestaurantName")) != null && (string3 = obj.toString()) != null) {
            str7 = string3;
        }
        intent.putExtra("resolveMenuRestaurantName", str7);
        if (str6 != null) {
            intent.putExtra("menu_prefetch_key", str6);
        }
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, activity);
        intent.putExtra("menu_nav_start_uptime_ms", l2.longValue());
        activity.startActivityForResult(intent, 289);
    }

    public static int e(int i2, int[] iArr, int[] iArr2) {
        int i3 = i2 - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = iArr[i5] + iArr2[i5] + i4;
            iArr[i5] = 1073741823 & i6;
            i4 = i6 >> 30;
        }
        int i7 = iArr[i3] + iArr2[i3] + i4;
        iArr[i3] = i7;
        return i7 >> 30;
    }

    public static final PointF e0(PointF pointF, PointF pointF2) {
        pointF.getClass();
        pointF2.getClass();
        return new PointF((pointF.x + pointF2.x) / 2.0f, (pointF.y + pointF2.y) / 2.0f);
    }

    public static final String f(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(str2, str3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("TrackUtil", e2);
            return str;
        }
    }

    public static int f0(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int i2 = 1;
        int iNumberOfLeadingZeros = (length << 5) - Integer.numberOfLeadingZeros(iArr[length - 1]);
        int i3 = 30;
        int i4 = (iNumberOfLeadingZeros + 29) / 30;
        int i5 = 0;
        int i6 = iArr[0];
        int i7 = (2 - (i6 * i6)) * i6;
        int i8 = (2 - (i6 * i7)) * i7;
        int i9 = (2 - (i6 * i8)) * i8;
        int i10 = (-((2 - (i6 * i9)) * i9)) << 2;
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[i4];
        int[] iArr6 = new int[i4];
        int[] iArr7 = new int[i4];
        int[] iArr8 = new int[i4];
        iArr5[0] = 1;
        w(iNumberOfLeadingZeros, iArr2, iArr7);
        w(iNumberOfLeadingZeros, iArr, iArr8);
        System.arraycopy(iArr8, 0, iArr6, 0, i4);
        int i11 = ((iNumberOfLeadingZeros * 49) + (iNumberOfLeadingZeros < 46 ? 80 : 47)) / 17;
        int i12 = -1;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = iArr6[i5];
            int i15 = iArr7[i5];
            int i16 = i12;
            int i17 = i14;
            int i18 = i11;
            int i19 = i5;
            int i20 = i2;
            int i21 = i4;
            int[] iArr9 = iArr4;
            int i22 = i19;
            int i23 = i20;
            while (i5 < i3) {
                int i24 = i16 >> 31;
                int i25 = i3;
                int i26 = -(i15 & 1);
                int i27 = i15 + (((i17 ^ i24) - i24) & i26);
                i22 += ((i2 ^ i24) - i24) & i26;
                i23 += ((i19 ^ i24) - i24) & i26;
                int i28 = i24 & i26;
                i16 = (i16 ^ i28) - (i28 + 1);
                i17 += i27 & i28;
                i15 = i27 >> 1;
                i2 = (i2 + (i22 & i28)) << 1;
                i19 = (i19 + (i28 & i23)) << 1;
                i5++;
                i3 = i25;
            }
            int[] iArr10 = {i2, i19, i22, i23};
            i4 = i21;
            iArr4 = iArr9;
            t0(i4, iArr4, iArr5, iArr10, i10, iArr8);
            u0(iArr6, iArr7, i4, iArr10);
            i13 += 30;
            i11 = i18;
            i12 = i16;
            i5 = i19;
            i2 = i20;
        }
        int i29 = i5;
        int i30 = i2;
        int i31 = i4 - 1;
        int i32 = iArr6[i31] >> 31;
        q(i4, i32, iArr6);
        int i33 = ~q(i4, i32, iArr4);
        int i34 = i29;
        int i35 = i34;
        while (i34 < i31) {
            int i36 = (iArr4[i34] - (iArr8[i34] & i33)) + i35;
            iArr4[i34] = 1073741823 & i36;
            i35 = i36 >> 30;
            i34++;
        }
        int i37 = (iArr4[i31] - (i33 & iArr8[i31])) + i35;
        iArr4[i31] = i37;
        n(i4, n(i4, i37 >> 30, iArr4, iArr8), iArr4, iArr8);
        s(iNumberOfLeadingZeros, iArr4, iArr3);
        int i38 = iArr6[i29] ^ 1;
        for (int i39 = i30; i39 < i4; i39++) {
            i38 |= iArr6[i39];
        }
        int i40 = ((i38 & 1) | (i38 >>> 1)) - 1;
        for (int i41 = i29; i41 < i4; i41++) {
            i29 |= iArr7[i41];
        }
        return (i40 & (((i29 >>> 1) | (i29 & 1)) - 1)) >> 31;
    }

    public static final void g(View view, boolean z, boolean z2, boolean z3, boolean z4) {
        view.getClass();
        view.animate().cancel();
        if (z == (view.getVisibility() == 0)) {
            return;
        }
        float dimension = view.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_136dp);
        if (!z2 || z4) {
            view.setVisibility(z ? 0 : 4);
            if (z) {
                dimension = 0.0f;
            }
            view.setTranslationY(dimension);
            return;
        }
        if (z3) {
            view.setTranslationY(z ? view.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_136dp) : 0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (z) {
            dimension = 0.0f;
        }
        viewPropertyAnimatorAnimate.translationY(dimension);
        viewPropertyAnimatorAnimate.setInterpolator(new DecelerateInterpolator());
        viewPropertyAnimatorAnimate.setDuration(z3 ? 200L : 300L);
        viewPropertyAnimatorAnimate.setListener(new in.swiggy.android.apputils.bindingadapters.a(z, view)).getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean g0(int[] iArr, int[] iArr2, int[] iArr3) {
        int iE;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr4;
        int i7;
        int i8;
        int length = iArr.length;
        int i9 = 1;
        int iNumberOfLeadingZeros = (length << 5) - Integer.numberOfLeadingZeros(iArr[length - 1]);
        int i10 = 30;
        int i11 = (iNumberOfLeadingZeros + 29) / 30;
        int i12 = 0;
        int i13 = iArr[0];
        int i14 = (2 - (i13 * i13)) * i13;
        int i15 = (2 - (i13 * i14)) * i14;
        int i16 = (2 - (i13 * i15)) * i15;
        int i17 = (-((2 - (i13 * i16)) * i16)) << 2;
        int[] iArr5 = new int[i11];
        int[] iArr6 = new int[i11];
        int[] iArr7 = new int[i11];
        int[] iArr8 = new int[i11];
        int[] iArr9 = new int[i11];
        iArr6[0] = 1;
        w(iNumberOfLeadingZeros, iArr2, iArr8);
        w(iNumberOfLeadingZeros, iArr, iArr9);
        System.arraycopy(iArr9, 0, iArr7, 0, i11);
        int i18 = i11 - 1;
        int i19 = -1;
        int iNumberOfLeadingZeros2 = (-1) - (Integer.numberOfLeadingZeros(iArr8[i18] | 1) - (((i11 * 30) + 2) - iNumberOfLeadingZeros));
        int i20 = ((iNumberOfLeadingZeros * 49) + (iNumberOfLeadingZeros < 46 ? 80 : 47)) / 17;
        int i21 = 0;
        int i22 = i11;
        while (!in.swiggy.android.orderdetails.utils.b.K(i22, iArr8)) {
            if (i12 >= i20) {
                return false;
            }
            int i23 = i12 + 30;
            int i24 = iArr7[0];
            int i25 = iArr8[0];
            int i26 = i9;
            int i27 = i10;
            int i28 = i19;
            int i29 = 0;
            int i30 = 0;
            int i31 = i26;
            int i32 = i24;
            while (true) {
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i25 | (i28 << i27));
                int i33 = i25 >> iNumberOfTrailingZeros;
                i2 = i23;
                i3 = i26 << iNumberOfTrailingZeros;
                i4 = i11;
                i5 = i30 << iNumberOfTrailingZeros;
                i6 = iNumberOfLeadingZeros2 - iNumberOfTrailingZeros;
                iArr4 = iArr5;
                int i34 = i27 - iNumberOfTrailingZeros;
                if (i34 <= 0) {
                    break;
                }
                int i35 = i29;
                int[] iArr10 = iArr9;
                int[] iArr11 = iArr6;
                int i36 = i17;
                int i37 = i6;
                if (i37 < 0) {
                    i37 = -i37;
                    int i38 = -i32;
                    int i39 = -i3;
                    int i40 = -i5;
                    int i41 = i37 + 1;
                    if (i41 > i34) {
                        i41 = i34;
                    }
                    i8 = (((i33 * i33) - 2) * i33 * i38) & (i28 >>> (32 - i41)) & 63;
                    i33 = i38;
                    i32 = i33;
                    int i42 = i31;
                    i31 = i40;
                    i5 = i42;
                    i7 = i35;
                    i35 = i39;
                } else {
                    i7 = i3;
                    int i43 = i37 + 1;
                    if (i43 > i34) {
                        i43 = i34;
                    }
                    i8 = ((-(i32 + (((i32 + 1) & 4) << 1))) * i33) & (i28 >>> (32 - i43)) & 15;
                }
                i25 = (i32 * i8) + i33;
                i31 += i8 * i5;
                iArr9 = iArr10;
                i29 = (i7 * i8) + i35;
                i26 = i7;
                i30 = i5;
                i11 = i4;
                iArr6 = iArr11;
                i27 = i34;
                iArr5 = iArr4;
                iNumberOfLeadingZeros2 = i37;
                i17 = i36;
                i23 = i2;
            }
            int[] iArr12 = {i3, i5, i29, i31};
            t0(i4, iArr4, iArr6, iArr12, i17, iArr9);
            int[] iArr13 = iArr9;
            int[] iArr14 = iArr6;
            u0(iArr7, iArr8, i22, iArr12);
            int i44 = i22 - 1;
            int i45 = iArr7[i44];
            int i46 = iArr8[i44];
            int i47 = i22 - 2;
            if (((i47 >> 31) | ((i45 >> 31) ^ i45) | ((i46 >> 31) ^ i46)) == 0) {
                iArr7[i47] = (i45 << 30) | iArr7[i47];
                iArr8[i47] = (i46 << 30) | iArr8[i47];
                i22--;
            }
            i19 = i28;
            i11 = i4;
            iArr5 = iArr4;
            iArr6 = iArr14;
            i9 = i31;
            iNumberOfLeadingZeros2 = i6;
            i10 = i27;
            iArr9 = iArr13;
            i12 = i2;
        }
        boolean z = i9;
        int i48 = i11;
        int[] iArr15 = iArr5;
        int[] iArr16 = iArr9;
        if ((iArr7[i22 - 1] >> 31) != 0) {
            h0(i22, iArr7);
            h0(i48, iArr15);
        }
        if (in.swiggy.android.orderdetails.utils.b.J(i22, iArr7)) {
            if ((iArr15[i18] >> 31) < 0) {
                iE = e(i48, iArr15, iArr16);
            } else {
                for (int i49 = 0; i49 < i18; i49++) {
                    int i50 = (iArr15[i49] - iArr16[i49]) + i21;
                    iArr15[i49] = 1073741823 & i50;
                    i21 = i50 >> 30;
                }
                int i51 = (iArr15[i18] - iArr16[i18]) + i21;
                iArr15[i18] = i51;
                iE = i51 >> 30;
            }
            if (iE < 0) {
                e(i48, iArr15, iArr16);
            }
            s(iNumberOfLeadingZeros, iArr15, iArr3);
            return z;
        }
        return false;
    }

    public static in.swiggy.android.tejas.feature.relevance.model.a h(MenuItem menuItem, MenuItemInCart menuItemInCart) {
        Collection<Variation> collectionValues;
        String strL;
        HashMap mapA;
        CombinationalPricingModel combinationalPricingModel;
        if (!menuItem.x()) {
            if (!menuItem.w()) {
                return new in.swiggy.android.tejas.feature.relevance.model.a(menuItem.n());
            }
            Map<String, Variation> map = menuItemInCart.mVariants;
            double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (map != null && (collectionValues = map.values()) != null) {
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    d2 += ((Variation) it.next()).mPrice / 100.0d;
                }
            }
            return new in.swiggy.android.tejas.feature.relevance.model.a(menuItem.n() + d2);
        }
        Map<String, Variation> map2 = menuItemInCart.mVariants;
        VariantsV2 variantsV2 = menuItem.mVariantsV2;
        Double dValueOf = null;
        if (map2 == null || map2.isEmpty() || variantsV2 == null) {
            strL = null;
        } else {
            List<VariantGroup> list = variantsV2.mVariantGroups;
            list.getClass();
            strL = l(list, new com.swiggy.android.dw.renderer.compose.view.lottie.d(map2, 2));
        }
        if (strL != null && variantsV2 != null && (mapA = variantsV2.a()) != null && (combinationalPricingModel = (CombinationalPricingModel) mapA.get(strL)) != null) {
            dValueOf = Double.valueOf(combinationalPricingModel.d());
        }
        return new in.swiggy.android.tejas.feature.relevance.model.a(dValueOf != null ? dValueOf.doubleValue() : menuItem.mDefaultPrice / 100.0d);
    }

    public static void h0(int i2, int[] iArr) {
        int i3 = i2 - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i4 - iArr[i5];
            iArr[i5] = 1073741823 & i6;
            i4 = i6 >> 30;
        }
        iArr[i3] = i4 - iArr[i3];
    }

    public static final androidx.collection.g i(Pair... pairArr) {
        androidx.collection.g gVar = new androidx.collection.g(pairArr.length);
        for (Pair pair : pairArr) {
            gVar.put(pair.f87263a, pair.b);
        }
        return gVar;
    }

    public static String i0(MenuItem menuItem, MenuItemInCart menuItemInCart) {
        Map<String, Variation> map = menuItemInCart.mVariants;
        return (map == null || map.isEmpty()) ? menuItem.mId : defpackage.w.m(menuItem.mId, "_", CollectionsKt.b0(map.values(), "_", null, null, new in.swiggy.android.dosplitbill.presentation.ui.b(16), 30));
    }

    public static String j(String str, String str2) {
        str.getClass();
        return (StringsKt.T(str) || StringsKt.K(str2, "-ad", false)) ? str2 : str2.concat("-ad");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    public static ArrayList j0(com.bumptech.glide.util.a aVar) {
        char c2;
        ArrayList arrayList;
        boolean z;
        int i2;
        Object eVar;
        com.bumptech.glide.util.a aVar2 = aVar;
        ArrayList arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (aVar2.q() == 0) {
            char c3 = 7;
            aVar2.B(7);
            int iD = aVar2.d();
            boolean z2 = true;
            if (iD == 1684433976) {
                com.bumptech.glide.util.a aVar3 = new com.bumptech.glide.util.a();
                Inflater inflater = new Inflater(true);
                try {
                    if (!x.A(aVar2, aVar3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    aVar2 = aVar3;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            } else if (iD == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i3 = aVar2.b;
            int i4 = aVar2.f15603c;
            while (i3 < i4) {
                int iD2 = aVar2.d() + i3;
                if (iD2 > i3 && iD2 <= i4) {
                    if (aVar2.d() == 1835365224) {
                        int iD3 = aVar2.d();
                        if (iD3 > 10000) {
                            c2 = c3;
                            ArrayList arrayList4 = arrayList2;
                            arrayList = arrayList4;
                            z = z2;
                            i2 = i4;
                            eVar = arrayList4;
                        } else {
                            float[] fArr = new float[iD3];
                            for (int i5 = 0; i5 < iD3; i5++) {
                                fArr[i5] = Float.intBitsToFloat(aVar2.d());
                            }
                            int iD4 = aVar2.d();
                            if (iD4 > 32000) {
                                c2 = c3;
                                ArrayList arrayList5 = arrayList2;
                                arrayList = arrayList5;
                                z = z2;
                                i2 = i4;
                                eVar = arrayList5;
                            } else {
                                double dLog = Math.log(2.0d);
                                c2 = c3;
                                ArrayList arrayList6 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iD3) * 2.0d) / dLog);
                                z = z2;
                                byte[] bArr = aVar2.f15602a;
                                com.google.android.exoplayer2.extractor.x xVar = new com.google.android.exoplayer2.extractor.x(bArr, bArr.length);
                                xVar.o(aVar2.b * 8);
                                float[] fArr2 = new float[iD4 * 5];
                                int i6 = 5;
                                int[] iArr = new int[5];
                                ArrayList arrayList7 = arrayList6;
                                int i7 = 0;
                                int i8 = 0;
                                while (true) {
                                    if (i7 < iD4) {
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 < i6) {
                                                int i10 = iArr[i9];
                                                int i11 = xVar.i(iCeil);
                                                int i12 = ((i11 >> 1) ^ (-(i11 & 1))) + i10;
                                                if (i12 < iD3 && i12 >= 0) {
                                                    fArr2[i8] = fArr[i12];
                                                    iArr[i9] = i12;
                                                    i9++;
                                                    i8++;
                                                    i6 = 5;
                                                }
                                            } else {
                                                i7++;
                                                i6 = 5;
                                            }
                                        }
                                    } else {
                                        xVar.o((xVar.g() + 7) & (-8));
                                        int i13 = 32;
                                        int i14 = xVar.i(32);
                                        androidx.activity.result.i[] iVarArr = new androidx.activity.result.i[i14];
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < i14) {
                                                int i16 = xVar.i(8);
                                                int i17 = xVar.i(8);
                                                int i18 = xVar.i(i13);
                                                if (i18 <= 128000) {
                                                    int i19 = i14;
                                                    float[] fArr3 = fArr2;
                                                    int iCeil2 = (int) Math.ceil(Math.log(((double) iD4) * 2.0d) / dLog);
                                                    float[] fArr4 = new float[i18 * 3];
                                                    float[] fArr5 = new float[i18 * 2];
                                                    i2 = i4;
                                                    int i20 = 0;
                                                    int i21 = 0;
                                                    while (true) {
                                                        if (i20 < i18) {
                                                            int i22 = xVar.i(iCeil2);
                                                            com.google.android.exoplayer2.extractor.x xVar2 = xVar;
                                                            int i23 = ((i22 >> 1) ^ (-(i22 & 1))) + i21;
                                                            if (i23 >= 0 && i23 < iD4) {
                                                                int i24 = i20 * 3;
                                                                int i25 = i23 * 5;
                                                                fArr4[i24] = fArr3[i25];
                                                                fArr4[i24 + 1] = fArr3[i25 + 1];
                                                                fArr4[i24 + 2] = fArr3[i25 + 2];
                                                                int i26 = i20 * 2;
                                                                fArr5[i26] = fArr3[i25 + 3];
                                                                fArr5[i26 + 1] = fArr3[i25 + 4];
                                                                i20++;
                                                                i21 = i23;
                                                                xVar = xVar2;
                                                            }
                                                        } else {
                                                            iVarArr[i15] = new androidx.activity.result.i(i16, i17, fArr4, fArr5);
                                                            i15++;
                                                            i14 = i19;
                                                            fArr2 = fArr3;
                                                            i4 = i2;
                                                            xVar = xVar;
                                                            i13 = 32;
                                                        }
                                                    }
                                                }
                                                eVar = arrayList7;
                                                arrayList = arrayList7;
                                            } else {
                                                i2 = i4;
                                                eVar = new com.google.android.exoplayer2.video.spherical.e(iVarArr);
                                                arrayList = arrayList7;
                                            }
                                        }
                                    }
                                    i2 = i4;
                                    eVar = arrayList7;
                                    arrayList = arrayList7;
                                }
                            }
                        }
                        if (eVar == null) {
                            return arrayList;
                        }
                        arrayList3.add(eVar);
                    } else {
                        c2 = c3;
                        arrayList = arrayList2;
                        z = z2;
                        i2 = i4;
                    }
                    aVar2.A(iD2);
                    i3 = iD2;
                    c3 = c2;
                    z2 = z;
                    arrayList2 = arrayList;
                    i4 = i2;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }

    public static String k(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (StringsKt.T(str)) {
            return str2;
        }
        if (!in.swiggy.android.widget.instamart.item.kit.marker.c.u(str2)) {
            return !str2.equals("-") ? defpackage.w.m(str, "~", str2) : str;
        }
        kotlinx.serialization.json.r rVar = t.f32023a;
        rVar.getClass();
        z1 z1Var = z1.f88597a;
        Map map = (Map) rVar.b(str2, new r0(z1Var, z1Var));
        map.put("adTrackingId", str);
        return rVar.d(new r0(z1Var, z1Var), map);
    }

    public static void k0(LinkedHashMap linkedHashMap, PriceComparisonComms priceComparisonComms) throws JSONException {
        String string;
        JSONObject jSONObjectR0;
        if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
            string = null;
        } else {
            Object obj = priceComparisonComms.getData().get(0);
            obj.getClass();
            JSONObject jSONObjectR1 = r0((PriceComparisonCommsItem) obj);
            if (priceComparisonComms.getData().size() == 1) {
                jSONObjectR0 = jSONObjectR1;
            } else {
                Object obj2 = priceComparisonComms.getData().get(1);
                obj2.getClass();
                jSONObjectR0 = r0((PriceComparisonCommsItem) obj2);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("default_state", jSONObjectR1);
            jSONObject.put("flipped_state", jSONObjectR0);
            string = JSONObjectInstrumentation.toString(jSONObject);
        }
        if (string == null) {
            return;
        }
        linkedHashMap.put("flip_text", string);
    }

    public static String l(List list, Function1 function1) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VariantGroup variantGroup = (VariantGroup) it.next();
            String str = (String) function1.invoke(variantGroup);
            if (str == null) {
                return null;
            }
            if (sb.length() > 0) {
                sb.append("-");
            }
            a1.B(sb, variantGroup.mId, "&", str);
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x029d A[PHI: r0
  0x029d: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v13 java.lang.String) binds: [B:179:0x02b3, B:167:0x029a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:170:0x029f  */
    /* JADX WARN: Code duplicated, block: B:87:0x016e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0170  */
    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
    /* JADX WARN: Code duplicated, block: B:92:0x017d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0180  */
    /* JADX WARN: Code duplicated, block: B:95:0x0182  */
    /* JADX WARN: Code duplicated, block: B:98:0x018d  */
    public static final in.swiggy.android.tejas.feature.relevance.model.k l0(SharedPreferences sharedPreferences, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, Restaurant restaurant, ICartService iCartService, FlowContext flowContext, Function1 function1, boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        String strValueOf;
        RestaurantSla restaurantSla;
        RestaurantSla restaurantSla2;
        String strC;
        String str;
        String strValueOf2;
        String strG0;
        String str2;
        boolean z2;
        boolean zO;
        String strG1;
        String strG2;
        m0 m0VarO;
        double d2;
        double dE;
        int iP;
        double d3;
        double dL;
        int iP2;
        in.swiggy.android.tejas.feature.relevance.model.j jVar = new in.swiggy.android.tejas.feature.relevance.model.j(androidx.compose.ui.unit.a.g());
        ArrayList arrayList = new ArrayList();
        double d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (aVar != null) {
            for (ComboItemInCart comboItemInCart : aVar.I()) {
                ArrayList<MenuItemInCart> arrayListC = comboItemInCart.getComboItems();
                if (arrayListC != null) {
                    for (MenuItemInCart menuItemInCart : arrayListC) {
                        MenuItem menuItemM = menuItemInCart.m();
                        if (menuItemInCart.p() > 0) {
                            if (z) {
                                dL = menuItemInCart.o();
                                iP2 = menuItemInCart.p();
                            } else {
                                dL = menuItemInCart.l();
                                iP2 = menuItemInCart.p();
                            }
                            d3 = (dL / ((double) iP2)) + d4;
                        } else {
                            d3 = d4;
                        }
                        String str3 = menuItemM.mId;
                        str3.getClass();
                        double d5 = d4;
                        arrayList.add(new in.swiggy.android.tejas.feature.relevance.model.h(str3, comboItemInCart.getQuantity(), new in.swiggy.android.tejas.feature.relevance.model.a(d3), z ? t(menuItemM) : null, z ? h(menuItemM, menuItemInCart) : null, z ? i0(menuItemM, menuItemInCart) : null));
                        d4 = d5;
                    }
                }
                d4 = d4;
            }
        }
        double d6 = d4;
        if (aVar != null) {
            for (MenuItemInCart menuItemInCart2 : aVar.B()) {
                MenuItem menuItemM2 = menuItemInCart2.m();
                if (menuItemInCart2.p() > 0) {
                    if (z) {
                        dE = menuItemInCart2.o();
                        iP = menuItemInCart2.p();
                    } else {
                        dE = menuItemInCart2.e();
                        iP = menuItemInCart2.p();
                    }
                    d2 = (dE / ((double) iP)) + d6;
                } else {
                    d2 = d6;
                }
                String str4 = menuItemM2.mId;
                str4.getClass();
                arrayList.add(new in.swiggy.android.tejas.feature.relevance.model.h(str4, menuItemInCart2.p(), new in.swiggy.android.tejas.feature.relevance.model.a(d2), z ? t(menuItemM2) : null, z ? h(menuItemM2, menuItemInCart2) : null, z ? i0(menuItemM2, menuItemInCart2) : null));
            }
        }
        if ((aVar != null ? aVar.a() : 0) <= 0) {
            if (restaurant != null || (restaurantSla2 = restaurant.sla) == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(restaurantSla2.zoneId);
            }
            if (numValueOf != null) {
                if (restaurant != null || (restaurantSla = restaurant.sla) == null) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(restaurantSla.zoneId);
                }
                strValueOf = String.valueOf(numValueOf2);
            } else {
                strValueOf = "0";
            }
        } else if (((aVar == null || (m0VarO = aVar.o()) == null) ? null : Integer.valueOf(m0VarO.zoneId)) == null) {
            if (restaurant != null) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (restaurant != null) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = null;
                }
                strValueOf = String.valueOf(numValueOf2);
            } else {
                strValueOf = "0";
            }
        } else {
            m0 m0VarO2 = aVar.o();
            if (m0VarO2 != null && m0VarO2.zoneId == 0) {
                if (restaurant != null) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    if (restaurant != null) {
                        numValueOf2 = null;
                    } else {
                        numValueOf2 = null;
                    }
                    strValueOf = String.valueOf(numValueOf2);
                } else {
                    strValueOf = "0";
                }
            } else {
                m0 m0VarO3 = aVar.o();
                if ((m0VarO3 != null ? Integer.valueOf(m0VarO3.zoneId) : null) != null) {
                    m0 m0VarO4 = aVar.o();
                    strValueOf = String.valueOf(m0VarO4 != null ? Integer.valueOf(m0VarO4.zoneId) : null);
                } else {
                    strValueOf = "0";
                }
            }
        }
        in.swiggy.android.tejas.feature.relevance.model.i iVar = new in.swiggy.android.tejas.feature.relevance.model.i(arrayList);
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) function1.invoke(sharedPreferences);
        String str5 = "";
        if (nudgeOfferDetails == null || (strC = nudgeOfferDetails.getNudgeOffersMeta()) == null) {
            strC = "";
        }
        in.swiggy.android.tejas.feature.relevance.model.f fVar = new in.swiggy.android.tejas.feature.relevance.model.f(jVar, strValueOf, iVar, strC);
        ArrayList arrayList2 = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = 0;
            str = "0";
            if ((jCurrentTimeMillis - Long.valueOf(sharedPreferences.getLong("egregiousHalfCartSnoozeTimeStamp", 0L)).longValue()) / 1000 > Integer.valueOf(sharedPreferences.getInt("egregiousHalfCartSnoozeDays", 0)).intValue() * 86400) {
                try {
                    sharedPreferences.edit().remove("egregiousHalfCartSnoozeTimeStamp").apply();
                    sharedPreferences.edit().remove("egregiousHalfCartSnoozeDays").apply();
                    z2 = false;
                } catch (Exception e2) {
                    e = e2;
                    w.e("k", e.toString());
                    strValueOf2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
            } else {
                z2 = true;
            }
            String strG3 = aVar != null ? aVar.g0() : null;
            if (strG3 != null && strG3.length() != 0) {
                if (aVar == null || (strG2 = aVar.g0()) == null) {
                    strG2 = "";
                }
                jD = D(sharedPreferences, strG2);
            }
            long j2 = (jCurrentTimeMillis - jD) / 1000;
            String strG4 = aVar != null ? aVar.g0() : null;
            if (strG4 == null || strG4.length() == 0) {
                zO = false;
            } else {
                if (aVar != null && (strG1 = aVar.g0()) != null) {
                    str5 = strG1;
                }
                zO = o(sharedPreferences, str5);
            }
            if (j2 > K(sharedPreferences).getDataExpiryPeriodInHour() * 3600) {
                zO = false;
            }
            strValueOf2 = String.valueOf(z2 || zO);
        } catch (Exception e3) {
            e = e3;
            str = "0";
        }
        arrayList2.add(new in.swiggy.android.tejas.feature.relevance.model.e(strValueOf2));
        in.swiggy.android.tejas.feature.relevance.model.c cVar = new in.swiggy.android.tejas.feature.relevance.model.c(fVar, new in.swiggy.android.tejas.feature.relevance.model.d(arrayList2));
        String strG5 = aVar != null ? aVar.g0() : null;
        if (strG5 == null || strG5.length() == 0) {
            String str6 = restaurant != null ? restaurant.mId : null;
            if (str6 == null || str6.length() == 0 || restaurant == null || (strG0 = restaurant.mId) == null) {
                str2 = str;
            } else {
                str2 = strG0;
            }
        } else if (aVar == null || (strG0 = aVar.g0()) == null) {
            str2 = str;
        } else {
            str2 = strG0;
        }
        return new in.swiggy.android.tejas.feature.relevance.model.k(str2, new in.swiggy.android.tejas.feature.relevance.model.a(aVar != null ? aVar.l() : d6), cVar, null, null, flowContext, null, 184);
    }

    public static void m(SharedPreferences sharedPreferences, String str) {
        try {
            Queue queue = (Queue) m.t().b(sharedPreferences.getString("egregiousFrequencyCappedRestIds", ""), new EgregiousCartUtils$cacheFrequencyCappedRestaurantId$type$1().getType());
            if (queue != null && !queue.isEmpty() && queue.size() >= K(sharedPreferences).getMaxSizeOfRxList()) {
                queue.poll();
            }
            if (queue != null && !queue.isEmpty()) {
                queue.add(new EgregiousCartFrequencyCapping(str, System.currentTimeMillis()));
                com.facebook.appevents.internal.e.P(sharedPreferences, "egregiousFrequencyCappedRestIds", m.t().d(queue));
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(new EgregiousCartFrequencyCapping(str, System.currentTimeMillis()));
            com.facebook.appevents.internal.e.P(sharedPreferences, "egregiousFrequencyCappedRestIds", m.t().d(linkedList));
        } catch (Exception e2) {
            w.e("k", e2.toString());
        }
    }

    public static void m0(NudgeOfferDetails nudgeOfferDetails, SharedPreferences sharedPreferences) {
        try {
            com.facebook.appevents.internal.e.P(sharedPreferences, "MenuProgressBarCacheData", m.t().c(nudgeOfferDetails));
        } catch (Exception e2) {
            w.e("k", e2.toString());
        }
    }

    public static int n(int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = i2 - 1;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = iArr[i6] + (iArr2[i6] & i3) + i5;
            iArr[i6] = 1073741823 & i7;
            i5 = i7 >> 30;
        }
        int i8 = iArr[i4] + (i3 & iArr2[i4]) + i5;
        iArr[i4] = i8;
        return i8 >> 30;
    }

    public static void n0(boolean z) {
        f48648a = z;
    }

    public static boolean o(SharedPreferences sharedPreferences, String str) {
        String str2 = "";
        try {
            String string = sharedPreferences.getString("egregiousFrequencyCappedRestIds", "");
            if (string != null) {
                str2 = string;
            }
            Queue queue = (Queue) m.t().b(str2, new EgregiousCartUtils$checkRestIdExists$type$1().getType());
            if (queue != null && !queue.isEmpty()) {
                Iterator it = queue.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if ((System.currentTimeMillis() - ((EgregiousCartFrequencyCapping) it.next()).b) / 1000 > K(sharedPreferences).getDataExpiryPeriodInHour() * 3600) {
                        i2++;
                    }
                }
                while (i2 > 0) {
                    queue.poll();
                    i2--;
                }
                Iterator it2 = queue.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.e(((EgregiousCartFrequencyCapping) it2.next()).f48644a, str)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            w.e("k", e2.toString());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    public static final void o0(ViewGroup viewGroup, Float f2) {
        Number numberValueOf;
        viewGroup.getClass();
        Context context = viewGroup.getContext();
        context.getClass();
        if (com.facebook.appevents.c.E(context)) {
            Context context2 = viewGroup.getContext();
            context2.getClass();
            numberValueOf = Integer.valueOf((int) (context2.getResources().getDisplayMetrics().widthPixels * (com.facebook.appevents.c.E(context2) ? 0.6f : 1.0f)));
        } else if (f2 != null) {
            boolean zC = Intrinsics.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            numberValueOf = f2;
            if (zC) {
                Context context3 = viewGroup.getContext();
                context3.getClass();
                numberValueOf = Integer.valueOf((int) (context3.getResources().getDisplayMetrics().widthPixels * (com.facebook.appevents.c.E(context3) ? 0.6f : 1.0f)));
            }
        } else {
            Context context4 = viewGroup.getContext();
            context4.getClass();
            numberValueOf = Integer.valueOf((int) (context4.getResources().getDisplayMetrics().widthPixels * (com.facebook.appevents.c.E(context4) ? 0.6f : 1.0f)));
        }
        int iIntValue = numberValueOf.intValue();
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        if (layoutParams.width != iIntValue) {
            layoutParams.width = iIntValue;
        }
        viewGroup.setLayoutParams(layoutParams);
    }

    public static void p(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f0(iArr, iArr2, iArr3) != 0) {
            return;
        }
        kotlinx.io.a.C("Inverse does not exist.");
    }

    public static final boolean p0(SharedPreferences sharedPreferences, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.cartkit.interfaces.b bVar) {
        boolean zO;
        String str = "";
        bVar.getClass();
        try {
            String string = sharedPreferences.getString("EGREGIOUS_CART_RESPONSE", "");
            EgregiousCartComms egregiousCartComms = (EgregiousCartComms) m.t().a(string, EgregiousCartComms.class);
            if (egregiousCartComms != null) {
                String strG0 = aVar.g0();
                if (strG0 == null) {
                    strG0 = "";
                }
                egregiousCartComms.h(strG0);
            }
            long jCurrentTimeMillis = (System.currentTimeMillis() - Long.valueOf(sharedPreferences.getLong("EGREGIOUS_CART_RESPONSE_TIMESTAMP", 0L)).longValue()) / 1000;
            String strG1 = aVar.g0();
            if (strG1 == null || strG1.length() == 0) {
                zO = false;
            } else {
                String strG2 = aVar.g0();
                if (strG2 != null) {
                    str = strG2;
                }
                zO = o(sharedPreferences, str);
            }
            if (jCurrentTimeMillis > K(sharedPreferences).getDataExpiryPeriodInHour() * 3600) {
                sharedPreferences.edit().remove("EGREGIOUS_CART_RESPONSE").apply();
                sharedPreferences.edit().remove("EGREGIOUS_CART_RESPONSE_TIMESTAMP").apply();
                return false;
            }
            if (!zO && string != null && string.length() != 0) {
                String strG3 = aVar.g0();
                if (strG3 != null) {
                    m(sharedPreferences, strG3);
                }
                bVar.v(egregiousCartComms);
                return true;
            }
            return false;
        } catch (Exception e2) {
            w.e("k", e2.toString());
            return false;
        }
    }

    public static int q(int i2, int i3, int[] iArr) {
        int i4 = i2 - 1;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = ((iArr[i6] ^ i3) - i3) + i5;
            iArr[i6] = 1073741823 & i7;
            i5 = i7 >> 30;
        }
        int i8 = ((iArr[i4] ^ i3) - i3) + i5;
        iArr[i4] = i8;
        return i8 >> 30;
    }

    public static void q0(Context context, String str, boolean z, boolean z2, IFeatureFlags iFeatureFlags) {
        String value = iFeatureFlags.getValue("use_remote_work");
        boolean zO = com.facebook.appevents.j.O("true", true);
        if (value != null) {
            zO = StringsKt.T(value) ? false : com.facebook.appevents.j.O(value, zO);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("from_page_skeleton", Boolean.valueOf(z2));
        linkedHashMap.put("worker_tag_name", str);
        androidx.work.g gVar = new androidx.work.g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        u uVar = (u) new androidx.work.t(WebAssetBackupWorker.class).b();
        androidx.work.t tVar = new androidx.work.t(WebResourceDownloadWorker.class);
        tVar.f12388c.f12657e = gVar;
        u uVar2 = (u) tVar.b();
        if (zO && z) {
            androidx.work.multiprocess.p pVarC = androidx.work.multiprocess.p.c(context);
            ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.KEEP;
            List listSingletonList = Collections.singletonList(uVar);
            RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) pVarC;
            androidx.work.impl.q qVar = remoteWorkManagerClient.f12852c;
            qVar.getClass();
            if (listSingletonList.isEmpty()) {
                com.google.gson.internal.c.t("beginUniqueWork needs at least one OneTimeWorkRequest.");
                return;
            }
            androidx.work.impl.n nVar = new androidx.work.impl.n(qVar, str, existingWorkPolicy, listSingletonList, null);
            List listSingletonList2 = Collections.singletonList(uVar2);
            if (!listSingletonList2.isEmpty()) {
                nVar = new androidx.work.impl.n(qVar, str, existingWorkPolicy, listSingletonList2, Collections.singletonList(nVar));
            }
            remoteWorkManagerClient.e(nVar);
            return;
        }
        if (zO) {
            androidx.work.multiprocess.p pVarC2 = androidx.work.multiprocess.p.c(context);
            ExistingWorkPolicy existingWorkPolicy2 = ExistingWorkPolicy.KEEP;
            List listSingletonList3 = Collections.singletonList(uVar);
            RemoteWorkManagerClient remoteWorkManagerClient2 = (RemoteWorkManagerClient) pVarC2;
            androidx.work.impl.q qVar2 = remoteWorkManagerClient2.f12852c;
            qVar2.getClass();
            if (listSingletonList3.isEmpty()) {
                com.google.gson.internal.c.t("beginUniqueWork needs at least one OneTimeWorkRequest.");
                return;
            } else {
                remoteWorkManagerClient2.e(new androidx.work.impl.n(qVar2, str, existingWorkPolicy2, listSingletonList3, null));
                return;
            }
        }
        if (!z) {
            context.getClass();
            androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
            qVarE.getClass();
            ExistingWorkPolicy existingWorkPolicy3 = ExistingWorkPolicy.KEEP;
            existingWorkPolicy3.getClass();
            List listC = kotlin.collections.z.c(uVar);
            if (listC.isEmpty()) {
                com.google.gson.internal.c.t("beginUniqueWork needs at least one OneTimeWorkRequest.");
                return;
            } else {
                new androidx.work.impl.n(qVarE, str, existingWorkPolicy3, listC, null).a().getClass();
                return;
            }
        }
        context.getClass();
        androidx.work.impl.q qVarE2 = androidx.work.impl.q.e(context);
        qVarE2.getClass();
        ExistingWorkPolicy existingWorkPolicy4 = ExistingWorkPolicy.KEEP;
        existingWorkPolicy4.getClass();
        List listC2 = kotlin.collections.z.c(uVar);
        if (listC2.isEmpty()) {
            com.google.gson.internal.c.t("beginUniqueWork needs at least one OneTimeWorkRequest.");
            return;
        }
        androidx.work.impl.n nVar2 = new androidx.work.impl.n(qVarE2, str, existingWorkPolicy4, listC2, null);
        List listSingletonList4 = Collections.singletonList(uVar2);
        if (!listSingletonList4.isEmpty()) {
            nVar2 = new androidx.work.impl.n(qVarE2, str, existingWorkPolicy4, listSingletonList4, Collections.singletonList(nVar2));
        }
        nVar2.a().getClass();
    }

    public static coil.decode.l r(okio.e0 e0Var, okio.o oVar, int i2) {
        if ((i2 & 2) != 0) {
            oVar = okio.o.SYSTEM;
        }
        return new coil.decode.l(e0Var, oVar, null, null);
    }

    public static JSONObject r0(PriceComparisonCommsItem priceComparisonCommsItem) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String identifier = priceComparisonCommsItem.getIdentifier();
        if (identifier == null) {
            identifier = "";
        }
        jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, identifier);
        PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
        String text = textbox != null ? textbox.getText() : null;
        jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, text != null ? text : "");
        return jSONObject;
    }

    public static void s(int i2, int[] iArr, int[] iArr2) {
        int i3 = 0;
        long j2 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            while (i5 < Math.min(32, i2)) {
                j2 |= ((long) iArr[i3]) << i5;
                i5 += 30;
                i3++;
            }
            iArr2[i4] = (int) j2;
            j2 >>>= 32;
            i5 -= 32;
            i2 -= 32;
            i4++;
        }
    }

    public static final boolean s0(List list) {
        list.getClass();
        return list.size() >= 2 && StringsKt.u0((String) list.get(1)).toString().length() > 0;
    }

    public static in.swiggy.android.tejas.feature.relevance.model.a t(MenuItem menuItem) {
        Collection collectionValues;
        String strL;
        HashMap mapA;
        CombinationalPricingModel combinationalPricingModel;
        if (!menuItem.x()) {
            if (!menuItem.w()) {
                return new in.swiggy.android.tejas.feature.relevance.model.a(menuItem.n());
            }
            Map mapD = menuItem.d();
            double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (mapD != null && (collectionValues = mapD.values()) != null) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    d2 += ((Variation) it.next()).mPrice / 100.0d;
                }
            }
            return new in.swiggy.android.tejas.feature.relevance.model.a(menuItem.n() + d2);
        }
        VariantsV2 variantsV2 = menuItem.mVariantsV2;
        Map mapD2 = menuItem.d();
        Double dValueOf = null;
        if (variantsV2 == null || mapD2 == null) {
            strL = null;
        } else {
            List<VariantGroup> list = variantsV2.mVariantGroups;
            list.getClass();
            strL = l(list, new com.swiggy.android.dw.renderer.compose.view.lottie.d(mapD2, 1));
        }
        if (strL != null && variantsV2 != null && (mapA = variantsV2.a()) != null && (combinationalPricingModel = (CombinationalPricingModel) mapA.get(strL)) != null) {
            dValueOf = Double.valueOf(combinationalPricingModel.d());
        }
        return new in.swiggy.android.tejas.feature.relevance.model.a(dValueOf != null ? dValueOf.doubleValue() : menuItem.mDefaultPrice / 100.0d);
    }

    public static void t0(int i2, int[] iArr, int[] iArr2, int[] iArr3, int i3, int[] iArr4) {
        int i4 = iArr3[0];
        int i5 = iArr3[1];
        int i6 = iArr3[2];
        int i7 = iArr3[3];
        long j2 = i4;
        long j3 = iArr[0];
        long j4 = i5;
        long j5 = iArr2[0];
        long j6 = (j4 * j5) + (j2 * j3);
        long j7 = i6;
        long j8 = i7;
        long j9 = (j5 * j8) + (j3 * j7);
        long j10 = j4;
        long j11 = iArr4[0];
        long j12 = (((int) j6) * i3) >> 2;
        long j13 = (j11 * j12) + j6;
        long j14 = (((int) j9) * i3) >> 2;
        long j15 = (j11 * j14) + j9;
        char c2 = 30;
        long j16 = j15 >> 30;
        long j17 = j13 >> 30;
        int i8 = 1;
        while (i8 < i2) {
            char c3 = c2;
            long j18 = j12;
            long j19 = iArr[i8];
            long j20 = iArr2[i8];
            long jB = j4.b(j10, j20, j2 * j19, j17);
            long j21 = j10;
            long j22 = j8;
            long jB2 = j4.b(j22, j20, j7 * j19, j16);
            long j23 = iArr4[i8];
            long j24 = (j23 * j18) + jB;
            long j25 = (j23 * j14) + jB2;
            int i9 = i8 - 1;
            iArr[i9] = ((int) j24) & 1073741823;
            j17 = j24 >> c3;
            iArr2[i9] = ((int) j25) & 1073741823;
            j16 = j25 >> c3;
            i8++;
            c2 = c3;
            j8 = j22;
            j12 = j18;
            j10 = j21;
        }
        int i10 = i2 - 1;
        iArr[i10] = (int) j17;
        iArr2[i10] = (int) j16;
    }

    public static final void u(SharedPreferences sharedPreferences) {
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            SharedPreferences.Editor editorRemove = editorEdit.remove("EGREGIOUS_CART_RESPONSE");
            if (editorRemove != null) {
                editorRemove.apply();
            }
            SharedPreferences.Editor editorRemove2 = editorEdit.remove("EGREGIOUS_CART_RESPONSE_TIMESTAMP");
            if (editorRemove2 != null) {
                editorRemove2.apply();
            }
        } catch (Exception e2) {
            w.e("k", e2.toString());
        }
    }

    public static void u0(int[] iArr, int[] iArr2, int i2, int[] iArr3) {
        int i3 = iArr3[0];
        int i4 = 1;
        int i5 = iArr3[1];
        int i6 = iArr3[2];
        int i7 = iArr3[3];
        long j2 = i3;
        long j3 = iArr[0];
        long j4 = i5;
        long j5 = iArr2[0];
        long j6 = (j4 * j5) + (j2 * j3);
        long j7 = i6;
        long j8 = i7;
        long j9 = ((j5 * j8) + (j3 * j7)) >> 30;
        int i8 = 1;
        long j10 = j6 >> 30;
        while (i8 < i2) {
            long j11 = iArr[i8];
            int i9 = i4;
            long j12 = j7;
            long j13 = iArr2[i8];
            long jB = j4.b(j4, j13, j2 * j11, j10);
            long j14 = j8;
            long jB2 = j4.b(j14, j13, j12 * j11, j9);
            int i10 = i8 - 1;
            iArr[i10] = ((int) jB) & 1073741823;
            j10 = jB >> 30;
            iArr2[i10] = ((int) jB2) & 1073741823;
            j9 = jB2 >> 30;
            i8++;
            i4 = i9;
            j8 = j14;
            j7 = j12;
        }
        int i11 = i2 - i4;
        iArr[i11] = (int) j10;
        iArr2[i11] = (int) j9;
    }

    public static boolean v(in.swiggy.android.instamart_base.store.m mVar, in.swiggy.android.instamart_base.store.m mVar2) {
        mVar2.getClass();
        if (mVar == null) {
            return false;
        }
        for (l lVar : mVar.f54253c) {
            l lVarA = mVar2.a(lVar.f54244a);
            if (lVarA == null || lVar.f54250h != lVarA.f54250h) {
                return false;
            }
        }
        return true;
    }

    public static void w(int i2, int[] iArr, int[] iArr2) {
        int i3 = 0;
        long j2 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i3 < Math.min(30, i2)) {
                j2 |= (((long) iArr[i4]) & 4294967295L) << i3;
                i3 += 32;
                i4++;
            }
            iArr2[i5] = ((int) j2) & 1073741823;
            j2 >>>= 30;
            i3 -= 30;
            i2 -= 30;
            i5++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x01e8  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:120:0x01f1
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static com.swiggy.android.dw.expression.u x(java.lang.String r13, com.swiggy.android.dw.expression.u r14) {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.egregiouscart.d.x(java.lang.String, com.swiggy.android.dw.expression.u):com.swiggy.android.dw.expression.u");
    }

    public static Serializable y(JsonElement jsonElement) {
        if (jsonElement.isJsonObject()) {
            HashMap map = new HashMap();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            for (String str : asJsonObject.keySet()) {
                map.put(str, y(asJsonObject.get(str)));
            }
            return map;
        }
        if (jsonElement.isJsonArray()) {
            ArrayList arrayList = new ArrayList();
            Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
            while (it.hasNext()) {
                arrayList.add(y(it.next()));
            }
            return arrayList;
        }
        if (jsonElement.isJsonNull()) {
            return null;
        }
        if (!jsonElement.isJsonPrimitive()) {
            return jsonElement.toString();
        }
        JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
        if (asJsonPrimitive.isBoolean()) {
            return Boolean.valueOf(asJsonPrimitive.getAsBoolean());
        }
        return asJsonPrimitive.isNumber() ? Double.valueOf(asJsonPrimitive.getAsNumber().doubleValue()) : asJsonPrimitive.getAsString();
    }

    public static int z(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }
}
