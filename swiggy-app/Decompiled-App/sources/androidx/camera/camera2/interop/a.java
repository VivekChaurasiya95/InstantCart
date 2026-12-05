package androidx.camera.camera2.interop;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.animation.OvershootInterpolator;
import androidx.camera.camera2.internal.k;
import androidx.camera.camera2.internal.l;
import androidx.camera.camera2.internal.q;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.m;
import androidx.concurrent.futures.o;
import androidx.core.view.e1;
import androidx.databinding.ObservableField;
import androidx.metrics.performance.f;
import androidx.metrics.performance.g;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.util.x;
import in.juspay.hypersdk.analytics.LogManager;
import in.swiggy.android.discovery.viewmodels.e;
import in.swiggy.android.dls.filterchip.active.LabelAnimationType;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.dls.do_component_kit.databinding.u0;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferItemV3;
import in.swiggy.dls.im.componentkit.items.CreativeImage;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1279a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1280c;

    public /* synthetic */ a(Object obj, boolean z, int i2) {
        this.f1279a = i2;
        this.f1280c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        LottieAnimationView lottieAnimationView;
        View view2;
        LottieAnimationView lottieAnimationView2;
        boolean z = false;
        int i2 = 1;
        switch (this.f1279a) {
            case 0:
                c cVar = (c) this.f1280c;
                boolean z2 = this.b;
                if (cVar.f1283a == z2) {
                    return;
                }
                cVar.f1283a = z2;
                if (!z2) {
                    CameraControl$OperationCanceledException cameraControl$OperationCanceledException = new CameraControl$OperationCanceledException("The camera control has became inactive.");
                    j jVar = (j) cVar.f1288g;
                    if (jVar != null) {
                        jVar.d(cameraControl$OperationCanceledException);
                        cVar.f1288g = null;
                        return;
                    }
                    return;
                }
                if (cVar.b) {
                    q qVar = (q) cVar.f1284c;
                    qVar.getClass();
                    j jVar2 = new j();
                    jVar2.f8881c = new o();
                    m mVar = new m(jVar2);
                    jVar2.b = mVar;
                    jVar2.f8880a = l.class;
                    try {
                        qVar.f1168c.execute(new k(i2, qVar, jVar2));
                        jVar2.f8880a = "updateSessionConfigAsync";
                        break;
                    } catch (Exception e2) {
                        mVar.a(e2);
                    }
                    androidx.camera.core.impl.utils.futures.k.d(mVar).addListener(new androidx.activity.o(cVar, 3), (androidx.camera.core.impl.utils.executor.k) cVar.f1285d);
                    cVar.b = false;
                    return;
                }
                return;
            case 1:
                boolean z3 = this.b;
                g gVar = (g) this.f1280c;
                if (!z3) {
                    Window window = gVar.f10929e;
                    f fVar = gVar.f10934j;
                    window.getClass();
                    fVar.getClass();
                    androidx.metrics.performance.a aVar = (androidx.metrics.performance.a) window.getDecorView().getTag(androidx.metrics.performance.l.metricsDelegator);
                    if (aVar != null) {
                        synchronized (aVar) {
                            aVar.f10913a.remove(fVar);
                        }
                        if (aVar.f10913a.isEmpty()) {
                            try {
                                window.removeOnFrameMetricsAvailableListener(aVar);
                                break;
                            } catch (IllegalArgumentException unused) {
                            }
                            window.getDecorView().setTag(androidx.metrics.performance.l.metricsDelegator, null);
                        }
                    }
                    gVar.f10931g = 0L;
                    return;
                }
                if (gVar.f10931g == 0) {
                    Window window2 = gVar.f10929e;
                    f fVar2 = gVar.f10934j;
                    window2.getClass();
                    fVar2.getClass();
                    if (window2.getDecorView().isHardwareAccelerated()) {
                        androidx.metrics.performance.a aVar2 = (androidx.metrics.performance.a) window2.getDecorView().getTag(androidx.metrics.performance.l.metricsDelegator);
                        if (aVar2 == null) {
                            androidx.metrics.performance.a aVar3 = new androidx.metrics.performance.a(a0.l(fVar2));
                            if (androidx.metrics.performance.a.b == null) {
                                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                                handlerThread.start();
                                androidx.metrics.performance.a.b = new Handler(handlerThread.getLooper());
                            }
                            window2.getDecorView().setTag(androidx.metrics.performance.l.metricsDelegator, aVar3);
                            window2.addOnFrameMetricsAvailableListener(aVar3, androidx.metrics.performance.a.b);
                        } else {
                            synchronized (aVar2) {
                                aVar2.f10913a.add(fVar2);
                            }
                        }
                        gVar.f10931g = System.nanoTime();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar3 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.f1280c;
                boolean z4 = this.b;
                b0 b0Var = (b0) jVar3.f69783c;
                int i3 = x.f19759a;
                e0 e0Var = b0Var.f17084a;
                if (e0Var.d0 == z4) {
                    return;
                }
                e0Var.d0 = z4;
                e0Var.f17199l.f(23, new com.google.android.exoplayer2.x(z4, i2));
                return;
            case 3:
                LogManager.startPushTasks$lambda$3((LogManager) this.f1280c, this.b);
                return;
            case 4:
                boolean z5 = this.b;
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.f1280c;
                if (z5) {
                    shimmerFrameLayout.startShimmer();
                    return;
                } else {
                    shimmerFrameLayout.stopShimmer();
                    return;
                }
            case 5:
                e eVar = (e) this.f1280c;
                boolean z6 = this.b;
                in.swiggy.android.viewmodels.a aVar4 = eVar.P2;
                if (aVar4 != null) {
                    ObservableField observableField = aVar4.v;
                    if (z6) {
                        observableField.f(LabelAnimationType.LEFT_TO_RIGHT);
                        return;
                    } else {
                        observableField.f(LabelAnimationType.RIGHT_TO_LEFT);
                        return;
                    }
                }
                return;
            case 6:
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f1280c;
                boolean z7 = this.b;
                if (lVar.K() != SearchEntryPoint.INSTAMART) {
                    return;
                }
                if (!z7) {
                    if (!lVar.H(false) || (view2 = lVar.F) == null || (lottieAnimationView2 = lVar.G) == null) {
                        return;
                    }
                    view2.animate().cancel();
                    lottieAnimationView2.f();
                    lottieAnimationView2.k();
                    lottieAnimationView2.setVisibility(8);
                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view2.setVisibility(8);
                    return;
                }
                if (!lVar.H(true) || (view = lVar.F) == null || (lottieAnimationView = lVar.G) == null) {
                    return;
                }
                view.animate().cancel();
                lottieAnimationView.f();
                lottieAnimationView.k();
                view.setAlpha(1.0f);
                view.setVisibility(0);
                lottieAnimationView.setVisibility(0);
                view.setLayerType(2, null);
                try {
                    lottieAnimationView.o(0.9230038f, 0.9705323f);
                    lottieAnimationView.setRepeatCount(0);
                    lottieAnimationView.setSpeed(1.0f);
                    lottieAnimationView.setProgress(0.9230038f);
                    lottieAnimationView.setLayerType(2, null);
                    lottieAnimationView.setRenderMode(RenderMode.HARDWARE);
                    break;
                } catch (Throwable unused2) {
                }
                lottieAnimationView.c(new e1(view, lottieAnimationView, z, 7));
                new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.commonsui.swipeslider.e(lottieAnimationView, 28), 500L);
                return;
            case 7:
                ((in.swiggy.android.menupage.service.a) this.f1280c).invoke(Boolean.valueOf(this.b));
                return;
            case 8:
                boolean z8 = this.b;
                u0 u0Var = ((OfferItemV3) this.f1280c).f83151c;
                if (!z8) {
                    RecyclerView recyclerView = u0Var.y;
                    recyclerView.getClass();
                    recyclerView.clearAnimation();
                    return;
                }
                RecyclerView recyclerView2 = u0Var.y;
                recyclerView2.getClass();
                recyclerView2.getClass();
                recyclerView2.clearAnimation();
                if (recyclerView2.getVisibility() == 0) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView2, "translationX", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -10.0f, 10.0f, -10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat.setDuration(1000L);
                    objectAnimatorOfFloat.setRepeatMode(1);
                    objectAnimatorOfFloat.setRepeatCount(0);
                    objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
                    objectAnimatorOfFloat.start();
                    in.swiggy.android.widget.grid.meals.view.di.a.C(recyclerView2, Haptic.Neutral);
                    return;
                }
                return;
            default:
                CreativeImage.a((CreativeImage) this.f1280c, this.b);
                return;
        }
    }

    public /* synthetic */ a(boolean z, Object obj, int i2) {
        this.f1279a = i2;
        this.b = z;
        this.f1280c = obj;
    }
}
