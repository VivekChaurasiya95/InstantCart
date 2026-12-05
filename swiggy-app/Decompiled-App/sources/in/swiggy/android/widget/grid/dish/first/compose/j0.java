package in.swiggy.android.widget.grid.dish.first.compose;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.n1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.google.android.gms.measurement.internal.k1;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4ComplianceChip;
import in.swiggy.android.widget.menu.header.compose.kit.e1;
import in.swiggy.android.widget.menu.header.compose.kit.l1;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.SlaTextSwitcher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72092a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j0(Object obj, int i2) {
        this.f72092a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:177:0x0412  */
    /* JADX WARN: Code duplicated, block: B:179:0x041a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0424  */
    /* JADX WARN: Code duplicated, block: B:185:0x0427  */
    /* JADX WARN: Code duplicated, block: B:192:0x043f  */
    /* JADX WARN: Code duplicated, block: B:197:0x045c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0469  */
    /* JADX WARN: Code duplicated, block: B:204:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:213:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:217:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:219:0x04f6 A[LOOP:3: B:215:0x04e6->B:219:0x04f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x0514  */
    /* JADX WARN: Code duplicated, block: B:301:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x042a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x0447 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0506 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0255  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2;
        Throwable th;
        int i3;
        boolean z;
        String value;
        ArrayList arrayList;
        int i4;
        ArrayList arrayList2;
        String value2;
        String value3;
        Integer position;
        int iIntValue;
        Integer position2;
        String strValueOf;
        int i5;
        int i6;
        int i7;
        boolean z2;
        float fS;
        int i8 = this.f72092a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        int i9 = 1;
        Object obj3 = this.b;
        switch (i8) {
            case 0:
                ((Integer) obj2).getClass();
                l0.h((in.swiggy.android.widget.grid.dish.first.compose.kit.z) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                in.swiggy.dls.im.componentkit.items.compose.a aVar = (in.swiggy.dls.im.componentkit.items.compose.a) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.dls.im.componentkit.items.compose.c.a(aVar, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.dls.im.componentkit.items.compose.b bVar = (in.swiggy.dls.im.componentkit.items.compose.b) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.dls.im.componentkit.items.compose.c.b(bVar, null, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                k.a.l((OpenItemV4ComplianceChip) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                in.swiggy.android.dls.onelabel.f fVar = (in.swiggy.android.dls.onelabel.f) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6879a);
                    i0Var3.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var3.s(false);
                    d0Var.getClass();
                    k.a.i(fVar, n1.h(-4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(qVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)), i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.j((in.swiggy.android.widget.horizontal.menu.item.compose.kit.v) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.i((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.t) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.d((in.swiggy.android.widget.menu.combo.item.compose.kit.k) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.p.j((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.u((e1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.p((in.swiggy.android.widget.menu.header.compose.kit.c) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.a0((l1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 12:
                in.swiggy.android.widget.multisizemxn.item.g gVar = (in.swiggy.android.widget.multisizemxn.item.g) obj3;
                String str = gVar.t;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Long l2 = (Long) obj2;
                l2.getClass();
                if (!zBooleanValue) {
                    return Unit.f87273a;
                }
                ConcurrentHashMap concurrentHashMap = in.swiggy.android.commonsui.utils.v.f32681a;
                SharedPreferences sharedPreferences = gVar.f75931c;
                String strA = in.swiggy.android.commonsui.utils.v.a(str);
                Set setC = in.swiggy.android.commonsui.utils.v.c(sharedPreferences);
                if (setC != null && !setC.contains(strA)) {
                    ArrayList arrayList3 = new ArrayList(setC);
                    arrayList3.add(strA);
                    in.swiggy.android.commonsui.utils.v.i(sharedPreferences, CollectionsKt.H0(arrayList3));
                    HashMap map = new HashMap();
                    map.put("remote_lottie_url", str);
                    map.put("remote_lottie_url_tat", l2);
                    gVar.f75932d.a("remote_lottie_url_tat_metric_name", map);
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.widget.multisizemxn.item.r rVar = (in.swiggy.android.widget.multisizemxn.item.r) obj3;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Long l3 = (Long) obj2;
                l3.getClass();
                ObservableBoolean observableBoolean = rVar.L;
                SharedPreferences sharedPreferences2 = rVar.f75987i;
                String str2 = rVar.B;
                observableBoolean.f(!zBooleanValue2);
                if (!zBooleanValue2) {
                    return Unit.f87273a;
                }
                ConcurrentHashMap concurrentHashMap2 = in.swiggy.android.commonsui.utils.v.f32681a;
                String strA2 = in.swiggy.android.commonsui.utils.v.a(str2);
                Set setC2 = in.swiggy.android.commonsui.utils.v.c(sharedPreferences2);
                if (setC2 != null && !setC2.contains(strA2)) {
                    ArrayList arrayList4 = new ArrayList(setC2);
                    arrayList4.add(strA2);
                    in.swiggy.android.commonsui.utils.v.i(sharedPreferences2, CollectionsKt.H0(arrayList4));
                    HashMap map2 = new HashMap();
                    map2.put("remote_lottie_url", str2);
                    map2.put("remote_lottie_url_tat", l3);
                    rVar.f75986h.a("remote_lottie_url_tat_metric_name", map2);
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.android.widget.primaryfilters.b bVar2 = (in.swiggy.android.widget.primaryfilters.b) obj3;
                RecyclerView recyclerView = (RecyclerView) obj;
                Function0 function0 = (Function0) obj2;
                recyclerView.getClass();
                function0.getClass();
                Handler handler = bVar2.M;
                IFeatureFlags iFeatureFlags = bVar2.f76413g;
                SharedPreferences sharedPreferences3 = bVar2.f76414h;
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    int iB1 = linearLayoutManager.b1();
                    int iD1 = linearLayoutManager.d1();
                    if (iB1 != -1 && iD1 != -1) {
                        if (in.swiggy.android.widget.primaryfilters.b.O) {
                            i2 = 0;
                        } else {
                            in.swiggy.android.widget.primaryfilters.b.O = true;
                            i2 = sharedPreferences3.getInt("edlp_ftue_anim_cooldown_remaining", 0);
                            if (i2 > 0) {
                                sharedPreferences3.edit().putInt("edlp_ftue_anim_cooldown_remaining", i2 - 1).apply();
                            }
                        }
                        boolean z3 = i2 > 0;
                        String str3 = APIConstants.AUTH_OUTSIDE_PAYU;
                        if (z3) {
                            function0 = function0;
                            th = null;
                        } else {
                            String value4 = iFeatureFlags.getValue("toing_edlp_ftue_anim_max_sessions");
                            if (value4 == null) {
                                value4 = APIConstants.AUTH_OUTSIDE_PAYU;
                            }
                            int iS = com.facebook.appevents.j.S(-1, value4);
                            th = null;
                            if (sharedPreferences3.getInt("edlp_ftue_anim_last_max_sessions", -1) != iS) {
                                String value5 = iFeatureFlags.getValue("toing_edlp_ftue_anim_cooldown_sessions");
                                if (value5 == null) {
                                    value5 = APIConstants.AUTH_OUTSIDE_PAYU;
                                }
                                i3 = 0;
                                sharedPreferences3.edit().putInt("edlp_ftue_anim_sessions_shown", 0).putInt("edlp_ftue_anim_last_max_sessions", iS).putInt("edlp_ftue_anim_cooldown_remaining", com.facebook.appevents.j.S(-1, value5)).apply();
                            } else {
                                i3 = 0;
                            }
                            if (sharedPreferences3.getInt("edlp_ftue_anim_sessions_shown", i3) < iS) {
                                z = false;
                            }
                            if (!z) {
                                function0.invoke();
                                value = iFeatureFlags.getValue("toing_edlp_ftue_anim_cooldown_sessions");
                                if (value == null) {
                                    value = APIConstants.AUTH_OUTSIDE_PAYU;
                                }
                                sharedPreferences3.edit().putInt("edlp_ftue_anim_sessions_shown", sharedPreferences3.getInt("edlp_ftue_anim_sessions_shown", 0) + 1).putInt("edlp_ftue_anim_cooldown_remaining", com.facebook.appevents.j.S(-1, value)).apply();
                                in.swiggy.android.widget.primaryfilters.b.O = true;
                                List list = bVar2.F;
                                arrayList = new ArrayList();
                                i4 = 0;
                                for (Object obj4 : list) {
                                    i7 = i4 + 1;
                                    if (i4 >= 0) {
                                        kotlin.collections.a0.p();
                                        throw th;
                                    }
                                    if (iB1 <= i4 || i4 > iD1) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        arrayList.add(obj4);
                                    }
                                    i4 = i7;
                                }
                                arrayList2 = new ArrayList();
                                for (Object obj5 : arrayList) {
                                    if (obj5 instanceof in.swiggy.android.widget.primaryfilters.internal.c) {
                                        arrayList2.add(obj5);
                                    }
                                }
                                int size = arrayList2.size();
                                AnalyticsData analyticsData = bVar2.b;
                                int i10 = sharedPreferences3.getInt("edlp_ftue_anim_sessions_shown", 0);
                                value2 = iFeatureFlags.getValue("toing_edlp_ftue_anim_max_sessions");
                                if (value2 == null) {
                                    value2 = APIConstants.AUTH_OUTSIDE_PAYU;
                                }
                                int iS2 = com.facebook.appevents.j.S(-1, value2);
                                value3 = iFeatureFlags.getValue("toing_edlp_ftue_anim_cooldown_sessions");
                                if (value3 != null) {
                                    str3 = value3;
                                }
                                Map mapG = kotlin.collections.p0.g(new Pair("session_no", String.valueOf(i10)), new Pair("max_sessions", String.valueOf(iS2)), new Pair("cooldown_sessions", String.valueOf(com.facebook.appevents.j.S(-1, str3))), new Pair("badge_filter_count", String.valueOf(size)));
                                in.swiggy.android.analytics.interfaces.a aVar2 = bVar2.f76409c;
                                String screenName = analyticsData.getScreenName();
                                String value6 = analyticsData.getValue();
                                position = analyticsData.getPosition();
                                if (position != null) {
                                    iIntValue = position.intValue();
                                } else {
                                    iIntValue = 9999;
                                }
                                int i11 = iIntValue;
                                position2 = analyticsData.getPosition();
                                if (position2 != null || (strValueOf = String.valueOf(position2.intValue())) == null) {
                                    strValueOf = "-";
                                }
                                bVar2.f76409c.a(aVar2.s(screenName, "impression-edlp-ftue", value6, i11, strValueOf, mapG));
                                handler.removeCallbacksAndMessages(th);
                                i5 = 0;
                                for (Object obj6 : arrayList2) {
                                    i6 = i5 + 1;
                                    if (i5 >= 0) {
                                        kotlin.collections.a0.p();
                                        throw null;
                                    }
                                    handler.postDelayed(new in.swiggy.android.widget.multisizemxn.item.e((in.swiggy.android.widget.primaryfilters.internal.c) obj6, i9), ((long) i5) * 400);
                                    i5 = i6;
                                }
                                if (!arrayList2.isEmpty()) {
                                    handler.postDelayed(new in.swiggy.android.splashrevamped.helper.e(13, arrayList2, bVar2), (((long) (arrayList2.size() - 1)) * 400) + 2800);
                                }
                            }
                        }
                        z = true;
                        if (!z) {
                            function0.invoke();
                            value = iFeatureFlags.getValue("toing_edlp_ftue_anim_cooldown_sessions");
                            if (value == null) {
                                value = APIConstants.AUTH_OUTSIDE_PAYU;
                            }
                            sharedPreferences3.edit().putInt("edlp_ftue_anim_sessions_shown", sharedPreferences3.getInt("edlp_ftue_anim_sessions_shown", 0) + 1).putInt("edlp_ftue_anim_cooldown_remaining", com.facebook.appevents.j.S(-1, value)).apply();
                            in.swiggy.android.widget.primaryfilters.b.O = true;
                            List list2 = bVar2.F;
                            arrayList = new ArrayList();
                            i4 = 0;
                            while (r2.hasNext()) {
                                i7 = i4 + 1;
                                if (i4 >= 0) {
                                    kotlin.collections.a0.p();
                                    throw th;
                                }
                                if (iB1 <= i4) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    arrayList.add(obj4);
                                }
                                i4 = i7;
                            }
                            arrayList2 = new ArrayList();
                            while (r2.hasNext()) {
                                if (obj5 instanceof in.swiggy.android.widget.primaryfilters.internal.c) {
                                    arrayList2.add(obj5);
                                }
                            }
                            int size2 = arrayList2.size();
                            AnalyticsData analyticsData2 = bVar2.b;
                            int i12 = sharedPreferences3.getInt("edlp_ftue_anim_sessions_shown", 0);
                            value2 = iFeatureFlags.getValue("toing_edlp_ftue_anim_max_sessions");
                            if (value2 == null) {
                                value2 = APIConstants.AUTH_OUTSIDE_PAYU;
                            }
                            int iS3 = com.facebook.appevents.j.S(-1, value2);
                            value3 = iFeatureFlags.getValue("toing_edlp_ftue_anim_cooldown_sessions");
                            if (value3 != null) {
                                str3 = value3;
                            }
                            Map mapG2 = kotlin.collections.p0.g(new Pair("session_no", String.valueOf(i12)), new Pair("max_sessions", String.valueOf(iS3)), new Pair("cooldown_sessions", String.valueOf(com.facebook.appevents.j.S(-1, str3))), new Pair("badge_filter_count", String.valueOf(size2)));
                            in.swiggy.android.analytics.interfaces.a aVar3 = bVar2.f76409c;
                            String screenName2 = analyticsData2.getScreenName();
                            String value7 = analyticsData2.getValue();
                            position = analyticsData2.getPosition();
                            if (position != null) {
                                iIntValue = position.intValue();
                            } else {
                                iIntValue = 9999;
                            }
                            int i13 = iIntValue;
                            position2 = analyticsData2.getPosition();
                            if (position2 != null) {
                                strValueOf = "-";
                            } else {
                                strValueOf = "-";
                            }
                            bVar2.f76409c.a(aVar3.s(screenName2, "impression-edlp-ftue", value7, i13, strValueOf, mapG2));
                            handler.removeCallbacksAndMessages(th);
                            i5 = 0;
                            while (r2.hasNext()) {
                                i6 = i5 + 1;
                                if (i5 >= 0) {
                                    kotlin.collections.a0.p();
                                    throw null;
                                }
                                handler.postDelayed(new in.swiggy.android.widget.multisizemxn.item.e((in.swiggy.android.widget.primaryfilters.internal.c) obj6, i9), ((long) i5) * 400);
                                i5 = i6;
                            }
                            if (!arrayList2.isEmpty()) {
                                handler.postDelayed(new in.swiggy.android.splashrevamped.helper.e(13, arrayList2, bVar2), (((long) (arrayList2.size() - 1)) * 400) + 2800);
                            }
                        }
                    }
                }
                bVar2.N = true;
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rdg.compose.f.b((in.swiggy.android.widget.rdg.compose.kit.h) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 16:
                in.swiggy.android.widget.rdg.compose.kit.j jVar = (in.swiggy.android.widget.rdg.compose.kit.j) obj3;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    int i14 = 0;
                    for (Object obj7 : jVar.f76660g) {
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        i0Var4.g0(58017574, Integer.valueOf(i14));
                        in.swiggy.android.widget.rdg.compose.f.b((in.swiggy.android.widget.rdg.compose.kit.h) obj7, i0Var4, 0);
                        i0Var4.s(false);
                        i14 = i15;
                    }
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.menu.header.s.b((in.swiggy.android.widget.restaurant.address.compose.kit.a) obj3, nVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 18:
                in.swiggy.android.widget.restaurant.commons.k kVar = (in.swiggy.android.widget.restaurant.commons.k) obj3;
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj;
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) obj2;
                cVar.getClass();
                kVar2.getClass();
                int iN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_42dp);
                int iN2 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_42dp);
                Restaurant restaurant = kVar.f77207a;
                ObservableBoolean observableBoolean2 = kVar.y;
                ObservableBoolean observableBoolean3 = kVar.P;
                boolean z4 = kVar.f0;
                in.swiggy.android.mvvm.services.k kVar3 = kVar.f77210e;
                in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN2, restaurant.mImagePath, null, 56);
                String str4 = restaurant.externalRatingsImageUrl;
                kVar.t = (str4 == null || StringsKt.T(str4)) ? "" : in.swiggy.android.commons.utils.contextservice.c.l(cVar, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_24dp), 0, restaurant.externalRatingsImageUrl, null, 56);
                ObservableBoolean observableBoolean4 = kVar.x;
                String str5 = restaurant.externalRatingsImageUrl;
                observableBoolean4.f(!(str5 == null || StringsKt.T(str5)));
                kVar.u = new in.swiggy.android.widget.restaurant.commons.m(restaurant, cVar, kVar2);
                if (StringsKt.T(kVar.n) || z4) {
                    if (!StringsKt.T(kVar.n) || z4) {
                        fS = kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    } else {
                        int i16 = (observableBoolean3.b || observableBoolean2.b) ? in.swiggy.android.commonsui.ui.g.dimen_18dp : kVar.e() ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        fS = kVar3.s(i16);
                    }
                } else if (observableBoolean3.b) {
                    fS = kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_18dp);
                } else if (observableBoolean2.b || kVar.e()) {
                    SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
                    if (swiggyOneInfo != null) {
                        Integer badgeType = swiggyOneInfo.getBadgeType();
                        int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                        if (badgeType != null && badgeType.intValue() == badgeType2) {
                            fS = kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                        } else {
                            fS = kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_18dp);
                        }
                    } else {
                        fS = kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_18dp);
                    }
                } else {
                    fS = kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                }
                kVar.v = fS;
                kVar.Y = kVar.W ? kVar3.s(in.swiggy.android.dls.h.spacing_xxx_small) : kVar3.s(in.swiggy.android.dls.h.spacing_6);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.restaurant.highlights.compose.kit.e eVar = (in.swiggy.android.widget.restaurant.highlights.compose.kit.e) obj3;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    in.swiggy.android.nux.fragments.b.h(eVar, null, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.fragments.b.j((l2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 21:
                in.swiggy.android.widget.restaurant.highlights.compose.kit.f fVar2 = (in.swiggy.android.widget.restaurant.highlights.compose.kit.f) obj3;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    coil3.network.g.n(fVar2, null, i0Var6, 0);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                coil3.network.g.f((in.swiggy.android.widget.restaurant.highlights.compose.kit.d) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.p((in.swiggy.android.widget.searchsuggestion.itemnew.compose.h) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.n((in.swiggy.android.widget.searchsuggestion.itemnew.compose.e) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 25:
                int iIntValue8 = ((Integer) obj).intValue();
                int iIntValue9 = ((Integer) obj2).intValue();
                in.swiggy.android.widget_instamart_item.databinding.b0 b0Var = ((OrderTrackingStatusCardView) obj3).G;
                if (b0Var == null) {
                    return null;
                }
                SlaTextSwitcher slaTextSwitcher = (SlaTextSwitcher) b0Var.f79028e;
                Handler handler2 = new Handler(Looper.getMainLooper());
                List listN0 = CollectionsKt.n0(CollectionsKt.E0(new IntRange(iIntValue9, iIntValue8, 1)));
                if (!listN0.isEmpty()) {
                    handler2.post(new k1(new Ref$IntRef(), listN0, (TextSwitcher) slaTextSwitcher, handler2, slaTextSwitcher.getResources().getInteger(in.swiggy.dls.componentkit.h.dls_ck_sla_time_anim_dur_in), 4));
                }
                return Unit.f87273a;
            case 26:
                ((Integer) obj2).getClass();
                coil3.network.g.j((in.swiggy.dls.componentkit.orderitemcard.models.i) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.dls.im.componentkit.items.viewholder.f fVar3 = (in.swiggy.dls.im.componentkit.items.viewholder.f) obj3;
                String str6 = (String) obj;
                String str7 = (String) obj2;
                str6.getClass();
                str7.getClass();
                in.swiggy.dls.im.componentkit.items.e0 e0Var = fVar3.y;
                if (e0Var == null) {
                    defpackage.e.f("Video item is not bound");
                    return null;
                }
                kotlin.jvm.functions.c cVar2 = e0Var.f83817c;
                Context context = ((ConstraintLayout) fVar3.u.b).getContext();
                context.getClass();
                return (com.google.android.exoplayer2.source.j0) cVar2.invoke(context, str6, str7);
            case 28:
                in.swiggy.dls.im.componentkit.items.viewholder.g gVar2 = (in.swiggy.dls.im.componentkit.items.viewholder.g) obj3;
                String str8 = (String) obj;
                String str9 = (String) obj2;
                str8.getClass();
                str9.getClass();
                in.swiggy.dls.im.componentkit.items.e0 e0Var2 = gVar2.x;
                if (e0Var2 == null) {
                    defpackage.e.f("Video item is not bound");
                    return null;
                }
                kotlin.jvm.functions.c cVar3 = e0Var2.f83817c;
                Context context2 = ((FrameLayout) gVar2.u.f44995d).getContext();
                context2.getClass();
                return (com.google.android.exoplayer2.source.j0) cVar3.invoke(context2, str8, str9);
            default:
                ((Integer) obj2).getClass();
                com.bumptech.glide.f.a((in.swiggy.grouporder.states.t) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ j0(Object obj, int i2, int i3) {
        this.f72092a = i3;
        this.b = obj;
    }
}
