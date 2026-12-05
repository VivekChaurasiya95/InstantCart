package com.google.android.material.bottomsheet;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.Analytics;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;
import in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.menu.header.d0;
import in.swiggy.android.menu.header.h0;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menu.header.o0;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.swiggylynx.ui.w;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;
import in.swiggy.android.track.v4.navigation.f1;
import in.swiggy.android.track.v4.navigation.v0;
import in.swiggy.android.track.v4.viewmodels.immersiveads.h;
import in.swiggy.android.track.v4.viewmodels.p;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21955a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f21955a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.bottomsheet.b
    public final void onSlide(View view, float f2) {
        float f3;
        Float f4;
        in.swiggy.android.menu.header.c cVarS3;
        int i2 = this.f21955a;
        Object obj = this.b;
        switch (i2) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            case 4:
                s sVar = (s) ((MenuFragmentV4) obj).u1();
                float y = view.getY();
                Float fValueOf = Float.valueOf(1.0f);
                Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ObservableArrayList observableArrayList = sVar.k4;
                Lazy lazy = sVar.f4;
                if (observableArrayList.isEmpty()) {
                    f3 = 1.0f;
                } else {
                    in.swiggy.android.menu.header.g gVarU4 = sVar.U4();
                    ObservableField observableField = gVarU4.r;
                    gVarU4.f55872l.f(Float.valueOf(f2));
                    int i3 = (int) (100.0f * f2);
                    if (21 <= i3 && i3 < 101) {
                        observableField.f(fValueOf2);
                    }
                    if (i3 >= 0 && i3 < 21) {
                        observableField.f(Float.valueOf((float) ((20.0d - ((double) i3)) / 20.0d)));
                    }
                    T t = observableArrayList.get(0);
                    h0 h0Var = t instanceof h0 ? (h0) t : null;
                    f3 = 1.0f;
                    if (h0Var == null || h0Var.I == null) {
                        f4 = fValueOf;
                    } else if (90 <= i3 && i3 < 101) {
                        h0Var.W3().f55967m.f(fValueOf);
                        h0Var.Y3().F.f(fValueOf);
                        f4 = fValueOf;
                    } else if (82 > i3 || i3 >= 91) {
                        f4 = fValueOf;
                        if (21 > i3 || i3 < 83) {
                            h0Var.Y3().F.f(fValueOf2);
                            h0Var.W3().f55967m.f(fValueOf2);
                        } else {
                            h0Var.Y3().F.f(fValueOf2);
                            h0Var.W3().f55967m.f(fValueOf2);
                        }
                    } else {
                        f4 = fValueOf;
                        float f5 = (float) ((((double) i3) - 82.0d) / 8.0d);
                        h0Var.Y3().F.f(Float.valueOf(f5));
                        h0Var.W3().f55967m.f(Float.valueOf(f5));
                    }
                    T t2 = observableArrayList.get(0);
                    l0 l0Var = t2 instanceof l0 ? (l0) t2 : null;
                    if (l0Var != null && (cVarS3 = l0Var.S3()) != null) {
                        d0 d0Var = cVarS3.f55839g;
                        o0 o0Var = cVarS3.f55840h;
                        if (90 <= i3 && i3 < 101) {
                            o0Var.f55967m.f(f4);
                            d0Var.F.f(f4);
                        } else if (82 <= i3 && i3 < 91) {
                            float f6 = (float) ((((double) i3) - 82.0d) / 8.0d);
                            d0Var.F.f(Float.valueOf(f6));
                            o0Var.f55967m.f(Float.valueOf(f6));
                        } else if (21 > i3 || i3 < 83) {
                            d0Var.F.f(fValueOf2);
                            o0Var.f55967m.f(fValueOf2);
                        } else {
                            d0Var.F.f(fValueOf2);
                            o0Var.f55967m.f(fValueOf2);
                        }
                    }
                }
                if (sVar.d4 == 2 && y < ((Number) lazy.getF87262a()).floatValue() && !sVar.x4) {
                    sVar.e4 = false;
                    sVar.d4 = -1;
                    sVar.Y4().a(3);
                } else if (f2 < sVar.w4 && y > ((Number) lazy.getF87262a()).floatValue()) {
                    sVar.y4.f(true);
                }
                if (f2 == f3) {
                    sVar.e4 = true;
                }
                sVar.w4 = f2;
                break;
            case 5:
                break;
            default:
                p pVar = (p) obj;
                MutableLiveData mutableLiveData = pVar.b2;
                mutableLiveData.setValue(new l(new f1(f2)));
                if (pVar.K2.f66475a) {
                    mutableLiveData.setValue(new l(new v0(f2)));
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.bottomsheet.b
    public final void onStateChanged(View view, int i2) {
        IBinder windowToken;
        IBinder windowToken2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        in.swiggy.android.menu.header.c cVarS3;
        String str;
        String context;
        int i3 = this.f21955a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                if (i2 == 5) {
                    ((g) obj).cancel();
                    return;
                }
                return;
            case 1:
                if (i2 == 5) {
                    ((BottomSheetDialogFragment) obj).u1();
                    return;
                }
                return;
            case 2:
                DlsBottomHalfCard dlsBottomHalfCard = (DlsBottomHalfCard) obj;
                BottomSheetBehavior bottomSheetBehavior = dlsBottomHalfCard.e1;
                if (bottomSheetBehavior == null) {
                    Intrinsics.l("bottomSheetBehavior");
                    throw null;
                }
                if (i2 != 1 || dlsBottomHalfCard.X) {
                    bottomSheetBehavior.L(i2);
                } else {
                    bottomSheetBehavior.L(3);
                }
                if (bottomSheetBehavior.F == 5) {
                    Context context2 = dlsBottomHalfCard.getContext();
                    View view2 = dlsBottomHalfCard.getView();
                    if (context2 != null && view2 != null && view2.getWindowToken() != null && (windowToken2 = view2.getWindowToken()) != null) {
                        Object systemService = context2.getSystemService("input_method");
                        systemService.getClass();
                        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken2, 0);
                    }
                    dlsBottomHalfCard.dismissAllowingStateLoss();
                    dlsBottomHalfCard.A1();
                }
                if (bottomSheetBehavior.F == 4) {
                    Context context3 = dlsBottomHalfCard.getContext();
                    View view3 = dlsBottomHalfCard.getView();
                    if (context3 == null || view3 == null || view3.getWindowToken() == null || (windowToken = view3.getWindowToken()) == null) {
                        return;
                    }
                    Object systemService2 = context3.getSystemService("input_method");
                    systemService2.getClass();
                    ((InputMethodManager) systemService2).hideSoftInputFromWindow(windowToken, 0);
                    return;
                }
                return;
            case 3:
                in.swiggy.android.foodcart.activityservices.impl.b bVar = (in.swiggy.android.foodcart.activityservices.impl.b) obj;
                if (i2 == 1) {
                    in.swiggy.android.foodcart.databinding.a aVar = bVar.f51127h;
                    if (aVar == null || (frameLayout = aVar.y) == null) {
                        return;
                    }
                    frameLayout.setAlpha(0.5f);
                    return;
                }
                if (i2 == 2) {
                    in.swiggy.android.foodcart.databinding.a aVar2 = bVar.f51127h;
                    if (aVar2 == null || (frameLayout2 = aVar2.y) == null) {
                        return;
                    }
                    frameLayout2.setAlpha(0.5f);
                    return;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        return;
                    }
                    in.swiggy.android.foodcart.viewmodels.b bVar2 = bVar.f51129j;
                    if (bVar2 != null) {
                        bVar2.G.f(false);
                        bVar2.I.f(true);
                    }
                    bVar.H(false);
                    in.swiggy.android.foodcart.databinding.a aVar3 = bVar.f51127h;
                    if (aVar3 != null && (frameLayout3 = aVar3.y) != null) {
                        frameLayout3.setAlpha(1.0f);
                    }
                    CartLynxFragment cartLynxFragment = bVar.f51130k;
                    w.l(cartLynxFragment != null ? cartLynxFragment.F2 : null, true, false);
                    return;
                }
                in.swiggy.android.foodcart.viewmodels.b bVar3 = bVar.f51129j;
                if (bVar3 != null) {
                    bVar3.G.f(true);
                    bVar3.I.f(false);
                }
                bVar.H(true);
                CartLynxFragment cartLynxFragment2 = bVar.f51130k;
                w.l(cartLynxFragment2 != null ? cartLynxFragment2.F2 : null, false, false);
                in.swiggy.android.foodcart.viewmodels.b bVar4 = bVar.f51129j;
                if (bVar4 != null) {
                    bVar4.s4("content-story", "click-swipe-up", String.valueOf(ViewCartLynxActivity.y1.b), "", true, String.valueOf(ViewCartLynxActivity.A1.b));
                }
                in.swiggy.android.foodcart.viewmodels.b bVar5 = bVar.f51129j;
                if (bVar5 != null) {
                    bVar5.s4("content-item-detail", "impression-full-menu-button", "", "", false, String.valueOf(ViewCartLynxActivity.A1.b));
                }
                in.swiggy.android.foodcart.viewmodels.b bVar6 = bVar.f51129j;
                if (bVar6 != null) {
                    for (Map.Entry entry : bVar6.T1.entrySet()) {
                        bVar6.s4("content-item-detail", "impression-item", (String) entry.getKey(), String.valueOf(((Number) entry.getValue()).intValue()), false, String.valueOf(ViewCartLynxActivity.A1.b));
                    }
                    return;
                }
                return;
            case 4:
                s sVar = (s) ((MenuFragmentV4) obj).u1();
                Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                Float fValueOf2 = Float.valueOf(1.0f);
                in.swiggy.android.menupage.viewmodel.d dVar = sVar.M4;
                ObservableArrayList observableArrayList = sVar.k4;
                if (observableArrayList.isEmpty()) {
                    return;
                }
                sVar.v4.f(i2);
                sVar.u4.f(i2 != 3);
                T t = observableArrayList.get(0);
                h0 h0Var = t instanceof h0 ? (h0) t : null;
                if (h0Var != null) {
                    ObservableInt observableInt = h0Var.c0;
                    if (h0Var.I != null) {
                        if (i2 == 3) {
                            h0Var.Z3();
                            observableInt.f(2);
                            h0Var.W3().f55967m.f(fValueOf2);
                            h0Var.Y3().F.f(fValueOf2);
                        } else if (i2 == 4) {
                            h0Var.Y3().F.f(fValueOf);
                            h0Var.W3().f55967m.f(fValueOf);
                            observableInt.f(1);
                            h0Var.a4();
                        }
                        h0Var.W3().z.f(i2 == 3);
                    }
                }
                T t2 = observableArrayList.get(0);
                l0 l0Var = t2 instanceof l0 ? (l0) t2 : null;
                if (l0Var != null && (cVarS3 = l0Var.S3()) != null) {
                    ObservableInt observableInt2 = cVarS3.f55844l;
                    d0 d0Var = cVarS3.f55839g;
                    o0 o0Var = cVarS3.f55840h;
                    if (i2 == 3) {
                        cVarS3.a();
                        observableInt2.f(2);
                        o0Var.f55967m.f(fValueOf2);
                        d0Var.F.f(fValueOf2);
                    } else if (i2 == 4) {
                        d0Var.F.f(fValueOf);
                        o0Var.f55967m.f(fValueOf);
                        observableInt2.f(1);
                        cVarS3.b();
                    }
                    o0Var.z.f(i2 == 3);
                }
                in.swiggy.android.menu.header.g gVarU4 = sVar.U4();
                gVarU4.z.f(i2 != 3);
                gVarU4.t.f(i2 == 3);
                if (i2 == 4) {
                    gVarU4.r.f(fValueOf2);
                    gVarU4.f55872l.f(fValueOf);
                }
                if (i2 == 3) {
                    sVar.U4().f55867g.f(true);
                    sVar.Y4().o(false);
                    sVar.D.F4();
                    dVar.o.f(true);
                    dVar.J.f(false);
                    sVar.y4.f(false);
                } else {
                    dVar.o.f(false);
                    dVar.J.f(true);
                }
                if (i2 == 4) {
                    BrandPagesState brandPagesState = BrandPagesState.RESUME_STORY;
                    brandPagesState.getClass();
                    sVar.U4().B.invoke(brandPagesState);
                    sVar.x4 = false;
                } else {
                    BrandPagesState brandPagesState2 = BrandPagesState.PAUSE_STORY;
                    brandPagesState2.getClass();
                    sVar.U4().B.invoke(brandPagesState2);
                }
                if (sVar.e4) {
                    sVar.d4 = i2;
                    return;
                }
                return;
            case 5:
                in.swiggy.android.mvvm.view.bottomsheet.b bVar7 = (in.swiggy.android.mvvm.view.bottomsheet.b) obj;
                if (i2 == 5) {
                    bVar7.cancel();
                    return;
                }
                return;
            default:
                p pVar = (p) obj;
                in.swiggy.android.track.v4.data.immersiveads.model.a aVar4 = pVar.K2;
                pVar.e1 = i2;
                if (pVar.g1 != i2) {
                    if (i2 == 3) {
                        view.performHapticFeedback(0);
                    } else if (i2 == 4) {
                        view.performHapticFeedback(1);
                    } else if (i2 == 6) {
                        view.performHapticFeedback(6);
                    }
                }
                ObservableField observableField = pVar.y1;
                if (i2 == 3) {
                    h hVar = (h) observableField.b;
                    if (hVar != null) {
                        hVar.e(-1);
                        u1 u1Var = hVar.E;
                        if (u1Var != null) {
                            in.swiggy.android.commons.utils.p.c(u1Var);
                        }
                    }
                    if (aVar4.f66480g && !pVar.D4()) {
                        pVar.H4(true);
                        aVar4.f66482i = true;
                    } else if (!pVar.D4()) {
                        pVar.P4(true);
                    }
                } else {
                    h hVar2 = (h) observableField.b;
                    if (hVar2 != null) {
                        hVar2.c();
                    }
                    if (aVar4.f66480g && !pVar.D4() && aVar4.f66482i) {
                        pVar.H4(false);
                        aVar4.f66482i = false;
                    } else if (!pVar.D4()) {
                        pVar.P4(false);
                    }
                }
                if (i2 == 3 || i2 == 4 || i2 == 6) {
                    pVar.g1 = i2;
                    pVar.j2.b();
                    if (i2 == 3) {
                        str = "INVISIBLE";
                    } else if (i2 == 4) {
                        str = MastheadContactSynWidget.EXPANDED;
                    } else if (i2 != 6) {
                        str = "INVALID";
                    } else {
                        str = pVar.p1 == TrackMapHeight.COLLAPSED ? MastheadContactSynWidget.COLLAPSED : "DEFAULT";
                    }
                    Analytics analytics = pVar.F2;
                    if (analytics == null || (context = analytics.getContext()) == null) {
                        context = "{}";
                    }
                    String strF = in.swiggy.android.feature.egregiouscart.d.f(in.swiggy.android.feature.egregiouscart.d.f(context, "current-state", str), "isminimise", String.valueOf(!pVar.D4() ? 1 : 0));
                    in.swiggy.android.analytics.interfaces.a aVarJ4 = pVar.j4();
                    in.swiggy.android.analytics.interfaces.a aVarJ5 = pVar.j4();
                    String str2 = pVar.f67606k;
                    String str3 = pVar.f67600e.f66964a;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String str4 = pVar.D2;
                    String str5 = pVar.E2;
                    aVar5.getClass();
                    aVarJ4.a(aVarJ5.s(str2, "impression-map-widget", str3, 9999, strF, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5)));
                }
                pVar.C0.setValue(Boolean.valueOf(i2 == 3));
                pVar.y4();
                return;
        }
    }

    private final void a(View view, float f2) {
    }

    private final void b(View view, float f2) {
    }

    private final void c(View view, float f2) {
    }

    private final void d(View view, float f2) {
    }

    private final void e(View view, float f2) {
    }
}
