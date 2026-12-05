package in.swiggy.android.notificationkit.processors;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.q;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.w1;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.appevents.internal.e;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.address.v5.ui.map.j;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsFeature.d;
import in.swiggy.android.commonsFeature.views.CommonCroutonView;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.android.composer.common.DottedDividerShape;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.discovery.usecases.k1;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.p;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.tooltip.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.view.filtergroup.FilterGroup;
import in.swiggy.android.view.filtergroup.u;
import in.swiggy.android.view.l;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4MediaType;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.t;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okio.e0;
import okio.o;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f60402a;

    public static final int A(String str) {
        if (str.charAt(0) != '#') {
            c.t("Unknown color");
            return 0;
        }
        long j2 = Long.parseLong(str.substring(1), CharsKt.checkRadix(16));
        if (str.length() == 7) {
            j2 |= 4278190080L;
        } else if (str.length() != 9) {
            c.t("Unknown color");
            return 0;
        }
        return (int) j2;
    }

    public static final long B(String str) {
        str.getClass();
        try {
            return i0.b(A(str));
        } catch (Exception unused) {
            int i2 = a0.f7016l;
            return a0.b;
        }
    }

    public static final ArrayList C(List list) {
        long jB;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            try {
                jB = i0.b(A((String) it.next()));
            } catch (Exception unused) {
                jB = a0.b;
            }
            arrayList.add(new a0(jB));
        }
        return arrayList;
    }

    public static final k1 D(SplitPageOverlayFragment splitPageOverlayFragment) {
        splitPageOverlayFragment.getClass();
        return ((h) splitPageOverlayFragment.u1()).U3();
    }

    public static void E(in.swiggy.android.analytics.newrelic.b bVar, String str, DealCartData dealCartData) {
        List<CartItem> items;
        CartItem cartItem;
        String itemId;
        String restaurantId = dealCartData.getRestaurantId();
        if (StringsKt.T(restaurantId) || (items = dealCartData.getItems()) == null || (cartItem = (CartItem) CollectionsKt.firstOrNull(items)) == null || (itemId = cartItem.getItemId()) == null) {
            return;
        }
        String strConcat = restaurantId.concat("-");
        if (x.x(itemId, strConcat, false)) {
            return;
        }
        String strJ0 = StringsKt.j0(itemId, strConcat, "");
        if (StringsKt.T(strJ0)) {
            strJ0 = StringsKt.l0(itemId, "-", "");
        }
        bVar.a("dineout_deal_cart_rx_deal_mismatch", p0.i(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, restaurantId), new Pair("offerId", strJ0), new Pair("itemId", itemId), new Pair("mismatchReason", "ITEM_ID_RESTAURANT_PREFIX_MISMATCH"), new Pair("source", str)));
    }

    public static final void F(AlertDialog alertDialog) {
        Context context = alertDialog.getContext();
        context.getClass();
        Activity activityQ = e.q(context);
        if (activityQ == null || !(activityQ.isFinishing() || activityQ.isDestroyed())) {
            try {
                if (alertDialog.isShowing()) {
                    return;
                }
                alertDialog.show();
            } catch (WindowManager.BadTokenException unused) {
                if (alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
            } catch (IllegalStateException unused2) {
                if (alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
            }
        }
    }

    public static final void G(FilterGroup filterGroup, ObservableArrayList observableArrayList, String str, FilterUiType filterUiType, Boolean bool) {
        filterGroup.getClass();
        if (observableArrayList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : observableArrayList) {
                if (obj instanceof u) {
                    arrayList.add(obj);
                }
            }
            if (filterUiType == null) {
                filterUiType = FilterUiType.Old;
            }
            filterGroup.l(arrayList, str, filterUiType, bool.booleanValue());
        }
    }

    public static final void H(in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar, in.swiggy.android.contextualtriggerkit.models.a aVar, boolean z) {
        in.swiggy.android.overlay.handler.b bVar = cVar.f41762c;
        if (!bVar.e()) {
            cVar.p(aVar, z);
            return;
        }
        OverlayType overlayType = OverlayType.MAGIC_CART_OVERLAY;
        bVar.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(bVar.c(overlayType), z.c(1), overlayType, (Function0) new j(cVar, aVar, z, 3), (Function0) new in.swiggy.android.discovery.pageviewmodels.a(cVar, 0), false, (String) null, 224)), false);
    }

    public static final l I(l lVar, View view, String str, int i2) {
        view.getClass();
        str.getClass();
        if (lVar != null) {
            if (lVar.t == str.hashCode() && lVar.e()) {
                return lVar;
            }
            if (lVar.e()) {
                lVar.b(3);
            }
        }
        ViewGroup viewGroupK = l.k(view);
        View viewInflate = LayoutInflater.from(viewGroupK.getContext()).inflate(d.swiggy_snackbar, viewGroupK, false);
        l lVar2 = new l(viewGroupK, viewInflate, new coil.request.u(viewInflate), Boolean.FALSE);
        lVar2.f22419e = i2;
        CommonCroutonView commonCroutonView = lVar2.u;
        if (commonCroutonView != null) {
            commonCroutonView.setText(str);
        }
        lVar2.t = str.hashCode() + lVar2.t;
        lVar2.h();
        return lVar2;
    }

    public static final int J(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.getClass();
        try {
            parcelObtain.writeBundle(bundle);
            return parcelObtain.dataSize();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static final in.swiggy.android.utils.toolargetool.c K(Bundle bundle) {
        String name;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = new Bundle(bundle);
        try {
            int iJ = J(bundle);
            for (String str : bundle2.keySet()) {
                bundle.remove(str);
                int iJ2 = J(bundle);
                int i2 = iJ - iJ2;
                if (str == null) {
                    str = "";
                }
                arrayList.add(new in.swiggy.android.utils.toolargetool.c(str, i2, EmptyList.f87280a));
                iJ = iJ2;
            }
        } catch (Exception e2) {
            if (in.swiggy.android.utils.toolargetool.d.class.isAnonymousClass()) {
                name = in.swiggy.android.utils.toolargetool.d.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = in.swiggy.android.utils.toolargetool.d.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        } finally {
            bundle.putAll(bundle2);
        }
        return new in.swiggy.android.utils.toolargetool.c(androidx.camera.camera2.internal.l.i(System.identityHashCode(bundle), "Bundle"), J(bundle), arrayList);
    }

    public static void L(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[0]) & 4294967295L;
        int i2 = 8;
        int i3 = 0;
        int i4 = 3;
        while (true) {
            int i5 = i4 - 1;
            long j3 = ((long) iArr[i4]) & 4294967295L;
            long j4 = j3 * j3;
            iArr2[i2 - 1] = (i3 << 31) | ((int) (j4 >>> 33));
            i2 -= 2;
            iArr2[i2] = (int) (j4 >>> 1);
            i3 = (int) j4;
            if (i5 <= 0) {
                long j5 = j2 * j2;
                long j6 = (j5 >>> 33) | (((long) (i3 << 31)) & 4294967295L);
                iArr2[0] = (int) j5;
                int i6 = ((int) (j5 >>> 32)) & 1;
                long j7 = ((long) iArr[1]) & 4294967295L;
                long j8 = ((long) iArr2[2]) & 4294967295L;
                long j9 = (j7 * j2) + j6;
                int i7 = (int) j9;
                iArr2[1] = i6 | (i7 << 1);
                int i8 = i7 >>> 31;
                long j10 = ((long) iArr[2]) & 4294967295L;
                long j11 = ((long) iArr2[3]) & 4294967295L;
                long j12 = ((long) iArr2[4]) & 4294967295L;
                long j13 = (j10 * j2) + j8 + (j9 >>> 32);
                int i9 = (int) j13;
                iArr2[2] = i8 | (i9 << 1);
                long jB = j4.b(j10, j7, j13 >>> 32, j11);
                long j14 = j12 + (jB >>> 32);
                long j15 = ((long) iArr[3]) & 4294967295L;
                long j16 = (((long) iArr2[5]) & 4294967295L) + (j14 >>> 32);
                long j17 = (((long) iArr2[6]) & 4294967295L) + (j16 >>> 32);
                long j18 = (j2 * j15) + (jB & 4294967295L);
                int i10 = (int) j18;
                iArr2[3] = (i9 >>> 31) | (i10 << 1);
                long jB2 = j4.b(j15, j7, j18 >>> 32, j14 & 4294967295L);
                long jB3 = j4.b(j15, j10, jB2 >>> 32, j16 & 4294967295L);
                long j19 = j17 + (jB3 >>> 32);
                int i11 = (int) jB2;
                iArr2[4] = (i10 >>> 31) | (i11 << 1);
                int i12 = i11 >>> 31;
                int i13 = (int) (jB3 & 4294967295L);
                iArr2[5] = i12 | (i13 << 1);
                int i14 = i13 >>> 31;
                int i15 = (int) j19;
                iArr2[6] = i14 | (i15 << 1);
                iArr2[7] = (i15 >>> 31) | ((iArr2[7] + ((int) (j19 >>> 32))) << 1);
                return;
            }
            i4 = i5;
        }
    }

    public static int M(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j2 >> 32);
        iArr3[1] = (int) j3;
        long j4 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j3 >> 32);
        iArr3[2] = (int) j4;
        long j5 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j4 >> 32);
        iArr3[3] = (int) j5;
        return (int) (j5 >> 32);
    }

    public static final String N(float f2) {
        if (Float.isNaN(f2)) {
            return "NaN";
        }
        if (Float.isInfinite(f2)) {
            return f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f3 = f2 * fPow;
        int i2 = (int) f3;
        if (f3 - i2 >= 0.5f) {
            i2++;
        }
        float f4 = i2 / fPow;
        return iMax > 0 ? String.valueOf(f4) : String.valueOf((int) f4);
    }

    public static final y O(in.swiggy.android.dlsutils.state.a aVar) {
        aVar.getClass();
        return new y(aVar.f45343e, aVar.f45344f, aVar.f45345g, aVar.f45346h, aVar.f45341c, aVar.f45347i, aVar.f45348j, aVar.f45340a, aVar.b, aVar.f45349k, aVar.f45350l, aVar.f45342d);
    }

    public static final t P(t tVar, in.swiggy.android.widget.grid.open.item.v4.compose.factory.b bVar) {
        String str;
        in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar;
        tVar.getClass();
        if (!tVar.f72692c || (str = tVar.f72696g) == null) {
            return tVar;
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        return (str == null || tVar.f72693d != OpenItemV4MediaType.VIDEO_THUMBNAIL || tVar.f72697h == (yVar = (in.swiggy.android.widget.grid.open.item.v4.compose.factory.y) bVar.invoke(tVar.f72695f, str))) ? tVar : t.a(tVar, null, yVar, 127);
    }

    public static double Q(double d2, double d3, double d4) {
        if (d2 >= d3 && d2 < d4) {
            return d2;
        }
        double d5 = d4 - d3;
        return ((((d2 - d3) % d5) + d5) % d5) + d3;
    }

    public static final void a(q qVar, androidx.compose.ui.c cVar, final q qVar2, final i iVar, final boolean z, ThemeColorMode themeColorMode, final f fVar, m mVar, final int i2, final int i3) {
        q qVar3;
        int i4;
        final androidx.compose.ui.c cVar2;
        final ThemeColorMode themeColorMode2;
        final q qVar4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-53140545);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            qVar3 = qVar;
        } else if ((i2 & 6) == 0) {
            qVar3 = qVar;
            i4 = (i0Var.g(qVar3) ? 4 : 2) | i2;
        } else {
            qVar3 = qVar;
            i4 = i2;
        }
        int i6 = i4 | 48;
        if ((i2 & 384) == 0) {
            i6 |= i0Var.g(qVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i6 |= i0Var.g(iVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= i0Var.h(z) ? 16384 : 8192;
        }
        int i7 = i3 & 32;
        int i8 = 196608;
        if (i7 != 0) {
            i6 |= i8;
        } else if ((196608 & i2) == 0) {
            i8 = i0Var.e(themeColorMode == null ? -1 : themeColorMode.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
            i6 |= i8;
        }
        if ((1572864 & i2) == 0) {
            i6 |= i0Var.i(fVar) ? 1048576 : 524288;
        }
        if ((599187 & i6) == 599186 && i0Var.I()) {
            i0Var.c0();
            themeColorMode2 = themeColorMode;
            qVar4 = qVar3;
            cVar2 = cVar;
        } else {
            n nVar = n.b;
            if (i5 != 0) {
                qVar3 = nVar;
            }
            g gVar = androidx.compose.ui.b.f6879a;
            ThemeColorMode themeColorMode3 = i7 != 0 ? ThemeColorMode.Dark : themeColorMode;
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            i0Var.s(false);
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar3);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            q qVar5 = qVar3;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(5004770);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(3, h1Var);
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            fVar.invoke(androidx.compose.foundation.layout.w.f3660a, j1.b(nVar, (Function1) objU2), i0Var, Integer.valueOf(((i6 >> 12) & 896) | 54));
            i0Var.j0(944419683);
            if (z && ((c0) h1Var.getValue()) != null && iVar != null) {
                e.e(themeColorMode3, androidx.compose.runtime.internal.g.d(475456489, new in.swiggy.android.dls.compose.tooltip.b(qVar2, iVar, h1Var, 0), i0Var), i0Var, ((i6 >> 15) & 14) | 48);
            }
            i0Var.s(false);
            i0Var.s(true);
            cVar2 = gVar;
            themeColorMode2 = themeColorMode3;
            qVar4 = qVar5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.tooltip.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    in.swiggy.android.notificationkit.processors.b.a(qVar4, cVar2, qVar2, iVar, z, themeColorMode2, fVar, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(q qVar, long j2, DottedDividerShape dottedDividerShape, m mVar, int i2) {
        long j3;
        DottedDividerShape dottedDividerShape2;
        long jN;
        DottedDividerShape dottedDividerShape3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2066118297);
        int i3 = i2 | in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_VALIDATION_FAILURE;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.e0();
            int i4 = i2 & 1;
            n nVar = n.b;
            if (i4 == 0 || i0Var.F()) {
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.default_dotted_divider_view_dot_color);
                dottedDividerShape3 = DottedDividerShape.SQUARE;
                qVar = nVar;
            } else {
                i0Var.c0();
                jN = j2;
                dottedDividerShape3 = dottedDividerShape;
            }
            i0Var.t();
            q qVarE = n2.e(qVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.m mVar2 = new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{1.0f, 10.0f}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            q qVarG = n2.g(n2.e(nVar, 1.0f), 1.0f);
            boolean zF = i0Var.f(jN) | i0Var.i(mVar2);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                com.swiggy.android.dw.renderer.compose.view.w wVar = new com.swiggy.android.dw.renderer.compose.view.w(dottedDividerShape3, jN, mVar2, 2);
                i0Var.t0(wVar);
                objU = wVar;
            }
            f2.c(qVarG, (Function1) objU, i0Var, 6);
            i0Var.s(true);
            dottedDividerShape2 = dottedDividerShape3;
            j3 = jN;
        } else {
            i0Var.c0();
            j3 = j2;
            dottedDividerShape2 = dottedDividerShape;
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.b(qVar2, j3, dottedDividerShape2, i2);
        }
    }

    public static final void c(q qVar, boolean z, boolean z2, String str, m mVar, int i2) {
        int i3;
        String str2;
        androidx.compose.runtime.i0 i0Var;
        float f2;
        str.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1996414827);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            str2 = str;
            i3 |= i0Var2.g(str2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            str2 = str;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z3 = (i3 & 112) == 32;
            Object objU = i0Var2.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                if (z && z2) {
                    f2 = 22.0f;
                } else {
                    f2 = z2 ? 11.0f : 24.0f;
                }
                objU = new androidx.compose.ui.unit.g(f2);
                i0Var2.t0(objU);
            }
            float f3 = ((androidx.compose.ui.unit.g) objU).f8729a;
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(n.b, 2.0f, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 4), 0, null, 0, false, null, false, null, null, null, i0Var2, ((i3 >> 9) & 14) | 432, 0, 8176);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.header.a(qVar, z, z2, str, i2, 0);
        }
    }

    public static coil3.decode.m d(e0 e0Var, o oVar, String str, coil3.disk.g gVar, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            gVar = null;
        }
        return new coil3.decode.m(e0Var, oVar, str, gVar);
    }

    public static final void e(Function0 function0, Function0 function1, y2 y2Var, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        int i3;
        androidx.compose.runtime.i0 i0Var2;
        in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
        y2Var.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(1772233956);
        int i4 = i2 | (i0Var3.i(function0) ? 2048 : 1024) | (i0Var3.i(function1) ? 16384 : 8192) | (i0Var3.g(y2Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var3.Z(i4 & 1, (599187 & i4) != 599186)) {
            n nVar = n.b;
            q qVarK = androidx.compose.foundation.layout.k.k(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3590f, androidx.compose.ui.b.f6887j, i0Var3, 6);
            int iHashCode = Long.hashCode(i0Var3.T);
            k kVarM = i0Var3.m();
            q qVarD = androidx.compose.ui.j.d(i0Var3, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function2);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            p pVar = new p(1.0f, null);
            Object value = y2Var.getValue();
            in.swiggy.android.dls.compose.superbutton.d dVar = in.swiggy.android.dls.compose.superbutton.d.f44487a;
            Intrinsics.e(value, dVar);
            i0Var3.j0(1720782393);
            i0Var3.s(false);
            in.swiggy.android.dls.compose.superbutton.f fVar = (in.swiggy.android.dls.compose.superbutton.f) y2Var.getValue();
            if (fVar == null) {
                fVar = dVar;
            }
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            boolean z = (i4 & 7168) == 2048;
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                i3 = 1;
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(i3, function0);
                i0Var3.t0(objU);
            } else {
                i3 = 1;
            }
            in.swiggy.android.dls.compose.superbutton.k kVar = in.swiggy.android.dls.compose.superbutton.k.b;
            in.swiggy.android.dls.compose.superbutton.a aVar = in.swiggy.android.dls.compose.superbutton.a.f44472c;
            in.swiggy.android.dls.compose.superbutton.w wVar = in.swiggy.android.dls.compose.superbutton.w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            y yVar = new y(pVar, kVar, aVar, fVar, wVar, rVar, buttonElevationConfig, "Get via SMS", (String) null, hVar, (Function0) objU, 1280);
            q qVarA = j2.a(nVar, 1.0f);
            Object objU2 = i0Var3.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.search.result.overlays.x(22);
                i0Var2 = i0Var3;
                i0Var2.t0(objU2);
            } else {
                i0Var2 = i0Var3;
            }
            in.swiggy.android.instamart_widgets.di.b.i(yVar, h2.g(androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU2), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_add_more_button)), null, null, null, null, i0Var2, 0, 60);
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            n1.a(i0Var4, n2.s(nVar, 16.0f));
            p pVar2 = new p(1.0f, null);
            in.swiggy.android.dls.compose.superbutton.f fVar2 = (in.swiggy.android.dls.compose.superbutton.f) y2Var.getValue();
            in.swiggy.android.dls.compose.superbutton.f fVar3 = fVar2 == null ? dVar : fVar2;
            Intrinsics.e(y2Var.getValue(), dVar);
            i0Var4.j0(1720820921);
            i0Var4.s(false);
            boolean z2 = (i4 & 57344) == 16384;
            Object objU3 = i0Var4.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(2, function1);
                i0Var4.t0(objU3);
            }
            y yVar2 = new y(pVar2, kVar, aVar, fVar3, wVar, rVar, buttonElevationConfig, "Get via Call", (String) null, hVar, (Function0) objU3, 1280);
            q qVarA2 = j2.a(nVar, 1.0f);
            Object objU4 = i0Var4.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.compose.search.result.overlays.x(23);
                i0Var = i0Var4;
                i0Var.t0(objU4);
            } else {
                i0Var = i0Var4;
            }
            in.swiggy.android.instamart_widgets.di.b.i(yVar2, h2.g(androidx.compose.ui.semantics.r.b(qVarA2, false, (Function1) objU4), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.test_tag_add_more_button)), null, null, null, null, i0Var, 0, 60);
            i0Var.s(true);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(function0, function1, y2Var, i2, 4);
        }
    }

    public static final void f(String str, char[] cArr, int i2) {
        str.getChars(0, str.length(), cArr, i2);
    }

    public static int g(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j4 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j3 >>> 32);
        iArr3[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j4 >>> 32);
        iArr3[3] = (int) j5;
        return (int) (j5 >>> 32);
    }

    public static void h(ConstraintLayout constraintLayout, in.swiggy.dls.do_component_kit.offerwidget.v3.i iVar) {
        constraintLayout.getClass();
        iVar.getClass();
        androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
        qVar.g(constraintLayout);
        qVar.x(iVar.f83184a, 8);
        qVar.x(iVar.b, 8);
        int i2 = iVar.f83185c;
        qVar.x(i2, 0);
        qVar.h(i2, 6, 0, 6);
        qVar.h(i2, 7, 0, 7);
        qVar.b(constraintLayout);
    }

    public static void i(ConstraintLayout constraintLayout, in.swiggy.dls.do_component_kit.offerwidget.v3.i iVar) {
        constraintLayout.getClass();
        iVar.getClass();
        androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
        qVar.g(constraintLayout);
        int i2 = iVar.f83184a;
        qVar.x(i2, 0);
        int i3 = iVar.b;
        qVar.x(i3, 0);
        int i4 = iVar.f83185c;
        qVar.x(i4, 0);
        qVar.h(i2, 7, i3, 6);
        qVar.h(i4, 6, i3, 7);
        qVar.n(i2).f9491e.V = 1.0f;
        qVar.n(i4).f9491e.V = 1.0f;
        qVar.h(i2, 6, 0, 6);
        qVar.h(i4, 7, 0, 7);
        qVar.b(constraintLayout);
    }

    public static final void j(TextView textView, String str) {
        textView.getClass();
        str.getClass();
        textView.setText(str);
    }

    public static in.swiggy.dls.do_component_kit.offerwidget.v3.j k(ViewPager2 viewPager2, in.swiggy.dls.do_component_kit.offerwidget.model.j jVar, in.swiggy.dls.do_component_kit.offerwidget.model.g gVar, boolean z, DotIndicator dotIndicator) {
        h0 h0Var;
        viewPager2.getClass();
        dotIndicator.getClass();
        ArrayList arrayList = jVar.f83011e;
        byte b = 0;
        viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList, new in.swiggy.dls.do_component_kit.offerwidget.v3.h(z, jVar, gVar, b), new in.swiggy.dls.do_component_kit.offerwidget.v2.c(b, 4)));
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar = jVar.f83012f;
        if (fVar == null || arrayList.size() <= 1) {
            dotIndicator.setVisibility(8);
            h0Var = null;
        } else {
            dotIndicator.setVisibility(0);
            dotIndicator.setDataModel(fVar);
            h0Var = new h0(dotIndicator, viewPager2);
        }
        return new in.swiggy.dls.do_component_kit.offerwidget.v3.j(h0Var, new g0(2, new in.swiggy.dls.do_component_kit.offerwidget.v1.a(jVar, gVar, 6)));
    }

    public static in.swiggy.dls.do_component_kit.offerwidget.v3.j l(ViewPager2 viewPager2, in.swiggy.dls.do_component_kit.offerwidget.model.j jVar, in.swiggy.dls.do_component_kit.offerwidget.model.g gVar, boolean z, DotIndicator dotIndicator, ConstraintLayout constraintLayout, Resources resources) {
        viewPager2.getClass();
        jVar.getClass();
        dotIndicator.getClass();
        constraintLayout.getClass();
        resources.getClass();
        ArrayList arrayList = jVar.f83011e;
        viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList, new in.swiggy.dls.do_component_kit.offerwidget.v3.h(z, jVar, gVar, 1), new in.swiggy.dls.do_component_kit.offerwidget.v2.c((byte) 0, 5)));
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = gVar.f82991i;
        boolean z2 = jVar2 != null && (jVar2.f83011e.isEmpty() ^ true);
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar = jVar.f83012f;
        if (fVar == null || arrayList.size() <= 1) {
            dotIndicator.setVisibility(8);
        } else {
            dotIndicator.setVisibility(0);
            dotIndicator.setDataModel(fVar);
        }
        androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
        qVar.g(constraintLayout);
        int id = dotIndicator.getId();
        int id2 = viewPager2.getId();
        int i2 = 7;
        if (z2) {
            qVar.h(id, 6, 0, 6);
            qVar.h(id, 7, 0, 7);
            qVar.i(id, 3, id2, 4, resources.getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp));
            qVar.e(id, 4);
        } else {
            qVar.i(id, 7, 0, 7, resources.getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp));
            qVar.h(id, 3, 0, 3);
            qVar.h(id, 4, 0, 4);
            qVar.e(id, 6);
            qVar.h(id2, 7, id, 6);
        }
        qVar.b(constraintLayout);
        return new in.swiggy.dls.do_component_kit.offerwidget.v3.j(new h0(dotIndicator, viewPager2), new g0(2, new in.swiggy.dls.do_component_kit.offerwidget.v1.a(jVar, gVar, i2)));
    }

    public static void m(int i2, int[] iArr, int[] iArr2) {
        iArr2[i2] = iArr[0];
        iArr2[i2 + 1] = iArr[1];
        iArr2[i2 + 2] = iArr[2];
        iArr2[i2 + 3] = iArr[3];
    }

    public static void n(int i2, long[] jArr, long[] jArr2) {
        jArr2[i2] = jArr[0];
        jArr2[i2 + 1] = jArr[1];
    }

    public static Context o(Context context) {
        int iD;
        Context applicationContext = context.getApplicationContext();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34 && (iD = androidx.camera.core.imagecapture.g.d(context)) != androidx.camera.core.imagecapture.g.d(applicationContext)) {
            applicationContext = androidx.camera.core.imagecapture.g.b(applicationContext, iD);
        }
        if (i2 >= 30) {
            String strC = androidx.activity.result.contract.e.c(context);
            if (!Objects.equals(strC, androidx.activity.result.contract.e.c(applicationContext))) {
                return androidx.activity.result.contract.e.a(applicationContext, strC);
            }
        }
        return applicationContext;
    }

    public static final View p(RecyclerView recyclerView, int i2) {
        View view;
        View view2;
        View viewC;
        d1 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (viewC = layoutManager.C(i2)) != null) {
            return viewC;
        }
        w1 w1VarL = recyclerView.L(i2);
        if (w1VarL != null && (view2 = w1VarL.f11577a) != null) {
            return view2;
        }
        w1 w1VarM = recyclerView.M(i2, false);
        if (w1VarM == null || (view = w1VarM.f11577a) == null) {
            return null;
        }
        return view;
    }

    public static com.google.android.exoplayer2.upstream.m q(int i2) {
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        Locale locale = Locale.US;
        return new com.google.android.exoplayer2.upstream.m(Uri.parse("rtp://0.0.0.0:" + i2));
    }

    public static boolean r(int[] iArr, int[] iArr2) {
        for (int i2 = 3; i2 >= 0; i2--) {
            int i3 = iArr[i2] ^ Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE ^ iArr2[i2];
            if (i3 < i4) {
                return false;
            }
            if (i3 > i4) {
                return true;
            }
        }
        return true;
    }

    public static final void s(in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar, boolean z) {
        in.swiggy.android.overlay.handler.b bVar = cVar.f41762c;
        if (bVar.e()) {
            bVar.a(new in.swiggy.android.overlay.data.g(OverlayType.MAGIC_CART_OVERLAY, OverlayRemovalState.ALL_SCREENS), false);
        }
        cVar.f41769j.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.contextualtriggerkit.models.b(z)));
    }

    public static boolean t(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i2 = 1; i2 < 4; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(int[] iArr) {
        for (int i2 = 0; i2 < 4; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static SearchFragment v(Bundle bundle) {
        SearchFragment searchFragment = new SearchFragment();
        searchFragment.setArguments(bundle);
        return searchFragment;
    }

    public static void w(Context context, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) ReferralActivity.class);
        intent.putExtra(PaymentConstants.URL, str);
        context.startActivity(intent);
    }

    public static final void x(AppCompatImageView appCompatImageView, String str, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar) {
        appCompatImageView.getClass();
        if (str == null || hVar == null || gVar == null || !com.facebook.appevents.j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
            return;
        }
        gVar.a(hVar.b(appCompatImageView.getLayoutParams().height, appCompatImageView.getLayoutParams().width, str), appCompatImageView, new in.swiggy.android.mxn.feature.floatingwidget.view.a(0));
    }

    public static void y(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = 4294967295L;
        long j3 = ((long) iArr2[0]) & 4294967295L;
        int i2 = 1;
        long j4 = ((long) iArr2[1]) & 4294967295L;
        long j5 = ((long) iArr2[2]) & 4294967295L;
        long j6 = ((long) iArr2[3]) & 4294967295L;
        long j7 = ((long) iArr[0]) & 4294967295L;
        long j8 = j7 * j3;
        iArr3[0] = (int) j8;
        long j9 = (j7 * j4) + (j8 >>> 32);
        iArr3[1] = (int) j9;
        long j10 = (j7 * j5) + (j9 >>> 32);
        iArr3[2] = (int) j10;
        long j11 = (j7 * j6) + (j10 >>> 32);
        iArr3[3] = (int) j11;
        iArr3[4] = (int) (j11 >>> 32);
        for (int i3 = 4; i2 < i3; i3 = 4) {
            long j12 = ((long) iArr[i2]) & j2;
            long j13 = (j12 * j3) + (((long) iArr3[i2]) & j2);
            iArr3[i2] = (int) j13;
            int i4 = i2 + 1;
            long j14 = j2;
            long j15 = (j12 * j4) + (((long) iArr3[i4]) & j14) + (j13 >>> 32);
            iArr3[i4] = (int) j15;
            int i5 = i2 + 2;
            long j16 = (j12 * j5) + (((long) iArr3[i5]) & j14) + (j15 >>> 32);
            iArr3[i5] = (int) j16;
            long j17 = j16 >>> 32;
            int i6 = i2 + 3;
            long j18 = (j12 * j6) + (((long) iArr3[i6]) & j14) + j17;
            iArr3[i6] = (int) j18;
            iArr3[i2 + 4] = (int) (j18 >>> 32);
            i2 = i4;
            j2 = j14;
        }
    }

    public static final androidx.navigation.h0 z(Function1 function1) {
        androidx.navigation.i0 i0Var = new androidx.navigation.i0();
        function1.invoke(i0Var);
        boolean z = i0Var.b;
        androidx.navigation.g0 g0Var = i0Var.f10995a;
        g0Var.f10977a = z;
        g0Var.b = i0Var.f10996c;
        int i2 = i0Var.f10997d;
        boolean z2 = i0Var.f10998e;
        g0Var.f10978c = i2;
        g0Var.f10979d = false;
        g0Var.f10980e = z2;
        return new androidx.navigation.h0(g0Var.f10977a, g0Var.b, g0Var.f10978c, g0Var.f10979d, g0Var.f10980e, g0Var.f10981f, g0Var.f10982g, -1, -1);
    }
}
