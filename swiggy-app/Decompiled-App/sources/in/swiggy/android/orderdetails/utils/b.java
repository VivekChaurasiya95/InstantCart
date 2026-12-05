package in.swiggy.android.orderdetails.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.icu.text.DecimalFormatSymbols;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.y;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.attribution.RequestError;
import com.facebook.appevents.internal.e;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.assure.v1.x0;
import in.swiggy.address.v5.analytics.GpsState;
import in.swiggy.android.clusterwidget.databinding.g;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.p;
import in.swiggy.android.dls.addbutton.q;
import in.swiggy.android.dls.addbutton.r;
import in.swiggy.android.dls.addbutton.s;
import in.swiggy.android.dls.addbutton.t;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListPopup;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mvvm.bindingadapters.f;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.h2;
import in.swiggy.android.widget.compose.kit.j2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.grid.open.item.v4.compose.o;
import in.swiggy.android.widget.menu.vertical.item.compose.kit.MenuVerticalItemDietaryType;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.tooltip.OrderInfoTooltipConfig;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f61197a;
    public static in.swiggy.android.dls.icon.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f61198c;

    public static boolean A(int i2, int[] iArr, int[] iArr2) {
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            int i4 = iArr[i3] ^ Integer.MIN_VALUE;
            int i5 = Integer.MIN_VALUE ^ iArr2[i3];
            if (i4 < i5) {
                return false;
            }
            if (i4 > i5) {
                return true;
            }
        }
        return true;
    }

    public static int B(int i2, int[] iArr, int[] iArr2) {
        int i3 = 0;
        while (i3 < i2) {
            int i4 = iArr[i3] + 1;
            iArr2[i3] = i4;
            i3++;
            if (i4 != 0) {
                while (i3 < i2) {
                    iArr2[i3] = iArr[i3];
                    i3++;
                }
                return 0;
            }
        }
        return 1;
    }

    public static int C(int[] iArr) {
        for (int i2 = 0; i2 < 16; i2++) {
            int i3 = iArr[i2] + 1;
            iArr[i2] = i3;
            if (i3 != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static int D(int i2, int i3, int[] iArr) {
        while (i3 < i2) {
            int i4 = iArr[i3] + 1;
            iArr[i3] = i4;
            if (i4 != 0) {
                return 0;
            }
            i3++;
        }
        return 1;
    }

    public static int E(int i2, int i3, int[] iArr) {
        while (i3 < i2) {
            int i4 = iArr[i3] + 1;
            iArr[i3] = i4;
            if (i4 != 0) {
                return 0;
            }
            i3++;
        }
        return 1;
    }

    public static boolean F(IFeatureFlags iFeatureFlags) {
        return j.O(iFeatureFlags.getValue("android_im_cart_location_change_refresh_enabled"), j.O("true", false));
    }

    public static boolean G(IFeatureFlags iFeatureFlags) {
        return j.O(iFeatureFlags != null ? iFeatureFlags.getValue("im_android_print_compose_gate") : null, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static boolean H(IFeatureFlags iFeatureFlags) {
        return j.O(iFeatureFlags != null ? iFeatureFlags.getValue("multivariant_halfcard_enabled") : null, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && j.O(iFeatureFlags != null ? iFeatureFlags.getValue("android_multivariant_halfcard_enabled") : null, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static boolean I(IFeatureFlags iFeatureFlags) {
        return j.O(iFeatureFlags != null ? iFeatureFlags.getValue("multivariant_halfcard_enabled_v2") : null, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && j.O(iFeatureFlags != null ? iFeatureFlags.getValue("android_multivariant_halfcard_enabled_v2") : null, j.O("true", false));
    }

    public static boolean J(int i2, int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < i2; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean K(int i2, int[] iArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int L(int i2, int[] iArr, int[] iArr2) {
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (((((long) iArr[i3]) & 4294967295L) - (4294967295L & ((long) iArr2[i3]))) + j2) >> 32;
        }
        return (int) j2;
    }

    public static int M(int i2, int[] iArr, int i3, int[] iArr2, int i4) {
        long j2 = ((long) i3) & 4294967295L;
        long j3 = 0;
        int i5 = 0;
        do {
            int i6 = i4 + i5;
            long j4 = ((((long) iArr[i5]) & 4294967295L) * j2) + (((long) iArr2[i6]) & 4294967295L) + j3;
            iArr2[i6] = (int) j4;
            j3 = j4 >>> 32;
            i5++;
        } while (i5 < i2);
        return (int) j3;
    }

    public static SplashLocationFragmentRevamped N() {
        return new SplashLocationFragmentRevamped();
    }

    public static final void O(AddItemButtonV2 addItemButtonV2) {
        w buttonSize = addItemButtonV2.getButtonSize();
        if (Intrinsics.e(buttonSize, u.f43985c) || Intrinsics.e(buttonSize, r.f43982c)) {
            V(addItemButtonV2, true);
            return;
        }
        if (buttonSize instanceof in.swiggy.android.dls.addbutton.v) {
            V(addItemButtonV2, true);
            return;
        }
        if (buttonSize instanceof s) {
            V(addItemButtonV2, true);
            return;
        }
        if (Intrinsics.e(buttonSize, t.f43984c)) {
            U(addItemButtonV2, true);
        } else if (Intrinsics.e(buttonSize, p.f43980c)) {
            S(addItemButtonV2, true);
        } else if (Intrinsics.e(buttonSize, q.f43981c)) {
            T(addItemButtonV2, true);
        }
    }

    public static final void P(AddItemButtonV2 addItemButtonV2, View view) {
        view.getClass();
        view.setOnTouchListener(null);
    }

    public static final void Q(int i2, View view, boolean z, boolean z2) {
        float f2;
        if (view != null) {
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new f(i2, view, z2, z));
                return;
            }
            if (z2) {
                return;
            }
            if (z) {
                f2 = -i2;
            } else {
                int height = view.getHeight();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                f2 = (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) + height;
            }
            Object tag = view.getTag(in.swiggy.android.s.fab_translation_initialized);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object tag2 = view.getTag(in.swiggy.android.s.fab_last_visible);
            Boolean bool2 = tag2 instanceof Boolean ? (Boolean) tag2 : null;
            Object tag3 = view.getTag(in.swiggy.android.s.fab_last_offset);
            Integer num = tag3 instanceof Integer ? (Integer) tag3 : null;
            boolean z3 = Math.abs(view.getTranslationY() - f2) >= 0.5f || !Intrinsics.e(bool2, Boolean.valueOf(z)) || num == null || num.intValue() != i2;
            if (!zBooleanValue) {
                view.setTranslationY(f2);
                view.setTag(in.swiggy.android.s.fab_translation_initialized, Boolean.TRUE);
            } else if (z3) {
                view.animate().translationY(f2).setDuration(200L).start();
            }
            view.setTag(in.swiggy.android.s.fab_last_visible, Boolean.valueOf(z));
            view.setTag(in.swiggy.android.s.fab_last_offset, Integer.valueOf(i2));
        }
    }

    public static final void R(View view, Boolean bool, long j2) {
        if (view != null) {
            view.animate().cancel();
            if (bool.booleanValue()) {
                view.animate().alpha(1.0f).setDuration(j2).start();
            } else {
                view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(j2).start();
            }
        }
    }

    public static final void S(AddItemButtonV2 addItemButtonV2, boolean z) {
        if (z) {
            addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.negative_shadow_offset));
            addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.negative_shadow_offset));
            g gVar = addItemButtonV2.f43914c;
            if (gVar != null) {
                DlsIcon dlsIcon = (DlsIcon) gVar.f31141c;
                DlsTextView dlsTextView = (DlsTextView) gVar.f31142d;
                dlsTextView.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsTextView.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                return;
            }
            return;
        }
        addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
        addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        g gVar2 = addItemButtonV2.f43914c;
        if (gVar2 != null) {
            DlsIcon dlsIcon2 = (DlsIcon) gVar2.f31141c;
            DlsTextView dlsTextView2 = (DlsTextView) gVar2.f31142d;
            dlsTextView2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsTextView2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        }
    }

    public static final void T(AddItemButtonV2 addItemButtonV2, boolean z) {
        if (z) {
            addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.negative_shadow_offset));
            addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.negative_shadow_offset));
            g gVar = addItemButtonV2.f43914c;
            if (gVar != null) {
                DlsIcon dlsIcon = (DlsIcon) gVar.f31141c;
                DlsTextView dlsTextView = (DlsTextView) gVar.f31142d;
                dlsTextView.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsTextView.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                return;
            }
            return;
        }
        addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
        addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        g gVar2 = addItemButtonV2.f43914c;
        if (gVar2 != null) {
            DlsIcon dlsIcon2 = (DlsIcon) gVar2.f31141c;
            DlsTextView dlsTextView2 = (DlsTextView) gVar2.f31142d;
            dlsTextView2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsTextView2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        }
    }

    public static final void U(AddItemButtonV2 addItemButtonV2, boolean z) {
        if (z) {
            addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.negative_shadow_offset));
            g gVar = addItemButtonV2.f43914c;
            if (gVar != null) {
                DlsIcon dlsIcon = (DlsIcon) gVar.f31141c;
                DlsTextView dlsTextView = (DlsTextView) gVar.f31142d;
                dlsTextView.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsTextView.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                return;
            }
            return;
        }
        addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        g gVar2 = addItemButtonV2.f43914c;
        if (gVar2 != null) {
            DlsIcon dlsIcon2 = (DlsIcon) gVar2.f31141c;
            DlsTextView dlsTextView2 = (DlsTextView) gVar2.f31142d;
            dlsTextView2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsTextView2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        }
    }

    public static final void V(AddItemButtonV2 addItemButtonV2, boolean z) {
        if (z) {
            addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
            addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.negative_shadow_offset));
            addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.negative_shadow_offset));
            g gVar = addItemButtonV2.f43914c;
            if (gVar != null) {
                DlsIcon dlsIcon = (DlsIcon) gVar.f31141c;
                DlsTextView dlsTextView = (DlsTextView) gVar.f31142d;
                dlsTextView.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsTextView.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                dlsIcon.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
                return;
            }
            return;
        }
        addItemButtonV2.getIncrementButton$lib_release().setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.getIncrementButton$lib_release().setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        addItemButtonV2.setSwitcherTranslationY$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.neg_view_shadow_offset));
        addItemButtonV2.setSwitcherTranslationX$lib_release(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        g gVar2 = addItemButtonV2.f43914c;
        if (gVar2 != null) {
            DlsIcon dlsIcon2 = (DlsIcon) gVar2.f31141c;
            DlsTextView dlsTextView2 = (DlsTextView) gVar2.f31142d;
            dlsTextView2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsTextView2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationY(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
            dlsIcon2.setTranslationX(addItemButtonV2.getResources().getDimensionPixelSize(h.dimen_0dp));
        }
    }

    public static int W(int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = 0;
        while (i4 < i2) {
            int i5 = iArr[i4];
            iArr2[i4] = (i3 >>> 31) | (i5 << 1);
            i4++;
            i3 = i5;
        }
        return i3 >>> 31;
    }

    public static int X(int i2, int[] iArr) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = iArr[i3];
            iArr[i3] = (i4 >>> (-2)) | (i5 << 2);
            i3++;
            i4 = i5;
        }
        return i4 >>> (-2);
    }

    public static int Y(int i2, int[] iArr, int[] iArr2) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = iArr[i3];
            iArr2[i3] = (i4 >>> (-3)) | (i5 << 3);
            i3++;
            i4 = i5;
        }
        return i4 >>> (-3);
    }

    public static boolean Z(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        if (!f61198c && !Boolean.valueOf(sharedPreferences.getBoolean("OrderInfoTooltipCTAClickedV2", false)).booleanValue()) {
            if (v(sharedPreferences) <= j.S(3, iFeatureFlags.getValue("order_info_tooltip_freq_cap"))) {
                return true;
            }
        }
        return false;
    }

    public static final void a(final MenuVerticalItemDietaryType menuVerticalItemDietaryType, m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-437693574);
        int i4 = (i0Var.e(menuVerticalItemDietaryType.ordinal()) ? 4 : 2) | i2;
        final int i5 = 0;
        final int i6 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            int i7 = in.swiggy.android.widget.menu.vertical.item.compose.b.f75845a[menuVerticalItemDietaryType.ordinal()];
            if (i7 == 1) {
                i3 = i.dls_ic_veg_16dp;
            } else {
                if (i7 != 2) {
                    if (i7 == 3) {
                        i3 = i.dls_ic_egg_16dp;
                    } else {
                        if (i7 != 4) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW == null) {
                            return;
                        } else {
                            function2 = new Function2(menuVerticalItemDietaryType, i2, i5) { // from class: in.swiggy.android.widget.menu.vertical.item.compose.a

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f75844a;
                                public final /* synthetic */ MenuVerticalItemDietaryType b;

                                {
                                    this.f75844a = i5;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i8 = this.f75844a;
                                    m mVar2 = (m) obj;
                                    ((Integer) obj2).getClass();
                                    switch (i8) {
                                        case 0:
                                            in.swiggy.android.orderdetails.utils.b.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                            break;
                                        default:
                                            in.swiggy.android.orderdetails.utils.b.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    y1VarW.f6839d = function2;
                }
                i3 = i.dls_ic_non_veg_16dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(n.b, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
        } else {
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(menuVerticalItemDietaryType, i2, i6) { // from class: in.swiggy.android.widget.menu.vertical.item.compose.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75844a;
                public final /* synthetic */ MenuVerticalItemDietaryType b;

                {
                    this.f75844a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = this.f75844a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i8) {
                        case 0:
                            in.swiggy.android.orderdetails.utils.b.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            in.swiggy.android.orderdetails.utils.b.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void a0(Context context, CharSequence charSequence, int i2) {
        context.getClass();
        Activity activityQ = e.q(context);
        if (activityQ != null && (activityQ.isFinishing() || activityQ.isDestroyed())) {
            return;
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), charSequence, i2);
        toastMakeText.getClass();
        try {
            toastMakeText.show();
        } catch (WindowManager.BadTokenException | IllegalStateException unused) {
        }
    }

    public static final void b(String str, String str2, in.swiggy.android.feature.kycDownloader.g gVar, m mVar, int i2) {
        str.getClass();
        str2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1649342678);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.i(gVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, false, false, androidx.compose.runtime.internal.g.d(1397395922, new in.swiggy.address.v5.ui.common.b(5, str, str2, gVar), i0Var), i0Var, 100663296, 255);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(str, str2, gVar, i2, 29);
        }
    }

    public static void b0(FragmentManager fragmentManager, UpdateShoppingListModel updateShoppingListModel) {
        fragmentManager.getClass();
        if (fragmentManager.findFragmentByTag("SaveShoppingListPopup") != null) {
            return;
        }
        SaveShoppingListPopup saveShoppingListPopup = new SaveShoppingListPopup();
        Bundle bundle = new Bundle();
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "saveShoppingListPopup_updateDataModel", updateShoppingListModel);
        saveShoppingListPopup.setArguments(bundle);
        in.swiggy.android.dodineoutwidgets.di.a.M(saveShoppingListPopup, fragmentManager, "SaveShoppingListPopup", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static final void c(in.swiggy.android.widget.menu.vertical.item.compose.kit.e eVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, m mVar, int i2) {
        int i3;
        Object obj;
        i0 i0Var;
        d dVar;
        androidx.compose.ui.e eVar2;
        Function2 function3;
        Function0 function4;
        n nVar;
        Function2 function5;
        ?? r6;
        Function1 function6;
        i0 i0Var2;
        i0 i0Var3;
        androidx.compose.ui.f fVar;
        androidx.compose.foundation.layout.f fVar2;
        Function2 function7;
        in.swiggy.android.widget.menu.vertical.item.compose.kit.e eVar3;
        i0 i0Var4;
        i0 i0Var5;
        i0 i0Var6;
        Function0 function8 = function1;
        Function0 function9 = function2;
        eVar.getClass();
        i0 i0Var7 = (i0) mVar;
        i0Var7.l0(1379013625);
        if ((i2 & 6) == 0) {
            i3 = (i0Var7.g(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= i0Var7.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var7.i(function8) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var7.i(function9) ? 16384 : 8192;
        }
        if (i0Var7.Z(i4 & 1, (i4 & 9363) != 9362)) {
            i0Var7.j0(468356887);
            v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(v1Var);
            i0Var7.s(false);
            long jM1 = wVar.M1();
            n nVar2 = n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            i0Var7.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(v1Var);
            i0Var7.s(false);
            long jQ1 = wVar2.Q1();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, jQ1, u0Var);
            androidx.compose.ui.e eVar4 = androidx.compose.ui.b.f6890m;
            d dVar2 = k.f3587c;
            a0 a0VarA = z.a(dVar2, eVar4, i0Var7, 0);
            int iHashCode = Long.hashCode(i0Var7.T);
            androidx.compose.runtime.internal.k kVarM = i0Var7.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var7, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function10 = androidx.compose.ui.node.f.b;
            i0Var7.n0();
            int i5 = i4;
            if (i0Var7.S) {
                i0Var7.l(function10);
            } else {
                i0Var7.w0();
            }
            Function2 function11 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var7, a0VarA, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var7, kVarM, function12);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function13 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var7, numValueOf, function13);
            Function1 function14 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var7, function14);
            Function2 function15 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var7, qVarD2, function15);
            String str = eVar.f75855d;
            String str2 = null;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var7.j0(-1390741663);
                i0Var7.s(false);
                i0Var3 = i0Var7;
                r6 = 0;
                eVar2 = eVar4;
                dVar = dVar2;
                function6 = function14;
                function3 = function13;
                function4 = function10;
                nVar = nVar2;
                function5 = function12;
            } else {
                i0Var7.j0(-1390741662);
                String str3 = str;
                androidx.compose.ui.q qVarN = k.n(n2.e(nVar2, 1.0f), 16.0f, 16.0f, 16.0f, 8.0f);
                a0 a0VarA2 = z.a(dVar2, eVar4, i0Var7, 0);
                int iHashCode2 = Long.hashCode(i0Var7.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var7, qVarN);
                i0Var7.n0();
                if (i0Var7.S) {
                    i0Var7.l(function10);
                } else {
                    i0Var7.w0();
                }
                androidx.compose.runtime.j.r(i0Var7, a0VarA2, function11);
                androidx.compose.runtime.j.r(i0Var7, kVarM2, function12);
                androidx.activity.a.u(iHashCode2, i0Var7, function13, i0Var7, function14);
                androidx.compose.runtime.j.r(i0Var7, qVarD3, function15);
                dVar = dVar2;
                eVar2 = eVar4;
                function3 = function13;
                function4 = function10;
                nVar = nVar2;
                function5 = function12;
                r6 = 0;
                function6 = function14;
                x.g(str3, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8104);
                i0 i0Var8 = i0Var7;
                String str4 = eVar.f75856e;
                if (str4 == null || StringsKt.T(str4)) {
                    str4 = null;
                }
                if (str4 == null) {
                    i0Var8.j0(-1108037346);
                    i0Var8.s(false);
                    i0Var2 = i0Var8;
                } else {
                    x0.D(i0Var8, -1108037345, nVar, 4.0f, i0Var8);
                    x.g(str4, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var8, 1597872, 0, 8104);
                    i0 i0Var9 = i0Var8;
                    i0Var9.s(false);
                    i0Var2 = i0Var9;
                }
                i0Var2.s(true);
                i0Var2.s(false);
                i0Var3 = i0Var2;
            }
            androidx.compose.ui.q qVarN2 = k.n(androidx.compose.foundation.p.k(n2.e(nVar, 1.0f), false, null, null, null, function0, 15), 16.0f, 16.0f, 8.0f, 20.0f);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar4 = k.f3586a;
            i2 i2VarA = g2.a(fVar4, fVar3, i0Var3, 48);
            int iHashCode3 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarN2);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function4);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function11);
            androidx.compose.runtime.j.r(i0Var3, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var3, function3, i0Var3, function6);
            androidx.compose.ui.q qVarO = k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var3, qVarD4, function15, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            a0 a0VarA3 = z.a(dVar, eVar2, i0Var3, r6);
            int iHashCode4 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarO);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function4);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA3, function11);
            androidx.compose.runtime.j.r(i0Var3, kVarM4, function5);
            androidx.activity.a.u(iHashCode4, i0Var3, function3, i0Var3, function6);
            androidx.compose.runtime.j.r(i0Var3, qVarD5, function15);
            androidx.compose.ui.f fVar5 = androidx.compose.ui.b.f6888k;
            i2 i2VarA2 = g2.a(fVar4, fVar5, i0Var3, 48);
            int iHashCode5 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var3, nVar);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function4);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA2, function11);
            androidx.compose.runtime.j.r(i0Var3, kVarM5, function5);
            androidx.activity.a.u(iHashCode5, i0Var3, function3, i0Var3, function6);
            androidx.compose.runtime.j.r(i0Var3, qVarD6, function15);
            a(eVar.f75860i, i0Var3, r6);
            String str5 = eVar.f75863l;
            if (str5 == null || StringsKt.T(str5)) {
                str5 = null;
            }
            if (str5 == null) {
                i0Var3.j0(-1239778590);
                i0Var3.s(r6);
                fVar2 = fVar4;
                function7 = function15;
                fVar = fVar5;
                eVar3 = eVar;
                i0Var4 = i0Var3;
            } else {
                x0.t(i0Var3, -1239778589, nVar, 6.0f, i0Var3);
                i0 i0Var10 = i0Var3;
                fVar = fVar5;
                fVar2 = fVar4;
                function7 = function15;
                eVar3 = eVar;
                x.g(str5, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var10, 1597872, 0, 8104);
                i0 i0Var11 = i0Var10;
                i0Var11.s(r6);
                i0Var4 = i0Var11;
            }
            x0.u(i0Var4, true, nVar, 8.0f, i0Var4);
            i0 i0Var12 = i0Var4;
            x.g(eVar3.f75857f, TextStyleV2.BODY1_NEUTRAL_BOLD, eVar3.f75864m ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var12, 1597488, 0, 8104);
            n1.a(i0Var12, n2.g(nVar, 8.0f));
            i2 i2VarA3 = g2.a(fVar2, fVar, i0Var12, 48);
            int iHashCode6 = Long.hashCode(i0Var12.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var12.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var12, nVar);
            i0Var12.n0();
            if (i0Var12.S) {
                i0Var12.l(function4);
            } else {
                i0Var12.w0();
            }
            androidx.compose.runtime.j.r(i0Var12, i2VarA3, function11);
            androidx.compose.runtime.j.r(i0Var12, kVarM6, function5);
            androidx.activity.a.u(iHashCode6, i0Var12, function3, i0Var12, function6);
            androidx.compose.runtime.j.r(i0Var12, qVarD7, function7);
            x.g(eVar3.f75858g, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var12, 25008, 0, 8168);
            i0 i0Var13 = i0Var12;
            String str6 = eVar3.f75859h;
            if (str6 == null || StringsKt.T(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                i0Var13.j0(1593408035);
                i0Var5 = i0Var13;
            } else {
                x0.t(i0Var13, 1593408036, nVar, 8.0f, i0Var13);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                boolean zF = i0Var13.f(jM1);
                Object objU = i0Var13.U();
                if (zF || objU == l.f6605a) {
                    objU = new o(jM1, 7);
                    i0Var13.t0(objU);
                }
                x.g(str6, textStyleV2, textColor, androidx.compose.ui.draw.h.c(nVar, (Function1) objU), 1, null, 0, false, null, false, null, null, null, i0Var13, 25008, 0, 8160);
                i0Var5 = i0Var13;
            }
            i0Var5.s(r6);
            i0Var5.s(true);
            String str7 = eVar3.f75862k;
            if (str7 != null && !StringsKt.T(str7)) {
                str2 = str7;
            }
            if (str2 == null) {
                i0Var5.j0(1769386170);
                i0Var6 = i0Var5;
            } else {
                x0.D(i0Var5, 1769386171, nVar, 4.0f, i0Var5);
                i0 i0Var14 = i0Var5;
                x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, null, 1, null, 2, false, null, false, null, null, null, i0Var14, 1597872, 0, 8104);
                i0Var6 = i0Var14;
            }
            i0Var6.s(r6);
            i0Var6.s(true);
            int i6 = i5 >> 6;
            function8 = function1;
            function9 = function2;
            e(eVar3, function8, function9, i0Var6, (i5 & 14) | (i6 & 112) | (i6 & 896));
            i0Var6.s(true);
            if (eVar3.p) {
                i0Var6.j0(-1385813685);
                androidx.compose.ui.q qVarG = n2.g(k.o(n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f);
                i0Var6.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var6.k(v1Var);
                i0Var6.s(r6);
                n1.a(i0Var6, androidx.compose.foundation.p.d(qVarG, wVar3.m1(), u0Var));
            } else {
                i0Var6.j0(-1394174881);
            }
            i0Var6.s(r6);
            i0Var6.s(true);
            obj = nVar;
            i0Var = i0Var6;
        } else {
            i0 i0Var15 = i0Var7;
            i0Var15.c0();
            obj = qVar;
            i0Var = i0Var15;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(eVar, obj, function0, function8, function9, i2, 14);
        }
    }

    public static void c0(FragmentActivity fragmentActivity, c cVar, boolean z, boolean z2, View view, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, String str, String str2) {
        FragmentManager supportFragmentManager;
        cVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        str.getClass();
        str2.getClass();
        if (!Z(sharedPreferences, iFeatureFlags) || fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        float dimensionPixelSize = fragmentActivity.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_308dp);
        float dimensionPixelSize2 = fragmentActivity.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_104dp);
        RectF rectF = new RectF(-5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        String string = fragmentActivity.getString(in.swiggy.android.track.n.order_info_tooltip_title);
        string.getClass();
        String string2 = fragmentActivity.getString(in.swiggy.android.track.n.order_info_tooltip_description);
        string2.getClass();
        float dimensionPixelSize3 = fragmentActivity.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        OrderInfoTooltipConfig orderInfoTooltipConfig = new OrderInfoTooltipConfig(dimensionPixelSize, dimensionPixelSize2, "https://media-assets.swiggy.com/android/static-assets/images/order_info_tooltip_icon.png", true, rectF, string, string2, null, null, null, null, null, null, new CornerRadius(Float.valueOf(dimensionPixelSize3), Float.valueOf(dimensionPixelSize3), Float.valueOf(dimensionPixelSize3), Float.valueOf(dimensionPixelSize3)));
        String str3 = TooltipHighlightFragment.C0;
        ToolTipTargetData toolTipTargetData = new ToolTipTargetData(ToolTipType.ORDER_INFO_FTUE, "OrderInfoTooltipManager", "", orderInfoTooltipConfig, new in.swiggy.android.compose.search.screen.h(view, cVar, z2, z), null, new AnalyticsData(str, str2, "{}", "impression-order-info-tooltip", "click-dismiss-order-info-tooltip", 9999, null, null, 192, null), null, false, 160);
        toolTipTargetData.e(view);
        in.swiggy.android.nux.fragments.b.H(toolTipTargetData).show(supportFragmentManager, "OrderInfoTooltipManager");
        e.P(sharedPreferences, "OrderInfoTooltipShownCountV2", Integer.valueOf(v(sharedPreferences) + 1));
        f61198c = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(in.swiggy.android.atlas.polygon.b bVar, int i2, boolean z, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.a0 a0Var2, Function1 function1, m mVar, int i3) {
        i0 i0Var;
        int i4;
        i0 i0Var2;
        long jT0;
        long jC;
        bVar.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1134121567);
        int i5 = i3 | (i0Var3.i(bVar) ? 4 : 2) | (i0Var3.e(i2) ? 32 : 16) | (i0Var3.h(z) ? 256 : 128) | (i0Var3.g(a0Var) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.g(a0Var2) ? 16384 : 8192) | (i0Var3.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (!i0Var3.Z(i5 & 1, (74899 & i5) != 74898)) {
            i0Var3.c0();
            i0Var = i0Var3;
        } else if (z) {
            i0Var3.j0(1892364222);
            if (a0Var == null) {
                i0Var3.j0(1030877202);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                jT0 = wVar.T0();
                i0Var3.s(false);
            } else {
                i0Var3.j0(1030875869);
                i0Var3.s(false);
                jT0 = a0Var.f7017a;
            }
            long j2 = jT0;
            if (a0Var2 == null) {
                i0Var3.j0(1030880115);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                jC = androidx.compose.ui.graphics.a0.c(0.1f, wVar2.I(), 14);
                i0Var3.s(false);
            } else {
                i0Var3.j0(1030878596);
                i0Var3.s(false);
                jC = a0Var2.f7017a;
            }
            com.google.maps.android.compose.d.b(bVar.f30483a, jC, j2, i0Var3, 100663296);
            i0Var3.s(false);
            i0Var = i0Var3;
        } else {
            i0Var3.j0(1892792952);
            com.google.maps.android.compose.v vVar = new com.google.maps.android.compose.v(bVar.b.a());
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
            com.google.android.gms.maps.model.b bVarO = in.swiggy.android.widget.clustercard.di.a.o(bVar.f30484c);
            boolean z2 = ((i5 & 112) == 32) | ((458752 & i5) == 131072);
            Object objU = i0Var3.U();
            if (z2 || objU == l.f6605a) {
                i4 = 0;
                objU = new in.swiggy.android.atlas.polygon.c(i2, i4, function1);
                i0 i0Var4 = i0Var3;
                i0Var4.t0(objU);
                i0Var2 = i0Var4;
            } else {
                i0Var2 = i0Var3;
                i4 = 0;
            }
            i0 i0Var5 = i0Var2;
            com.google.maps.android.compose.k.c(vVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jFloatToRawIntBits, bVarO, 0L, false, 2.0f, (Function1) objU, null, null, null, i0Var5, 392, 384);
            i0 i0Var6 = i0Var5;
            i0Var6.s(i4);
            i0Var = i0Var6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y(bVar, i2, z, a0Var, a0Var2, function1, i3, 1);
        }
    }

    public static int d0(int[] iArr, int[] iArr2, int i2, int[] iArr3) {
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            long j3 = ((((long) iArr[i3]) & 4294967295L) - (4294967295L & ((long) iArr2[i3]))) + j2;
            iArr3[i3] = (int) j3;
            j2 = j3 >> 32;
        }
        return (int) j2;
    }

    public static final void e(in.swiggy.android.widget.menu.vertical.item.compose.kit.e eVar, Function0 function0, Function0 function1, m mVar, int i2) {
        int i3;
        Function2 function2;
        androidx.compose.foundation.layout.w wVar;
        boolean z;
        n nVar;
        String str;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
        i0 i0Var = (i0) mVar;
        i0Var.l0(107915573);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(120.0f);
            n nVar2 = n.b;
            androidx.compose.ui.q qVarP = n2.p(nVar2, 120.0f, 136.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarP);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            String str2 = eVar.f75861j;
            boolean z2 = eVar.f75864m;
            c0 c0Var = null;
            String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (str3 == null) {
                i0Var.j0(929692046);
                i0Var.s(false);
                wVar = wVar2;
                function2 = function6;
                z = false;
                nVar = nVar2;
            } else {
                i0Var.j0(929692047);
                String strA = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 232, null, str3, true, false, false, false);
                String str4 = eVar.f75857f;
                if (!z2) {
                    float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG);
                    c0Var = new c0(fArrG);
                }
                androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(12.0f, n2.o(wVar2.a(nVar2, androidx.compose.ui.b.b), 120.0f), i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                function2 = function6;
                wVar = wVar2;
                z = false;
                nVar = nVar2;
                coil.compose.l.a(strA, str4, androidx.compose.foundation.p.k(androidx.compose.foundation.p.d(qVarI, wVar3.r0(), u0Var), false, null, null, null, function0, 15), null, null, androidx.compose.ui.layout.o.f7679a, c0Var, i0Var, 1572864, 696);
                i0Var.s(false);
            }
            String str5 = eVar.f75861j;
            androidx.compose.foundation.layout.w wVar4 = wVar;
            androidx.compose.ui.q qVarI2 = com.swiggy.gandalf.widgets.v2.h.i(8.0f, n2.g(n2.s(wVar4.a(nVar, (str5 == null || StringsKt.T(str5)) ? androidx.compose.ui.b.f6880c : gVar), 96.0f), 40.0f), i0Var, 468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(z);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarI2, wVar5.Q1(), u0Var);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(z);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(androidx.compose.foundation.p.f(qVarD2, 1.0f, wVar6.X1(), androidx.compose.foundation.shape.g.b(8.0f)), eVar.f75864m, null, null, null, function1, 14);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.widget.meals.compose.factory.f(29);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarK, z, (Function1) objU);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, z);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarB);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function2, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            if (z2) {
                str = "ADD";
            } else {
                str = eVar.n;
                if (str == null) {
                    str = "";
                }
                if (StringsKt.T(str)) {
                    str = "UNAVAILABLE";
                }
            }
            String str6 = str;
            n nVar3 = nVar;
            x.g(str6, TextStyleV2.BODY1_NEUTRAL_BOLD, z2 ? TextColor.COLOR_POSITIVE : TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
            if (eVar.o && z2) {
                i0Var.j0(931681193);
                x.g("Customisable", TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, wVar4.a(nVar3, gVar), 1, null, 0, false, null, false, null, null, null, i0Var, 25014, 0, 8160);
                i0Var = i0Var;
            } else {
                i0Var.j0(920678983);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(eVar, function0, function1, i2, 11);
        }
    }

    public static void e0(int i2, int i3, int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) - (((long) i3) & 4294967295L);
        iArr[0] = (int) j2;
        long j3 = ((4294967295L & ((long) iArr[1])) - 1) + (j2 >> 32);
        iArr[1] = (int) j3;
        if ((j3 >> 32) == 0) {
            return;
        }
        o(i2, 2, iArr);
    }

    public static int f(int[] iArr, int[] iArr2, int i2, int[] iArr3) {
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            long j3 = (((long) iArr[i3]) & 4294967295L) + (4294967295L & ((long) iArr2[i3])) + j2;
            iArr3[i3] = (int) j3;
            j2 = j3 >>> 32;
        }
        return (int) j2;
    }

    public static int f0(int i2, int i3, int[] iArr, int[] iArr2) {
        long j2 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + i4;
            long j3 = ((((long) iArr2[i5]) & 4294967295L) - (4294967295L & ((long) iArr[i4]))) + j2;
            iArr2[i5] = (int) j3;
            j2 = j3 >> 32;
        }
        return (int) j2;
    }

    public static void g(int i2, int i3, int[] iArr) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) i3) & 4294967295L);
        iArr[0] = (int) j2;
        long j3 = (4294967295L & ((long) iArr[1])) + 1 + (j2 >>> 32);
        iArr[1] = (int) j3;
        if ((j3 >>> 32) == 0) {
            return;
        }
        D(i2, 2, iArr);
    }

    public static void g0(int i2, int[] iArr, int[] iArr2) {
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            long j3 = ((((long) iArr2[i3]) & 4294967295L) - (4294967295L & ((long) iArr[i3]))) + j2;
            iArr2[i3] = (int) j3;
            j2 = j3 >> 32;
        }
    }

    public static int h(int[] iArr, int[] iArr2, int i2, int[] iArr3) {
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            long j3 = (((long) iArr[i3]) & 4294967295L) + (((long) iArr2[i3]) & 4294967295L) + (4294967295L & ((long) iArr3[i3])) + j2;
            iArr3[i3] = (int) j3;
            j2 = j3 >>> 32;
        }
        return (int) j2;
    }

    public static BigInteger h0(int i2, int[] iArr) {
        byte[] bArr = new byte[i2 << 2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i4 != 0) {
                kotlin.jvm.internal.u.B(i4, bArr, ((i2 - 1) - i3) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int i(int i2, int i3, int[] iArr, int[] iArr2) {
        long j2 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + i4;
            long j3 = (((long) iArr[i4]) & 4294967295L) + (4294967295L & ((long) iArr2[i5])) + j2;
            iArr2[i5] = (int) j3;
            j2 = j3 >>> 32;
        }
        return (int) j2;
    }

    public static final in.swiggy.android.orderdetails.decx.b i0(in.swiggy.android.orderdetails.decx.e eVar) {
        in.swiggy.android.orderdetails.decx.c cVarA;
        in.swiggy.android.orderdetails.decx.f fVarB;
        String strD;
        String strC;
        String strB;
        String strA;
        String strB2;
        String strA2;
        Integer numB = eVar.getStatusCode();
        if (numB != null && numB.intValue() == 0 && (cVarA = eVar.getData()) != null && (fVarB = cVarA.getCta()) != null) {
            String strC2 = fVarB.getType();
            if ("deeplink".equalsIgnoreCase(strC2 != null ? StringsKt.u0(strC2).toString() : null) && (strD = cVarA.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String()) != null) {
                String str = !StringsKt.T(strD) ? strD : null;
                if (str != null && (strC = cVarA.getSubtitle()) != null) {
                    String str2 = !StringsKt.T(strC) ? strC : null;
                    if (str2 != null && (strB = fVarB.getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String()) != null) {
                        String str3 = !StringsKt.T(strB) ? strB : null;
                        if (str3 != null && (strA = fVarB.getLink()) != null) {
                            String str4 = !StringsKt.T(strA) ? strA : null;
                            if (str4 != null) {
                                in.swiggy.android.orderdetails.decx.a aVarA = cVarA.getAssets();
                                String str5 = (aVarA == null || (strA2 = aVarA.getAvatarUrl()) == null || StringsKt.T(strA2)) ? null : strA2;
                                in.swiggy.android.orderdetails.decx.a aVarA2 = cVarA.getAssets();
                                return new in.swiggy.android.orderdetails.decx.b(str, str2, str3, str4, str5, (aVarA2 == null || (strB2 = aVarA2.getIconUrl()) == null || StringsKt.T(strB2)) ? null : strB2);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int j(int i2, int[] iArr, int[] iArr2) {
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            long j3 = (((long) iArr[i3]) & 4294967295L) + (4294967295L & ((long) iArr2[i3])) + j2;
            iArr2[i3] = (int) j3;
            j2 = j3 >>> 32;
        }
        return (int) j2;
    }

    public static final List j0(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(CollectionsKt.U(list));
        }
        return EmptyList.f87280a;
    }

    public static void k(int i2, int i3, int i4, int[] iArr) {
        long j2 = (((long) i3) & 4294967295L) + (4294967295L & ((long) iArr[i4]));
        iArr[i4] = (int) j2;
        if ((j2 >>> 32) == 0) {
            return;
        }
        D(i2, i4 + 1, iArr);
    }

    public static final Map k0(Map map) {
        int size = map.size();
        if (size == 0) {
            return p0.c();
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.T(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static int l(int i2, int i3, int[] iArr) {
        long j2 = (((long) i3) & 4294967295L) + (4294967295L & ((long) iArr[0]));
        iArr[0] = (int) j2;
        if ((j2 >>> 32) == 0) {
            return 0;
        }
        return D(i2, 1, iArr);
    }

    public static final void l0(androidx.compose.ui.input.pointer.j jVar, long j2, Function1 function1, boolean z) {
        MotionEvent motionEventA = jVar.a();
        if (motionEventA == null) {
            com.google.gson.internal.c.t("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i2), -Float.intBitsToFloat(i3));
        function1.invoke(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        motionEventA.setAction(action);
    }

    public static final void m(RecyclerView recyclerView, Function1 function1) {
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            View view = (View) function1.invoke(Integer.valueOf(i2));
            if (view != null) {
                view.setTranslationX((-(((childAt.getWidth() / 2.0f) + childAt.getLeft()) - (recyclerView.getWidth() / 2.0f))) * 0.25f);
            }
        }
    }

    public static final b1 m0(Typography typography, m mVar) {
        typography.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(581828143);
        com.swiggy.android.dw.renderer.compose.theme.typography.f fVar = (com.swiggy.android.dw.renderer.compose.theme.typography.f) i0Var.k(com.swiggy.android.dw.renderer.compose.theme.typography.d.f25536a);
        i0Var.s(false);
        switch (com.swiggy.android.dw.renderer.compose.utils.c.f25554a[typography.ordinal()]) {
            case 1:
                return fVar.f25538a;
            case 2:
                return fVar.b;
            case 3:
                return fVar.f25539c;
            case 4:
                return fVar.f25544h;
            case 5:
                return fVar.f25543g;
            case 6:
                return fVar.f25540d;
            case 7:
                return fVar.f25545i;
            case 8:
                return fVar.f25542f;
            case 9:
                return fVar.f25541e;
            case 10:
                return fVar.f25546j;
            case 11:
                return fVar.f25547k;
            case 12:
                return fVar.f25548l;
            case 13:
                return fVar.f25549m;
            case 14:
                return fVar.n;
            case 15:
                return fVar.o;
            case 16:
                return fVar.p;
            case 17:
                return fVar.q;
            case 18:
                return fVar.r;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return fVar.s;
            case 20:
                return fVar.t;
            case 21:
                return fVar.u;
            case 22:
                return fVar.v;
            case 23:
                return fVar.w;
            case 24:
                return fVar.x;
            case 25:
                return fVar.y;
            case 26:
                return fVar.z;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return fVar.A;
            case 28:
                return fVar.B;
            case 29:
                return fVar.E;
            case 30:
                return fVar.F;
            case 31:
                return fVar.G;
            case 32:
                return fVar.H;
            case 33:
                return fVar.I;
            case 34:
                return fVar.J;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return fVar.K;
            case 36:
                return fVar.L;
            case 37:
                return fVar.C;
            case 38:
                return fVar.D;
            case 39:
                return fVar.M;
            case 40:
                return fVar.N;
            case RequestError.NO_DEV_KEY /* 41 */:
                return fVar.O;
            case 42:
                return fVar.P;
            case 43:
                return fVar.Q;
            case 44:
                return fVar.R;
            case 45:
                return fVar.w0;
            case 46:
                return fVar.x0;
            case 47:
                return fVar.y0;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return fVar.S;
            case 49:
                return fVar.U;
            case 50:
                return fVar.T;
            case 51:
                return fVar.V;
            case 52:
                return fVar.W;
            case 53:
                return fVar.X;
            case 54:
                return fVar.Y;
            case 55:
                return fVar.Z;
            case 56:
                return fVar.a0;
            case 57:
                return fVar.b0;
            case 58:
                return fVar.c0;
            case 59:
                return fVar.d0;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return fVar.e0;
            case 61:
                return fVar.f0;
            case 62:
                return fVar.i0;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return fVar.g0;
            case 64:
                return fVar.h0;
            case 65:
                return fVar.j0;
            case 66:
                return fVar.m0;
            case 67:
                return fVar.l0;
            case 68:
                return fVar.k0;
            case 69:
                return fVar.n0;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return fVar.o0;
            case 71:
                return fVar.p0;
            case 72:
                return fVar.q0;
            case 73:
                return fVar.r0;
            case 74:
                return fVar.s0;
            case 75:
                return fVar.t0;
            case 76:
                return fVar.u0;
            case 77:
                return fVar.v0;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static int n(int i2, int i3, int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = ((long) (-(i3 & 1))) & 4294967295L;
        long j3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            long j4 = (((long) iArr[i4]) & 4294967295L) + (((long) iArr2[i4]) & j2) + j3;
            iArr3[i4] = (int) j4;
            j3 = j4 >>> 32;
        }
        return (int) j3;
    }

    public static final in.swiggy.android.widget.griddishfirst.view.di.a n0(Dimension dimension) {
        dimension.getClass();
        int i2 = in.swiggy.android.widget.compose.kit.j.b[dimension.getType().ordinal()];
        if (i2 == 1) {
            switch (in.swiggy.android.widget.compose.kit.j.f69909a[dimension.getReference().ordinal()]) {
                case 1:
                    return new k2(dimension.getValue());
                case 2:
                    return new j2(dimension.getValue());
                case 3:
                    return new in.swiggy.android.widget.compose.kit.g2(dimension.getValue());
                case 4:
                    return new in.swiggy.android.widget.compose.kit.i2(dimension.getValue());
                case 5:
                    return new h2(dimension.getValue());
                case 6:
                    return new f2(dimension.getValue());
            }
        }
        if (i2 == 2) {
            return new e2(dimension.getValue());
        }
        return l2.b;
    }

    public static int o(int i2, int i3, int[] iArr) {
        while (i3 < i2) {
            int i4 = iArr[i3] - 1;
            iArr[i3] = i4;
            if (i4 != -1) {
                return 0;
            }
            i3++;
        }
        return -1;
    }

    public static final int o0(androidx.compose.foundation.lazy.u uVar) {
        List list = uVar.f4270k;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((androidx.compose.foundation.lazy.v) list.get(i3)).p;
        }
        return (i2 / list.size()) + uVar.q;
    }

    public static final io.ktor.http.w p(io.ktor.http.n nVar) {
        io.ktor.http.n nVar2 = new io.ktor.http.n(1);
        for (String str : ((Map) nVar.b).keySet()) {
            List listA = nVar.A(str);
            if (listA == null) {
                listA = EmptyList.f87280a;
            }
            String strD = io.ktor.http.a.d(0, 0, 15, str);
            List list = listA;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(io.ktor.http.a.d(0, 0, 11, (String) it.next()));
            }
            nVar2.b(strD, arrayList);
        }
        Map map = (Map) nVar2.b;
        map.getClass();
        return new io.ktor.http.x(map, true);
    }

    public static void p0(StringBuilder sb, HashMap map) {
        sb.append("{");
        boolean z = true;
        for (String str : map.keySet()) {
            if (!z) {
                sb.append(",");
            }
            String str2 = (String) map.get(str);
            a1.B(sb, "\"", str, "\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                a1.B(sb, "\"", str2, "\"");
            }
            z = false;
        }
        sb.append("}");
    }

    public static boolean q(int i2, int[] iArr, int[] iArr2) {
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            if (iArr[i3] != iArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static int[] r(BigInteger bigInteger, int i2) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i2) {
            kotlinx.io.a.w();
            return null;
        }
        int i3 = (i2 + 31) >> 5;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static long[] s(BigInteger bigInteger, int i2) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i2) {
            kotlinx.io.a.w();
            return null;
        }
        int i3 = (i2 + 63) >> 6;
        long[] jArr = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            jArr[i4] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return jArr;
    }

    public static String t(Context context, int i2) {
        context.getClass();
        if (i2 == i.dls_ic_veg_16dp || i2 == i.dls_ic_veg_12dp || i2 == in.swiggy.dls.componentkit.f.dls_ck_veg_white_16 || i2 == in.swiggy.dls.componentkit.f.dls_ck_veg_white_12) {
            String string = context.getString(in.swiggy.dls.componentkit.l.dls_ck_dietary_veg);
            string.getClass();
            return string;
        }
        if (i2 == i.dls_ic_non_veg_16dp || i2 == i.dls_ic_non_veg_12dp || i2 == in.swiggy.dls.componentkit.f.dls_ck_non_veg_white_16 || i2 == in.swiggy.dls.componentkit.f.dls_ck_non_veg_white_12) {
            String string2 = context.getString(in.swiggy.dls.componentkit.l.dls_ck_dietary_non_veg);
            string2.getClass();
            return string2;
        }
        if (i2 == i.dls_ic_egg_16dp || i2 == i.dls_ic_egg_12dp) {
            String string3 = context.getString(in.swiggy.dls.componentkit.l.dls_ck_dietary_egg);
            string3.getClass();
            return string3;
        }
        if (i2 != i.dls_ic_vegan_16dp && i2 != i.dls_ic_vegan_12dp) {
            return "";
        }
        String string4 = context.getString(in.swiggy.dls.componentkit.l.dls_ck_dietary_vegan);
        string4.getClass();
        return string4;
    }

    public static int u(int[] iArr) {
        return iArr[0] & 1;
    }

    public static int v(SharedPreferences sharedPreferences) {
        return Integer.valueOf(sharedPreferences.getInt("OrderInfoTooltipShownCountV2", 0)).intValue();
    }

    public static in.swiggy.address.v5.analytics.c w(in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue();
        in.swiggy.koordinates.core.e eVar = jVar.f84864a;
        in.swiggy.koordinates.compass.core.dataModels.q qVar = jVar.b;
        return new in.swiggy.address.v5.analytics.c(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null, Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b));
    }

    public static String x(in.swiggy.address.v5.ui.errorDialog.data.h hVar) {
        hVar.getClass();
        if (hVar.equals(in.swiggy.address.v5.ui.errorDialog.data.a.f29034a)) {
            return "dismiss";
        }
        if (hVar.equals(in.swiggy.address.v5.ui.errorDialog.data.b.f29035a)) {
            return "go_back";
        }
        if (hVar.equals(in.swiggy.address.v5.ui.errorDialog.data.c.f29036a) || hVar.equals(in.swiggy.address.v5.ui.errorDialog.data.d.f29037a) || (hVar instanceof in.swiggy.address.v5.ui.errorDialog.data.e) || (hVar instanceof in.swiggy.address.v5.ui.errorDialog.data.f)) {
            return "retry";
        }
        if (hVar.equals(in.swiggy.address.v5.ui.errorDialog.data.g.f29040a)) {
            return "search_manually";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static GpsState y(in.swiggy.address.ui.addAddress.b bVar) {
        bVar.getClass();
        if (bVar.equals(in.swiggy.address.ui.addAddress.a.f28862a)) {
            return GpsState.ALL_GRANTED;
        }
        if (bVar.equals(in.swiggy.address.ui.addAddress.c.f28863a)) {
            return GpsState.GPS_ENABLE_REQUIRED;
        }
        if (bVar.equals(in.swiggy.address.ui.addAddress.d.f28864a)) {
            return GpsState.LOCATION_PERMISSION_REQUIRED;
        }
        if (bVar.equals(in.swiggy.address.ui.addAddress.e.f28865a)) {
            return GpsState.PRECISE_LOCATION_PERMISSION_REQUIRED;
        }
        if (bVar.equals(in.swiggy.address.ui.addAddress.f.f28866a)) {
            return null;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static DecimalFormatSymbols z(Locale locale) {
        return DecimalFormatSymbols.getInstance(locale);
    }
}
