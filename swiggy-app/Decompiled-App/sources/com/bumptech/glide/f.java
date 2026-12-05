package com.bumptech.glide;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.text.b1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.w1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.moengage.core.model.authentication.AuthenticationType;
import com.moengage.core.model.authentication.JwtError;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.discovery.usecases.z0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.filterchip.inline.MoreFilterChip;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.y;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageFailureReason;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$ImageSource;
import in.swiggy.android.screenshotcapture.kit.CaptureTrigger;
import in.swiggy.android.search.query.compose.q;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.view.filtergroup.FilterGroup;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.grouporder.states.t;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f15019a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f15020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f15021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f15022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f15023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f15024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f15025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile in.swiggy.android.foodcartcommons.services.deeplinkctx.a f15026i;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    public static void A(Method method, Object obj, androidx.compose.runtime.m mVar, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        Object objValueOf;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i2 = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (Intrinsics.e(parameterTypes[length], androidx.compose.runtime.m.class)) {
                    i2 = length;
                    break;
                } else if (i3 < 0) {
                    break;
                } else {
                    length = i3;
                }
            }
        }
        int i4 = i2 + 1;
        int iCeil = (i2 != 0 ? (int) Math.ceil(((double) ((obj != null ? 1 : 0) + i2)) / 10.0d) : 1) + i4;
        int length2 = method.getParameterTypes().length;
        if ((length2 != iCeil ? (int) Math.ceil(((double) i2) / 31.0d) : 0) + iCeil != length2) {
            defpackage.e.f("params don't add up to total params");
            return;
        }
        Object[] objArr2 = new Object[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            if (i5 < 0 || i5 >= i2) {
                if (i5 == i2) {
                    objValueOf = mVar;
                } else if (i4 <= i5 && i5 < iCeil) {
                    objValueOf = 0;
                } else {
                    if (iCeil > i5 || i5 >= length2) {
                        defpackage.e.f("Unexpected index");
                        return;
                    }
                    objValueOf = 2097151;
                }
            } else if (i5 < 0 || i5 >= objArr.length) {
                switch (method.getParameterTypes()[i5].getName()) {
                    case "double":
                        objValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        break;
                    case "int":
                        objValueOf = 0;
                        break;
                    case "byte":
                        objValueOf = (byte) 0;
                        break;
                    case "char":
                        objValueOf = (char) 0;
                        break;
                    case "long":
                        objValueOf = 0L;
                        break;
                    case "boolean":
                        objValueOf = Boolean.FALSE;
                        break;
                    case "float":
                        objValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        break;
                    case "short":
                        objValueOf = (short) 0;
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = objArr[i5];
            }
            objArr2[i5] = objValueOf;
        }
        method.invoke(obj, Arrays.copyOf(objArr2, length2));
    }

    public static boolean B(String str) {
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
        return uri != null && x.q(uri.getScheme(), "swiggydiners", true) && x.q(uri.getHost(), "digital-menu", true);
    }

    public static boolean C(Uri uri) {
        uri.getClass();
        return x.q(uri.getQueryParameter("userJourney"), "LIVE_NOTIFICATION", true);
    }

    public static String D(String str) {
        String string;
        if (str == null || (string = StringsKt.u0(str).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public static final void E(kotlinx.datetime.format.k kVar, String str, Function1 function1) {
        kVar.getClass();
        if (!(kVar instanceof kotlinx.datetime.format.b)) {
            defpackage.e.f("impossible");
            return;
        }
        kotlinx.datetime.format.b bVar = (kotlinx.datetime.format.b) kVar;
        u.m(1, function1);
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVarB = bVar.b();
        kotlinx.datetime.format.b bVarF = bVar.f();
        function1.invoke(bVarF);
        gVarB.d(new kotlinx.datetime.internal.format.o(str, new kotlinx.datetime.internal.format.f((ArrayList) bVarF.b().b)));
    }

    public static final String F(String str) {
        in.swiggy.android.foodcartcommons.services.deeplinkctx.a aVar;
        String strD = D(str);
        if (strD != null) {
            in.swiggy.android.foodcartcommons.services.deeplinkctx.a aVar2 = f15026i;
            if (strD.equals(aVar2 != null ? aVar2.f51335a : null) && (aVar = f15026i) != null) {
                return aVar.b;
            }
        }
        return null;
    }

    public static androidx.room.util.f G(androidx.sqlite.a aVar, String str) {
        Map mapB;
        SetBuilder setBuilder;
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1("PRAGMA table_info(`" + str + "`)");
        try {
            long j2 = 0;
            if (cVarU1.s1()) {
                int iJ = com.facebook.appevents.internal.e.j(cVarU1, "name");
                int iJ2 = com.facebook.appevents.internal.e.j(cVarU1, "type");
                int iJ3 = com.facebook.appevents.internal.e.j(cVarU1, "notnull");
                int iJ4 = com.facebook.appevents.internal.e.j(cVarU1, "pk");
                int iJ5 = com.facebook.appevents.internal.e.j(cVarU1, "dflt_value");
                MapBuilder mapBuilder = new MapBuilder();
                do {
                    String strR0 = cVarU1.R0(iJ);
                    mapBuilder.put(strR0, new androidx.room.util.c((int) cVarU1.getLong(iJ4), 2, strR0, cVarU1.R0(iJ2), cVarU1.isNull(iJ5) ? null : cVarU1.R0(iJ5), cVarU1.getLong(iJ3) != 0));
                } while (cVarU1.s1());
                mapB = mapBuilder.b();
                com.google.android.gms.dynamite.f.S(cVarU1, null);
            } else {
                mapB = p0.c();
                com.google.android.gms.dynamite.f.S(cVarU1, null);
            }
            androidx.sqlite.c cVarU2 = aVar.u1("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iJ6 = com.facebook.appevents.internal.e.j(cVarU2, "id");
                int iJ7 = com.facebook.appevents.internal.e.j(cVarU2, "seq");
                int iJ8 = com.facebook.appevents.internal.e.j(cVarU2, "table");
                int iJ9 = com.facebook.appevents.internal.e.j(cVarU2, "on_delete");
                int iJ10 = com.facebook.appevents.internal.e.j(cVarU2, "on_update");
                List listL = in.swiggy.android.widgetlist.menufooter.di.a.L(cVarU2);
                cVarU2.reset();
                SetBuilder setBuilder2 = new SetBuilder();
                while (cVarU2.s1()) {
                    if (cVarU2.getLong(iJ7) == j2) {
                        int i2 = (int) cVarU2.getLong(iJ6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i3 = iJ6;
                        ArrayList<androidx.room.util.b> arrayList3 = new ArrayList();
                        for (Object obj : listL) {
                            int i4 = iJ7;
                            List list = listL;
                            if (((androidx.room.util.b) obj).f11894a == i2) {
                                arrayList3.add(obj);
                            }
                            iJ7 = i4;
                            listL = list;
                        }
                        int i5 = iJ7;
                        List list2 = listL;
                        for (androidx.room.util.b bVar : arrayList3) {
                            arrayList.add(bVar.f11895c);
                            arrayList2.add(bVar.f11896d);
                        }
                        setBuilder2.add(new androidx.room.util.d(arrayList, arrayList2, cVarU2.R0(iJ8), cVarU2.R0(iJ9), cVarU2.R0(iJ10)));
                        iJ6 = i3;
                        iJ7 = i5;
                        listL = list2;
                        j2 = 0;
                    }
                }
                SetBuilder setBuilderA = x0.a(setBuilder2);
                com.google.android.gms.dynamite.f.S(cVarU2, null);
                androidx.sqlite.c cVarU3 = aVar.u1("PRAGMA index_list(`" + str + "`)");
                try {
                    int iJ11 = com.facebook.appevents.internal.e.j(cVarU3, "name");
                    int iJ12 = com.facebook.appevents.internal.e.j(cVarU3, FirebaseAnalytics.Param.ORIGIN);
                    int iJ13 = com.facebook.appevents.internal.e.j(cVarU3, "unique");
                    if (iJ11 == -1 || iJ12 == -1 || iJ13 == -1) {
                        com.google.android.gms.dynamite.f.S(cVarU3, null);
                        setBuilder = null;
                    } else {
                        SetBuilder setBuilder3 = new SetBuilder();
                        while (cVarU3.s1()) {
                            if ("c".equals(cVarU3.R0(iJ12))) {
                                androidx.room.util.e eVarM = in.swiggy.android.widgetlist.menufooter.di.a.M(aVar, cVarU3.R0(iJ11), cVarU3.getLong(iJ13) == 1);
                                if (eVarM == null) {
                                    com.google.android.gms.dynamite.f.S(cVarU3, null);
                                    setBuilder = null;
                                } else {
                                    setBuilder3.add(eVarM);
                                }
                            }
                        }
                        SetBuilder setBuilderA2 = x0.a(setBuilder3);
                        com.google.android.gms.dynamite.f.S(cVarU3, null);
                        setBuilder = setBuilderA2;
                    }
                    return new androidx.room.util.f(str, mapB, setBuilderA, setBuilder);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.google.android.gms.dynamite.f.S(cVarU3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    com.google.android.gms.dynamite.f.S(cVarU2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                com.google.android.gms.dynamite.f.S(cVarU1, th5);
                throw th6;
            }
        }
    }

    public static void H(in.swiggy.android.notificationkit.pushnotification.o oVar) {
        String str;
        Object failure;
        if (in.swiggy.android.analytics.newrelic.m.a()) {
            HashMap map = new HashMap();
            map.put("category", oVar.a());
            map.put("channel_id", oVar.b());
            if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.j) {
                in.swiggy.android.notificationkit.pushnotification.j jVar = (in.swiggy.android.notificationkit.pushnotification.j) oVar;
                map.put("notification_id", Integer.valueOf(jVar.f60419c));
                map.put(EntityTileTextContainer.TITLE, jVar.f60420d);
                String str2 = jVar.f60421e;
                if (str2 != null) {
                    map.put("widget_variant", str2);
                }
                str = "impression";
            } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.n) {
                in.swiggy.android.notificationkit.pushnotification.n nVar = (in.swiggy.android.notificationkit.pushnotification.n) oVar;
                map.put("notification_id", Integer.valueOf(nVar.f60432c));
                map.put("action_key", nVar.f60433d);
                map.put("deeplink", nVar.f60434e);
                String str3 = nVar.f60435f;
                if (str3 != null) {
                    map.put("object_value", str3);
                }
                String str4 = nVar.f60436g;
                if (str4 != null) {
                    map.put("widget_variant", str4);
                }
                str = "tap";
            } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.g) {
                in.swiggy.android.notificationkit.pushnotification.g gVar = (in.swiggy.android.notificationkit.pushnotification.g) oVar;
                map.put("notification_id", Integer.valueOf(gVar.f60408c));
                map.put("source", gVar.f60409d.name());
                String str5 = gVar.f60410e;
                if (str5 != null) {
                    map.put("widget_variant", str5);
                }
                str = "dismissal";
            } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.l) {
                in.swiggy.android.notificationkit.pushnotification.l lVar = (in.swiggy.android.notificationkit.pushnotification.l) oVar;
                map.put("notification_id", Integer.valueOf(lVar.f60424c));
                map.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, lVar.f60425d.name());
                str = "render_skipped";
            } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.m) {
                in.swiggy.android.notificationkit.pushnotification.m mVar = (in.swiggy.android.notificationkit.pushnotification.m) oVar;
                map.put("notification_id", Integer.valueOf(mVar.f60427c));
                map.put("action_key", mVar.f60428d);
                map.put("deeplink", mVar.f60429e);
                map.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, mVar.f60430f.name());
                str = "route_failed";
            } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.k) {
                in.swiggy.android.notificationkit.pushnotification.k kVar = (in.swiggy.android.notificationkit.pushnotification.k) oVar;
                map.put("permission_event", kVar.f60422a.name());
                in.swiggy.android.notificationkit.utils.i iVar = kVar.b;
                if (iVar != null) {
                    map.put("gate", iVar.getClass().getSimpleName());
                }
                str = Labels.System.PERMISSION;
            } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.h) {
                in.swiggy.android.notificationkit.pushnotification.h hVar = (in.swiggy.android.notificationkit.pushnotification.h) oVar;
                map.put("stage", hVar.f60411a);
                String str6 = hVar.b;
                if (str6 != null) {
                    map.put("message", str6);
                }
                str = "error";
            } else {
                if (!(oVar instanceof in.swiggy.android.notificationkit.pushnotification.i)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.android.notificationkit.pushnotification.i iVar2 = (in.swiggy.android.notificationkit.pushnotification.i) oVar;
                map.put("notification_id", Integer.valueOf(iVar2.f60413c));
                map.put("slot", iVar2.f60414d.name());
                map.put("image_status", iVar2.f60415e.name());
                LiveUpdateTracker$ImageSource liveUpdateTracker$ImageSource = iVar2.f60416f;
                if (liveUpdateTracker$ImageSource != null) {
                    map.put("image_source", liveUpdateTracker$ImageSource.name());
                }
                LiveUpdateTracker$ImageFailureReason liveUpdateTracker$ImageFailureReason = iVar2.f60417g;
                if (liveUpdateTracker$ImageFailureReason != null) {
                    map.put("image_failure_reason", liveUpdateTracker$ImageFailureReason.name());
                }
                str = "hero_image";
            }
            map.put(LoggingConstants.THREE_DS_EVENT, str);
            try {
                kotlin.k kVar2 = Result.b;
                failure = Boolean.valueOf(NewRelic.recordCustomEvent("live_update", str, map));
            } catch (Throwable th) {
                kotlin.k kVar3 = Result.b;
                failure = new Result.Failure(th);
            }
            Throwable thA = Result.a(failure);
            if (thA != null) {
                w.l("LiveUpdateNR", thA);
            }
        }
    }

    public static String I(Uri uri) {
        uri.getClass();
        String queryParameter = uri.getQueryParameter("type");
        if (queryParameter != null) {
            if (StringsKt.T(queryParameter)) {
                queryParameter = null;
            }
            if (queryParameter != null) {
                return queryParameter;
            }
        }
        String queryParameter2 = uri.getQueryParameter("actionId");
        if (queryParameter2 != null && !StringsKt.T(queryParameter2)) {
            return "DO_DIGITAL_MENU_QUICK_ACTION";
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        String queryParameter3 = uri.getQueryParameter("tab");
        String str = queryParameter3 != null ? queryParameter3 : "";
        if (StringsKt.K(lastPathSegment, "quickActions", true)) {
            return "DO_DIGITAL_MENU_QUICK_ACTION";
        }
        return (str.equalsIgnoreCase("payBill") || lastPathSegment.equalsIgnoreCase("bill-summary") || lastPathSegment.equalsIgnoreCase("pay-bill")) ? "DO_DIGITAL_MENU_BILL_SUMMARY" : "DO_DIGITAL_MENU_OPEN_MENU";
    }

    public static final void J(RecyclerView recyclerView, z0 z0Var) {
        recyclerView.getClass();
        int i2 = in.swiggy.android.commonapp.h.tag_im_reels_scroll_listener;
        Object tag = recyclerView.getTag(i2);
        i1 i1Var = tag instanceof i1 ? (i1) tag : null;
        if (i1Var != null) {
            recyclerView.p0(i1Var);
        }
        if (z0Var == null) {
            recyclerView.setTag(i2, null);
        } else {
            recyclerView.l(z0Var);
            recyclerView.setTag(i2, z0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    public static final in.swiggy.android.compose.search.core.p0 K(f1 f1Var, List list, in.swiggy.android.compose.search.result.overlays.n nVar, in.swiggy.android.compose.search.result.veg.f fVar, String str, boolean z, in.swiggy.android.compose.search.result.loading.g gVar, boolean z2) {
        boolean z3;
        in.swiggy.android.compose.search.core.z0 z0Var = f1Var.f36096a;
        e1 e1Var = f1Var.b;
        boolean z4 = f1Var.f36097c;
        q qVar = f1Var.f36098d;
        boolean z5 = !list.isEmpty();
        String str2 = f1Var.f36103i;
        String str3 = f1Var.f36104j;
        String str4 = f1Var.f36105k;
        long j2 = f1Var.f36106l;
        if (Intrinsics.e(f1Var.b, d1.f36088a) && Intrinsics.e(f1Var.f36107m, f1Var.f36103i)) {
            Long l2 = f1Var.n;
            z3 = l2 != null && l2.longValue() == f1Var.f36096a.f36161g;
        }
        return new in.swiggy.android.compose.search.core.p0(z0Var, e1Var, z4, qVar, z5, nVar, fVar, str2, str3, str4, j2, str, z, gVar, z2, z3);
    }

    public static final in.swiggy.android.widget.horizontal.menu.item.compose.factory.j L(in.swiggy.android.widget.horizontal.menu.item.compose.factory.j jVar) {
        AnalyticsData analyticsDataCopy$default;
        AnalyticsData analyticsDataCopy$default2;
        AnalyticsData analyticsData = jVar.f73162d;
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, extraData != null ? p0.o(extraData) : null, 127, null);
        } else {
            analyticsDataCopy$default = null;
        }
        AnalyticsData analyticsData2 = jVar.f73163e;
        if (analyticsData2 != null) {
            Map<String, String> extraData2 = analyticsData2.getExtraData();
            analyticsDataCopy$default2 = AnalyticsData.copy$default(analyticsData2, null, null, null, null, null, null, null, extraData2 != null ? p0.o(extraData2) : null, 127, null);
        } else {
            analyticsDataCopy$default2 = null;
        }
        Map map = jVar.f73166h;
        return in.swiggy.android.widget.horizontal.menu.item.compose.factory.j.a(jVar, analyticsDataCopy$default, analyticsDataCopy$default2, map != null ? p0.o(map) : null, false, 130919);
    }

    public static final in.swiggy.android.screenshotcapture.kit.q M(in.swiggy.android.screenshotcapture.internal.store.h hVar) {
        Object next;
        String str = hVar.f63208a;
        long j2 = hVar.b;
        String str2 = hVar.f63209c;
        Iterator<E> it = CaptureTrigger.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((CaptureTrigger) next).name(), hVar.f63210d));
        CaptureTrigger captureTrigger = (CaptureTrigger) next;
        if (captureTrigger == null) {
            captureTrigger = CaptureTrigger.MANUAL;
        }
        return new in.swiggy.android.screenshotcapture.kit.q(str, j2, str2, captureTrigger, hVar.f63211e, hVar.f63212f, hVar.f63213g, hVar.f63214h, hVar.f63215i, hVar.f63216j, hVar.f63217k, hVar.f63218l, hVar.f63219m, hVar.n, hVar.o, hVar.p, hVar.q, hVar.r, hVar.s);
    }

    public static final in.swiggy.android.screenshotcapture.internal.store.h N(in.swiggy.android.screenshotcapture.kit.q qVar) {
        return new in.swiggy.android.screenshotcapture.internal.store.h(qVar.f63362a, qVar.b, qVar.f63363c, qVar.f63364d.name(), qVar.f63365e, qVar.f63366f, qVar.f63367g, qVar.f63368h, qVar.f63369i, qVar.f63370j, qVar.f63371k, qVar.f63372l, qVar.f63373m, qVar.n, qVar.o, qVar.p, qVar.q, qVar.r, qVar.s);
    }

    public static final void O(Function0 function0) {
        com.facebook.internal.x.E(new in.swiggy.android.commons.rxjava.a(0, function0), io.reactivex.schedulers.f.f86927c);
    }

    public static final void a(t tVar, androidx.compose.runtime.m mVar, int i2) {
        Function2 function2;
        Function1 function1;
        boolean z;
        w0 w0Var;
        tVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(848763561);
        int i3 = i2 | (i0Var.i(tVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 180.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarG, wVar.r0(), androidx.compose.foundation.shape.g.b(16.0f));
            androidx.compose.ui.layout.z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(16.0f));
            boolean zI = i0Var.i(tVar);
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var2) {
                objU = new in.swiggy.dls.componentkit.orderitemcard.ui.c(tVar, 7);
                i0Var.t0(objU);
            }
            androidx.compose.ui.viewinterop.g.a((Function1) objU, qVarA, null, i0Var, 0, 4);
            if (((Boolean) androidx.compose.runtime.t.d(tVar.f84585d, i0Var, 0).getValue()).booleanValue()) {
                i0Var.j0(81022906);
                androidx.compose.ui.q qVarO = n2.o(nVar, 48.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                long jI = wVar2.I();
                long j2 = a0.f7014j;
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                function2 = function3;
                w0Var = w0Var2;
                z = false;
                function1 = function6;
                in.swiggy.android.dls.compose.utils.c.a(48.0f, 8.0f, 27654, 0, jI, j2, i0Var, qVarO);
                i0Var = i0Var;
            } else {
                function2 = function3;
                function1 = function6;
                z = false;
                w0Var = w0Var2;
                i0Var.j0(78511007);
            }
            i0Var.s(z);
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(16.0f));
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.stackedDiscovery.utils.b(23);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarA2, false, null, null, null, (Function0) objU2, 14);
            androidx.compose.ui.layout.z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(tVar, i2, 29);
        }
    }

    public static final void b(in.swiggy.dls.componentkit.orderitemcard.models.k kVar, Haptic haptic, ThemeType themeType, androidx.compose.runtime.m mVar, int i2) {
        Haptic haptic2;
        Haptic haptic3;
        boolean z;
        int i3;
        String str = kVar.f81394j;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-837804326);
        int i4 = 4;
        int i5 = i2 | (i0Var.i(kVar) ? 4 : 2) | 48 | (i0Var.e(themeType == null ? -1 : themeType.ordinal()) ? 256 : 128);
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            Haptic haptic4 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.95f : 1.0f, null, "scale", null, i0Var, 3072, 22);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.transition.o.I(n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 8.0f, 2), 1.0f), ((Number) y2VarB.getValue()).floatValue()), androidx.compose.foundation.shape.g.b(20.0f)), in.swiggy.dls.componentkit.orderitemcard.ui.a.f81403e, androidx.compose.foundation.shape.g.b(20.0f)), 1.0f, in.swiggy.dls.componentkit.orderitemcard.ui.a.f81401c, androidx.compose.foundation.shape.g.b(20.0f));
            boolean zI = i0Var.i(view) | i0Var.i(kVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new r1(i4, view, haptic4, kVar);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.i(qVarF, lVar, null, false, null, null, (Function0) objU2, 28), 4.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i6 = i5 & 14;
            coil3.svg.internal.a.c(kVar, i0Var, i6);
            if (str.length() > 0) {
                i0Var.j0(-988590063);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.COLOR_POSITIVE;
                List list = kVar.b;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    f0.u(((in.swiggy.dls.componentkit.orderitemcard.models.h) it.next()).b, arrayList);
                }
                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, arrayList.isEmpty() ? 0.0f : 12.0f);
                boolean zI2 = i0Var.i(kVar);
                Object objU3 = i0Var.U();
                if (zI2 || objU3 == w0Var) {
                    i3 = 1;
                    objU3 = new in.swiggy.dls.componentkit.orderitemcard.ui.c(kVar, i3);
                    i0Var.t0(objU3);
                } else {
                    i3 = 1;
                }
                haptic3 = haptic4;
                z = false;
                com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarN, false, (Function1) objU3), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                i0Var = i0Var;
            } else {
                haptic3 = haptic4;
                z = false;
                i0Var.j0(-991926562);
            }
            i0Var.s(z);
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.c(kVar, themeType, i0Var, ((i5 >> 3) & 112) | i6);
            in.swiggy.android.widget.list.label.di.a.g(kVar, i0Var, i6);
            i0Var.s(true);
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.text.info.widget.compose.b(kVar, haptic2, themeType, i2, 4);
        }
    }

    public static final void c(final in.swiggy.android.dls.textview.q qVar, final androidx.compose.ui.q qVar2, final int i2, final int i3, androidx.compose.runtime.m mVar, final int i4) {
        androidx.compose.ui.q qVar3;
        int i5;
        in.swiggy.android.dls.textview.q qVar4;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        int i6;
        TextColor textColor2;
        TextStyleV2 textStyleV3;
        y yVar;
        y yVar2;
        y yVar3;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(2050783843);
        int i7 = (i0Var.i(qVar) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            qVar3 = qVar2;
            i7 |= i0Var.g(qVar3) ? 32 : 16;
        } else {
            qVar3 = qVar2;
        }
        if ((i4 & 384) == 0) {
            i5 = i2;
            i7 |= i0Var.e(i5) ? 256 : 128;
        } else {
            i5 = i2;
        }
        if ((i7 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
            qVar4 = qVar;
        } else {
            List list = qVar.f45221a;
            boolean z = qVar.f45223d;
            if (list.isEmpty()) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i8 = 0;
                    final androidx.compose.ui.q qVar5 = qVar3;
                    final int i9 = i5;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i8) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    com.bumptech.glide.f.c(qVar, qVar5, i9, i3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    com.bumptech.glide.f.c(qVar, qVar5, i9, i3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            qVar4 = qVar;
            Object objFirstOrNull = CollectionsKt.firstOrNull(list);
            in.swiggy.android.dls.textview.o oVar = objFirstOrNull instanceof in.swiggy.android.dls.textview.o ? (in.swiggy.android.dls.textview.o) objFirstOrNull : null;
            boolean z2 = (oVar == null || (yVar3 = oVar.b) == null) ? false : yVar3.f45229d;
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof in.swiggy.android.dls.textview.o) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.dls.textview.o oVar2 = (in.swiggy.android.dls.textview.o) CollectionsKt.firstOrNull(arrayList);
            if (oVar2 == null || (yVar2 = oVar2.b) == null || (textStyleV2 = yVar2.f45227a) == null) {
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            }
            if (oVar2 == null || (yVar = oVar2.b) == null || (textColor = yVar.b) == null) {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(-1746271574);
            boolean zG = i0Var.g(context) | i0Var.g(qVar4) | i0Var.e(textStyleV2.ordinal());
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                MapBuilder mapBuilder = new MapBuilder();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 instanceof in.swiggy.android.dls.textview.n) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = arrayList2.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dls.textview.n nVar = (in.swiggy.android.dls.textview.n) next;
                    Drawable drawable = nVar.f45218a;
                    int iWidth = drawable.getBounds().width();
                    Integer numValueOf = Integer.valueOf(iWidth);
                    if (iWidth <= 0) {
                        numValueOf = null;
                    }
                    int iIntValue = numValueOf != null ? numValueOf.intValue() : drawable.getIntrinsicWidth();
                    int iHeight = drawable.getBounds().height();
                    Integer numValueOf2 = Integer.valueOf(iHeight);
                    if (iHeight <= 0) {
                        numValueOf2 = null;
                    }
                    int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : drawable.getIntrinsicHeight();
                    float f2 = (iIntValue <= 0 || iIntValue2 <= 0) ? 1.0f : iIntValue / iIntValue2;
                    float f3 = qVar4.b;
                    float f4 = f3 * f2;
                    float fMax = z ? Math.max(f3, textStyleV2.getLineHeightMultiplier() - 0.04f) : Math.max(f3, textStyleV2.getLineHeightMultiplier());
                    Drawable drawable2 = nVar.f45218a;
                    Integer num = nVar.b;
                    TextColor textColor3 = textColor;
                    Iterator it2 = it;
                    Bitmap bitmapS = com.facebook.appevents.iap.t.S(drawable2, 0, 0, 7);
                    if (num != null) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapS.getWidth(), bitmapS.getHeight(), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        Paint paint = new Paint(1);
                        paint.setColorFilter(new PorterDuffColorFilter(context.getColor(num.intValue()), PorterDuff.Mode.SRC_IN));
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapS, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paint);
                        bitmapS = bitmapCreateBitmap;
                    }
                    mapBuilder.put(androidx.camera.camera2.internal.l.i(i10, "image_"), new b1(new androidx.compose.ui.text.e0(z != 0 ? 7 : 4, com.google.android.gms.dynamite.f.F0(8589934592L, f4), com.google.android.gms.dynamite.f.F0(8589934592L, fMax)), new androidx.compose.runtime.internal.f(new in.swiggy.android.dls.compose.textview.q(new androidx.compose.ui.graphics.i(bitmapS), f2, qVar4), true, 2073303835)));
                    i10 = i11;
                    textColor = textColor3;
                    it = it2;
                    i7 = i7;
                    z = z;
                    textStyleV2 = textStyleV2;
                }
                i6 = i7;
                textColor2 = textColor;
                textStyleV3 = textStyleV2;
                objU = mapBuilder.b();
                i0Var.t0(objU);
            } else {
                i6 = i7;
                textColor2 = textColor;
                textStyleV3 = textStyleV2;
            }
            i0Var.s(false);
            com.facebook.internal.x.d(qVar2, coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(-1903799709, new in.swiggy.android.dls.compose.textview.p(qVar4, z2), i0Var), i0Var), textStyleV3, textColor2, i2, null, i3, false, null, (Map) objU, false, i0Var, ((i6 >> 3) & 14) | (57344 & (i6 << 6)) | 1572864, 1440);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i12 = 1;
            final in.swiggy.android.dls.textview.q qVar6 = qVar4;
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    switch (i12) {
                        case 0:
                            ((Integer) obj4).getClass();
                            com.bumptech.glide.f.c(qVar6, qVar2, i2, i3, (androidx.compose.runtime.m) obj3, androidx.compose.runtime.j.t(i4 | 1));
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            com.bumptech.glide.f.c(qVar6, qVar2, i2, i3, (androidx.compose.runtime.m) obj3, androidx.compose.runtime.j.t(i4 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(kotlinx.datetime.format.k kVar, Function1[] function1Arr, Function1 function1) {
        kVar.getClass();
        if (!(kVar instanceof kotlinx.datetime.format.b)) {
            defpackage.e.f("impossible");
            return;
        }
        kotlinx.datetime.format.b bVar = (kotlinx.datetime.format.b) kVar;
        Function1[] function1Arr2 = (Function1[]) Arrays.copyOf(function1Arr, function1Arr.length);
        u.m(1, function1);
        ArrayList arrayList = new ArrayList(function1Arr2.length);
        for (Function1 function2 : function1Arr2) {
            kotlinx.datetime.format.b bVarF = bVar.f();
            function2.invoke(bVarF);
            arrayList.add(new kotlinx.datetime.internal.format.f((ArrayList) bVarF.b().b));
        }
        kotlinx.datetime.format.b bVarF2 = bVar.f();
        function1.invoke(bVarF2);
        bVar.b().d(new kotlinx.datetime.internal.format.b(new kotlinx.datetime.internal.format.f((ArrayList) bVarF2.b().b), arrayList));
    }

    public static final int f(ItemCollectionModel itemCollectionModel) {
        List<MenuItem> menuItems;
        List<MenuItem> menuItems2;
        itemCollectionModel.getClass();
        Integer collapseThreshold = itemCollectionModel.getCollapseThreshold();
        int iIntValue = collapseThreshold != null ? collapseThreshold.intValue() : Integer.MAX_VALUE;
        int iMin = Math.min(itemCollectionModel.getMenuItems().size(), iIntValue);
        int i2 = com.google.android.play.core.appupdate.b.v0(itemCollectionModel.getMarkerComms().getText()) ? 54 : 0;
        int size = itemCollectionModel.getMenuItems().size();
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = itemCollectionModel.getMenuItemsWithSectionTitle();
        boolean z = size + ((menuItemsWithSectionTitle == null || (menuItems2 = menuItemsWithSectionTitle.getMenuItems()) == null) ? 0 : menuItems2.size()) > iIntValue;
        boolean z2 = itemCollectionModel.getMenuItems().size() < iIntValue;
        MenuItemsWithSectionTitle menuItemsWithSectionTitle2 = itemCollectionModel.getMenuItemsWithSectionTitle();
        int iMin2 = !z2 ? 0 : Math.min((menuItemsWithSectionTitle2 == null || (menuItems = menuItemsWithSectionTitle2.getMenuItems()) == null) ? 0 : menuItems.size(), iIntValue - itemCollectionModel.getMenuItems().size());
        return (iMin * 54) + 64 + (z ? 36 : 0) + (iMin2 != 0 ? (iMin2 * 50) + 16 : 0) + 16 + i2;
    }

    public static final void g(io.reactivex.functions.a aVar) {
        aVar.getClass();
        try {
            aVar.run();
        } catch (Throwable th) {
            w.e("Extension", th.getMessage());
        }
    }

    public static final void h(io.reactivex.functions.b bVar, Object obj) {
        if (bVar != null) {
            try {
                bVar.accept(obj);
            } catch (Throwable th) {
                w.e("Extension", th.getMessage());
            }
        }
    }

    public static final void i(kotlinx.datetime.format.k kVar, char c2) {
        kVar.getClass();
        String strValueOf = String.valueOf(c2);
        strValueOf.getClass();
        ((kotlinx.datetime.format.b) kVar).b().d(new kotlinx.datetime.internal.format.h(strValueOf));
    }

    public static final void j() {
        f15026i = null;
    }

    public static final void k(String str) {
        String strD = D(str);
        in.swiggy.android.foodcartcommons.services.deeplinkctx.a aVar = f15026i;
        if (Intrinsics.e(aVar != null ? aVar.f51335a : null, strD)) {
            f15026i = null;
        }
    }

    public static final void l(FilterGroup filterGroup, Pair pair) {
        filterGroup.getClass();
        if (pair != null) {
            Number number = (Number) pair.f87263a;
            if (number.intValue() <= -1) {
                return;
            }
            int iIntValue = number.intValue();
            String str = (String) pair.b;
            w1 w1VarL = filterGroup.getRecyclerView().L(iIntValue);
            View view = w1VarL != null ? w1VarL.f11577a : null;
            MoreFilterChip moreFilterChip = view instanceof MoreFilterChip ? (MoreFilterChip) view : null;
            if (moreFilterChip != null) {
                moreFilterChip.setShouldCollapse(false);
            }
            if (moreFilterChip != null) {
                moreFilterChip.w(str);
            }
        }
    }

    public static final in.swiggy.android.commons.rxjava.c m(Function0 function0, long j2, TimeUnit timeUnit) {
        timeUnit.getClass();
        return com.facebook.internal.x.L(new in.swiggy.android.commons.rxjava.a(2, function0), j2, timeUnit, io.reactivex.schedulers.f.f86927c);
    }

    public static final in.swiggy.android.commons.rxjava.c n(long j2, Function0 function0) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        return com.facebook.internal.x.L(new in.swiggy.android.commons.rxjava.a(1, function0), j2, timeUnit, io.reactivex.android.schedulers.b.a());
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static Method p(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        int length = methodArr.length;
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            method = methodArr[i2];
            if (str.equals(method.getName()) || x.x(method.getName(), str.concat("-"), z)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                if (parameterTypes.length == clsArr2.length) {
                    ArrayList arrayList = new ArrayList(parameterTypes.length);
                    int length2 = parameterTypes.length;
                    boolean z2 = z;
                    ?? r12 = z2;
                    for (?? r11 = z2; r11 < length2; r11++) {
                        Class<?> cls = parameterTypes[r11];
                        int i3 = r12 + 1;
                        Class<?> cls2 = clsArr2[r12];
                        arrayList.add(Boolean.valueOf(com.facebook.appevents.internal.e.w(cls).equals(com.facebook.appevents.internal.e.w(cls2)) || cls.isAssignableFrom(cls2)));
                        r12 = i3;
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (((Boolean) it.next()).booleanValue());
                    }
                    if (method != null) {
                        return method;
                    }
                    throw new NoSuchMethodException(str.concat(" not found"));
                }
                continue;
            }
            i2++;
            z = false;
        }
        method = null;
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str.concat(" not found"));
    }

    public static Method q(Class cls, String str, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i2++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int length2 = clsArr.length;
                int iCeil = length2 == 0 ? 1 : (int) Math.ceil(((double) length2) / 10.0d);
                Class cls3 = Integer.TYPE;
                IntRange intRangeK = kotlin.ranges.r.k(0, iCeil);
                ArrayList arrayList2 = new ArrayList(b0.q(intRangeK, 10));
                Iterator it = intRangeK.iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    ((kotlin.collections.k0) it).nextInt();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                com.airbnb.lottie.animation.content.c cVar = new com.airbnb.lottie.animation.content.c(3);
                ArrayList arrayList3 = cVar.b;
                cVar.d(clsArr);
                cVar.b(androidx.compose.runtime.m.class);
                cVar.d(clsArr2);
                return p(declaredMethods, str, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        } catch (ReflectiveOperationException unused2) {
            for (Method method : cls.getDeclaredMethods()) {
                if (!Intrinsics.e(method.getName(), str)) {
                    if (!x.x(method.getName(), str + '-', false)) {
                    }
                }
                return method;
            }
            return null;
        }
    }

    public static void r(Resources resources) {
        Object obj;
        Object obj2;
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        if (!f15025h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f15024g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e2);
            }
            f15025h = true;
        }
        Field field = f15024g;
        if (field == null) {
            return;
        }
        LongSparseArray longSparseArray = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e3) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e3);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f15019a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e4);
            }
            b = true;
        }
        Field field2 = f15019a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e5) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e5);
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 != null) {
            if (!f15021d) {
                try {
                    f15020c = Class.forName("android.content.res.ThemedResourceCache");
                } catch (ClassNotFoundException e6) {
                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
                }
                f15021d = true;
            }
            Class cls = f15020c;
            if (cls == null) {
                return;
            }
            if (!f15023f) {
                try {
                    Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                    f15022e = declaredField3;
                    declaredField3.setAccessible(true);
                } catch (NoSuchFieldException e7) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
                }
                f15023f = true;
            }
            Field field3 = f15022e;
            if (field3 == null) {
                return;
            }
            try {
                longSparseArray = (LongSparseArray) field3.get(obj2);
            } catch (IllegalAccessException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
            }
            if (longSparseArray != null) {
                longSparseArray.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static int s(List list, int i2, in.swiggy.android.dosplitbill.presentation.ui.b bVar, boolean z) {
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar2;
        int size;
        List list2 = list;
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = 0;
        for (in.swiggy.android.mvvm.base.a aVar : CollectionsKt.w0(list2, i2)) {
            if ((!z || ((aVar instanceof in.swiggy.android.listingkit.interfaces.a) && !(aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.e))) && (bVar2 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) bVar.invoke(aVar)) != null) {
                if (bVar2.getWidgetType() != WidgetType.WIDGET_TYPE_BIG_RX_CARD_GRID) {
                    bVar2 = null;
                }
                if (bVar2 != null) {
                    size = bVar2.getInfo().size() - 1;
                } else {
                    size = 0;
                }
            } else {
                size = 0;
            }
            i3 += size;
        }
        return i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    public static final void t(com.moengage.core.internal.model.network.authentication.a aVar, com.moengage.core.internal.model.t tVar) {
        JwtError jwtError;
        aVar.getClass();
        tVar.getClass();
        tVar.f24462a.f24344a.getClass();
        AuthenticationType authenticationType = AuthenticationType.JWT;
        String str = aVar.f24360a;
        str.getClass();
        switch (str) {
            case "1001":
            case "1002":
                jwtError = JwtError.TOKEN_NOT_AVAILABLE;
                break;
            case "E_4000":
                jwtError = JwtError.DECRYPTION_FAILED;
                break;
            case "E_4001":
                jwtError = JwtError.HEADER_TYPE_INCOMPATIBLE;
                break;
            case "E_4002":
                jwtError = JwtError.PAYLOAD_CONTENT_MISSING;
                break;
            case "E_4010":
                jwtError = JwtError.TIME_CONSTRAINT_FAILURE;
                break;
            case "E_4030":
                jwtError = JwtError.INVALID_SIGNATURE;
                break;
            case "E_4031":
                jwtError = JwtError.IDENTIFIER_MISMATCH;
                break;
            default:
                jwtError = JwtError.UNKNOWN;
                break;
        }
        String str2 = aVar.f24361c;
        String str3 = aVar.b;
        jwtError.getClass();
        str3.getClass();
        str2.getClass();
        authenticationType.getClass();
    }

    public static final String u(Restaurant restaurant) {
        List listA;
        Object next;
        restaurant.getClass();
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        String strC = null;
        if (aggregatedDiscountInfoV4 != null && (listA = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
            Iterator it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AggregatedDiscountInfoV3) next).getSecondaryHeaderType() != SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
            if (aggregatedDiscountInfoV3 != null) {
                strC = aggregatedDiscountInfoV3.getFooterText();
            }
        }
        return strC == null ? "" : strC;
    }

    public static final Integer v(String str) {
        Object failure;
        str.getClass();
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(Integer.parseInt(StringsKt.j0(str, "E_", str)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        return (Integer) failure;
    }

    public static final String x(Restaurant restaurant) {
        List listA;
        restaurant.getClass();
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = null;
        Object obj = null;
        aggregatedDiscountInfoV3 = null;
        if (aggregatedDiscountInfoV4 != null && (listA = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
            for (Object obj2 : listA) {
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV5 = (AggregatedDiscountInfoV3) obj2;
                if (aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE) {
                    obj = obj2;
                    break;
                }
            }
            aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj;
        }
        String strValueOf = "";
        if (aggregatedDiscountInfoV3 == null) {
            return "";
        }
        String strD = aggregatedDiscountInfoV3.getHeader();
        if (strD != null && !StringsKt.T(strD)) {
            strValueOf = String.valueOf(aggregatedDiscountInfoV3.getHeader());
        }
        String strI = aggregatedDiscountInfoV3.getSubHeader();
        return (strI == null || StringsKt.T(strI)) ? strValueOf : defpackage.w.m(strValueOf, " ", aggregatedDiscountInfoV3.getSubHeader());
    }

    public static final String y() {
        in.swiggy.android.foodcartcommons.services.deeplinkctx.a aVar = f15026i;
        if (aVar != null) {
            return aVar.f51335a;
        }
        return null;
    }

    public static void z(String str, String str2, i0 i0Var, Object... objArr) throws Exception {
        try {
            Class<?> cls = Class.forName(str);
            Method methodQ = q(cls, str2, Arrays.copyOf(objArr, objArr.length));
            if (methodQ != null) {
                methodQ.setAccessible(true);
                if (Modifier.isStatic(methodQ.getModifiers())) {
                    A(methodQ, null, i0Var, Arrays.copyOf(objArr, objArr.length));
                    return;
                } else {
                    A(methodQ, cls.getConstructor(null).newInstance(null), i0Var, Arrays.copyOf(objArr, objArr.length));
                    return;
                }
            }
            throw new NoSuchMethodException("Composable " + str + FilenameUtils.EXTENSION_SEPARATOR + str2 + " not found");
        } catch (Exception e2) {
            Log.w("PreviewLogger", "Failed to invoke Composable Method '" + str + FilenameUtils.EXTENSION_SEPARATOR + str2 + '\'', null);
            throw e2;
        }
    }

    public abstract Serializable P(Object obj, Object obj2, ContinuationImpl continuationImpl);

    public abstract String w();
}
