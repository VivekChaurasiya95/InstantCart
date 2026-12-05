package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.mxn.grid.helpers.ParallaxGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 extends h0 {
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(Object obj, Context context, int i2) {
        super(context);
        this.q = i2;
        this.r = obj;
    }

    @Override // androidx.recyclerview.widget.h0, androidx.recyclerview.widget.r1
    public void i() {
        switch (this.q) {
            case 4:
                super.i();
                ((ParallaxGridLayoutManager) this.r).A1();
                break;
            default:
                super.i();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.h0, androidx.recyclerview.widget.r1
    public void j(View view, s1 s1Var, org.jose4j.base64url.internal.apache.commons.codec.binary.b bVar) {
        int i2 = this.q;
        DecelerateInterpolator decelerateInterpolator = this.f11462j;
        Object obj = this.r;
        switch (i2) {
            case 0:
                p0 p0Var = (p0) obj;
                int[] iArrC = p0Var.c(p0Var.f11389a.getLayoutManager(), view);
                int i3 = iArrC[0];
                int i4 = iArrC[1];
                int iR = r(Math.max(Math.abs(i3), Math.abs(i4)));
                if (iR > 0) {
                    bVar.b(i3, i4, iR, decelerateInterpolator);
                    return;
                }
                return;
            case 1:
                b2 b2Var = (b2) obj;
                RecyclerView recyclerView = b2Var.f11389a;
                if (recyclerView == null) {
                    return;
                }
                int[] iArrC2 = b2Var.c(recyclerView.getLayoutManager(), view);
                int i5 = iArrC2[0];
                int i6 = iArrC2[1];
                int iR2 = r(Math.max(Math.abs(i5), Math.abs(i6)));
                if (iR2 > 0) {
                    bVar.b(i5, i6, iR2, decelerateInterpolator);
                    return;
                }
                return;
            case 2:
                com.github.rubensousa.gravitysnaphelper.b bVar2 = (com.github.rubensousa.gravitysnaphelper.b) obj;
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = bVar2.f16523m;
                if (swiggyCommonRecyclerView == null || swiggyCommonRecyclerView.getLayoutManager() == null) {
                    return;
                }
                int[] iArrC3 = bVar2.c(bVar2.f16523m.getLayoutManager(), view);
                int i7 = iArrC3[0];
                int i8 = iArrC3[1];
                int iR3 = r(Math.max(Math.abs(i7), Math.abs(i8)));
                if (iR3 > 0) {
                    bVar.b(i7, i8, iR3, decelerateInterpolator);
                    return;
                }
                return;
            case 3:
                view.getClass();
                s1Var.getClass();
                in.swiggy.android.commonsui.utils.h hVar = (in.swiggy.android.commonsui.utils.h) obj;
                RecyclerView recyclerView2 = hVar.f32604e;
                if (recyclerView2 == null) {
                    Intrinsics.l("recyclerView");
                    throw null;
                }
                d1 layoutManager = recyclerView2.getLayoutManager();
                layoutManager.getClass();
                int[] iArrC4 = hVar.c(layoutManager, view);
                int i9 = iArrC4[0];
                int i10 = iArrC4[1];
                int iR4 = r(Math.max(Math.abs(i9), Math.abs(i10)));
                if (iR4 > 0) {
                    bVar.b(i9, i10, iR4, in.swiggy.android.commonsui.utils.h.f32602m);
                    return;
                }
                return;
            default:
                super.j(view, s1Var, bVar);
                return;
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public final float q(DisplayMetrics displayMetrics) {
        int i2;
        switch (this.q) {
            case 0:
                i2 = displayMetrics.densityDpi;
                break;
            case 1:
                i2 = displayMetrics.densityDpi;
                break;
            case 2:
                return ((com.github.rubensousa.gravitysnaphelper.b) this.r).f16518h / displayMetrics.densityDpi;
            case 3:
                displayMetrics.getClass();
                return 50.0f / displayMetrics.densityDpi;
            default:
                displayMetrics.getClass();
                return (25.0f / displayMetrics.densityDpi) * 0.5f;
        }
        return 100.0f / i2;
    }

    @Override // androidx.recyclerview.widget.h0
    public int s(int i2) {
        switch (this.q) {
            case 0:
                return Math.min(100, super.s(i2));
            default:
                return super.s(i2);
        }
    }
}
