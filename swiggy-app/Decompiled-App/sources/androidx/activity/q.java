package androidx.activity;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.compose.runtime.s0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import in.juspay.hyperqr.QrBridge;
import in.swiggy.android.commonsui.ui.view.HorizontalTextLayout;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;
import in.swiggy.dls.do_component_kit.databinding.m1;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f185a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f187d;

    public /* synthetic */ q(int i2, CroutonsHalfCard croutonsHalfCard, in.swiggy.dls.componentkit.basecrouton.models.a0 a0Var) {
        this.f185a = 22;
        this.f186c = i2;
        this.b = croutonsHalfCard;
        this.f187d = a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String name;
        s0 s0Var;
        s0 s0Var2;
        int i2 = this.f185a;
        int i3 = 5;
        int i4 = this.f186c;
        Object obj = this.f187d;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                r rVar = (r) obj2;
                Serializable serializable = (Serializable) ((com.airbnb.lottie.network.d) obj).b;
                String str = (String) rVar.f208a.get(Integer.valueOf(i4));
                if (str == null) {
                    return;
                }
                androidx.activity.result.d dVar = (androidx.activity.result.d) rVar.f211e.get(str);
                if ((dVar != null ? dVar.f203a : null) == null) {
                    rVar.f213g.remove(str);
                    rVar.f212f.put(str, serializable);
                    return;
                }
                androidx.activity.result.a aVar = dVar.f203a;
                aVar.getClass();
                if (rVar.f210d.remove(str)) {
                    aVar.a(serializable);
                    return;
                }
                return;
            case 1:
                ((r) obj2).a(i4, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                return;
            case 2:
                ((androidx.camera.core.impl.j) obj2).c(i4, (i.c) obj);
                return;
            case 3:
                ((androidx.camera.core.impl.j) obj2).b(i4, (androidx.camera.core.impl.m) obj);
                return;
            case 4:
                ((CameraCaptureSession.CaptureCallback) ((androidx.camera.camera2.internal.o) obj2).b).onCaptureSequenceAborted((CameraCaptureSession) obj, i4);
                return;
            case 5:
                ((CameraDevice.StateCallback) ((androidx.camera.camera2.internal.y) obj2).b).onError((CameraDevice) obj, i4);
                return;
            case 6:
                ((androidx.profileinstaller.c) ((androidx.profileinstaller.a) obj2).f11313f).g(i4, obj);
                return;
            case 7:
                ((androidx.appcompat.app.w) obj2).g(i4, obj);
                return;
            case 8:
                com.google.android.exoplayer2.util.h hVar = (com.google.android.exoplayer2.util.h) obj;
                for (com.google.android.exoplayer2.util.j jVar : (CopyOnWriteArraySet) obj2) {
                    if (!jVar.f19715d) {
                        if (i4 != -1) {
                            jVar.b.a(i4);
                        }
                        jVar.f19714c = true;
                        hVar.invoke(jVar.f19713a);
                    }
                }
                return;
            case 9:
                QrBridge.openQRScanner$lambda$5((QrBridge) obj2, i4, (String) obj);
                return;
            case 10:
                HorizontalTextLayout horizontalTextLayout = (HorizontalTextLayout) obj2;
                in.swiggy.android.commonsui.ui.view.j jVar2 = (in.swiggy.android.commonsui.ui.view.j) obj;
                int i5 = HorizontalTextLayout.f32462h;
                try {
                    int size = (i4 + 1) % jVar2.f32505a.size();
                    horizontalTextLayout.f32465d = size;
                    horizontalTextLayout.a(size);
                    return;
                } catch (Exception e2) {
                    if (HorizontalTextLayout.class.isAnonymousClass()) {
                        name = HorizontalTextLayout.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = "HorizontalTextLayout";
                    }
                    in.swiggy.android.commons.utils.w.l(name, e2);
                    return;
                }
            case 11:
                Function0 function0 = (Function0) obj;
                int iK = org.slf4j.helpers.g.k((LinearLayout) obj2);
                if (iK <= 0 || iK == i4) {
                    return;
                }
                function0.invoke();
                return;
            case 12:
                in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) obj2;
                RecyclerView recyclerView = (RecyclerView) obj;
                if (fVar != null) {
                    try {
                        s0 s0Var3 = fVar.N;
                        if (s0Var3 != null) {
                            s0Var3.invoke(in.swiggy.android.notificationkit.processors.b.p(recyclerView, i4));
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 13:
                ConstraintLayout constraintLayout = (ConstraintLayout) obj2;
                View view = (CroutonView) obj;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.height = i4;
                    constraintLayout.setLayoutParams(marginLayoutParams);
                }
                while (view != null) {
                    view.requestLayout();
                    if (view instanceof RecyclerView) {
                        RecyclerView recyclerView2 = (RecyclerView) view;
                        recyclerView2.setHasFixedSize(false);
                        recyclerView2.requestLayout();
                        return;
                    }
                    ViewParent parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                }
                return;
            case 14:
                in.swiggy.android.imPdp.viewmodels.u uVar = (in.swiggy.android.imPdp.viewmodels.u) obj;
                ((AutoScrollRecyclerView) obj2).y0(i4);
                uVar.D4.getClass();
                in.swiggy.android.mxn.grid.viewmodels.a0 a0Var = (in.swiggy.android.mxn.grid.viewmodels.a0) uVar.D4.b;
                if (a0Var != null) {
                    WeakReference weakReference = a0Var.f59510g;
                    DotIndicator dotIndicator = weakReference != null ? (DotIndicator) weakReference.get() : null;
                    if (dotIndicator != null) {
                        in.swiggy.android.commons.utils.interpolator.a aVar2 = DotIndicator.f79850j;
                        dotIndicator.f(i4, false);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                RecyclerView recyclerView3 = (RecyclerView) obj2;
                d1 d1Var = (d1) obj;
                v0 adapter = recyclerView3.getAdapter();
                int iE = adapter != null ? adapter.e() : 0;
                if (iE <= 0) {
                    return;
                }
                try {
                    Context context = recyclerView3.getContext();
                    context.getClass();
                    com.google.android.material.datepicker.z zVar = new com.google.android.material.datepicker.z(context, i3);
                    int i6 = iE - 1;
                    if (i4 > i6) {
                        i4 = i6;
                    }
                    zVar.f11538a = i4;
                    d1Var.O0(zVar);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 16:
                in.swiggy.android.feature.collection.j jVar3 = (in.swiggy.android.feature.collection.j) obj2;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj;
                try {
                    jVar3.f11538a = i4;
                    linearLayoutManager.O0(jVar3);
                    return;
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.l("MenuBindingAdapter", new Exception("Error in setting smooth scroller " + e3.getStackTrace()));
                    return;
                }
            case 17:
                in.swiggy.android.menupage.widgetviewmodel.r rVar2 = (in.swiggy.android.menupage.widgetviewmodel.r) obj2;
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) obj;
                if (rVar2 == null || (s0Var = rVar2.f57081j) == null) {
                    return;
                }
                s0Var.invoke(com.google.common.util.concurrent.c.p(swiggyCommonRecyclerView, i4));
                return;
            case 18:
                in.swiggy.android.menupage.widgetviewmodel.r rVar3 = (in.swiggy.android.menupage.widgetviewmodel.r) obj2;
                RecyclerView recyclerView4 = (RecyclerView) obj;
                if (rVar3 == null || (s0Var2 = rVar3.f57081j) == null) {
                    return;
                }
                s0Var2.invoke(com.google.common.util.concurrent.c.p(recyclerView4, i4));
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.list.expandable.cta.di.a.K((RecyclerView) obj2, (in.swiggy.android.apputils.interfaces.f) obj, i4, false);
                return;
            case 20:
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) obj;
                if (((ViewPager2) obj2).getCurrentItem() == i4) {
                    exoPlayerCustomVideoView.ensureReusablePlayerOwnership();
                    return;
                }
                return;
            case 21:
                RecyclerView recyclerView5 = (RecyclerView) obj2;
                Object tag = recyclerView5.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_tab_reveal_runnable);
                Object obj3 = ((Ref$ObjectRef) obj).f87429a;
                if (obj3 == null) {
                    Intrinsics.l("reveal");
                    throw null;
                }
                if (tag != ((Runnable) obj3)) {
                    return;
                }
                recyclerView5.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_tab_reveal_runnable, null);
                if (recyclerView5.s) {
                    d1 layoutManager = recyclerView5.getLayoutManager();
                    LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager2 == null) {
                        return;
                    }
                    v0 adapter2 = recyclerView5.getAdapter();
                    if (i4 >= (adapter2 != null ? adapter2.e() : 0)) {
                        return;
                    }
                    int iY0 = linearLayoutManager2.Y0();
                    int iC1 = linearLayoutManager2.c1();
                    if (iY0 == -1 || iY0 > i4 || i4 > iC1) {
                        com.google.android.material.datepicker.z zVar2 = new com.google.android.material.datepicker.z(recyclerView5.getContext(), 11);
                        zVar2.f11538a = i4;
                        linearLayoutManager2.O0(zVar2);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                CroutonsHalfCard croutonsHalfCard = (CroutonsHalfCard) obj2;
                in.swiggy.dls.componentkit.basecrouton.models.a0 a0Var2 = (in.swiggy.dls.componentkit.basecrouton.models.a0) obj;
                if (i4 == croutonsHalfCard.f80201h) {
                    croutonsHalfCard.n();
                    croutonsHalfCard.p(a0Var2);
                    return;
                }
                return;
            default:
                SideNavigationMenuBarWidget sideNavigationMenuBarWidget = (SideNavigationMenuBarWidget) obj2;
                LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) obj;
                int i7 = SideNavigationMenuBarWidget.f83226j;
                boolean zF = sideNavigationMenuBarWidget.f();
                m1 m1Var = sideNavigationMenuBarWidget.f83234i;
                if (zF) {
                    RecyclerView recyclerView6 = m1Var.x;
                    if (linearLayoutManager3 != recyclerView6.getLayoutManager()) {
                        return;
                    }
                    View viewC = linearLayoutManager3.C(i4);
                    if (viewC == null) {
                        if (sideNavigationMenuBarWidget.f() && linearLayoutManager3 == recyclerView6.getLayoutManager()) {
                            com.google.android.material.datepicker.z zVar3 = new com.google.android.material.datepicker.z(sideNavigationMenuBarWidget.getContext(), 13);
                            zVar3.f11538a = i4;
                            linearLayoutManager3.O0(zVar3);
                            return;
                        }
                        return;
                    }
                    int bottom = ((viewC.getBottom() + viewC.getTop()) / 2) - (recyclerView6.getHeight() / 2);
                    if (Math.abs(bottom) < 5) {
                        return;
                    }
                    ValueAnimator valueAnimator = sideNavigationMenuBarWidget.f83231f;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    long jC = (long) kotlin.ranges.r.c(Math.abs(bottom) * 0.8f, 150.0f, 350.0f);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, bottom);
                    valueAnimatorOfInt.setDuration(jC);
                    valueAnimatorOfInt.setInterpolator(sideNavigationMenuBarWidget.f83232g);
                    valueAnimatorOfInt.addUpdateListener(new androidx.core.view.d1(9, new Ref$IntRef(), sideNavigationMenuBarWidget));
                    valueAnimatorOfInt.start();
                    sideNavigationMenuBarWidget.f83231f = valueAnimatorOfInt;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ q(RecyclerView recyclerView, in.swiggy.android.apputils.interfaces.f fVar, int i2, Boolean bool) {
        this.f185a = 19;
        this.b = recyclerView;
        this.f187d = fVar;
        this.f186c = i2;
    }

    public /* synthetic */ q(Object obj, int i2, Object obj2, int i3) {
        this.f185a = i3;
        this.b = obj;
        this.f186c = i2;
        this.f187d = obj2;
    }

    public /* synthetic */ q(Object obj, Object obj2, int i2, int i3) {
        this.f185a = i3;
        this.b = obj;
        this.f187d = obj2;
        this.f186c = i2;
    }
}
