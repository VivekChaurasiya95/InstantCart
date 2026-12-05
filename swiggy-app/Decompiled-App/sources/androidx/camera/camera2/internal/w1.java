package androidx.camera.camera2.internal;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.widget.HorizontalScrollView;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.hypersdk.analytics.LogSessioniserExp;
import in.juspay.hyperupi.commonLibrary.v18.CL18;
import in.juspay.hyperupi.commonLibraryUtils.CLInterface;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.view.scratchView.ui.DlsCkScratchView;
import in.swiggy.dls.componentkit.view.scratchView.ui.DlsCkScratchViewWithHeader;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1262a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1264d;

    public /* synthetic */ w1(Object obj, Object obj2, boolean z, int i2) {
        this.f1262a = i2;
        this.f1264d = obj;
        this.b = obj2;
        this.f1263c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.camera.camera2.internal.p, androidx.camera.camera2.internal.x1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        in.swiggy.android.commonsui.model.e eVarQ;
        int color;
        switch (this.f1262a) {
            case 0:
                final a2 a2Var = (a2) this.f1264d;
                boolean z = this.f1263c;
                final androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.b;
                ((HashSet) a2Var.f919a.b.b).remove(a2Var.t);
                a2Var.s = z;
                if (!a2Var.f921d) {
                    jVar.d(new CameraControl$OperationCanceledException("Camera is not active."));
                } else {
                    final long jX = a2Var.f919a.x();
                    ?? r3 = new p() { // from class: androidx.camera.camera2.internal.x1
                        @Override // androidx.camera.camera2.internal.p
                        public final boolean a(TotalCaptureResult totalCaptureResult) {
                            boolean z2 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
                            in.swiggy.android.instamart_widgets.di.b.s("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z2);
                            if (z2 != a2Var.s || !q.u(totalCaptureResult, jX)) {
                                return false;
                            }
                            in.swiggy.android.instamart_widgets.di.b.s("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z2);
                            jVar.b(null);
                            return true;
                        }
                    };
                    a2Var.t = r3;
                    a2Var.f919a.m(r3);
                }
                break;
            case 1:
                ((p2) this.f1264d).a((androidx.concurrent.futures.j) this.b, this.f1263c);
                break;
            case 2:
                ((LogSessioniserExp) this.f1264d).lambda$pushToPusher$3((ConcurrentHashMap) this.b, this.f1263c);
                break;
            case 3:
                CL18.handleInit$lambda$1((CL18) this.f1264d, (CLInterface.CLTask) this.b, this.f1263c);
                break;
            case 4:
                DlsTextView dlsTextView = (DlsTextView) this.f1264d;
                boolean z2 = this.f1263c;
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) this.b;
                in.swiggy.android.commonsui.model.e eVarQ2 = in.swiggy.android.dovoucher.di.a.q(dlsTextView);
                in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) kVar.f1365c;
                if (z2) {
                    DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader = hVar.H;
                    dlsCkScratchViewWithHeader.getClass();
                    eVarQ = in.swiggy.android.dovoucher.di.a.q(dlsCkScratchViewWithHeader);
                } else {
                    DlsCkScratchView dlsCkScratchView = hVar.G;
                    dlsCkScratchView.getClass();
                    eVarQ = in.swiggy.android.dovoucher.di.a.q(dlsCkScratchView);
                }
                int i2 = eVarQ2.f32302a - eVarQ.f32302a;
                int i3 = eVarQ2.b - eVarQ.b;
                Rect rect = new Rect(i2, i3, eVarQ2.f32303c + i2, eVarQ2.f32304d + i3);
                if (!z2) {
                    hVar.G.setCouponBounds(rect);
                } else {
                    hVar.H.setCouponBounds(rect);
                }
                break;
            case 5:
                View view = (View) this.f1264d;
                in.swiggy.android.feature.landing.viewmodel.k0 k0Var = (in.swiggy.android.feature.landing.viewmodel.k0) this.b;
                boolean z3 = this.f1263c;
                if (view.isAttachedToWindow() && view.isShown() && k0Var != null) {
                    k0Var.T(z3);
                    break;
                }
                break;
            case 6:
                in.swiggy.android.listingkit.rv.b bVar = (in.swiggy.android.listingkit.rv.b) this.f1264d;
                RecyclerView recyclerView = (RecyclerView) this.b;
                boolean z4 = this.f1263c;
                if (bVar != null) {
                    if (recyclerView.getTag(-30421) != null) {
                        androidx.compose.ui.graphics.v0.b(recyclerView, bVar, z4);
                    } else {
                        recyclerView.setTag(-30421, Boolean.TRUE);
                        if (recyclerView.isLaidOut() && !recyclerView.isLayoutRequested()) {
                            androidx.compose.ui.graphics.v0.b(recyclerView, bVar, z4);
                        } else {
                            recyclerView.addOnLayoutChangeListener(new in.swiggy.android.imCart.x(recyclerView, bVar, z4));
                        }
                    }
                    break;
                }
                break;
            case 7:
                View view2 = (View) this.f1264d;
                boolean z5 = this.f1263c;
                in.swiggy.android.screenshotcapture.internal.recording.h hVar2 = (in.swiggy.android.screenshotcapture.internal.recording.h) this.b;
                Window windowA = curtains.h.a(view2);
                if (windowA != null) {
                    if (!z5) {
                        if (hVar2.f63132m.remove(windowA)) {
                            Lazy lazy = curtains.internal.f.f27337d;
                            com.facebook.appevents.iap.t.B(windowA).N().remove(hVar2.f63131l);
                        }
                        break;
                    } else if (hVar2.f63125f && hVar2.f63132m.add(windowA)) {
                        Lazy lazy2 = curtains.internal.f.f27337d;
                        com.facebook.appevents.iap.t.B(windowA).N().add(hVar2.f63131l);
                        break;
                    }
                }
                break;
            case 8:
                String str = (String) this.f1264d;
                View view3 = (View) this.b;
                boolean z6 = this.f1263c;
                if (str != null) {
                    try {
                        color = Color.parseColor(str);
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("CommonSearchBindingAdapter", e2);
                        return;
                    }
                } else {
                    color = -16777216;
                }
                Activity activityE = in.swiggy.android.widget.grid.rxcards.view.di.b.E(view3.getContext());
                Window window = activityE != null ? activityE.getWindow() : null;
                if (window != null) {
                    window.addFlags(Integer.MIN_VALUE);
                }
                int statusBarColor = window != null ? window.getStatusBarColor() : -16777216;
                if (z6) {
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(statusBarColor), Integer.valueOf(color));
                    valueAnimatorOfObject.setDuration(350L);
                    valueAnimatorOfObject.addUpdateListener(new androidx.camera.view.l(window, 18));
                    valueAnimatorOfObject.start();
                } else if (window != null) {
                    window.setStatusBarColor(color);
                }
                break;
            default:
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) this.f1264d;
                in.swiggy.android.dash.timeline.list.viewModel.l lVar = (in.swiggy.android.dash.timeline.list.viewModel.l) this.b;
                boolean z7 = this.f1263c;
                Object parent = horizontalScrollView.getParent();
                View view4 = parent instanceof View ? (View) parent : null;
                if (view4 != null) {
                    Rect rect2 = new Rect();
                    view4.getLocalVisibleRect(rect2);
                    in.swiggy.android.notificationkit.utils.j jVar2 = new in.swiggy.android.notificationkit.utils.j(horizontalScrollView, lVar);
                    if (z7) {
                        Handler handler = (Handler) jVar2.f60456d;
                        handler.removeCallbacksAndMessages(null);
                        handler.postDelayed(new in.swiggy.android.splashrevamped.helper.e(12, jVar2, rect2), 150L);
                    }
                } else {
                    in.swiggy.android.commons.utils.w.e("setGridImpressionTracker", "recyclerview null");
                }
                break;
        }
    }

    public /* synthetic */ w1(Object obj, boolean z, Object obj2, int i2) {
        this.f1262a = i2;
        this.f1264d = obj;
        this.f1263c = z;
        this.b = obj2;
    }
}
