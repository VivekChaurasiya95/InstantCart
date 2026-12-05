package in.swiggy.android.feature.collection;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f48063a;
    public final k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.floatingcta.i f48064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.foodcart.overlay.a f48065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LifecycleOwner f48066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f48067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f48068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f48069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f48070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f48071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f48072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f48073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f48074m;
    public final g n;

    /* JADX WARN: Type inference failed for: r2v3, types: [in.swiggy.android.feature.collection.f] */
    public k(r1 r1Var, k0 k0Var, in.swiggy.android.floatingcta.i iVar, in.swiggy.android.foodcart.overlay.a aVar, LifecycleOwner lifecycleOwner, boolean z) {
        r1Var.getClass();
        k0Var.getClass();
        lifecycleOwner.getClass();
        this.f48063a = r1Var;
        this.b = k0Var;
        this.f48064c = iVar;
        this.f48065d = aVar;
        this.f48066e = lifecycleOwner;
        this.f48067f = z;
        this.f48070i = new int[2];
        this.f48071j = new int[2];
        this.f48072k = new Runnable() { // from class: in.swiggy.android.feature.collection.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f48045a.a();
            }
        };
        this.f48073l = new g(this, 0);
        this.f48074m = new g(this, 1);
        this.n = new g(this, 2);
    }

    public static void f(LinearLayoutManager linearLayoutManager, int i2, int i3, RecyclerView recyclerView) {
        try {
            j jVar = new j(recyclerView.getContext(), i3, 0);
            jVar.f11538a = i2;
            linearLayoutManager.O0(jVar);
        } catch (Exception e2) {
            FirebaseCrashlytics.getInstance().recordException(e2);
        }
    }

    public final void a() {
        int iD;
        int i2;
        int height;
        int height2;
        r1 r1Var = this.f48063a;
        FrameLayout frameLayout = r1Var.U;
        View view = r1Var.C;
        frameLayout.getClass();
        if (frameLayout.isLaidOut()) {
            view.getClass();
            boolean z = view.getVisibility() == 0 && view.isLaidOut() && view.getHeight() > 0;
            in.swiggy.android.foodcart_kit.overlay.a aVar = (in.swiggy.android.foodcart_kit.overlay.a) this.f48065d.b.f87960a.getValue();
            if (z && aVar.f51276c) {
                int[] iArr = this.f48070i;
                frameLayout.getLocationOnScreen(iArr);
                int i3 = aVar.b;
                view.getClass();
                int visibility = view.getVisibility();
                int[] iArr2 = this.f48071j;
                if (visibility == 0 && view.isLaidOut()) {
                    view.getLocationOnScreen(iArr2);
                    height2 = view.getHeight() + iArr2[1];
                } else {
                    frameLayout.getRootView().getLocationOnScreen(iArr2);
                    height2 = iArr2[1] + frameLayout.getRootView().getHeight();
                }
                int height3 = frameLayout.getHeight() + iArr[1];
                int height4 = frameLayout.getHeight();
                int i4 = height2 - height3;
                if (i4 < 0) {
                    i4 = 0;
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                int i5 = i3 - i4;
                if (height4 < 0) {
                    height4 = 0;
                }
                iD = kotlin.ranges.r.d(i5, 0, height4);
                i2 = this.f48069h;
                int height5 = frameLayout.getHeight();
                int i6 = iD < 0 ? 0 : iD;
                if (height5 < 0) {
                    height5 = 0;
                }
                if (i6 <= height5 * 0.5f) {
                    i2 = i6;
                } else if (i2 < 0) {
                    i2 = 0;
                }
                this.f48069h = i2;
            } else {
                this.f48069h = 0;
                iD = 0;
                i2 = 0;
            }
            int iD2 = z ? d(frameLayout, r1Var.w) : 0;
            View viewFindViewWithTag = r1Var.f10142e.getRootView().findViewWithTag("CustomSnackbar");
            if (viewFindViewWithTag == null || viewFindViewWithTag.getVisibility() != 0 || !viewFindViewWithTag.isShown() || viewFindViewWithTag.getHeight() <= 0) {
                viewFindViewWithTag = null;
            }
            int iMax = Math.max(i2, Math.max(iD2, d(frameLayout, viewFindViewWithTag)));
            boolean z2 = z && (aVar.f51277d || ((height = frameLayout.getHeight()) > 0 && ((float) iD) >= ((float) height) * 0.95f));
            k0 k0Var = this.b;
            k0Var.getClass();
            if (iMax < 0) {
                iMax = 0;
            }
            k0Var.n5 = iMax;
            k0Var.o5 = z2 && iMax > 0;
            in.swiggy.android.floatingcta.kit.b bVarA6 = k0Var.A6();
            if (bVarA6 != null) {
                bVarA6.i(k0Var.n5, k0Var.o5);
            }
        }
    }

    public final void b() {
        CollectionFloatingCtaCoordinator$bind$1 collectionFloatingCtaCoordinator$bind$1 = new CollectionFloatingCtaCoordinator$bind$1(2, this, k.class, "smoothScrollToSection", "smoothScrollToSection(II)V", 0);
        k0 k0Var = this.b;
        k0Var.B7 = collectionFloatingCtaCoordinator$bind$1;
        k0Var.C7 = new h(this, 0);
        k0Var.D7 = new CollectionFloatingCtaCoordinator$bind$3(1, this, k.class, "firstVisiblePositionBelowOverlays", "firstVisiblePositionBelowOverlays(I)I", 0);
        k0Var.q5 = new CollectionFloatingCtaCoordinator$bind$4(0, this, k.class, "bindView", "bindView()V", 0);
        r1 r1Var = this.f48063a;
        r1Var.U.addOnLayoutChangeListener(this.f48073l);
        r1Var.w.addOnLayoutChangeListener(this.f48074m);
        r1Var.C.addOnLayoutChangeListener(this.n);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.f48066e), null, null, new CollectionFloatingCtaCoordinator$bind$5(this, null), 3);
        if (k0Var.p5) {
            c();
        }
    }

    public final void c() {
        k0 k0Var = this.b;
        dagger.a aVar = k0Var.k5;
        if (aVar == null) {
            Intrinsics.l("optionalFloatingCtaUseCase");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.floatingcta.g gVar = (in.swiggy.android.floatingcta.g) in.swiggy.android.instamart_widgets.di.b.R((Optional) obj);
        if (gVar == null) {
            return;
        }
        int iN = 0;
        if (this.f48064c != null) {
            FrameLayout frameLayout = this.f48063a.U;
            frameLayout.getClass();
            if (!(gVar instanceof in.swiggy.android.floatingcta.g)) {
                kotlinx.io.a.q(defpackage.w.k("FloatingCtaViewBinder requires FloatingCtaUseCase, got ", kotlin.jvm.internal.q.a(gVar.getClass()).f()));
                return;
            }
            if (frameLayout.getChildCount() <= 0) {
                Context context = frameLayout.getContext();
                context.getClass();
                ComposeView composeView = new ComposeView(context, null, 0, 6, null);
                composeView.setViewCompositionStrategy(n2.f8101a);
                composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.floatingcta.h(gVar, iN), true, 1969700518));
                frameLayout.addView(composeView);
            }
        }
        iN = this.f48067f ? k0Var.f4().n(in.swiggy.android.commonsui.ui.g.bottom_bar_height) : 0;
        in.swiggy.android.floatingcta.kit.b bVarA6 = k0Var.A6();
        if (bVarA6 != null) {
            bVarA6.a(iN);
        }
    }

    public final int d(View view, View view2) {
        if (view2 == null || view2.getVisibility() != 0 || !view2.isLaidOut() || view2.getHeight() <= 0) {
            return 0;
        }
        int[] iArr = this.f48070i;
        view.getLocationOnScreen(iArr);
        int[] iArr2 = this.f48071j;
        view2.getLocationOnScreen(iArr2);
        int height = (view.getHeight() + iArr[1]) - iArr2[1];
        if (height < 0) {
            return 0;
        }
        return height;
    }

    public final void e() {
        h();
    }

    public final void g() {
        r1 r1Var = this.f48063a;
        r1Var.U.removeOnLayoutChangeListener(this.f48073l);
        r1Var.w.removeOnLayoutChangeListener(this.f48074m);
        r1Var.C.removeOnLayoutChangeListener(this.n);
        r1Var.U.removeCallbacks(this.f48072k);
        i iVar = this.f48068g;
        if (iVar != null) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = r1Var.g1;
            swiggyCommonRecyclerView.getClass();
            swiggyCommonRecyclerView.removeCallbacks(iVar);
        }
        this.f48068g = null;
        this.f48069h = 0;
        k0 k0Var = this.b;
        k0Var.B7 = null;
        k0Var.C7 = null;
        k0Var.D7 = null;
        k0Var.q5 = null;
        in.swiggy.android.floatingcta.g gVarC6 = k0Var.C6();
        if (gVarC6 != null) {
            gVarC6.f50732d.a();
        }
    }

    public final void h() {
        a();
        FrameLayout frameLayout = this.f48063a.U;
        frameLayout.getClass();
        f fVar = this.f48072k;
        frameLayout.removeCallbacks(fVar);
        frameLayout.postOnAnimation(fVar);
    }
}
