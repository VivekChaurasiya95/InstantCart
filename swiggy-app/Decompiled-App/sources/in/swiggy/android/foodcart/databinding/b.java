package in.swiggy.android.foodcart.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.errorview.ErrorView;
import in.swiggy.android.commonsui.view.errorview.ErrorViewV2;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.foodcart.i;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray H;
    public final ErrorViewV2 A;
    public final androidx.compose.runtime.internal.b B;
    public final ConstraintLayout C;
    public final FrameLayout D;
    public final AdvancedToolbar E;
    public final FrameLayout F;
    public long G;
    public final View w;
    public final SwiggyLynxWebView x;
    public final ProgressBar y;
    public final ErrorView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(i.webContainer, 2);
        sparseIntArray.put(i.defaultLynxViewController, 3);
        sparseIntArray.put(i.bottomPadCart, 4);
        sparseIntArray.put(i.foodCartShimmerStub, 5);
        sparseIntArray.put(i.loaderContainerController, 6);
        sparseIntArray.put(i.determinateBarController, 7);
        sparseIntArray.put(i.errorContainerController, 8);
        sparseIntArray.put(i.errorContainerControllerV2, 9);
        sparseIntArray.put(i.toolbarController, 10);
        sparseIntArray.put(i.debugWebIndicatorController, 11);
    }

    public b(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 12, null, H);
        View view2 = (View) objArrX[4];
        SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) objArrX[3];
        ProgressBar progressBar = (ProgressBar) objArrX[7];
        ErrorView errorView = (ErrorView) objArrX[8];
        ErrorViewV2 errorViewV2 = (ErrorViewV2) objArrX[9];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[6];
        AdvancedToolbar advancedToolbar = (AdvancedToolbar) objArrX[10];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[2];
        super(0, view, gVar);
        this.w = view2;
        this.x = swiggyLynxWebView;
        this.y = progressBar;
        this.z = errorView;
        this.A = errorViewV2;
        this.B = bVar;
        this.C = constraintLayout;
        this.D = frameLayout;
        this.E = advancedToolbar;
        this.F = frameLayout2;
        this.G = -1L;
        bVar.f6555e = this;
        constraintLayout.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        if ((j2 & 1) != 0) {
            u.h(this.C, true, false, false);
        }
        z zVar = (z) this.B.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 1L;
        }
        C();
    }
}
