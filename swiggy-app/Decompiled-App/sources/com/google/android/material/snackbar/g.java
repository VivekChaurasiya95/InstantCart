package com.google.android.material.snackbar;

import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.pager.h0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import com.google.android.material.timepicker.ClockFaceView;
import com.mixpanel.android.mpmetrics.t;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import in.swiggy.android.blpathways.view.AdaptiveBlPathwaysTabRow;
import in.swiggy.android.commonapp.databinding.p5;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.track.v4.service.d0;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import in.swiggy.dls.componentkit.menuitem.PriceComparisonStripView;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingBoldV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingV2;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.menuitem.u;
import in.swiggy.dls.componentkit.reels.ReelView;
import in.swiggy.dls.componentkit.reels.v2.FoodReelView;
import in.swiggy.dls.im.componentkit.items.q;
import io.reactivex.r;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;
import rx.internal.util.unsafe.SpmcArrayQueue;
import rx.internal.util.unsafe.SpscArrayQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22407a;
    public final /* synthetic */ Object b;

    public g(in.swiggy.android.food.pmm.i iVar, in.swiggy.android.food.pmm.i iVar2) {
        this.f22407a = 9;
        this.b = iVar2;
    }

    /* JADX WARN: Code duplicated, block: B:291:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:294:0x05d7  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BufferedReader bufferedReader;
        String str;
        String string;
        SharedPreferences sharedPreferences;
        final in.swiggy.android.dls.imageloading.d dVar;
        final Function1 function1;
        Function0 function0;
        c0 c0Var;
        u uVar;
        Function0 function2;
        final in.swiggy.android.dls.imageloading.d dVar2;
        final Function1 function3;
        Function0 function4;
        c0 c0Var2;
        u uVar2;
        Function0 function5;
        Object spscArrayQueue;
        int i2 = this.f22407a;
        final int i3 = 0;
        BufferedReader bufferedReader2 = null;
        final int i4 = 1;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((h) obj).f22408a.f();
                return;
            case 1:
                ((ClockFaceView) obj).m();
                return;
            case 2:
                com.mixpanel.android.mpmetrics.u uVar3 = (com.mixpanel.android.mpmetrics.u) obj;
                t tVar = uVar3.f23572e;
                if (uVar3.f23570c && uVar3.f23571d) {
                    uVar3.f23570c = false;
                    try {
                        double dCurrentTimeMillis = System.currentTimeMillis() - com.mixpanel.android.mpmetrics.u.f23568g.doubleValue();
                        com.mixpanel.android.mpmetrics.o oVar = uVar3.f23573f;
                        if (dCurrentTimeMillis >= oVar.p && dCurrentTimeMillis < oVar.q && tVar.f23558d.booleanValue()) {
                            double dRound = Math.round((dCurrentTimeMillis / 1000.0d) * 10.0d) / 10.0d;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("$ae_session_length", dRound);
                            tVar.f23560f.v("$ae_total_app_sessions", 1.0d);
                            tVar.f23560f.v("$ae_total_app_session_length", dRound);
                            tVar.m("$ae_session", jSONObject, true);
                        }
                        break;
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    if (tVar.f23557c.f23532c) {
                        tVar.d();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                Activity activity = (Activity) ((androidx.camera.camera2.interop.c) obj).f1284c;
                try {
                    str = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
                    break;
                } catch (Exception e3) {
                    LogInstrumentation.e("wibmo.3dssdk.SDKHelper", "Error: " + e3, e3);
                    try {
                        Process processExec = Runtime.getRuntime().exec("pm list packages");
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        while (true) {
                            try {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        processExec.waitFor();
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e4) {
                                            LogInstrumentation.e("wibmo.3dssdk.SDKHelper", "Error: " + e4, e4);
                                        }
                                        str = "0.0.0";
                                        break;
                                    } else {
                                        String strSubstring = line.substring(line.indexOf(58) + 1);
                                        if (strSubstring.equalsIgnoreCase(activity.getPackageName())) {
                                            String str2 = activity.getPackageManager().getPackageInfo(strSubstring, 0).versionName;
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e5) {
                                                LogInstrumentation.e("wibmo.3dssdk.SDKHelper", "Error: " + e5, e5);
                                            }
                                            str = str2;
                                            break;
                                        }
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    LogInstrumentation.e("wibmo.3dssdk.SDKHelper", "Error: " + e, e);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e7) {
                                            LogInstrumentation.e("wibmo.3dssdk.SDKHelper", "Error: " + e7, e7);
                                        }
                                        break;
                                    }
                                    str = "0.0.0";
                                    string = activity.getSharedPreferences("sdk_details", 0).getString("APP_VERSION", null);
                                    if (string != null) {
                                        SharedPreferences.Editor editorEdit = activity.getSharedPreferences("sdk_details", 0).edit();
                                        in.swiggy.android.widgetlist.menufooter.di.a.b = UUID.randomUUID().toString();
                                        editorEdit.putString("APP_VERSION", str);
                                        editorEdit.putString("SDK_APP_ID", in.swiggy.android.widgetlist.menufooter.di.a.b);
                                        editorEdit.putString("SDK_REF_NUMBER", "3DS_LOA_SDK_WIBM_020200_00968");
                                        editorEdit.putString("SDK_VERSION", "0.9.1.0");
                                        editorEdit.commit();
                                    } else {
                                        SharedPreferences.Editor editorEdit2 = activity.getSharedPreferences("sdk_details", 0).edit();
                                        in.swiggy.android.widgetlist.menufooter.di.a.b = UUID.randomUUID().toString();
                                        editorEdit2.putString("APP_VERSION", str);
                                        editorEdit2.putString("SDK_APP_ID", in.swiggy.android.widgetlist.menufooter.di.a.b);
                                        editorEdit2.putString("SDK_REF_NUMBER", "3DS_LOA_SDK_WIBM_020200_00968");
                                        editorEdit2.putString("SDK_VERSION", "0.9.1.0");
                                        editorEdit2.commit();
                                    }
                                    sharedPreferences = activity.getSharedPreferences("sdk_details", 0);
                                    if (in.swiggy.android.widgetlist.menufooter.di.a.b == null) {
                                        in.swiggy.android.widgetlist.menufooter.di.a.b = sharedPreferences.getString("SDK_APP_ID", null);
                                    }
                                    if (!sharedPreferences.getString("SDK_APP_ID", null).equalsIgnoreCase(in.swiggy.android.widgetlist.menufooter.di.a.b)) {
                                    }
                                    LogInstrumentation.w("wibmo.3dssdk.SDKHelper", "Did you forget to update your App Version??");
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                Throwable th2 = th;
                                if (bufferedReader2 == null) {
                                    throw th2;
                                }
                                try {
                                    bufferedReader2.close();
                                    throw th2;
                                } catch (IOException e8) {
                                    LogInstrumentation.e("wibmo.3dssdk.SDKHelper", "Error: " + e8, e8);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Exception e9) {
                        e = e9;
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                string = activity.getSharedPreferences("sdk_details", 0).getString("APP_VERSION", null);
                if (string != null || string.equalsIgnoreCase("0.0.0") || !string.equalsIgnoreCase(str)) {
                    SharedPreferences.Editor editorEdit3 = activity.getSharedPreferences("sdk_details", 0).edit();
                    in.swiggy.android.widgetlist.menufooter.di.a.b = UUID.randomUUID().toString();
                    editorEdit3.putString("APP_VERSION", str);
                    editorEdit3.putString("SDK_APP_ID", in.swiggy.android.widgetlist.menufooter.di.a.b);
                    editorEdit3.putString("SDK_REF_NUMBER", "3DS_LOA_SDK_WIBM_020200_00968");
                    editorEdit3.putString("SDK_VERSION", "0.9.1.0");
                    editorEdit3.commit();
                }
                sharedPreferences = activity.getSharedPreferences("sdk_details", 0);
                if (in.swiggy.android.widgetlist.menufooter.di.a.b == null) {
                    in.swiggy.android.widgetlist.menufooter.di.a.b = sharedPreferences.getString("SDK_APP_ID", null);
                }
                if (!sharedPreferences.getString("SDK_APP_ID", null).equalsIgnoreCase(in.swiggy.android.widgetlist.menufooter.di.a.b) && sharedPreferences.getString("SDK_REF_NUMBER", null).equalsIgnoreCase("3DS_LOA_SDK_WIBM_020200_00968") && sharedPreferences.getString("SDK_VERSION", null).equalsIgnoreCase("0.9.1.0")) {
                    in.swiggy.android.widgetlist.menufooter.di.a.b = activity.getSharedPreferences("sdk_details", 0).getString("SDK_APP_ID", null);
                    return;
                } else {
                    LogInstrumentation.w("wibmo.3dssdk.SDKHelper", "Did you forget to update your App Version??");
                    return;
                }
            case 4:
                ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) obj;
                CRes cRes = challengeNativeActivity.f27239i;
                if (cRes == null || cRes.getOobAppURL() == null) {
                    return;
                }
                challengeNativeActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(challengeNativeActivity.f27239i.getOobAppURL())));
                challengeNativeActivity.f27239i.getOobAppURL();
                return;
            case 5:
                com.wibmo.threeds2.sdk.ui.a aVar = (com.wibmo.threeds2.sdk.ui.a) obj;
                aVar.E0();
                if (com.wibmo.threeds2.sdk.ui.t.h(aVar)) {
                    aVar.D0(true);
                    return;
                }
                com.wibmo.threeds2.sdk.impl.e eVar = com.wibmo.threeds2.sdk.ui.a.w;
                if (eVar != null) {
                    eVar.f27232g.X();
                }
                aVar.finish();
                return;
            case 6:
                p5 p5Var = (p5) obj;
                DLSLottieAnimationView dLSLottieAnimationView = p5Var.x;
                dLSLottieAnimationView.getClass();
                dLSLottieAnimationView.setVisibility(0);
                p5Var.x.j();
                AppCompatImageView appCompatImageView = p5Var.w;
                appCompatImageView.getClass();
                appCompatImageView.setVisibility(0);
                return;
            case 7:
                View view = (View) obj;
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Warning);
                float[] fArr = in.swiggy.android.doutils.a.b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", Arrays.copyOf(fArr, fArr.length));
                objectAnimatorOfFloat.setDuration(400L);
                objectAnimatorOfFloat.setInterpolator(in.swiggy.android.doutils.a.f47359a);
                objectAnimatorOfFloat.start();
                return;
            case 8:
                in.swiggy.android.food.pathways.e eVar2 = (in.swiggy.android.food.pathways.e) obj;
                if (eVar2.f50993m || eVar2.f50989i == null) {
                    return;
                }
                View view2 = eVar2.b;
                int i5 = eVar2.f50987g;
                view2.getClass();
                View viewFindViewById = view2.findViewById(in.swiggy.android.blpathways.j.row_pathways);
                AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = viewFindViewById instanceof AdaptiveBlPathwaysTabRow ? (AdaptiveBlPathwaysTabRow) viewFindViewById : null;
                eVar2.e(adaptiveBlPathwaysTabRow != null ? adaptiveBlPathwaysTabRow.j(i5) : null);
                eVar2.f50982a.postOnAnimation(this);
                return;
            case 9:
                in.swiggy.android.food.pmm.i iVar = (in.swiggy.android.food.pmm.i) obj;
                if (iVar.f51036c || !iVar.isAttachedToWindow()) {
                    return;
                }
                iVar.postOnAnimationDelayed(iVar.r, 500L);
                return;
            case 10:
                DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) obj;
                if (dynamicWidgetFragment.isAdded()) {
                    DLSLottieAnimationView dLSLottieAnimationView2 = dynamicWidgetFragment.G2;
                    if (dLSLottieAnimationView2 != null) {
                        dLSLottieAnimationView2.j();
                        return;
                    } else {
                        Intrinsics.l("lottieAnimationView");
                        throw null;
                    }
                }
                return;
            case 11:
                in.swiggy.android.imPdp.i.a((RecyclerView) obj);
                return;
            case 12:
                ((d0) obj).d().T.requestLayout();
                return;
            case 13:
                final HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) obj;
                if (horizontalMenuItem.isAttachedToWindow() && horizontalMenuItem.f80936h && horizontalMenuItem.f80935g.size() >= 2 && horizontalMenuItem.f80938j && horizontalMenuItem.o()) {
                    final int size = (horizontalMenuItem.f80937i + 1) % horizontalMenuItem.f80935g.size();
                    final h0 h0Var = new h0(horizontalMenuItem, size, 26);
                    if (size < 0 || size >= horizontalMenuItem.f80935g.size()) {
                        View viewFindViewById2 = horizontalMenuItem.u().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                        viewFindViewById2.getClass();
                        ((LinearLayout) viewFindViewById2).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        h0Var.invoke();
                        return;
                    }
                    in.swiggy.dls.componentkit.menuitem.j jVar = horizontalMenuItem.b;
                    final in.swiggy.android.dls.imageloading.d dVar3 = jVar != null ? jVar.f81076c : null;
                    View viewFindViewById3 = horizontalMenuItem.u().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                    viewFindViewById3.getClass();
                    final LinearLayout linearLayout = (LinearLayout) viewFindViewById3;
                    final androidx.interpolator.view.animation.b bVar = new androidx.interpolator.view.animation.b();
                    final float dimensionPixelSize = horizontalMenuItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp);
                    final int i6 = 0;
                    linearLayout.post(new Runnable() { // from class: in.swiggy.dls.componentkit.menuitem.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i7 = i6;
                            Function0 function6 = h0Var;
                            ConstraintLayout constraintLayout = horizontalMenuItem;
                            switch (i7) {
                                case 0:
                                    androidx.compose.foundation.pager.h0 h0Var2 = (androidx.compose.foundation.pager.h0) function6;
                                    int i8 = HorizontalMenuItem.n;
                                    Property property = View.TRANSLATION_Y;
                                    float f2 = dimensionPixelSize;
                                    float[] fArr2 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f2};
                                    LinearLayout linearLayout2 = linearLayout;
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property, fArr2);
                                    objectAnimatorOfFloat2.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar2 = bVar;
                                    objectAnimatorOfFloat2.setInterpolator(bVar2);
                                    objectAnimatorOfFloat2.addListener(new i(f2, size, 0, linearLayout2, (HorizontalMenuItem) constraintLayout, bVar2, dVar3, h0Var2));
                                    objectAnimatorOfFloat2.start();
                                    break;
                                case 1:
                                    StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                                    Property property2 = View.TRANSLATION_Y;
                                    float f3 = dimensionPixelSize;
                                    float[] fArr3 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f3};
                                    LinearLayout linearLayout3 = linearLayout;
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout3, (Property<LinearLayout, Float>) property2, fArr3);
                                    objectAnimatorOfFloat3.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar3 = bVar;
                                    objectAnimatorOfFloat3.setInterpolator(bVar3);
                                    int i9 = size;
                                    objectAnimatorOfFloat3.addListener(new i(f3, i9, 1, linearLayout3, (RecommendedDishFirstRevampedItemToingBoldV2) constraintLayout, bVar3, dVar3, (androidx.compose.foundation.pager.h0) function6));
                                    objectAnimatorOfFloat3.start();
                                    break;
                                default:
                                    int i10 = RecommendedDishFirstRevampedItemToingV2.o;
                                    Property property3 = View.TRANSLATION_Y;
                                    float f4 = dimensionPixelSize;
                                    float[] fArr4 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f4};
                                    LinearLayout linearLayout4 = linearLayout;
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout4, (Property<LinearLayout, Float>) property3, fArr4);
                                    objectAnimatorOfFloat4.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar4 = bVar;
                                    objectAnimatorOfFloat4.setInterpolator(bVar4);
                                    int i11 = size;
                                    objectAnimatorOfFloat4.addListener(new i(f4, i11, 2, linearLayout4, (RecommendedDishFirstRevampedItemToingV2) constraintLayout, bVar4, dVar3, (in.swiggy.dls.im.componentkit.items.q) function6));
                                    objectAnimatorOfFloat4.start();
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 14:
                final PriceComparisonStripView priceComparisonStripView = (PriceComparisonStripView) obj;
                if (priceComparisonStripView.isAttachedToWindow() && priceComparisonStripView.f80959h && priceComparisonStripView.f80958g.size() >= 2 && priceComparisonStripView.f80961j && priceComparisonStripView.e()) {
                    final int size2 = (priceComparisonStripView.f80960i + 1) % priceComparisonStripView.f80958g.size();
                    final h0 h0Var2 = new h0(priceComparisonStripView, size2, 27);
                    View view3 = priceComparisonStripView.b;
                    if (size2 < 0 || size2 >= priceComparisonStripView.f80958g.size()) {
                        view3.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        h0Var2.invoke();
                        return;
                    } else {
                        final androidx.interpolator.view.animation.b bVar2 = new androidx.interpolator.view.animation.b();
                        final float dimensionPixelSize2 = priceComparisonStripView.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp);
                        view3.post(new Runnable() { // from class: in.swiggy.dls.componentkit.menuitem.x
                            @Override // java.lang.Runnable
                            public final void run() {
                                PriceComparisonStripView priceComparisonStripView2 = priceComparisonStripView;
                                View view4 = priceComparisonStripView2.b;
                                Property property = View.TRANSLATION_Y;
                                float f2 = dimensionPixelSize2;
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, (Property<View, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f2);
                                objectAnimatorOfFloat2.setDuration(400L);
                                androidx.interpolator.view.animation.b bVar3 = bVar2;
                                objectAnimatorOfFloat2.setInterpolator(bVar3);
                                objectAnimatorOfFloat2.addListener(new in.swiggy.android.dls.addbutton.m(f2, size2, h0Var2, bVar3, priceComparisonStripView2));
                                objectAnimatorOfFloat2.start();
                            }
                        });
                        return;
                    }
                }
                return;
            case 15:
                final RecommendedDishFirstRevampedItemToingBoldV2 recommendedDishFirstRevampedItemToingBoldV2 = (RecommendedDishFirstRevampedItemToingBoldV2) obj;
                if (recommendedDishFirstRevampedItemToingBoldV2.isAttachedToWindow() && recommendedDishFirstRevampedItemToingBoldV2.f80977h && recommendedDishFirstRevampedItemToingBoldV2.f80976g.size() >= 2 && recommendedDishFirstRevampedItemToingBoldV2.f80979j && recommendedDishFirstRevampedItemToingBoldV2.o()) {
                    final int size3 = (recommendedDishFirstRevampedItemToingBoldV2.f80978i + 1) % recommendedDishFirstRevampedItemToingBoldV2.f80976g.size();
                    c0 c0Var3 = recommendedDishFirstRevampedItemToingBoldV2.f80972c;
                    if (c0Var3 != null && (function1 = c0Var3.I) != null && (((function0 = c0Var3.K) == null || ((Boolean) function0.invoke()).booleanValue()) && (((c0Var = recommendedDishFirstRevampedItemToingBoldV2.f80972c) == null || (function2 = c0Var.J) == null || ((Boolean) function2.invoke()).booleanValue()) && recommendedDishFirstRevampedItemToingBoldV2.f80977h && (uVar = (u) CollectionsKt.W(1, recommendedDishFirstRevampedItemToingBoldV2.f80976g)) != null && uVar.f81160h))) {
                        final FrameLayout frameLayoutR = recommendedDishFirstRevampedItemToingBoldV2.r();
                        c0 c0Var4 = recommendedDishFirstRevampedItemToingBoldV2.f80972c;
                        frameLayoutR.setTag(new in.swiggy.dls.componentkit.menuitem.h0(c0Var4 != null ? c0Var4.L : null));
                        frameLayoutR.post(new Runnable() { // from class: in.swiggy.dls.componentkit.menuitem.b0
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i7 = i3;
                                FrameLayout frameLayout = frameLayoutR;
                                Function1 function6 = function1;
                                switch (i7) {
                                    case 0:
                                        StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                                        function6.invoke(frameLayout);
                                        break;
                                    default:
                                        int i8 = RecommendedDishFirstRevampedItemToingV2.o;
                                        function6.invoke(frameLayout);
                                        break;
                                }
                            }
                        });
                    }
                    final h0 h0Var3 = new h0(recommendedDishFirstRevampedItemToingBoldV2, size3, 28);
                    if (size3 < 0 || size3 >= recommendedDishFirstRevampedItemToingBoldV2.f80976g.size()) {
                        View viewFindViewById4 = recommendedDishFirstRevampedItemToingBoldV2.r().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                        viewFindViewById4.getClass();
                        ((LinearLayout) viewFindViewById4).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        h0Var3.invoke();
                        return;
                    }
                    c0 c0Var5 = recommendedDishFirstRevampedItemToingBoldV2.f80972c;
                    if (c0Var5 == null || (dVar = c0Var5.f81018c) == null) {
                        h0Var3.invoke();
                        return;
                    }
                    View viewFindViewById5 = recommendedDishFirstRevampedItemToingBoldV2.r().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                    viewFindViewById5.getClass();
                    final LinearLayout linearLayout2 = (LinearLayout) viewFindViewById5;
                    final androidx.interpolator.view.animation.b bVar3 = new androidx.interpolator.view.animation.b();
                    final float dimensionPixelSize3 = recommendedDishFirstRevampedItemToingBoldV2.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp);
                    final int i7 = 1;
                    linearLayout2.post(new Runnable() { // from class: in.swiggy.dls.componentkit.menuitem.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i8 = i7;
                            Function0 function6 = h0Var3;
                            ConstraintLayout constraintLayout = recommendedDishFirstRevampedItemToingBoldV2;
                            switch (i8) {
                                case 0:
                                    androidx.compose.foundation.pager.h0 h0Var4 = (androidx.compose.foundation.pager.h0) function6;
                                    int i9 = HorizontalMenuItem.n;
                                    Property property = View.TRANSLATION_Y;
                                    float f2 = dimensionPixelSize3;
                                    float[] fArr2 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f2};
                                    LinearLayout linearLayout3 = linearLayout2;
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout3, (Property<LinearLayout, Float>) property, fArr2);
                                    objectAnimatorOfFloat2.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar4 = bVar3;
                                    objectAnimatorOfFloat2.setInterpolator(bVar4);
                                    objectAnimatorOfFloat2.addListener(new i(f2, size3, 0, linearLayout3, (HorizontalMenuItem) constraintLayout, bVar4, dVar, h0Var4));
                                    objectAnimatorOfFloat2.start();
                                    break;
                                case 1:
                                    StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                                    Property property2 = View.TRANSLATION_Y;
                                    float f3 = dimensionPixelSize3;
                                    float[] fArr3 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f3};
                                    LinearLayout linearLayout4 = linearLayout2;
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout4, (Property<LinearLayout, Float>) property2, fArr3);
                                    objectAnimatorOfFloat3.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar5 = bVar3;
                                    objectAnimatorOfFloat3.setInterpolator(bVar5);
                                    int i10 = size3;
                                    objectAnimatorOfFloat3.addListener(new i(f3, i10, 1, linearLayout4, (RecommendedDishFirstRevampedItemToingBoldV2) constraintLayout, bVar5, dVar, (androidx.compose.foundation.pager.h0) function6));
                                    objectAnimatorOfFloat3.start();
                                    break;
                                default:
                                    int i11 = RecommendedDishFirstRevampedItemToingV2.o;
                                    Property property3 = View.TRANSLATION_Y;
                                    float f4 = dimensionPixelSize3;
                                    float[] fArr4 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f4};
                                    LinearLayout linearLayout5 = linearLayout2;
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout5, (Property<LinearLayout, Float>) property3, fArr4);
                                    objectAnimatorOfFloat4.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar6 = bVar3;
                                    objectAnimatorOfFloat4.setInterpolator(bVar6);
                                    int i12 = size3;
                                    objectAnimatorOfFloat4.addListener(new i(f4, i12, 2, linearLayout5, (RecommendedDishFirstRevampedItemToingV2) constraintLayout, bVar6, dVar, (in.swiggy.dls.im.componentkit.items.q) function6));
                                    objectAnimatorOfFloat4.start();
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 16:
                final RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) obj;
                if (recommendedDishFirstRevampedItemToingV2.isAttachedToWindow() && recommendedDishFirstRevampedItemToingV2.f80990i && recommendedDishFirstRevampedItemToingV2.f80989h.size() >= 2 && recommendedDishFirstRevampedItemToingV2.f80992k && recommendedDishFirstRevampedItemToingV2.o()) {
                    final int size4 = (recommendedDishFirstRevampedItemToingV2.f80991j + 1) % recommendedDishFirstRevampedItemToingV2.f80989h.size();
                    c0 c0Var6 = recommendedDishFirstRevampedItemToingV2.f80986e;
                    if (c0Var6 != null && (function3 = c0Var6.I) != null && (((function4 = c0Var6.K) == null || ((Boolean) function4.invoke()).booleanValue()) && (((c0Var2 = recommendedDishFirstRevampedItemToingV2.f80986e) == null || (function5 = c0Var2.J) == null || ((Boolean) function5.invoke()).booleanValue()) && recommendedDishFirstRevampedItemToingV2.f80990i && (uVar2 = (u) CollectionsKt.W(1, recommendedDishFirstRevampedItemToingV2.f80989h)) != null && uVar2.f81160h))) {
                        final FrameLayout frameLayoutS = recommendedDishFirstRevampedItemToingV2.s();
                        c0 c0Var7 = recommendedDishFirstRevampedItemToingV2.f80986e;
                        frameLayoutS.setTag(new in.swiggy.dls.componentkit.menuitem.h0(c0Var7 != null ? c0Var7.L : null));
                        frameLayoutS.post(new Runnable() { // from class: in.swiggy.dls.componentkit.menuitem.b0
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i8 = i4;
                                FrameLayout frameLayout = frameLayoutS;
                                Function1 function6 = function3;
                                switch (i8) {
                                    case 0:
                                        StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                                        function6.invoke(frameLayout);
                                        break;
                                    default:
                                        int i9 = RecommendedDishFirstRevampedItemToingV2.o;
                                        function6.invoke(frameLayout);
                                        break;
                                }
                            }
                        });
                    }
                    final q qVar = new q(recommendedDishFirstRevampedItemToingV2, size4, i4);
                    if (size4 < 0 || size4 >= recommendedDishFirstRevampedItemToingV2.f80989h.size()) {
                        View viewFindViewById6 = recommendedDishFirstRevampedItemToingV2.s().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                        viewFindViewById6.getClass();
                        ((LinearLayout) viewFindViewById6).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        qVar.invoke();
                        return;
                    }
                    c0 c0Var8 = recommendedDishFirstRevampedItemToingV2.f80986e;
                    if (c0Var8 == null || (dVar2 = c0Var8.f81018c) == null) {
                        qVar.invoke();
                        return;
                    }
                    View viewFindViewById7 = recommendedDishFirstRevampedItemToingV2.s().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                    viewFindViewById7.getClass();
                    final LinearLayout linearLayout3 = (LinearLayout) viewFindViewById7;
                    final androidx.interpolator.view.animation.b bVar4 = new androidx.interpolator.view.animation.b();
                    final float dimensionPixelSize4 = recommendedDishFirstRevampedItemToingV2.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp);
                    final int i8 = 2;
                    linearLayout3.post(new Runnable() { // from class: in.swiggy.dls.componentkit.menuitem.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i9 = i8;
                            Function0 function6 = qVar;
                            ConstraintLayout constraintLayout = recommendedDishFirstRevampedItemToingV2;
                            switch (i9) {
                                case 0:
                                    androidx.compose.foundation.pager.h0 h0Var4 = (androidx.compose.foundation.pager.h0) function6;
                                    int i10 = HorizontalMenuItem.n;
                                    Property property = View.TRANSLATION_Y;
                                    float f2 = dimensionPixelSize4;
                                    float[] fArr2 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f2};
                                    LinearLayout linearLayout4 = linearLayout3;
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout4, (Property<LinearLayout, Float>) property, fArr2);
                                    objectAnimatorOfFloat2.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar5 = bVar4;
                                    objectAnimatorOfFloat2.setInterpolator(bVar5);
                                    objectAnimatorOfFloat2.addListener(new i(f2, size4, 0, linearLayout4, (HorizontalMenuItem) constraintLayout, bVar5, dVar2, h0Var4));
                                    objectAnimatorOfFloat2.start();
                                    break;
                                case 1:
                                    StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                                    Property property2 = View.TRANSLATION_Y;
                                    float f3 = dimensionPixelSize4;
                                    float[] fArr3 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f3};
                                    LinearLayout linearLayout5 = linearLayout3;
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout5, (Property<LinearLayout, Float>) property2, fArr3);
                                    objectAnimatorOfFloat3.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar6 = bVar4;
                                    objectAnimatorOfFloat3.setInterpolator(bVar6);
                                    int i11 = size4;
                                    objectAnimatorOfFloat3.addListener(new i(f3, i11, 1, linearLayout5, (RecommendedDishFirstRevampedItemToingBoldV2) constraintLayout, bVar6, dVar2, (androidx.compose.foundation.pager.h0) function6));
                                    objectAnimatorOfFloat3.start();
                                    break;
                                default:
                                    int i12 = RecommendedDishFirstRevampedItemToingV2.o;
                                    Property property3 = View.TRANSLATION_Y;
                                    float f4 = dimensionPixelSize4;
                                    float[] fArr4 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f4};
                                    LinearLayout linearLayout6 = linearLayout3;
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout6, (Property<LinearLayout, Float>) property3, fArr4);
                                    objectAnimatorOfFloat4.setDuration(400L);
                                    androidx.interpolator.view.animation.b bVar7 = bVar4;
                                    objectAnimatorOfFloat4.setInterpolator(bVar7);
                                    int i13 = size4;
                                    objectAnimatorOfFloat4.addListener(new i(f4, i13, 2, linearLayout6, (RecommendedDishFirstRevampedItemToingV2) constraintLayout, bVar7, dVar2, (in.swiggy.dls.im.componentkit.items.q) function6));
                                    objectAnimatorOfFloat4.start();
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 17:
                ReelView reelView = (ReelView) obj;
                reelView.getAutoScrollHandler().removeCallbacksAndMessages(null);
                v0 adapter = reelView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80813j.getAdapter();
                in.swiggy.dls.componentkit.reels.d dVar4 = adapter instanceof in.swiggy.dls.componentkit.reels.d ? (in.swiggy.dls.componentkit.reels.d) adapter : null;
                if (dVar4 != null) {
                    androidx.recyclerview.widget.d dVar5 = dVar4.f81674e;
                    if (dVar4.e() > 1 && !reelView.isTouchedByUser && reelView.isVisible) {
                        reelView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80813j.setCurrentItem((reelView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80813j.getCurrentItem() + 1) % dVar5.f11413f.size());
                        int currentItem = reelView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f80813j.getCurrentItem() % dVar5.f11413f.size();
                        in.swiggy.dls.componentkit.reels.e model = reelView.getModel();
                        if (model != null) {
                            model.q.invoke(Integer.valueOf(currentItem));
                        }
                    }
                }
                reelView.getAutoScrollHandler().postDelayed(this, 3000L);
                return;
            case 18:
                FoodReelView foodReelView = (FoodReelView) obj;
                foodReelView.getAutoScrollHandler().removeCallbacksAndMessages(null);
                foodReelView.getAutoScrollHandler().postDelayed(this, 3000L);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                io.reactivex.internal.operators.flowable.g gVar = (io.reactivex.internal.operators.flowable.g) obj;
                r rVar = gVar.f86599d;
                try {
                    gVar.f86597a.onComplete();
                    return;
                } finally {
                    rVar.dispose();
                }
            case 20:
                rx.internal.schedulers.a aVar2 = (rx.internal.schedulers.a) obj;
                ConcurrentLinkedQueue<rx.internal.schedulers.d> concurrentLinkedQueue = aVar2.f91016c;
                if (concurrentLinkedQueue.isEmpty()) {
                    return;
                }
                long jNanoTime = System.nanoTime();
                for (rx.internal.schedulers.d dVar6 : concurrentLinkedQueue) {
                    if (dVar6.f91026j > jNanoTime) {
                        return;
                    }
                    if (concurrentLinkedQueue.remove(dVar6)) {
                        aVar2.f91017d.d(dVar6);
                    }
                }
                return;
            default:
                rx.internal.util.d dVar7 = (rx.internal.util.d) obj;
                int size5 = dVar7.f91061a.size();
                if (size5 >= 0) {
                    if (size5 > 0) {
                        while (i3 < size5) {
                            dVar7.f91061a.poll();
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                int i9 = 0 - size5;
                while (i3 < i9) {
                    AbstractQueue abstractQueue = dVar7.f91061a;
                    switch (dVar7.f91062c) {
                        case 0:
                            spscArrayQueue = new SpscArrayQueue(rx.internal.util.e.b);
                            break;
                        default:
                            spscArrayQueue = new SpmcArrayQueue(rx.internal.util.e.b);
                            break;
                    }
                    abstractQueue.add(spscArrayQueue);
                    i3++;
                }
                return;
        }
    }

    public /* synthetic */ g(Object obj, int i2) {
        this.f22407a = i2;
        this.b = obj;
    }
}
