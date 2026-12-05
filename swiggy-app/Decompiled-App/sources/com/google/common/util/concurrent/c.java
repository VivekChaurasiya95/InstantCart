package com.google.common.util.concurrent;

import android.animation.ValueAnimator;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.compose.r;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.text.g1;
import androidx.compose.material.b2;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.u0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.k0;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.w1;
import com.facebook.AccessToken;
import com.facebook.internal.x;
import com.google.android.exoplayer2.ui.b0;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.nimbusds.jose.util.Base64;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.common.c0;
import in.swiggy.android.dagger.a9;
import in.swiggy.android.dagger.b9;
import in.swiggy.android.dagger.h9;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.h0;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.android.track.v4.service.s;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.android.widget.compose.kit.d0;
import in.swiggy.android.widget.compose.kit.v;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.overlay.v2.OverlayV2;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonDecodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static androidx.compose.ui.graphics.i f23137a = null;
    public static androidx.compose.ui.graphics.c b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static androidx.compose.ui.graphics.drawscope.b f23138c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f23139d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f23140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f23141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f23142g;

    public static final r A(androidx.activity.result.contract.a aVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        Object cVar;
        androidx.activity.result.contract.a aVar2;
        t.w(aVar, mVar);
        h1 h1VarW = t.w(function1, mVar);
        int i3 = 0;
        Object[] objArr = new Object[0];
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new androidx.activity.compose.b(i3);
            i0Var.t0(objU);
        }
        String str = (String) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU, i0Var, 48);
        androidx.activity.result.h hVar = (androidx.activity.result.h) i0Var.k(androidx.activity.compose.p.f154a);
        if (hVar == null) {
            i0Var.j0(1213380307);
            Object baseContext = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof androidx.activity.result.h) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            hVar = (androidx.activity.result.h) baseContext;
        } else {
            i0Var.j0(1213379439);
        }
        i0Var.s(false);
        if (hVar == null) {
            defpackage.e.f("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        androidx.activity.result.g activityResultRegistry = hVar.getActivityResultRegistry();
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new androidx.activity.compose.a();
            i0Var.t0(objU2);
        }
        androidx.activity.compose.a aVar3 = (androidx.activity.compose.a) objU2;
        Object objU3 = i0Var.U();
        if (objU3 == w0Var) {
            objU3 = new r(aVar3);
            i0Var.t0(objU3);
        }
        r rVar = (r) objU3;
        boolean zI = i0Var.i(aVar3) | i0Var.i(activityResultRegistry) | i0Var.g(str) | i0Var.i(aVar) | i0Var.g(h1VarW);
        Object objU4 = i0Var.U();
        if (zI || objU4 == w0Var) {
            aVar2 = aVar;
            cVar = new androidx.activity.compose.c(aVar3, activityResultRegistry, str, aVar2, h1VarW, 0);
            i0Var.t0(cVar);
        } else {
            cVar = objU4;
            aVar2 = aVar;
        }
        androidx.compose.runtime.j.c(activityResultRegistry, str, aVar2, (Function1) cVar, i0Var);
        return rVar;
    }

    public static final void B(int i2, View view, Function0 function0) {
        LifecycleCoroutineScope lifecycleScope;
        view.getClass();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
        if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        view.setOnClickListener(new b0(new in.swiggy.android.commons.extension.a(new Ref$ObjectRef(), lifecycleScope, i2, new b2(4, function0)), 6));
    }

    public static final void D(in.swiggy.android.track.v4.service.l lVar, OrderTrackingStatusCardView orderTrackingStatusCardView) {
        boolean zP = lVar.p();
        TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
        if (zP) {
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            float f2 = trackOrderFragmentV4.getResources().getDisplayMetrics().density;
            FrameLayout frameLayout = hVar.L;
            frameLayout.getClass();
            MapView mapView = hVar.E;
            mapView.getClass();
            FrameLayout miniMapHolder = orderTrackingStatusCardView.getMiniMapHolder();
            ViewParent parent = mapView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(mapView);
            }
            miniMapHolder.addView(mapView, new FrameLayout.LayoutParams(-1, -1));
            miniMapHolder.setClipToOutline(true);
            miniMapHolder.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(16, f2 * 16.0f, false));
            frameLayout.setVisibility(4);
            mapView.invalidate();
        }
    }

    public static final void E(final in.swiggy.android.track.v4.service.l lVar) {
        WeakReference weakReference;
        final OrderTrackingStatusCardView orderTrackingStatusCardView;
        boolean zP = lVar.p();
        TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
        if (!zP || (weakReference = lVar.f67273i) == null || (orderTrackingStatusCardView = (OrderTrackingStatusCardView) weakReference.get()) == null) {
            return;
        }
        final in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
        final float f2 = trackOrderFragmentV4.getResources().getDisplayMetrics().density;
        final int dimensionPixelSize = trackOrderFragmentV4.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_mini_map_width);
        final int i2 = (int) ((orderTrackingStatusCardView.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f80784j.getVisibility() == 0 ? 92.0f : 151.0f) * f2);
        final FrameLayout frameLayout = hVar.L;
        frameLayout.getClass();
        ValueAnimator valueAnimator = lVar.f67275k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        o(lVar, false, false);
        trackOrderFragmentV4.D1().i(true);
        Function0 function0 = new Function0() { // from class: in.swiggy.android.track.v4.service.extension.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                l lVar2 = lVar;
                TrackOrderFragmentV4 trackOrderFragmentV5 = lVar2.f67267c;
                s sVarD1 = trackOrderFragmentV5.D1();
                int i3 = dimensionPixelSize;
                int i4 = i2;
                sVarD1.m(i3, i4, 0, false);
                hVar.K.setVisibility(4);
                FrameLayout frameLayout2 = frameLayout;
                ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                layoutParams.width = i3;
                layoutParams.height = i4;
                frameLayout2.setLayoutParams(layoutParams);
                frameLayout2.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(16, f2 * 16.0f, false));
                frameLayout2.setClipToOutline(true);
                OrderTrackingStatusCardView orderTrackingStatusCardView2 = orderTrackingStatusCardView;
                com.google.common.util.concurrent.c.D(lVar2, orderTrackingStatusCardView2);
                ((p) trackOrderFragmentV5.u1()).S3(true, false);
                frameLayout2.post(new com.moengage.pushbase.activities.d(26, lVar2, frameLayout2, orderTrackingStatusCardView2));
                return Unit.f87273a;
            }
        };
        orderTrackingStatusCardView.getMiniMapHolder().setVisibility(0);
        orderTrackingStatusCardView.requestLayout();
        orderTrackingStatusCardView.post(new in.swiggy.android.splashrevamped.helper.e(4, lVar, function0));
    }

    public static LinkedList F(List list) throws ParseException {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            if (obj == null) {
                throw new ParseException(androidx.camera.camera2.internal.l.j(i2, "The X.509 certificate at position ", " must not be null"), 0);
            }
            if (!(obj instanceof String)) {
                throw new ParseException(androidx.camera.camera2.internal.l.j(i2, "The X.509 certificate at position ", " must be encoded as a Base64 string"), 0);
            }
            linkedList.add(new Base64((String) obj));
        }
        return linkedList;
    }

    public static final in.swiggy.android.instamart.config.l G() {
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        Object objB = null;
        if (!StringsKt.T("{\"isEnabled\":true,\"maxPerSession\":1,\"maxPerUserLifetime\":2,\"triggerMode\":\"thresholdPercentage\",\"minTriggerDelay\":2,\"thresholdPercentage\":0.25,\"upAnimationDuration\":0.5,\"holdDuration\":3,\"downAnimationDuration\":0.3,\"offset\":84,\"labelText\":\"Swipe up to see more\",\"overlay\":{\"isEnabled\":true,\"height\":84,\"color\":\"#000000\",\"startAlpha\":0,\"midAlpha\":0.6,\"endAlpha\":1,\"gradientStartLocation\":0,\"midLocation\":0.3,\"startPoint\":{\"x\":0.5,\"y\":0},\"endPoint\":{\"x\":0.5,\"y\":1}}}")) {
            try {
                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                objB = rVar2.b("{\"isEnabled\":true,\"maxPerSession\":1,\"maxPerUserLifetime\":2,\"triggerMode\":\"thresholdPercentage\",\"minTriggerDelay\":2,\"thresholdPercentage\":0.25,\"upAnimationDuration\":0.5,\"holdDuration\":3,\"downAnimationDuration\":0.3,\"offset\":84,\"labelText\":\"Swipe up to see more\",\"overlay\":{\"isEnabled\":true,\"height\":84,\"color\":\"#000000\",\"startAlpha\":0,\"midAlpha\":0.6,\"endAlpha\":1,\"gradientStartLocation\":0,\"midLocation\":0.3,\"startPoint\":{\"x\":0.5,\"y\":0},\"endPoint\":{\"x\":0.5,\"y\":1}}}", in.swiggy.android.instamart.config.l.Companion.serializer());
            } catch (Throwable th) {
                w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
            }
        }
        in.swiggy.android.instamart.config.l lVar = (in.swiggy.android.instamart.config.l) objB;
        return lVar == null ? new in.swiggy.android.instamart.config.l() : lVar;
    }

    public static final void a(String str, Function1 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1644377869);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var.k(i1.f8067i);
            q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(androidx.compose.foundation.layout.k.l(n2.e(qVar, 1.0f), 16.0f, 2.0f), 56.0f), androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.gms.dynamite.f.b0(i0Var).Q1(), androidx.compose.ui.graphics.i0.b), 1.0f, com.google.android.gms.dynamite.f.b0(i0Var).m1(), androidx.compose.foundation.shape.g.b(12.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarF);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.listingkit.e.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                in.swiggy.android.listingkit.e.b = bVar;
            }
            IconColor iconColor = IconColor.TEXT_COLOR_LOW_EMPHASIS;
            in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), iconColor, false, i0Var, 3504, 16);
            q qVarO = androidx.compose.foundation.layout.k.o(new r1(1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
            int iJ2 = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                defpackage.w.A(iJ2, i0Var, iJ2, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            q qVarE = n2.e(nVar, 1.0f);
            b1 b1VarB = b1.b(com.google.android.gms.dynamite.f.q0(i0Var).o, com.google.android.gms.dynamite.f.b0(i0Var).B(), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
            androidx.compose.ui.graphics.b1 b1Var = new androidx.compose.ui.graphics.b1(com.google.android.gms.dynamite.f.b0(i0Var).I());
            int i4 = 0;
            androidx.compose.foundation.text.h1 h1Var = new androidx.compose.foundation.text.h1(i4, i4, 3, 119);
            boolean zI = i0Var.i(jVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.a(jVar, 6);
                i0Var.t0(objU);
            }
            in.swiggy.dls.common_component_kit.view.a.a(str, function1, qVarE, false, b1VarB, h1Var, new g1((Function1) null, (Function1) null, (Function1) null, (Function1) objU, (Function1) null, 47), true, 0, 0, null, null, b1Var, null, false, i0Var, (i3 & 14) | 102236544 | (i3 & 112), 114200);
            i0Var = i0Var;
            if (str.length() == 0) {
                i0Var.j0(212563269);
                x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.search_contacts), TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
            } else {
                i0Var.j0(209450187);
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(i2, 24, qVar, (Object) str, (kotlin.f) function1);
        }
    }

    public static final void b(String str, in.swiggy.android.track.deliveryInstructions.a aVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1626021160);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.i(aVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            u.b(com.facebook.appevents.codeless.i.L(n2.f3607c, 1.5f), null, androidx.compose.ui.graphics.i0.c(2158405292L), 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(249858668, new in.swiggy.android.composer.feature.deliveryInstructions.ui.d(str, aVar), i0Var), i0Var, 1573254, 58);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.deliveryInstructions.ui.d(str, aVar, i2);
        }
    }

    public static final void c(in.swiggy.android.widget.faq.compose.g gVar, Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        Function0 function3;
        gVar.getClass();
        y2 y2Var = gVar.f71429d;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1581698962);
        int i3 = i2 | (i0Var.g(gVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) y2Var.getValue()).booleanValue() ? 180.0f : 0.0f, null, "rotation", null, i0Var, 3072, 22);
            int i4 = 6;
            v vVar = new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(d0.c(nVar, gVar, vVar, function0, 4), 1.0f);
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(3, function1);
                i0Var.t0(objU);
            }
            Function0 function4 = (Function0) objU;
            qVarE.getClass();
            function4.getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.j.a(qVarE, t1.a(), new e0(i4, function4)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function10);
            q qVarE2 = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function6);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function7);
            androidx.activity.a.u(iHashCode2, i0Var, function8, i0Var, function9);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function10);
            androidx.compose.ui.n nVar2 = nVar;
            x.g(gVar.f71427a, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.COLOR_SLATE_75, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.faq.compose.l.dropdown_faq, i0Var, 0), null, androidx.compose.foundation.layout.k.o(androidx.compose.ui.draw.h.d(nVar2, ((Number) y2VarB.getValue()).floatValue()), 5.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), com.google.android.gms.dynamite.f.b0(i0Var).I(), i0Var, 56, 0);
            i0Var = i0Var;
            i0Var.s(true);
            if (((Boolean) y2Var.getValue()).booleanValue()) {
                i0Var.j0(-1652995002);
                i0Var.j0(-607511662);
                androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
                dVar.c(gVar.b);
                s0 s0Var = new s0(com.google.android.gms.dynamite.f.b0(i0Var).H(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                StringBuilder sb = dVar.f8393a;
                dVar.a(s0Var, 0, sb.length());
                in.swiggy.android.widget.faq.compose.d dVar2 = gVar.f71428c;
                String str = dVar2.f71422a;
                i0Var.j0(1446113387);
                dVar.c(" ");
                int length = sb.length();
                dVar.c(str);
                int length2 = sb.length();
                dVar.f8394c.add(new androidx.compose.ui.text.c("URL", length, length2, new u0(dVar2.b)));
                dVar.a(new s0(com.google.android.gms.dynamite.f.b0(i0Var).H(), 0L, androidx.compose.ui.text.font.t.f8456j, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61434), length, length2);
                i0Var.s(false);
                androidx.compose.ui.text.h hVarJ = dVar.j();
                i0Var.s(false);
                boolean zG = i0Var.g(hVarJ);
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    objU2 = t.p(null);
                    i0Var.t0(objU2);
                }
                h1 h1Var = (h1) objU2;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                boolean zG2 = ((i3 & 7168) == 2048) | i0Var.g(h1Var) | i0Var.g(hVarJ);
                Object objU3 = i0Var.U();
                if (zG2 || objU3 == w0Var) {
                    function3 = function2;
                    objU3 = new in.swiggy.android.widget.faq.compose.j(hVarJ, function3, h1Var);
                    i0Var.t0(objU3);
                } else {
                    function3 = function2;
                }
                q qVarB = f0.b(qVarO2, hVarJ, function3, (PointerInputEventHandler) objU3);
                boolean zG3 = i0Var.g(h1Var);
                Object objU4 = i0Var.U();
                if (zG3 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(20, h1Var);
                    i0Var.t0(objU4);
                }
                nVar2 = nVar2;
                x.d(qVarB, hVarJ, textStyleV2, textColor, 0, null, 0, false, (Function1) objU4, null, false, i0Var, 3456, 1776);
                i0Var = i0Var;
            } else {
                i0Var.j0(-1657072742);
            }
            i0Var.s(false);
            n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(com.swiggy.gandalf.widgets.v2.h.l(nVar2, 16.0f, i0Var, nVar2, 1.0f), 1.0f), com.google.android.gms.dynamite.f.b0(i0Var).w1(), androidx.compose.ui.graphics.i0.b));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.v(i2, 1, gVar, function0, function1, function2);
        }
    }

    public static final void d(in.swiggy.android.widget.faq.compose.k kVar, Function1 function1, Function1 function2, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        kVar.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1685365213);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(kVar) ? 4 : 2) | i2 : i2;
        int i4 = i2 & 48;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        if (i4 == 0) {
            i3 |= i0Var.g(nVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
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
            int i5 = 256;
            x.g(kVar.f71440d, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var = i0Var;
            i0Var.j0(-1197991079);
            int i6 = 0;
            for (Object obj : kVar.f71441e) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.widget.faq.compose.g gVar = (in.swiggy.android.widget.faq.compose.g) obj;
                boolean zE = ((i3 & 896) == i5) | i0Var.e(i6);
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zE || objU == w0Var) {
                    objU = new c0(i6, 9, function1);
                    i0Var.t0(objU);
                }
                Function0 function4 = (Function0) objU;
                boolean zE2 = ((i3 & 7168) == 2048) | i0Var.e(i6);
                Object objU2 = i0Var.U();
                if (zE2 || objU2 == w0Var) {
                    objU2 = new c0(i6, 10, function2);
                    i0Var.t0(objU2);
                }
                Function0 function5 = (Function0) objU2;
                boolean zE3 = ((57344 & i3) == 16384) | i0Var.e(i6);
                Object objU3 = i0Var.U();
                if (zE3 || objU3 == w0Var) {
                    objU3 = new c0(i6, 11, function3);
                    i0Var.t0(objU3);
                }
                c(gVar, function4, function5, (Function0) objU3, i0Var, 0);
                i6 = i7;
                i5 = 256;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(kVar, function1, function2, function3, i2);
        }
    }

    public static final void e(in.swiggy.android.widget.menu.empty.filter.compose.f fVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.menu.empty.filter.compose.a aVar;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1976050933);
        int i3 = i2 | (i0Var.g(fVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            if (fVar.equals(in.swiggy.android.widget.menu.empty.filter.compose.b.f75159a)) {
                i0Var.j0(-2079664720);
                aVar = new in.swiggy.android.widget.menu.empty.filter.compose.a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_empty_menu_title), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_empty_menu_subtitle), null);
                i0Var.s(false);
            } else if (fVar.equals(in.swiggy.android.widget.menu.empty.filter.compose.c.f75160a)) {
                i0Var.j0(-2079656387);
                aVar = new in.swiggy.android.widget.menu.empty.filter.compose.a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_multiple_title), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_multiple_subtitle), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_remove_all));
                i0Var.s(false);
            } else if (fVar.equals(in.swiggy.android.widget.menu.empty.filter.compose.d.f75161a)) {
                i0Var.j0(-2079646564);
                aVar = new in.swiggy.android.widget.menu.empty.filter.compose.a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_single_inline_title), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_single_subtitle), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_remove));
                i0Var.s(false);
            } else {
                if (!(fVar instanceof in.swiggy.android.widget.menu.empty.filter.compose.e)) {
                    throw defpackage.w.y(-2079665376, i0Var, false);
                }
                i0Var.j0(-2079636703);
                aVar = new in.swiggy.android.widget.menu.empty.filter.compose.a(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_single_named_title, new Object[]{((in.swiggy.android.widget.menu.empty.filter.compose.e) fVar).f75162a}, i0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_single_subtitle), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.empty.filter.compose.g.menu_empty_filter_remove));
                i0Var.s(false);
            }
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(qVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 64.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 112.0f, 5);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.foodcommons.d.ic_empty_filter_state_illustration, i0Var, 0);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.p.a(cVarA0, null, n2.p(nVar, 250.0f, 136.0f), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), nVar, 24.0f));
            in.swiggy.android.widget.menu.empty.filter.compose.a aVar2 = aVar;
            x.g(aVar.f75157a, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 294.0f, 1, nVar), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8064);
            i0Var.j0(1043118094);
            n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), nVar, 12.0f));
            x.g(aVar2.b, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
            i0Var = i0Var;
            String str = aVar2.f75158c;
            if (str == null) {
                i0Var.j0(-1928210010);
            } else {
                i0Var.j0(-1928210009);
                i0Var.j0(1043118094);
                n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), nVar, 24.0f));
                in.swiggy.android.instamart_widgets.di.b.i(new y(in.swiggy.android.dls.compose.superbutton.n.f44511e, new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c), in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792), null, null, null, null, null, i0Var, 0, 62);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(fVar, function0, qVar, i2, 25);
        }
    }

    public static final String f(in.swiggy.android.compose.instamart.print.viewmodel.v vVar) {
        if (vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.n) {
            return "system error";
        }
        if (vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.u) {
            return ((in.swiggy.android.compose.instamart.print.viewmodel.u) vVar).f33714c;
        }
        if (vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.q) {
            return "file_count";
        }
        if (vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.r) {
            return "total_size";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    public static final void g(ImageCard imageCard, in.swiggy.dls.componentkit.overlay.v2.d dVar) {
        in.swiggy.dls.componentkit.overlay.v2.types.a aVar;
        in.swiggy.android.listingkit.rv.a aVarJ;
        imageCard.getClass();
        if (dVar == null) {
            in.swiggy.android.dls.databinding.i iVar = imageCard.f45168a;
            iVar.f44999d.setVisibility(8);
            iVar.f45000e.setVisibility(8);
            iVar.f44998c.setVisibility(8);
            return;
        }
        in.swiggy.dls.componentkit.overlay.j jVar = dVar.f81500e;
        if (jVar instanceof in.swiggy.dls.componentkit.overlay.i) {
            aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(3);
        } else if (jVar instanceof in.swiggy.dls.componentkit.overlay.h) {
            aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(2);
        } else if (jVar instanceof in.swiggy.dls.componentkit.overlay.a) {
            aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(0);
        } else {
            if (!(jVar instanceof in.swiggy.dls.componentkit.overlay.b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(1);
        }
        if (imageCard.b()) {
            Context context = imageCard.getContext();
            context.getClass();
            if (androidx.work.impl.utils.a.c(context) instanceof in.swiggy.dls.componentkit.b) {
                Context context2 = imageCard.getContext();
                context2.getClass();
                ComponentCallbacks2 componentCallbacks2C = androidx.work.impl.utils.a.c(context2);
                componentCallbacks2C.getClass();
                aVarJ = ((in.swiggy.dls.componentkit.b) componentCallbacks2C).J(in.swiggy.dls.componentkit.i.dls_ck_overlay_v2_for_stubbing);
            } else {
                aVarJ = null;
            }
        } else {
            aVarJ = null;
        }
        View viewA = imageCard.a(in.swiggy.dls.componentkit.i.dls_ck_overlay_v2_for_stubbing, aVarJ);
        OverlayV2 overlayV2 = viewA instanceof OverlayV2 ? (OverlayV2) viewA : null;
        if (overlayV2 != null) {
            overlayV2.setOverlaySizeHelper(aVar);
        }
        if (overlayV2 != null) {
            overlayV2.setDataModel(dVar);
        }
    }

    public static String h(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(str2, str3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("NuxExtensions", e2);
            return str;
        }
    }

    public static final void i(View view, Function2 function2) {
        view.getClass();
        k0 k0Var = new k0(function2);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view, k0Var);
    }

    public static final Object j(io.reactivex.t tVar, kotlin.coroutines.d dVar) {
        int i2 = 1;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        h9 h9Var = new h9(i2, new b9(mVar, 10));
        h9 h9Var2 = new h9(i2, new b9(mVar, 11));
        tVar.getClass();
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(h9Var, h9Var2);
        tVar.c(consumerSingleObserver);
        mVar.v(new a9(consumerSingleObserver, 5));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public static com.facebook.p k(String str, AccessToken accessToken, String str2) {
        String str3;
        if (str == null) {
            return null;
        }
        String str4 = com.facebook.p.f16375j;
        com.facebook.p pVarM = com.moengage.pushbase.a.M(accessToken, String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1)), null, null);
        Bundle bundle = pVarM.f16380d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("tree", str);
        Context contextA = com.facebook.k.a();
        try {
            str3 = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0).versionName;
            str3.getClass();
        } catch (PackageManager.NameNotFoundException unused) {
            str3 = "";
        }
        bundle.putString("app_version", str3);
        bundle.putString("platform", "android");
        bundle.putString("request_type", "app_indexing");
        bundle.putString("device_session_id", com.facebook.appevents.codeless.d.a());
        pVarM.f16380d = bundle;
        pVarM.j(new com.facebook.n(2));
        return pVarM;
    }

    public static final int l(float f2) {
        return kotlin.math.c.b(f2) * (-1);
    }

    public static InputConnection m(AppCompatEditText appCompatEditText, InputConnection inputConnection, EditorInfo editorInfo) {
        androidx.camera.core.b0 b0Var = new androidx.camera.core.b0(appCompatEditText, 7);
        if (Build.VERSION.SDK_INT >= 25) {
            return new androidx.core.view.inputmethod.c(inputConnection, b0Var);
        }
        return androidx.core.view.inputmethod.b.a(editorInfo).length == 0 ? inputConnection : new androidx.core.view.inputmethod.d(inputConnection, b0Var);
    }

    public static final void n(MapView mapView, FrameLayout frameLayout) {
        mapView.getClass();
        frameLayout.getClass();
        if (mapView.getParent() != frameLayout) {
            ViewParent parent = mapView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(mapView);
            }
            frameLayout.addView(mapView, new FrameLayout.LayoutParams(-1, -1));
            mapView.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            mapView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            mapView.setClipToOutline(false);
            mapView.setOutlineProvider(ViewOutlineProvider.BOUNDS);
            return;
        }
        ViewGroup.LayoutParams layoutParams = mapView.getLayoutParams();
        if (layoutParams.width != -1 || layoutParams.height != -1) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            mapView.setLayoutParams(layoutParams);
        }
        mapView.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        mapView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        mapView.setClipToOutline(false);
        mapView.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    public static final void o(in.swiggy.android.track.v4.service.l lVar, boolean z, boolean z2) {
        lVar.getClass();
        if (lVar.p()) {
            LinearLayout linearLayout = ((in.swiggy.android.track.databinding.h) lVar.f67267c.t1()).U.C;
            linearLayout.getClass();
            float f2 = z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            linearLayout.animate().cancel();
            if (z2) {
                linearLayout.animate().alpha(f2).setDuration(350L).start();
            } else {
                linearLayout.setAlpha(f2);
            }
        }
    }

    public static final View p(RecyclerView recyclerView, int i2) {
        w1 w1VarL;
        w1 w1VarM;
        View viewC;
        if (recyclerView.getChildCount() != 0 && recyclerView.isLaidOut()) {
            d1 layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager == null || (viewC = layoutManager.C(i2)) == null) && (((w1VarL = recyclerView.L(i2)) == null || (viewC = w1VarL.f11577a) == null) && ((w1VarM = recyclerView.M(i2, false)) == null || (viewC = w1VarM.f11577a) == null))) {
                viewC = null;
            }
            if (viewC != null && viewC.isLaidOut()) {
                return viewC;
            }
        }
        return null;
    }

    public static final Intent q(Context context, String str) {
        context.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        listQueryIntentActivities.getClass();
        Iterator<T> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
            String str2 = activityInfo.packageName;
            String str3 = activityInfo.name;
            str2.getClass();
            String string = context.getResources().getString(in.swiggy.android.dash.l.package_name_subtext_swiggy);
            string.getClass();
            if (StringsKt.K(str2, string, true)) {
                arrayList2.add(new ComponentName(str2, str3));
            } else {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.setComponent(new ComponentName(str2, str3));
                intent2.setPackage(str2);
                arrayList.add(intent2);
            }
        }
        Intent intentCreateChooser = Intent.createChooser(intent, context.getResources().getString(in.swiggy.android.dash.l.browser_intent_chooser_title));
        intentCreateChooser.getClass();
        intentCreateChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", (Parcelable[]) arrayList2.toArray(new ComponentName[0]));
        return intentCreateChooser;
    }

    public static Map r(String str, String str2, Exception exc) {
        str.getClass();
        exc.getClass();
        str2.getClass();
        Pair pair = new Pair("response_type", str);
        Pair pair2 = new Pair("exception_class", exc.getClass().getSimpleName());
        String message = exc.getMessage();
        return p0.g(pair, pair2, new Pair("exception_message", message != null ? kotlin.text.b0.I(200, message) : ""), new Pair("request_path", str2));
    }

    /* JADX WARN: Code duplicated, block: B:66:0x016d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public static Integer s(in.swiggy.koordinates.core.e eVar, List list) {
        Iterator it;
        list.getClass();
        Iterator it2 = list.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            int i3 = i2 + 1;
            ArrayList<in.swiggy.koordinates.core.e> arrayList = ((in.swiggy.address.ui.map.data.a) it2.next()).f28920a;
            if (arrayList.isEmpty()) {
                it = it2;
            } else {
                LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
                ArrayList<LatLng> arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                for (in.swiggy.koordinates.core.e eVar2 : arrayList) {
                    arrayList2.add(new LatLng(eVar2.f85061a, eVar2.b));
                }
                int size = arrayList2.size();
                if (size == 0) {
                    it = it2;
                } else {
                    double radians = Math.toRadians(latLng.f21233a);
                    double radians2 = Math.toRadians(latLng.b);
                    LatLng latLng2 = (LatLng) arrayList2.get(size - 1);
                    double radians3 = Math.toRadians(latLng2.f21233a);
                    double radians4 = Math.toRadians(latLng2.b);
                    int i4 = 0;
                    for (LatLng latLng3 : arrayList2) {
                        double dQ = in.swiggy.android.notificationkit.processors.b.Q(radians2 - radians4, -3.141592653589793d, 3.141592653589793d);
                        if (radians == radians3 && dQ == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            return Integer.valueOf(i2);
                        }
                        int i5 = i2;
                        double radians5 = Math.toRadians(latLng3.f21233a);
                        Iterator it3 = it2;
                        double radians6 = Math.toRadians(latLng3.b);
                        double dQ2 = in.swiggy.android.notificationkit.processors.b.Q(radians6 - radians4, -3.141592653589793d, 3.141592653589793d);
                        if ((dQ < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dQ < dQ2) && ((dQ >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dQ >= dQ2) && radians > -1.5707963267948966d && radians3 > -1.5707963267948966d && radians5 > -1.5707963267948966d && radians3 < 1.5707963267948966d && radians5 < 1.5707963267948966d && dQ2 > -3.141592653589793d)) {
                            double d2 = dQ2 - dQ;
                            double d3 = ((radians5 * dQ) + (radians3 * d2)) / dQ2;
                            if (radians3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || radians5 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || radians >= d3) {
                                if ((radians3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || radians5 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || radians < d3) && radians < 1.5707963267948966d) {
                                    if (Math.log(Math.tan((radians * 0.5d) + 0.7853981633974483d)) >= ((Math.log(Math.tan((0.5d * radians5) + 0.7853981633974483d)) * dQ) + (Math.log(Math.tan((radians3 * 0.5d) + 0.7853981633974483d)) * d2)) / dQ2) {
                                        i4++;
                                    }
                                } else {
                                    i4++;
                                }
                            }
                        }
                        radians4 = radians6;
                        radians3 = radians5;
                        i2 = i5;
                        it2 = it3;
                    }
                    it = it2;
                    if ((i4 & 1) != 0) {
                        return Integer.valueOf(i2);
                    }
                }
            }
            i2 = i3;
            it2 = it;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    public static in.swiggy.address.ui.map.data.b t(in.swiggy.koordinates.core.e eVar, in.swiggy.android.compass.reverseGeocode.p pVar, boolean z) {
        List list;
        in.swiggy.koordinates.core.e eVar2;
        in.swiggy.android.compass.reverseGeocode.z zVar;
        pVar.getClass();
        SetBuilder setBuilder = new SetBuilder();
        for (in.swiggy.android.compass.reverseGeocode.w wVar : pVar.f33095a) {
            List list2 = wVar.f33108d;
            List list3 = wVar.f33106a;
            if (list2.contains("premise") || wVar.f33108d.contains("nearby")) {
                if (list3 != null && list3.size() > 2) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list3.iterator();
                    while (true) {
                        in.swiggy.koordinates.core.e eVar3 = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        in.swiggy.android.compass.reverseGeocode.z zVar2 = (in.swiggy.android.compass.reverseGeocode.z) it.next();
                        zVar2.getClass();
                        Double d2 = zVar2.f33112a;
                        Double d3 = zVar2.b;
                        if (d2 != null && d3 != null) {
                            eVar3 = new in.swiggy.koordinates.core.e(d2.doubleValue(), d3.doubleValue());
                        }
                        if (eVar3 != null) {
                            arrayList.add(eVar3);
                        }
                    }
                    String str = wVar.f33107c;
                    List<in.swiggy.android.compass.reverseGeocode.g> list4 = wVar.f33109e;
                    if (list4 == null) {
                        list = EmptyList.f87280a;
                    } else {
                        if (z) {
                            ArrayList arrayList2 = new ArrayList();
                            for (in.swiggy.android.compass.reverseGeocode.g gVar : list4) {
                                in.swiggy.android.compass.reverseGeocode.j jVar = gVar.f33088d;
                                if (jVar == null || (zVar = jVar.b) == null) {
                                    eVar2 = null;
                                } else {
                                    Double d4 = zVar.f33112a;
                                    Double d5 = zVar.b;
                                    if (d4 == null || d5 == null) {
                                        eVar2 = null;
                                    } else {
                                        eVar2 = new in.swiggy.koordinates.core.e(d4.doubleValue(), d5.doubleValue());
                                    }
                                }
                                if (gVar.f33087c.equals("COMPONENT_TYPE_BUILDING") && eVar2 != null) {
                                    arrayList2.add(new in.swiggy.address.ui.map.data.c(gVar.f33086a, gVar.b, eVar2));
                                }
                            }
                            list = arrayList2;
                        } else {
                            list = EmptyList.f87280a;
                        }
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                    }
                    setBuilder.add(new in.swiggy.address.ui.map.data.a(arrayList, str, list, wVar.f33110f));
                }
            }
        }
        List listE0 = CollectionsKt.E0(kotlin.collections.x0.a(setBuilder));
        return new in.swiggy.address.ui.map.data.b(listE0, s(eVar, listE0));
    }

    public static in.swiggy.android.searchresults.analytics.b u(in.swiggy.android.searchresults.o0 o0Var) {
        String str;
        o0Var.getClass();
        boolean z = o0Var.W2;
        boolean z2 = o0Var.R2;
        if (z2) {
            str = "DO-srp";
        } else if (o0Var.S2) {
            str = "DO-Event-srp";
        } else if (z) {
            str = "store-menu-search-instamart";
        } else {
            str = o0Var.X2 ? "gifting-explore" : "explore";
        }
        return new in.swiggy.android.searchresults.analytics.b(str, o0Var.F2, o0Var.s1(), com.facebook.appevents.j.C(Boolean.valueOf(z2)) || com.facebook.appevents.j.C(Boolean.valueOf(z)), o0Var.y3);
    }

    public static TextView v(MaterialToolbar materialToolbar, CharSequence charSequence) {
        for (int i2 = 0; i2 < materialToolbar.getChildCount(); i2++) {
            View childAt = materialToolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    return textView;
                }
            }
        }
        return null;
    }

    public static List w(in.swiggy.address.ui.map.data.b bVar) {
        List list;
        if (bVar != null) {
            List list2 = bVar.f28923a;
            Integer num = bVar.b;
            in.swiggy.address.ui.map.data.a aVar = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(num != null ? num.intValue() : -1, list2);
            if (aVar != null && (list = aVar.f28921c) != null) {
                return list;
            }
        }
        return EmptyList.f87280a;
    }

    public static final q y(UIType uIType, boolean z, long j2, long j3, androidx.compose.runtime.m mVar, int i2) {
        uIType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(1881283428);
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        i0Var.j0(-1224400529);
        boolean z2 = true;
        boolean zG = i0Var.g(context) | ((((i2 & 14) ^ 6) > 4 && i0Var.e(uIType.ordinal())) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && i0Var.h(z)) || (i2 & 48) == 32);
        if ((((57344 & i2) ^ 24576) <= 16384 || !i0Var.h(false)) && (i2 & 24576) != 16384) {
            z2 = false;
        }
        boolean z3 = zG | z2;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (z3 || objU == w0Var) {
            if (uIType == UIType.DEFAULT) {
                objU = new in.swiggy.android.dls.filterchip.inline.f(context);
            } else if (z) {
                objU = new in.swiggy.android.dls.filterchip.inline.n(context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp), context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_8dp), new int[]{kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH1), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH2), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiTextH3)}, null, new int[]{kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiContainerH1), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiContainerH2), kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiContainerH3)}, 16);
            } else {
                float dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp);
                float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_8dp);
                int iS = kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiBorderH1);
                objU = new in.swiggy.android.dls.filterchip.inline.n(dimensionPixelSize, dimensionPixelSize2, new int[]{iS, kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.gradientAiBorderH2), iS}, Integer.valueOf(kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.colorBackgroundQuaternary)), null, 32);
            }
            i0Var.t0(objU);
        }
        Drawable drawable = (Drawable) objU;
        i0Var.s(false);
        if (drawable instanceof in.swiggy.android.dls.filterchip.inline.f) {
            in.swiggy.android.dls.filterchip.inline.f fVar = (in.swiggy.android.dls.filterchip.inline.f) drawable;
            fVar.a(androidx.compose.ui.graphics.i0.o(j2));
            fVar.b(androidx.compose.ui.graphics.i0.o(j3));
        }
        i0Var.j0(5004770);
        boolean zI = i0Var.i(drawable);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new androidx.compose.foundation.text.contextmenu.internal.v(drawable, 2);
            i0Var.t0(objU2);
        }
        i0Var.s(false);
        q qVarA = androidx.compose.ui.draw.h.a(androidx.compose.ui.n.b, (Function1) objU2);
        i0Var.s(false);
        return qVarA;
    }

    public static LinkedHashMap z(kotlinx.serialization.json.l lVar) {
        Long lValueOf;
        lVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : kotlinx.serialization.json.m.j(lVar).f88705a.entrySet()) {
            String str = (String) entry.getKey();
            kotlinx.serialization.json.l lVar2 = (kotlinx.serialization.json.l) entry.getValue();
            if (kotlinx.serialization.json.m.k(lVar2).b()) {
                linkedHashMap.put(str, kotlinx.serialization.json.m.k(lVar2).a());
            } else {
                try {
                    lValueOf = Long.valueOf(kotlinx.serialization.json.m.m(kotlinx.serialization.json.m.k(lVar2)));
                } catch (JsonDecodingException unused) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    linkedHashMap.put(str, Long.valueOf(kotlinx.serialization.json.m.l(kotlinx.serialization.json.m.k(lVar2))));
                } else if (kotlinx.serialization.json.m.h(kotlinx.serialization.json.m.k(lVar2)) != null) {
                    linkedHashMap.put(str, Integer.valueOf(kotlinx.serialization.json.m.g(kotlinx.serialization.json.m.k(lVar2))));
                } else if (kotlinx.serialization.json.internal.a0.b(kotlinx.serialization.json.m.k(lVar2).a()) != null) {
                    linkedHashMap.put(str, String.valueOf(kotlinx.serialization.json.m.e(kotlinx.serialization.json.m.k(lVar2))));
                } else if (kotlin.text.w.f(kotlinx.serialization.json.m.k(lVar2).a()) != null) {
                    linkedHashMap.put(str, Double.valueOf(Double.parseDouble(kotlinx.serialization.json.m.k(lVar2).a())));
                }
            }
        }
        return linkedHashMap;
    }

    public void C(View view, float f2) {
        if (f23139d) {
            try {
                androidx.camera.camera2.internal.compat.a.q(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                f23139d = false;
            }
        }
        view.setAlpha(f2);
    }

    public float x(View view) {
        if (f23139d) {
            try {
                return androidx.camera.camera2.internal.compat.a.m(view);
            } catch (NoSuchMethodError unused) {
                f23139d = false;
            }
        }
        return view.getAlpha();
    }
}
