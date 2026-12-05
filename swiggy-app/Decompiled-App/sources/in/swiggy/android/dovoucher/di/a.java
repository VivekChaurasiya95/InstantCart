package in.swiggy.android.dovoucher.di;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.compose.foundation.lazy.grid.w;
import androidx.compose.foundation.text.contextmenu.provider.d;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.databinding.z;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.e0;
import androidx.work.g;
import androidx.work.multiprocess.p;
import androidx.work.t;
import androidx.work.u;
import com.facebook.appevents.c;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.android.flexbox.FlexboxLayout$LayoutParams;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import com.payu.threedsbase.enums.DeviceSeverity;
import com.wibmo.threeds2.sdk.cfg.Severity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.dls.bottomhalfcards.h;
import in.swiggy.android.dls.icon.compose.b;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.quantity.f;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.nux.login.LoginFragment;
import in.swiggy.android.services.ImRatingSubmitWorker;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.LayoutStyleType;
import in.swiggy.android.tejas.feature.edm.model.e;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.text.x;
import kotlin.time.DurationUnit;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f47387a;
    public static b b;

    public static final void A(float f2, int i2, TextView textView) {
        textView.getClass();
        m mVar = new m();
        mVar.c(f2);
        i iVar = new i(mVar.a());
        iVar.l(ColorStateList.valueOf(i2));
        textView.setBackground(iVar);
    }

    public static void B(Object obj, e eVar) {
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar2 = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ImRatingSubmitWorker.imRatingSubmit", kotlin.jvm.internal.m.t().c(eVar));
        g gVar = new g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        t tVar = new t(ImRatingSubmitWorker.class);
        tVar.f12388c.f12657e = gVar;
        tVar.f12388c.f12662j = eVar2;
        u uVar = (u) tVar.b();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.APPEND_OR_REPLACE;
        existingWorkPolicy.getClass();
        if (obj instanceof p) {
            ((p) obj).b("ImRatingSubmitWorker", existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c("ImRatingSubmitWorker", existingWorkPolicy, uVar);
        }
    }

    public static void C(Map map, Map map2, BusinessLine businessLine, int i2, int i3, int i4, GridItemOrdering gridItemOrdering, Function0 function0) {
        String strValueOf;
        String strValueOf2;
        ArrayList arrayList;
        map.getClass();
        businessLine.getClass();
        gridItemOrdering.getClass();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                map.putIfAbsent((String) entry.getKey(), (String) entry.getValue());
            }
        }
        GridItemOrdering gridItemOrdering2 = GridItemOrdering.COLUMN_WISE;
        if (gridItemOrdering == gridItemOrdering2) {
            strValueOf = String.valueOf(o(i2, i4));
        } else {
            int i5 = i2 + 1;
            try {
                if (i3 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i5 = (i2 % i3) + 1;
                strValueOf = String.valueOf(i5);
            } catch (Exception unused) {
            }
        }
        if (gridItemOrdering == gridItemOrdering2) {
            int i6 = i2 + 1;
            try {
                if (i4 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i6 = (i2 % i4) + 1;
                strValueOf2 = String.valueOf(i6);
            } catch (Exception unused2) {
            }
        } else {
            strValueOf2 = String.valueOf(o(i2, i3));
        }
        if (businessLine == BusinessLine.Instamart) {
            if (map.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) {
                map.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            }
            if (map.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) {
                map.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
            }
            if (map.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION)) {
                map.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
            }
            map.putAll(p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i2 + 1)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, strValueOf), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, strValueOf2)));
            if (function0 == null || (arrayList = (ArrayList) function0.invoke()) == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((HashMap) it.next()).remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
            }
            map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.utils.a.a().c(arrayList));
        }
    }

    public static final void a(in.swiggy.android.track.editreceiverdetails.handlers.a aVar, String str, String str2, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(668701129);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.g(str2) ? 256 : 128);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zE = c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
            boolean z = false;
            long j2 = a0.f7014j;
            if ((i3 & 14) == 4) {
                z = true;
            }
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.track.editreceiverdetails.ui.a(aVar, i4);
                i0Var.t0(objU);
            }
            h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, (Function0) objU, false, zE, androidx.compose.runtime.internal.g.d(-2095288635, new in.swiggy.address.v5.ui.common.b(8, str2, str, aVar), i0Var), i0Var, 100663680, 91);
            qVar2 = n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(aVar, str, str2, qVar2, i2, 21);
        }
    }

    public static final void b(in.swiggy.android.composer.feature.menustuboneoffer.a aVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(201093135);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                dVar.getClass();
                Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                Ref$FloatRef ref$FloatRef4 = new Ref$FloatRef();
                ref$FloatRef.f87426a = dVar.v0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ref$FloatRef2.f87426a = dVar.v0(24.0f);
                ref$FloatRef3.f87426a = dVar.v0(8.0f);
                ref$FloatRef4.f87426a = dVar.v0(20.0f);
                objU = new androidx.compose.foundation.shape.d(new androidx.compose.foundation.contextmenu.e(ref$FloatRef3, ref$FloatRef, ref$FloatRef2, ref$FloatRef4, 3));
                i0Var.t0(objU);
            }
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(664249028, new j0(11, (androidx.compose.foundation.shape.d) objU, aVar), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(aVar, i2, 19);
        }
    }

    public static ArrayList c(ArrayList arrayList) {
        DeviceSeverity deviceSeverity;
        arrayList.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.wibmo.threeds2.sdk.cfg.b bVar = (com.wibmo.threeds2.sdk.cfg.b) it.next();
            String str = bVar.f27215a;
            String str2 = bVar.b;
            Severity severity = bVar.f27216c;
            severity.getClass();
            int i2 = com.payu.threeDS2.utils.a.f25249a[severity.ordinal()];
            if (i2 == 1) {
                deviceSeverity = DeviceSeverity.LOW;
            } else if (i2 == 2) {
                deviceSeverity = DeviceSeverity.MEDIUM;
            } else {
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                deviceSeverity = DeviceSeverity.HIGH;
            }
            arrayList2.add(new com.payu.threedsbase.data.d(str, str2, deviceSeverity));
        }
        return arrayList2;
    }

    public static final void d(ArrayList arrayList) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h0 h0Var = (h0) it.next();
            if (setNewSetFromMap.add(h0Var)) {
                h0Var.v.invoke();
            }
        }
    }

    public static int e(int i2, int i3, int i4) {
        int i5 = i3 & ((i2 >>> i4) ^ i2);
        return i2 ^ (i5 ^ (i5 << i4));
    }

    public static long f(int i2, long j2, long j3) {
        long j4 = j3 & ((j2 >>> i2) ^ j2);
        return (j4 ^ (j4 << i2)) ^ j2;
    }

    public static void g(j jVar) {
        if (jVar != null) {
            try {
                jVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public static f h(InstamartProduct instamartProduct, List list, boolean z, ItemType itemType) {
        instamartProduct.getClass();
        list.getClass();
        itemType.getClass();
        Variation variation = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
        Iterator it = list.iterator();
        in.swiggy.android.imCart.data.l lVar = null;
        int i2 = 0;
        while (true) {
            boolean zE = true;
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.imCart.data.l lVar2 = (in.swiggy.android.imCart.data.l) it.next();
            if (!z) {
                zE = Intrinsics.e(lVar2.f52273a, instamartProduct.getProductId());
            } else if (variation == null || (!Intrinsics.e(lVar2.f52274c.getItemId(), variation.getItemId()) && !Intrinsics.e(lVar2.f52274c.getSpinId(), variation.getSpinId()))) {
                zE = false;
            }
            if (zE && x(lVar2, itemType)) {
                if (lVar == null) {
                    lVar = lVar2;
                }
                i2++;
            }
        }
        if (i2 == 0) {
            return in.swiggy.android.imCart.quantity.c.f52441a;
        }
        if (!z && i2 != 1) {
            return new in.swiggy.android.imCart.quantity.e(null);
        }
        if (lVar != null) {
            return new in.swiggy.android.imCart.quantity.b(lVar);
        }
        defpackage.e.f("Required value was null.");
        return null;
    }

    public static final int i(float f2, Context context) {
        return (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    public static final String j(long j2) {
        return String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 60000), Long.valueOf((j2 / 1000) % 60)}, 2));
    }

    public static String k(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i2 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) CLConstants.SALT_DELIMETER);
            }
        }
        return sb.toString();
    }

    public static int l(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    public static int m(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    public static final MotionEvent n(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        return (MotionEvent) jVar.f4174c;
    }

    public static int o(int i2, int i3) {
        try {
            if (i3 > 0) {
                return ((int) Math.floor(((double) i2) / ((double) i3))) + 1;
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Exception unused) {
            return -999;
        }
    }

    public static final long p(long j2) {
        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
        Calendar calendar2 = Calendar.getInstance(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
        if (j2 < 1000000000000L) {
            j2 *= 1000;
        }
        calendar2.setTimeInMillis(j2);
        if (calendar2.after(calendar)) {
            return com.google.android.play.core.appupdate.b.K0(calendar2.getTimeInMillis() - calendar.getTimeInMillis(), DurationUnit.MILLISECONDS);
        }
        kotlin.time.f.b.getClass();
        return 0L;
    }

    public static final in.swiggy.android.commonsui.model.e q(View view) {
        view.getClass();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new in.swiggy.android.commonsui.model.e(iArr[0], iArr[1], view.getWidth(), view.getHeight());
    }

    public static final int r(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(2097152)) {
            com.google.gson.internal.c.t("MotionEvent must be a touch navigation source");
            return 0;
        }
        InputDevice device = motionEvent.getDevice();
        if (device != null) {
            InputDevice.MotionRange motionRange = device.getMotionRange(0);
            InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
            if (motionRange == null || motionRange2 != null) {
                if (motionRange2 != null && motionRange == null) {
                    return 2;
                }
                if (motionRange != null && motionRange2 != null) {
                    float range = motionRange.getRange();
                    float range2 = motionRange2.getRange();
                    if (range <= range2 || (range2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && range / range2 < 5.0f)) {
                        if (range2 > range && (range == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || range2 / range >= 5.0f)) {
                            return 2;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public static final void s(FrameLayout frameLayout, boolean z, int i2) {
        frameLayout.getClass();
        Object tag = frameLayout.getTag(in.swiggy.android.commonsui.ui.n.add_item);
        if ((tag == null || !(tag instanceof StyledPlayerView)) && z) {
            z zVarD = androidx.databinding.h.d(LayoutInflater.from(frameLayout.getContext()), in.swiggy.android.widget.commons.g.player_view, frameLayout, false, null);
            zVarD.getClass();
            in.swiggy.android.widget.commons.databinding.g gVar = (in.swiggy.android.widget.commons.databinding.g) zVarD;
            StyledPlayerView styledPlayerView = gVar.w;
            View view = gVar.w;
            styledPlayerView.setResizeMode(i2);
            frameLayout.setTag(in.swiggy.android.commonsui.ui.n.add_item, view);
            if (frameLayout.getChildCount() == 0) {
                frameLayout.addView(view);
            }
        }
    }

    public static final boolean t(long j2) {
        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
        Calendar calendar2 = Calendar.getInstance(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
        if (j2 < 1000000000000L) {
            j2 *= 1000;
        }
        calendar2.setTimeInMillis(j2);
        return calendar2.after(calendar);
    }

    public static boolean u(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar) {
        iFeatureFlags.getClass();
        aVar.getClass();
        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            return false;
        }
        String value = iFeatureFlags.getValue("lpg_app");
        if (value == null) {
            value = "old";
        }
        return value.equals("new");
    }

    public static final boolean v(View view) {
        view.getClass();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return view.getResources().getDisplayMetrics().heightPixels > view.getMeasuredHeight() + iArr[1];
    }

    public static LoginFragment w(String str, String str2) {
        LoginFragment loginFragment = new LoginFragment();
        loginFragment.setArguments(com.facebook.appevents.cloudbridge.c.g(new Pair("LoginControllerViewModellaunchScenario", str), new Pair("comingFrom", str2)));
        return loginFragment;
    }

    public static boolean x(in.swiggy.android.imCart.data.l lVar, ItemType itemType) {
        lVar.getClass();
        Variation variation = lVar.f52274c;
        itemType.getClass();
        int i2 = in.swiggy.android.imCart.quantity.g.f52444a[itemType.ordinal()];
        if (i2 == 1) {
            return x.x(variation.getSpinId(), "BXGY_", false);
        }
        if (i2 == 2) {
            return x.x(variation.getItemId(), "SLASHED_", false);
        }
        if (i2 == 3) {
            return (x.x(variation.getSpinId(), "BXGY_", false) || x.x(variation.getItemId(), "SLASHED_", false)) ? false : true;
        }
        androidx.work.impl.model.p.j();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01fa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r11v15, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r15v1, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, in.swiggy.dls.componentkit.slot.BadgeSlotView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.util.AttributeSet, in.swiggy.android.commonsui.view.fonts.DlsFont, in.swiggy.android.commonsui.view.fonts.DlsFontV2, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7, types: [in.swiggy.android.dls.textview.TextStyleV2] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [in.swiggy.android.dls.textview.TextStyle] */
    /* JADX WARN: Type inference failed for: r5v16, types: [in.swiggy.android.commonsui.view.fonts.DlsFont] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v3 */
    public static final void y(BadgeSlotView badgeSlotView, ArrayList arrayList, in.swiggy.android.tejas.commons.model.a aVar, in.swiggy.android.tejas.commons.oldapi.models.menu.c cVar) {
        ?? r8;
        ?? r17;
        ?? L;
        ViewGroup.LayoutParams layoutParams;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        LabelFont font2;
        DlsFont dlsFontZ;
        ?? r11;
        ViewGroup.LayoutParams layoutParams2;
        View view;
        badgeSlotView.getClass();
        badgeSlotView.removeAllViews();
        if (arrayList.isEmpty()) {
            badgeSlotView.setVisibility(8);
            return;
        }
        badgeSlotView.setBaselineAligned(false);
        ?? r2 = 0;
        int i2 = 1;
        boolean z = (cVar != null ? cVar.a() : null) == LayoutStyleType.LAYOUT_STYLE_TYPE_FLEX;
        int i3 = 2;
        if (z) {
            Context context = badgeSlotView.getContext();
            com.google.android.flexbox.e eVar = new com.google.android.flexbox.e(context, null, 0);
            eVar.f19993f = -1;
            eVar.o = new com.google.android.flexbox.d(eVar);
            eVar.p = new ArrayList();
            eVar.q = new w();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, com.google.android.flexbox.j.FlexboxLayout, 0, 0);
            eVar.f19989a = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_flexDirection, 0);
            eVar.b = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_flexWrap, 0);
            eVar.f19990c = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_justifyContent, 0);
            eVar.f19991d = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_alignItems, 0);
            eVar.f19992e = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_alignContent, 0);
            eVar.f19993f = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_maxLine, -1);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(com.google.android.flexbox.j.FlexboxLayout_dividerDrawable);
            if (drawable != null) {
                eVar.setDividerDrawableHorizontal(drawable);
                eVar.setDividerDrawableVertical(drawable);
            }
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(com.google.android.flexbox.j.FlexboxLayout_dividerDrawableHorizontal);
            if (drawable2 != null) {
                eVar.setDividerDrawableHorizontal(drawable2);
            }
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(com.google.android.flexbox.j.FlexboxLayout_dividerDrawableVertical);
            if (drawable3 != null) {
                eVar.setDividerDrawableVertical(drawable3);
            }
            int i4 = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_showDivider, 0);
            if (i4 != 0) {
                eVar.f19997j = i4;
                eVar.f19996i = i4;
            }
            int i5 = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_showDividerVertical, 0);
            if (i5 != 0) {
                eVar.f19997j = i5;
            }
            int i6 = typedArrayObtainStyledAttributes.getInt(com.google.android.flexbox.j.FlexboxLayout_showDividerHorizontal, 0);
            if (i6 != 0) {
                eVar.f19996i = i6;
            }
            typedArrayObtainStyledAttributes.recycle();
            eVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            eVar.setFlexDirection(0);
            eVar.setFlexWrap(1);
            eVar.setJustifyContent(0);
            eVar.setAlignItems(2);
            eVar.setAlignContent(0);
            badgeSlotView.addView(eVar);
            r8 = eVar;
        } else {
            r8 = badgeSlotView;
        }
        int i7 = 0;
        for (Object obj : arrayList) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                ?? r18 = r2;
                kotlin.collections.a0.p();
                throw r18;
            }
            View view2 = (View) obj;
            r8.addView(view2);
            if (z) {
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                ?? r12 = layoutParams3 instanceof FlexboxLayout$LayoutParams ? (FlexboxLayout$LayoutParams) layoutParams3 : r2;
                if (r12 != 0) {
                    Context context2 = badgeSlotView.getContext();
                    context2.getClass();
                    ((ViewGroup.MarginLayoutParams) r12).topMargin = i(4.0f, context2);
                }
            }
            if (i7 >= arrayList.size() - i2 || aVar == null) {
                r17 = r2;
            } else {
                Context context3 = badgeSlotView.getContext();
                context3.getClass();
                int i9 = in.swiggy.android.widgetitem.dishfirst.a.f79427a[aVar.c().ordinal()];
                if (i9 != i2) {
                    if (i9 != i3) {
                        View view3 = new View(context3);
                        view3.setLayoutParams(z ? new FlexboxLayout$LayoutParams(-2, -2) : new LinearLayout.LayoutParams(-2, -2));
                        view = view3;
                    } else {
                        View space = new Space(context3);
                        Padding paddingA = aVar.a();
                        int i10 = paddingA != null ? i(paddingA.getRight() + paddingA.getLeft(), context3) : 0;
                        if (z) {
                            if (i10 <= 0) {
                                i10 = -2;
                            }
                            FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = new FlexboxLayout$LayoutParams(i10, -2);
                            flexboxLayout$LayoutParams.f19954c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            layoutParams2 = flexboxLayout$LayoutParams;
                        } else {
                            if (i10 <= 0) {
                                i10 = -2;
                            }
                            layoutParams2 = new LinearLayout.LayoutParams(i10, -2);
                        }
                        space.setLayoutParams(layoutParams2);
                        view = space;
                    }
                    r17 = r2;
                    r11 = view;
                } else {
                    int dimensionPixelSize = context3.getResources().getDimensionPixelSize(in.swiggy.android.widgetitem.dishfirst.w.dish_first_widget_badge_row_height);
                    ?? dlsTextView = new DlsTextView(context3, r2, i3, r2);
                    dlsTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, dimensionPixelSize, 17));
                    dlsTextView.setGravity(17);
                    TextInfoV2 textInfoV2B = aVar.b();
                    ?? title = textInfoV2B != null ? textInfoV2B.getTitle() : r2;
                    if (title == 0) {
                        title = "";
                    }
                    dlsTextView.setText(title);
                    ?? color = textInfoV2B != null ? textInfoV2B.getColor() : r2;
                    if (color == 0 || color.length() == 0) {
                        dlsTextView.setTextColor(in.swiggy.android.dlsutils.e.c(r2, "text_color_high_emphasis"));
                    } else {
                        dlsTextView.setTextColor(in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis"));
                    }
                    if (textInfoV2B == null || (font2 = textInfoV2B.getFont()) == null || (dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font2, r2)) == null) {
                        L = r2;
                    } else {
                        ?? r5 = dlsFontZ;
                        if (dlsFontZ == DlsFont.NOT_FOUND) {
                            r5 = r2;
                        }
                        if (r5 != 0) {
                            L = in.swiggy.android.widget.clustercard.di.a.L(r5);
                        } else {
                            L = r2;
                        }
                    }
                    ?? L0 = L == 0 ? (textInfoV2B == null || (font = textInfoV2B.getFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, r2)) == null) ? r2 : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0) : c.I0(L);
                    if (L0 != 0) {
                        dlsTextView.setTextStyleV2(L0);
                    }
                    dlsTextView.setIncludeFontPadding(false);
                    Padding paddingA2 = aVar.a();
                    if (paddingA2 != null) {
                        dlsTextView.setPadding(i(paddingA2.getLeft(), context3), i(paddingA2.getTop(), context3), i(paddingA2.getRight(), context3), i(paddingA2.getBottom(), context3));
                    }
                    ?? frameLayout = new FrameLayout(context3);
                    if (z) {
                        FlexboxLayout$LayoutParams flexboxLayout$LayoutParams2 = new FlexboxLayout$LayoutParams(-2, -1);
                        flexboxLayout$LayoutParams2.f19954c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        layoutParams = flexboxLayout$LayoutParams2;
                    } else {
                        layoutParams = new LinearLayout.LayoutParams(-2, -1);
                    }
                    frameLayout.setLayoutParams(layoutParams);
                    frameLayout.addView(dlsTextView);
                    r11 = frameLayout;
                    r17 = r2;
                }
                r8.addView(r11);
                if (z) {
                    ViewGroup.LayoutParams layoutParams4 = r11.getLayoutParams();
                    ?? r3 = layoutParams4 instanceof FlexboxLayout$LayoutParams ? (FlexboxLayout$LayoutParams) layoutParams4 : r17;
                    if (r3 != 0) {
                        Context context4 = badgeSlotView.getContext();
                        context4.getClass();
                        ((ViewGroup.MarginLayoutParams) r3).topMargin = i(4.0f, context4);
                    }
                }
            }
            i7 = i8;
            r2 = r17;
            i3 = 2;
            i2 = 1;
        }
        badgeSlotView.setVisibility(0);
    }

    public static final void z(in.swiggy.android.widget.commons.helpers.a aVar, String str, StyledPlayerView styledPlayerView, int i2, int i3, SharedPreferences sharedPreferences) {
        Object obj;
        v0 v0Var;
        Context context = styledPlayerView.getContext();
        context.getClass();
        String strS = in.swiggy.android.commons.utils.imageutil.g.s(str, context, i3, i2, false, null, false, 112);
        r rVar = aVar.f69579a;
        x0 x0VarI = rVar.i();
        if (x0VarI == null || (v0Var = x0VarI.b) == null || (obj = v0Var.f19776f) == null) {
            obj = "";
        }
        styledPlayerView.setPlayer(null);
        styledPlayerView.setPlayer(rVar);
        if (obj.equals(str)) {
            return;
        }
        aVar.b = strS;
        Context applicationContext = styledPlayerView.getContext().getApplicationContext();
        applicationContext.getClass();
        aVar.b(applicationContext, sharedPreferences);
        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
        Context context2 = styledPlayerView.getContext();
        context2.getClass();
        rVar.k(new o(videoPlayerUtil.providesMediaSource(context2, sharedPreferences, strS, str)));
        rVar.b();
    }
}
