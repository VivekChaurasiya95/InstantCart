package in.swiggy.android.menu.header;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.camera.camera2.internal.t1;
import androidx.camera.core.impl.c1;
import androidx.camera.core.impl.d1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.q3;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.fragment.app.FragmentActivity;
import coil3.size.Scale;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.swiggy.android.dw.renderer.compose.theme.typography.SizeMultiplier;
import com.swiggy.android.dw.renderer.compose.theme.typography.TextStyleV2;
import com.swiggy.android.dw.renderer.compose.theme.typography.V2TypographyRenderingMode;
import com.swiggy.android.dw.renderer.view.DynamicWidget;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.view.SwiggySwipeRefreshLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s implements androidx.arch.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f55995a = 0;
    public static in.swiggy.android.dls.icon.compose.b b;

    public static final com.swiggy.android.dw.renderer.compose.theme.typography.c A(TextStyleV2 textStyleV2, androidx.compose.ui.text.font.t tVar) {
        switch (com.swiggy.android.dw.renderer.compose.theme.typography.g.f25550a[textStyleV2.ordinal()]) {
            case 1:
            case 2:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(2.0d, 1.26f, -40.0f, tVar);
            case 3:
            case 4:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(1.5d, 1.27f, -40.0f, tVar);
            case 5:
            case 6:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(1.25d, 1.28f, -40.0f, tVar);
            case 7:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(1.125d, 1.32f, -2.812f, tVar);
            case 8:
            case 9:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(1.125d, 1.333f, -2.812f, tVar);
            case 10:
            case 11:
            case 12:
            case 13:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(1.0d, 1.375f, -40.0f, tVar);
            case 14:
            case 15:
            case 16:
            case 17:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.875d, 1.4286f, -2.5f, tVar);
            case 18:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.75d, 1.5f, -2.344f, tVar);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 20:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.75d, 1.5f, -2.5f, tVar);
            case 21:
            case 22:
            case 23:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.75d, 1.3f, -2.5f, tVar);
            case 24:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.75d, 1.3f, 0.5f, tVar);
            case 25:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.75d, 1.3f, -40.0f, tVar);
            case 26:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 28:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.625d, 1.5f, -2.5f, tVar);
            case 29:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(2.0d, 1.0f, 4.16f, tVar);
            case 30:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(1.5d, 1.0f, 2.34375f, tVar);
            case 31:
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(1.25d, 1.0f, 1.5625f, tVar);
            default:
                androidx.compose.ui.text.font.t tVar2 = androidx.compose.ui.text.font.t.b;
                return new com.swiggy.android.dw.renderer.compose.theme.typography.c(0.75d, 1.5f, -2.344f, androidx.compose.ui.text.font.t.f8454h);
        }
    }

    public static String[] B(Context context, String str, Bundle bundle) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i2 = bundle.getInt(str, -1);
        if (i2 == -1) {
            in.swiggy.android.instamart_widgets.di.b.h0("QuirkSettingsLoader", "Resource ID not found for key: ".concat(str));
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i2);
        } catch (Resources.NotFoundException e2) {
            in.swiggy.android.instamart_widgets.di.b.i0("QuirkSettingsLoader", "Quirk class names resource not found: " + i2, e2);
            return new String[0];
        }
    }

    public static final ArrayList C(Map map, Function1 function1) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            androidx.navigation.j jVar = (androidx.navigation.j) entry.getValue();
            Boolean boolValueOf = jVar != null ? Boolean.valueOf(jVar.b) : null;
            boolValueOf.getClass();
            if (!boolValueOf.booleanValue() && !jVar.f11047c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) function1.invoke((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final int D(float f2, float f3, float f4, boolean z) {
        if (z) {
            f3 = f4;
        }
        return kotlin.math.c.b(f3 * f2);
    }

    public static HashSet E(String[] strArr) {
        Class<?> cls;
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
                if (!c1.class.isAssignableFrom(cls)) {
                    in.swiggy.android.instamart_widgets.di.b.h0("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
                    cls = null;
                }
            } catch (ClassNotFoundException e2) {
                in.swiggy.android.instamart_widgets.di.b.i0("QuirkSettingsLoader", "Class not found: " + str, e2);
            }
            if (cls != null) {
                hashSet.add(cls);
            }
        }
        return hashSet;
    }

    public static final void F(View view, boolean z) {
        view.getClass();
        view.animate().cancel();
        if (z) {
            RotateAnimation rotateAnimation = new RotateAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(350L);
            rotateAnimation.setFillAfter(true);
            rotateAnimation.setInterpolator(new DecelerateInterpolator());
            view.startAnimation(rotateAnimation);
            return;
        }
        RotateAnimation rotateAnimation2 = new RotateAnimation(180.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation2.setDuration(350L);
        rotateAnimation2.setFillAfter(true);
        rotateAnimation2.setInterpolator(new DecelerateInterpolator());
        view.startAnimation(rotateAnimation2);
    }

    public static final void G(DynamicWidget dynamicWidget, com.swiggy.android.dw.schema.model.v2.l lVar, in.swiggy.android.mxn.feature.dynamicwidget.i iVar) {
        dynamicWidget.getClass();
        if (iVar == null || lVar == null) {
            return;
        }
        if (dynamicWidget.getChildCount() > 0) {
            dynamicWidget.removeAllViews();
        }
        Context context = dynamicWidget.getContext();
        context.getClass();
        dynamicWidget.g(iVar.W3(context), lVar, iVar.f58807e.getTemplatingConfig());
    }

    public static final void H(SwiggySwipeRefreshLayout swiggySwipeRefreshLayout, Integer num) {
        swiggySwipeRefreshLayout.getClass();
        if (num != null) {
            swiggySwipeRefreshLayout.setColorSchemeColors(swiggySwipeRefreshLayout.getContext().getColor(num.intValue()));
        }
    }

    public static final void I(androidx.swiperefreshlayout.widget.m mVar, androidx.swiperefreshlayout.widget.l lVar) {
        mVar.getClass();
        mVar.setOnRefreshListener(lVar);
    }

    public static final void J(androidx.swiperefreshlayout.widget.m mVar, boolean z) {
        mVar.getClass();
        mVar.setRefreshing(z);
    }

    public static final com.swiggy.android.dw.renderer.compose.theme.typography.f K(V2TypographyRenderingMode v2TypographyRenderingMode) {
        v2TypographyRenderingMode.getClass();
        SizeMultiplier sizeMultiplier = SizeMultiplier.MEDIUM_MOBILE_MULTIPLIER;
        long jO0 = com.google.android.gms.dynamite.f.o0(36);
        long jH0 = com.google.android.gms.dynamite.f.h0(-0.02d);
        long jO1 = com.google.android.gms.dynamite.f.o0(40);
        androidx.compose.ui.text.font.m mVar = com.swiggy.android.dw.renderer.compose.theme.typography.e.f25537a;
        androidx.compose.ui.text.font.t tVar = androidx.compose.ui.text.font.t.b;
        androidx.compose.ui.text.font.t tVar2 = androidx.compose.ui.text.font.t.f8458l;
        b1 b1Var = new b1(0L, jO0, tVar2, null, mVar, jH0, 0L, null, null, 0, jO1, null, null, 0, 16645977);
        b1 b1Var2 = new b1(0L, com.google.android.gms.dynamite.f.o0(28), tVar2, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(32), null, null, 0, 16645977);
        b1 b1Var3 = new b1(0L, com.google.android.gms.dynamite.f.o0(24), tVar2, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(28), null, null, 0, 16645977);
        b1 b1Var4 = new b1(0L, com.google.android.gms.dynamite.f.o0(20), tVar2, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(24), null, null, 0, 16645977);
        long jO2 = com.google.android.gms.dynamite.f.o0(18);
        long jH1 = com.google.android.gms.dynamite.f.h0(-0.02d);
        long jO3 = com.google.android.gms.dynamite.f.o0(20);
        androidx.compose.ui.text.font.t tVar3 = androidx.compose.ui.text.font.t.f8456j;
        b1 b1Var5 = new b1(0L, jO2, tVar3, null, mVar, jH1, 0L, null, null, 0, jO3, null, null, 0, 16645977);
        b1 b1Var6 = new b1(0L, com.google.android.gms.dynamite.f.o0(18), tVar2, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(20), null, null, 0, 16645977);
        long jO4 = com.google.android.gms.dynamite.f.o0(24);
        long jH2 = com.google.android.gms.dynamite.f.h0(-0.02d);
        long jO5 = com.google.android.gms.dynamite.f.o0(28);
        androidx.compose.ui.text.font.t tVar4 = androidx.compose.ui.text.font.t.f8453g;
        b1 b1Var7 = new b1(0L, jO4, tVar4, null, mVar, jH2, 0L, null, null, 0, jO5, null, null, 0, 16645977);
        long jO6 = com.google.android.gms.dynamite.f.o0(24);
        long jH3 = com.google.android.gms.dynamite.f.h0(-0.02d);
        long jO7 = com.google.android.gms.dynamite.f.o0(28);
        androidx.compose.ui.text.font.t tVar5 = androidx.compose.ui.text.font.t.f8454h;
        b1 b1Var8 = new b1(0L, jO6, tVar5, null, mVar, jH3, 0L, null, null, 0, jO7, null, null, 0, 16645977);
        b1 b1Var9 = new b1(0L, com.google.android.gms.dynamite.f.o0(20), tVar5, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(24), null, null, 0, 16645977);
        b1 b1Var10 = new b1(0L, com.google.android.gms.dynamite.f.o0(18), tVar4, null, mVar, com.google.android.gms.dynamite.f.h0(-0.03d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(24), null, null, 0, 16645977);
        b1 b1Var11 = new b1(0L, com.google.android.gms.dynamite.f.o0(18), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.03d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(24), null, null, 0, 16645977);
        b1 b1Var12 = new b1(0L, com.google.android.gms.dynamite.f.o0(16), tVar4, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(19), null, null, 0, 16645977);
        b1 b1Var13 = new b1(0L, com.google.android.gms.dynamite.f.o0(16), tVar5, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(19), null, null, 0, 16645977);
        b1 b1Var14 = new b1(0L, com.google.android.gms.dynamite.f.o0(16), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(19), null, null, 0, 16645977);
        b1 b1Var15 = new b1(0L, com.google.android.gms.dynamite.f.o0(14), tVar4, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(18), null, null, 0, 16645977);
        b1 b1Var16 = new b1(0L, com.google.android.gms.dynamite.f.o0(14), tVar5, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(18), null, null, 0, 16645977);
        b1 b1Var17 = new b1(0L, com.google.android.gms.dynamite.f.o0(14), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(18), null, null, 0, 16645977);
        b1 b1Var18 = new b1(0L, com.google.android.gms.dynamite.f.o0(13), tVar4, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(16), null, null, 0, 16645977);
        b1 b1Var19 = new b1(0L, com.google.android.gms.dynamite.f.o0(13), tVar5, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(16), null, null, 0, 16645977);
        b1 b1Var20 = new b1(0L, com.google.android.gms.dynamite.f.o0(13), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(16), null, null, 0, 16645977);
        b1 b1Var21 = new b1(0L, com.google.android.gms.dynamite.f.o0(12), tVar5, null, mVar, com.google.android.gms.dynamite.f.o0(2), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(16), null, null, 0, 16645977);
        b1 b1Var22 = new b1(0L, com.google.android.gms.dynamite.f.o0(18), tVar2, null, mVar, 0L, 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(24), null, null, 0, 16646105);
        b1 b1Var23 = new b1(0L, com.google.android.gms.dynamite.f.o0(18), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(24), null, null, 0, 16645977);
        b1 b1Var24 = new b1(0L, com.google.android.gms.dynamite.f.o0(16), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(20), null, null, 0, 16645977);
        b1 b1Var25 = new b1(0L, com.google.android.gms.dynamite.f.o0(16), tVar2, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(20), null, null, 0, 16645977);
        b1 b1Var26 = new b1(0L, com.google.android.gms.dynamite.f.o0(14), tVar2, null, mVar, com.google.android.gms.dynamite.f.h0(-0.01d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(20), null, null, 0, 16645977);
        b1 b1Var27 = new b1(0L, com.google.android.gms.dynamite.f.o0(14), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.01d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(20), null, null, 0, 16645977);
        b1 b1Var28 = new b1(0L, com.google.android.gms.dynamite.f.o0(13), tVar3, null, mVar, com.google.android.gms.dynamite.f.h0(-0.01d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(16), null, null, 0, 16645977);
        b1 b1Var29 = new b1(0L, com.google.android.gms.dynamite.f.o0(11), tVar2, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(14), null, null, 0, 16645977);
        b1 b1Var30 = new b1(0L, com.google.android.gms.dynamite.f.o0(10), tVar4, null, mVar, com.google.android.gms.dynamite.f.h0(-0.02d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(12), null, null, 0, 16645977);
        b1 b1Var31 = new b1(0L, com.google.android.gms.dynamite.f.n0(19.5d), tVar2, null, mVar, com.google.android.gms.dynamite.f.n0(-0.1d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(22), null, null, 0, 16645977);
        b1 b1Var32 = new b1(0L, com.google.android.gms.dynamite.f.o0(16), tVar2, null, mVar, com.google.android.gms.dynamite.f.n0(-0.1d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(20), null, null, 0, 16645977);
        b1 b1Var33 = new b1(0L, com.google.android.gms.dynamite.f.o0(14), tVar2, null, mVar, com.google.android.gms.dynamite.f.n0(-0.1d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(16), null, null, 0, 16645977);
        b1 b1Var34 = new b1(0L, com.google.android.gms.dynamite.f.o0(13), tVar3, null, mVar, com.google.android.gms.dynamite.f.n0(-0.32d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(15), null, null, 0, 16645977);
        b1 b1Var35 = new b1(0L, com.google.android.gms.dynamite.f.o0(11), tVar2, null, mVar, com.google.android.gms.dynamite.f.n0(-0.08d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(12), null, null, 0, 16645977);
        b1 b1Var36 = new b1(0L, com.google.android.gms.dynamite.f.o0(11), tVar3, null, mVar, com.google.android.gms.dynamite.f.n0(-0.03d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(12), null, null, 0, 16645977);
        b1 b1Var37 = new b1(0L, com.google.android.gms.dynamite.f.o0(10), tVar3, null, mVar, com.google.android.gms.dynamite.f.n0(-0.2d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(10), null, null, 0, 16645977);
        b1 b1Var38 = new b1(0L, com.google.android.gms.dynamite.f.o0(11), tVar5, null, mVar, com.google.android.gms.dynamite.f.n0(-0.7d), 0L, null, null, 0, com.google.android.gms.dynamite.f.o0(11), null, null, 0, 16645977);
        b1 b1VarL = L(v2TypographyRenderingMode, TextStyleV2.HERO_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL2 = L(v2TypographyRenderingMode, TextStyleV2.HERO_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL3 = L(v2TypographyRenderingMode, TextStyleV2.HEADER1_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL4 = L(v2TypographyRenderingMode, TextStyleV2.HEADER1_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL5 = L(v2TypographyRenderingMode, TextStyleV2.HEADER2_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL6 = L(v2TypographyRenderingMode, TextStyleV2.HEADER2_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL7 = L(v2TypographyRenderingMode, TextStyleV2.SUBHEADING1_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL8 = L(v2TypographyRenderingMode, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        b1 b1VarL9 = L(v2TypographyRenderingMode, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL10 = L(v2TypographyRenderingMode, TextStyleV2.SUBHEADING2_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL11 = L(v2TypographyRenderingMode, TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        b1 b1VarL12 = L(v2TypographyRenderingMode, TextStyleV2.SUBHEADING2_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL13 = L(v2TypographyRenderingMode, TextStyleV2.BODY1_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL14 = L(v2TypographyRenderingMode, TextStyleV2.BODY1_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        b1 b1VarL15 = L(v2TypographyRenderingMode, TextStyleV2.BODY1_NEUTRAL_REGULAR, sizeMultiplier, tVar4, null, 48);
        b1 b1VarL16 = L(v2TypographyRenderingMode, TextStyleV2.BODY1_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL17 = L(v2TypographyRenderingMode, TextStyleV2.BODY2_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL18 = L(v2TypographyRenderingMode, TextStyleV2.BODY2_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        b1 b1VarL19 = L(v2TypographyRenderingMode, TextStyleV2.BODY2_NEUTRAL_REGULAR, sizeMultiplier, tVar4, null, 48);
        b1 b1VarL20 = L(v2TypographyRenderingMode, TextStyleV2.BODY2_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL21 = L(v2TypographyRenderingMode, TextStyleV2.BODY3_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        b1 b1VarL22 = L(v2TypographyRenderingMode, TextStyleV2.BODY3_NEUTRAL_REGULAR, sizeMultiplier, tVar4, null, 48);
        b1 b1VarL23 = L(v2TypographyRenderingMode, TextStyleV2.BODY3_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL24 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL25 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL26 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        b1 b1VarL27 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, sizeMultiplier, tVar4, null, 48);
        b1 b1VarL28 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_SMALL_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL29 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        b1 b1VarL30 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD_SPACED, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL31 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL32 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_SMALL_NEUTRAL_REGULAR, sizeMultiplier, tVar4, null, 48);
        b1 b1VarL33 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_TIGHT_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL34 = L(v2TypographyRenderingMode, TextStyleV2.CAPTION_NEUTRAL_BLACK, sizeMultiplier, tVar2, null, 48);
        b1 b1VarL35 = L(v2TypographyRenderingMode, TextStyleV2.CAPTION_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL36 = L(v2TypographyRenderingMode, TextStyleV2.OVERLINE_NEUTRAL_BOLD, sizeMultiplier, tVar3, null, 48);
        b1 b1VarL37 = L(v2TypographyRenderingMode, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, sizeMultiplier, tVar5, null, 48);
        TextStyleV2 textStyleV2 = TextStyleV2.HEADER_H2_BIGGER;
        androidx.compose.ui.text.font.m mVar2 = com.swiggy.android.dw.renderer.compose.theme.typography.e.b;
        return new com.swiggy.android.dw.renderer.compose.theme.typography.f(b1Var, b1Var2, b1Var3, b1Var4, b1Var5, b1Var6, b1Var7, b1Var8, b1Var9, b1Var10, b1Var11, b1Var12, b1Var13, b1Var14, b1Var15, b1Var16, b1Var17, b1Var18, b1Var19, b1Var20, b1Var21, b1Var22, b1Var23, b1Var24, b1Var25, b1Var26, b1Var27, b1Var28, b1Var29, b1Var30, b1Var31, b1Var32, b1Var33, b1Var34, b1Var35, b1Var36, b1Var37, b1Var38, b1VarL, b1VarL2, b1VarL3, b1VarL4, b1VarL5, b1VarL6, b1VarL7, b1VarL8, b1VarL9, b1VarL10, b1VarL11, b1VarL12, b1VarL13, b1VarL16, b1VarL14, b1VarL15, b1VarL17, b1VarL18, b1VarL19, b1VarL20, b1VarL21, b1VarL22, b1VarL23, b1VarL24, b1VarL26, b1VarL25, b1VarL36, b1VarL27, b1VarL28, b1VarL29, b1VarL30, b1VarL31, b1VarL32, b1VarL33, b1VarL34, b1VarL35, b1VarL37, L(v2TypographyRenderingMode, textStyleV2, sizeMultiplier, tVar2, mVar2, 32), L(v2TypographyRenderingMode, TextStyleV2.HEADER_H3_BIGGER, sizeMultiplier, tVar2, mVar2, 32), L(v2TypographyRenderingMode, TextStyleV2.HEADER_H4_BIGGER, sizeMultiplier, tVar2, mVar2, 32));
    }

    public static b1 L(V2TypographyRenderingMode v2TypographyRenderingMode, TextStyleV2 textStyleV2, SizeMultiplier sizeMultiplier, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.m mVar, int i2) {
        long jN0;
        long jF0;
        long jO0;
        int i3;
        androidx.compose.ui.text.font.m mVar2 = (i2 & 16) != 0 ? com.swiggy.android.dw.renderer.compose.theme.typography.e.f25537a : mVar;
        com.swiggy.android.dw.renderer.compose.theme.typography.c cVarA = A(textStyleV2, tVar);
        int[] iArr = com.swiggy.android.dw.renderer.compose.theme.typography.g.b;
        int i4 = iArr[v2TypographyRenderingMode.ordinal()];
        if (i4 == 1) {
            jN0 = com.google.android.gms.dynamite.f.n0(cVarA.f25533a * ((double) sizeMultiplier.getBaseSize()));
        } else {
            if (i4 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            jN0 = com.google.android.gms.dynamite.f.n0(textStyleV2.getMultiplier().getMultiplier() * ((double) sizeMultiplier.getBaseSize()));
        }
        int i5 = iArr[v2TypographyRenderingMode.ordinal()];
        if (i5 == 1) {
            com.swiggy.android.dw.renderer.compose.theme.typography.c cVarA2 = A(textStyleV2, tVar);
            jF0 = com.google.android.gms.dynamite.f.F0(4294967296L, ((float) cVarA2.f25533a) / cVarA2.f25534c);
        } else {
            if (i5 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            float characterSpacing = 1.0f / textStyleV2.getCharacterSpacing();
            float f2 = 0.003f;
            switch (com.swiggy.android.dw.renderer.compose.theme.typography.g.f25550a[textStyleV2.ordinal()]) {
                case 14:
                    f2 = 0.0128f;
                    break;
                case 15:
                    f2 = 0.0054f;
                    break;
                case 16:
                    f2 = 0.0051f;
                    break;
                case 17:
                    f2 = 0.0065f;
                    break;
                case 18:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    break;
                case 20:
                    f2 = -0.001f;
                    break;
                case 21:
                    f2 = 0.01f;
                    break;
                case 22:
                case 24:
                    f2 = 0.008f;
                    break;
                case 23:
                    f2 = 0.005f;
                    break;
                case 25:
                    f2 = 0.0035f;
                    break;
                case 26:
                    f2 = 0.0032f;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    f2 = 0.0075f;
                    break;
                case 28:
                    f2 = 0.002f;
                    break;
                case 29:
                case 30:
                case 31:
                default:
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    break;
                case 32:
                    f2 = 0.0196f;
                    break;
                case 33:
                    f2 = 0.0082f;
                    break;
                case 34:
                    f2 = 0.0154f;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    f2 = 0.0115f;
                    break;
                case 36:
                    f2 = 0.013f;
                    break;
            }
            jF0 = com.google.android.gms.dynamite.f.F0(8589934592L, characterSpacing + f2);
        }
        int i6 = iArr[v2TypographyRenderingMode.ordinal()];
        if (i6 == 1) {
            com.swiggy.android.dw.renderer.compose.theme.typography.c cVarA3 = A(textStyleV2, tVar);
            jO0 = com.google.android.gms.dynamite.f.o0(kotlin.math.c.a(((double) cVarA3.b) * cVarA3.f25533a * ((double) sizeMultiplier.getBaseSize())));
        } else {
            if (i6 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            int[] iArr2 = com.swiggy.android.dw.renderer.compose.theme.typography.g.f25550a;
            switch (iArr2[textStyleV2.ordinal()]) {
                case 29:
                case 30:
                case 31:
                    jO0 = androidx.compose.ui.unit.o.f8739c;
                    break;
                default:
                    double multiplier = textStyleV2.getMultiplier().getMultiplier() * ((double) sizeMultiplier.getBaseSize()) * ((double) textStyleV2.getLineHeightMultiplier());
                    int i7 = iArr2[textStyleV2.ordinal()];
                    double d2 = -0.2d;
                    if (i7 != 3 && i7 != 4) {
                        switch (i7) {
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                                d2 = -0.4d;
                                break;
                            case 18:
                            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            case 20:
                                break;
                            default:
                                switch (i7) {
                                    case 32:
                                    case 33:
                                    case 34:
                                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                                    case 36:
                                        break;
                                    default:
                                        d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                        break;
                                }
                                break;
                        }
                    }
                    jO0 = com.google.android.gms.dynamite.f.n0(multiplier + d2);
                    break;
            }
        }
        long j2 = jO0;
        V2TypographyRenderingMode v2TypographyRenderingMode2 = V2TypographyRenderingMode.LEGACY;
        if (v2TypographyRenderingMode == v2TypographyRenderingMode2) {
            i3 = 0;
        } else {
            switch (com.swiggy.android.dw.renderer.compose.theme.typography.g.f25550a[textStyleV2.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                    i3 = androidx.compose.ui.text.style.e.f8649c;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return 0;
            }
        }
        return new b1(0L, jN0, v2TypographyRenderingMode == v2TypographyRenderingMode2 ? cVarA.f25535d : tVar, null, mVar2, jF0, 0L, null, null, 0, j2, null, null, i3, 14548825);
    }

    public static final in.swiggy.android.tejas.oldapi.models.cart.a M(kotlinx.serialization.json.l lVar) {
        kotlinx.serialization.json.z zVar = lVar instanceof kotlinx.serialization.json.z ? (kotlinx.serialization.json.z) lVar : null;
        if (zVar == null) {
            return null;
        }
        in.swiggy.android.tejas.oldapi.models.cart.a aVar = new in.swiggy.android.tejas.oldapi.models.cart.a();
        Object obj = zVar.get("offer_id");
        kotlinx.serialization.json.d0 d0Var = obj instanceof kotlinx.serialization.json.d0 ? (kotlinx.serialization.json.d0) obj : null;
        aVar.offerId = d0Var != null ? kotlinx.serialization.json.m.f(d0Var) : null;
        Object obj2 = zVar.get("customer_optin");
        aVar.customerOptin = N(obj2 instanceof kotlinx.serialization.json.d0 ? (kotlinx.serialization.json.d0) obj2 : null);
        Object obj3 = zVar.get("disable_auto_apply");
        Boolean boolN = N(obj3 instanceof kotlinx.serialization.json.d0 ? (kotlinx.serialization.json.d0) obj3 : null);
        aVar.disableAutoApply = boolN;
        if (aVar.offerId == null && aVar.customerOptin == null && boolN == null) {
            return null;
        }
        return aVar;
    }

    public static final Boolean N(kotlinx.serialization.json.d0 d0Var) {
        String strF;
        if (d0Var != null) {
            kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.json.m.f88698a;
            Boolean boolB = kotlinx.serialization.json.internal.a0.b(d0Var.a());
            if (boolB != null) {
                return boolB;
            }
        }
        if (d0Var == null || (strF = kotlinx.serialization.json.m.f(d0Var)) == null) {
            return null;
        }
        String lowerCase = strF.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 48) {
            if (iHashCode != 49) {
                if (iHashCode != 3569038) {
                    if (iHashCode != 97196323 || !lowerCase.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                        return null;
                    }
                } else if (!lowerCase.equals("true")) {
                    return null;
                }
            } else if (!lowerCase.equals("1")) {
                return null;
            }
            return Boolean.TRUE;
        }
        if (!lowerCase.equals("0")) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static int O(coil3.size.c cVar, Scale scale) {
        if (cVar instanceof coil3.size.a) {
            return ((coil3.size.a) cVar).f13846a;
        }
        int i2 = coil3.decode.g.f13541a[scale.ordinal()];
        if (i2 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i2 == 2) {
            return Integer.MAX_VALUE;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public static long P(long j2) {
        return in.swiggy.android.dovoucher.di.a.f(16, in.swiggy.android.dovoucher.di.a.f(8, in.swiggy.android.dovoucher.di.a.f(4, in.swiggy.android.dovoucher.di.a.f(2, in.swiggy.android.dovoucher.di.a.f(1, j2, 2459565876494606882L), 868082074056920076L), 67555025218437360L), 280375465148160L), 4294901760L);
    }

    public static final void a(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1814557448);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.restaurant.address.compose.a.ic_restaurant_address_location, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA0, null, n2.p(nVar, 8.0f, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.f(), 5), i0Var, 440, 56);
            n1.a(i0Var, n2.s(nVar, 8.0f));
            i0Var = i0Var;
            com.facebook.internal.x.g(str, in.swiggy.android.dls.textview.TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 432, 0, 8176);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.f(str, i2, 2);
        }
    }

    public static final void b(in.swiggy.android.widget.restaurant.address.compose.kit.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.restaurant.address.compose.kit.a aVar2;
        androidx.compose.ui.q qVar2;
        y1 y1VarW;
        Function2 e0Var;
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2022605205);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = aVar.f76769a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(-1337581513);
                i0Var.s(false);
                float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(aVar.f76770c);
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(14);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(androidx.compose.ui.semantics.r.b(qVarE, true, (Function1) objU), androidx.compose.ui.graphics.i0.b(aVar.b), androidx.compose.ui.graphics.i0.b), 16.0f, 18.0f, 16.0f, fN0);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
                i0Var.j0(-390334973);
                String str = aVar.f76771d;
                in.swiggy.android.dls.textview.TextStyleV2 textStyleV2 = in.swiggy.android.dls.textview.TextStyleV2.BODY2_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                qVar2 = nVar;
                com.facebook.internal.x.g(str, textStyleV2, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                n1.a(i0Var, n2.g(qVar2, 1.0f));
                aVar2 = aVar;
                com.facebook.internal.x.g(aVar2.f76772e, in.swiggy.android.dls.textview.TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var.s(false);
                a(aVar2.f76773f, i0Var, 0);
                i0Var.s(true);
            } else {
                x0.D(i0Var, -1335331440, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    e0Var = new in.swiggy.android.widget.grid.dish.first.compose.j0(aVar, i2, 17);
                }
            }
            y1VarW.f6839d = e0Var;
        }
        aVar2 = aVar;
        i0Var.c0();
        qVar2 = qVar;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            e0Var = new in.swiggy.android.widget.grid.dish.first.compose.e0(aVar2, qVar2, i2, 27);
            y1VarW.f6839d = e0Var;
        }
    }

    public static final void c(q3 q3Var, androidx.compose.runtime.m mVar, int i2) {
        q3Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1962035591);
        int i3 = (i0Var.g(q3Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.menupage.fragment.g.c(androidx.compose.runtime.internal.g.d(148360758, new in.swiggy.android.composer.feature.manageAddress.ui.h(q3Var), i0Var), i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.manageAddress.ui.h(q3Var, i2);
        }
    }

    public static void d(FragmentActivity fragmentActivity, Function1 function1) {
        fragmentActivity.getClass();
        fragmentActivity.getOnBackPressedDispatcher().b(new androidx.activity.j0(1, function1), fragmentActivity);
    }

    public static final void e(DynamicWidget dynamicWidget, in.swiggy.android.mxn.feature.dynamicwidget.e eVar) {
        dynamicWidget.getClass();
        if (eVar == null) {
            return;
        }
        Object tag = dynamicWidget.getTag(in.swiggy.android.dynamicwidget.shared.b.dw_lottie_owner_vm);
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar2 = tag instanceof in.swiggy.android.mxn.feature.dynamicwidget.e ? (in.swiggy.android.mxn.feature.dynamicwidget.e) tag : null;
        if (eVar2 != null && eVar2 != eVar && ((Boolean) eVar2.X1.getF87262a()).booleanValue()) {
            eVar2.A1 = null;
        }
        dynamicWidget.setTag(in.swiggy.android.dynamicwidget.shared.b.dw_lottie_owner_vm, eVar);
        if (((Boolean) eVar.X1.getF87262a()).booleanValue()) {
            eVar.A1 = new WeakReference(dynamicWidget);
        }
    }

    public static final CursorAnchorInfo f(CursorAnchorInfo.Builder builder, androidx.compose.ui.text.input.y yVar, androidx.compose.ui.text.input.r rVar, androidx.compose.ui.text.x0 x0Var, Matrix matrix, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2, boolean z, boolean z2, boolean z3, boolean z4) {
        builder.reset();
        builder.setMatrix(matrix);
        long j2 = yVar.b;
        a1 a1Var = yVar.f8541c;
        int iF = a1.f(j2);
        builder.setSelectionRange(iF, a1.e(yVar.b));
        if (z && iF >= 0) {
            int iB = rVar.b(iF);
            androidx.compose.ui.geometry.c cVarC = x0Var.c(iB);
            float fC = kotlin.ranges.r.c(cVarC.f6993a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (x0Var.f8701c >> 32));
            boolean zK = k(cVar, fC, cVarC.b);
            boolean zK2 = k(cVar, fC, cVarC.f6995d);
            boolean z5 = x0Var.a(iB) == ResolvedTextDirection.Rtl;
            int i2 = (zK || zK2) ? 1 : 0;
            if (!zK || !zK2) {
                i2 |= 2;
            }
            if (z5) {
                i2 |= 4;
            }
            float f2 = cVarC.b;
            float f3 = cVarC.f6995d;
            builder.setInsertionMarkerLocation(fC, f2, f3, f3, i2);
        }
        if (z2) {
            int iF2 = a1Var != null ? a1.f(a1Var.f8309a) : -1;
            int iE = a1Var != null ? a1.e(a1Var.f8309a) : -1;
            if (iF2 >= 0 && iF2 < iE) {
                builder.setComposingText(iF2, yVar.f8540a.b.subSequence(iF2, iE));
                int iB2 = rVar.b(iF2);
                int iB3 = rVar.b(iE);
                float[] fArr = new float[(iB3 - iB2) * 4];
                x0Var.b.a(com.facebook.appevents.j.e(iB2, iB3), fArr);
                for (int i3 = iF2; i3 < iE; i3++) {
                    int iB4 = rVar.b(i3);
                    int i4 = (iB4 - iB2) * 4;
                    float f4 = fArr[i4];
                    float f5 = fArr[i4 + 1];
                    float f6 = fArr[i4 + 2];
                    float f7 = fArr[i4 + 3];
                    int i5 = (f4 < cVar.f6994c ? 1 : 0) & (cVar.f6993a < f6 ? 1 : 0) & (cVar.b < f7 ? 1 : 0) & (f5 < cVar.f6995d ? 1 : 0);
                    if (!k(cVar, f4, f5) || !k(cVar, f6, f7)) {
                        i5 |= 2;
                    }
                    if (x0Var.a(iB4) == ResolvedTextDirection.Rtl) {
                        i5 |= 4;
                    }
                    builder.addCharacterBounds(i3, f4, f5, f6, f7, i5);
                }
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33 && z3) {
            t1.i(builder, cVar2);
        }
        if (i6 >= 34 && z4) {
            androidx.camera.core.imagecapture.g.a(builder, x0Var, cVar);
        }
        return builder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.google.android.exoplayer2.upstream.m g(com.google.android.exoplayer2.source.dash.manifest.m mVar, String str, com.google.android.exoplayer2.source.dash.manifest.j jVar, int i2) {
        Map map = Collections.EMPTY_MAP;
        Uri uriP = com.google.android.exoplayer2.util.b.p(str, jVar.f18367c);
        long j2 = jVar.f18366a;
        long j3 = jVar.b;
        String strA = mVar.a();
        if (strA == null) {
            strA = com.google.android.exoplayer2.util.b.p(((com.google.android.exoplayer2.source.dash.manifest.b) mVar.b.get(0)).f18328a, jVar.f18367c).toString();
        }
        String str2 = strA;
        com.google.android.exoplayer2.util.c.k(uriP, "The uri must be set.");
        return new com.google.android.exoplayer2.upstream.m(uriP, 0L, 1, null, map, j2, j3, str2, i2);
    }

    public static d1 h(Context context, Bundle bundle) {
        boolean z = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrB = B(context, "androidx.camera.core.quirks.FORCE_ENABLED", bundle);
        String[] strArrB2 = B(context, "androidx.camera.core.quirks.FORCE_DISABLED", bundle);
        in.swiggy.android.instamart_widgets.di.b.s("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        in.swiggy.android.instamart_widgets.di.b.s("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z);
        in.swiggy.android.instamart_widgets.di.b.s("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrB));
        in.swiggy.android.instamart_widgets.di.b.s("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrB2));
        return new d1(z, new HashSet(E(strArrB)), new HashSet(E(strArrB2)));
    }

    public static final long i(int i2, int i3, coil3.size.f fVar, Scale scale, coil3.size.f fVar2) {
        int i4;
        int i5;
        if (!Intrinsics.e(fVar, coil3.size.f.f13848c)) {
            i2 = O(fVar.f13849a, scale);
            i3 = O(fVar.b, scale);
        }
        coil3.size.c cVar = fVar2.f13849a;
        coil3.size.c cVar2 = fVar2.b;
        if ((cVar instanceof coil3.size.a) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i5 = ((coil3.size.a) cVar).f13846a)) {
            i2 = i5;
        }
        if ((cVar2 instanceof coil3.size.a) && i3 != Integer.MIN_VALUE && i3 != Integer.MAX_VALUE && i3 > (i4 = ((coil3.size.a) cVar2).f13846a)) {
            i3 = i4;
        }
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final double j(int i2, int i3, int i4, int i5, Scale scale, coil3.size.f fVar) {
        double dMax;
        double d2 = i2;
        double d3 = ((double) i4) / d2;
        double d4 = i3;
        double d5 = ((double) i5) / d4;
        int i6 = coil3.decode.g.f13541a[scale.ordinal()];
        if (i6 == 1) {
            dMax = Math.max(d3, d5);
        } else {
            if (i6 != 2) {
                androidx.work.impl.model.p.j();
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            dMax = Math.min(d3, d5);
        }
        coil3.size.c cVar = fVar.f13849a;
        if (cVar instanceof coil3.size.a) {
            double d6 = ((double) ((coil3.size.a) cVar).f13846a) / d2;
            if (dMax > d6) {
                dMax = d6;
            }
        }
        coil3.size.c cVar2 = fVar.b;
        if (cVar2 instanceof coil3.size.a) {
            double d7 = ((double) ((coil3.size.a) cVar2).f13846a) / d4;
            if (dMax > d7) {
                return d7;
            }
        }
        return dMax;
    }

    public static final boolean k(androidx.compose.ui.geometry.c cVar, float f2, float f3) {
        float f4 = cVar.f6993a;
        if (f2 > cVar.f6994c || f4 > f2) {
            return false;
        }
        return f3 <= cVar.f6995d && cVar.b <= f3;
    }

    public static final androidx.compose.ui.q l(androidx.compose.ui.q qVar, String str) {
        qVar.getClass();
        str.getClass();
        return androidx.compose.ui.semantics.r.b(qVar, false, new androidx.compose.material.i1(str, 15));
    }

    public static void m(LinkedHashMap linkedHashMap, String str, in.swiggy.android.tejas.commons.feature.g gVar) {
        String strG;
        Integer intOrNull;
        String strValueOf;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("ppid", str);
        linkedHashMap.put("oos_flag", (gVar != null ? gVar.getInventoryStatus() : null) == InventoryStatus.INVENTORY_STATUS_IN_STOCK ? "no" : "yes");
        if (gVar == null || (strG = gVar.getSubtext()) == null) {
            strG = "";
        }
        try {
            List listD0 = StringsKt.d0(strG, new char[]{SafeJsonPrimitive.NULL_CHAR});
            if (!listD0.isEmpty() && (intOrNull = StringsKt.toIntOrNull((String) listD0.get(0))) != null && (strValueOf = String.valueOf(intOrNull.intValue())) != null) {
                str2 = strValueOf;
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        linkedHashMap.put("stock_left", str2);
    }

    public static long n(int i2) {
        int iE = in.swiggy.android.dovoucher.di.a.e(in.swiggy.android.dovoucher.di.a.e(in.swiggy.android.dovoucher.di.a.e(in.swiggy.android.dovoucher.di.a.e(i2, 65280, 8), 15728880, 4), 202116108, 2), 572662306, 1);
        return ((((long) (iE >>> 1)) & 1431655765) << 32) | (1431655765 & ((long) iE));
    }

    public static void o(int i2, long j2, long[] jArr) {
        long jF = in.swiggy.android.dovoucher.di.a.f(1, in.swiggy.android.dovoucher.di.a.f(2, in.swiggy.android.dovoucher.di.a.f(4, in.swiggy.android.dovoucher.di.a.f(8, in.swiggy.android.dovoucher.di.a.f(16, j2, 4294901760L), 280375465148160L), 67555025218437360L), 868082074056920076L), 2459565876494606882L);
        jArr[i2] = jF & 6148914691236517205L;
        jArr[i2 + 1] = (jF >>> 1) & 6148914691236517205L;
    }

    public static void p(int i2, long[] jArr, long[] jArr2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            o(i3, jArr[i4], jArr2);
            i3 += 2;
        }
    }

    public static void q(int i2, long j2, long[] jArr) {
        long jF = in.swiggy.android.dovoucher.di.a.f(1, in.swiggy.android.dovoucher.di.a.f(2, in.swiggy.android.dovoucher.di.a.f(4, in.swiggy.android.dovoucher.di.a.f(8, in.swiggy.android.dovoucher.di.a.f(16, j2, 4294901760L), 280375465148160L), 67555025218437360L), 868082074056920076L), 2459565876494606882L);
        jArr[i2] = jF & (-6148914691236517206L);
        jArr[i2 + 1] = (jF << 1) & (-6148914691236517206L);
    }

    public static Object r(Future future) {
        if (future.isDone()) {
            return com.facebook.appevents.f.F(future);
        }
        defpackage.e.f(in.swiggy.android.discovery.viewmodels.l.B("Future was expected to be done: %s", future));
        return null;
    }

    public static final long s(f.b bVar) {
        DragEvent dragEvent = (DragEvent) bVar.f27420a;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
    }

    public static in.swiggy.android.tejas.commons.feature.g t(in.swiggy.android.tejas.commons.feature.e eVar) {
        eVar.getClass();
        String strE = eVar.getSelectedVariantId();
        List listD = eVar.getOptions();
        Object obj = null;
        if (listD == null) {
            return null;
        }
        for (Object obj2 : listD) {
            if (Intrinsics.e(((in.swiggy.android.tejas.commons.feature.g) obj2).getId(), strE)) {
                obj = obj2;
                break;
            }
        }
        return (in.swiggy.android.tejas.commons.feature.g) obj;
    }

    public static String u(in.swiggy.android.tejas.commons.feature.c cVar, in.swiggy.android.tejas.commons.feature.e eVar) {
        in.swiggy.android.tejas.commons.feature.e eVar2;
        String strH;
        List listA;
        List listA2;
        Object next;
        eVar.getClass();
        in.swiggy.android.tejas.commons.feature.g gVar = null;
        Object obj = null;
        if (cVar == null || (listA2 = cVar.getPresentationInfo()) == null) {
            eVar2 = null;
        } else {
            Iterator it = listA2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((in.swiggy.android.tejas.commons.feature.e) next).getId(), eVar.getId()));
            eVar2 = (in.swiggy.android.tejas.commons.feature.e) next;
        }
        int iIndexOf = (cVar == null || (listA = cVar.getPresentationInfo()) == null) ? -1 : listA.indexOf(eVar2) + 1;
        String strF = eVar.getTitle();
        String str = "";
        if (strF == null) {
            strF = "";
        }
        List listD = eVar.getOptions();
        if (listD != null) {
            for (Object obj2 : listD) {
                if (Intrinsics.e(((in.swiggy.android.tejas.commons.feature.g) obj2).getId(), eVar.getSelectedVariantId())) {
                    obj = obj2;
                    break;
                }
            }
            gVar = (in.swiggy.android.tejas.commons.feature.g) obj;
        }
        List listD2 = eVar.getOptions();
        int iIndexOf2 = listD2 != null ? listD2.indexOf(gVar) + 1 : -1;
        if (gVar != null && (strH = gVar.getText()) != null) {
            str = strH;
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.z.c(kotlin.collections.p0.g(new Pair("attribute_name", strF), new Pair("attribute_rank", Integer.valueOf(iIndexOf)), new Pair("tile_name", str), new Pair("tile_position", Integer.valueOf(iIndexOf2)))));
        strC.getClass();
        return strC;
    }

    public static String v(int i2, int i3, in.swiggy.android.tejas.commons.feature.e eVar, in.swiggy.android.tejas.commons.feature.g gVar) {
        gVar.getClass();
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.z.c(kotlin.collections.p0.g(new Pair("attribute_name", eVar.getTitle()), new Pair("attribute_rank", Integer.valueOf(i2 + 1)), new Pair("tile_name", gVar.getText()), new Pair("tile_position", Integer.valueOf(i3 + 1)))));
        strC.getClass();
        return strC;
    }

    public static final boolean w(ThemeType themeType) {
        return themeType == ThemeType.DARK || themeType == ThemeType.DINEOUT_DARK;
    }

    public static final boolean x(ApiSource apiSource) {
        apiSource.getClass();
        return apiSource == ApiSource.PullToRefresh;
    }

    public static void y(Activity activity, String str, String str2, String str3, String str4) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) RatingActivity.class);
        intent.putExtra("rate_title", str);
        intent.putExtra("rate_subtitle", str2);
        intent.putExtra("rate_button_title", str3);
        intent.putExtra("rate_skip_title", str4);
        activity.startActivity(intent);
    }

    public static void z(Context context) {
        context.getClass();
        context.startActivity(new Intent(context, (Class<?>) FileStorageListingActivity.class));
    }
}
