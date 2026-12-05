package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public final class f implements androidx.constraintlayout.core.widgets.analyzer.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f9458a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f9464h;

    public f(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f9464h = constraintLayout;
        this.f9458a = constraintLayout2;
    }

    public static boolean c(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i4 == size;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.c
    public final void a() {
        ConstraintLayout constraintLayout = this.f9458a;
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            constraintLayout.getChildAt(i2);
        }
        int size = constraintLayout.mConstraintHelpers.size();
        if (size > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                ((b) constraintLayout.mConstraintHelpers.get(i3)).getClass();
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.c
    public final void b(androidx.constraintlayout.core.widgets.e eVar, androidx.constraintlayout.core.widgets.analyzer.b bVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        boolean z;
        int measuredWidth;
        int baseline;
        int i2;
        int childMeasureSpec;
        if (eVar == null) {
            return;
        }
        androidx.constraintlayout.core.widgets.c cVar = eVar.L;
        androidx.constraintlayout.core.widgets.c cVar2 = eVar.J;
        if (eVar.i0 == 8) {
            bVar.f9103e = 0;
            bVar.f9104f = 0;
            bVar.f9105g = 0;
            return;
        }
        if (eVar.V == null) {
            return;
        }
        ConstraintLayout constraintLayout = this.f9464h;
        ConstraintLayout.access$000(constraintLayout);
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f9100a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = bVar.b;
        int i3 = bVar.f9101c;
        int i4 = bVar.f9102d;
        int i5 = this.b + this.f9459c;
        int i6 = this.f9460d;
        View view = (View) eVar.h0;
        int[] iArr = c.f9444a;
        int i7 = iArr[constraintWidget$DimensionBehaviour.ordinal()];
        if (i7 != 1) {
            if (i7 == 2) {
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f9462f, i6, -2);
            } else if (i7 == 3) {
                int i8 = this.f9462f;
                int i9 = cVar2 != null ? cVar2.f9169g : 0;
                if (cVar != null) {
                    i9 += cVar.f9169g;
                }
                childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, i6 + i9, -1);
            } else if (i7 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f9462f, i6, -2);
                boolean z2 = eVar.s == 1;
                int i10 = bVar.f9108j;
                if (i10 == 1 || i10 == 2) {
                    boolean z3 = view.getMeasuredHeight() == eVar.m();
                    if (bVar.f9108j == 2 || !z2 || ((z2 && z3) || eVar.C())) {
                        childMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.s(), 1073741824);
                    }
                }
            }
            iMakeMeasureSpec = childMeasureSpec;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        int i11 = iArr[constraintWidget$DimensionBehaviour2.ordinal()];
        if (i11 == 1) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (i11 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f9463g, i5, -2);
        } else if (i11 == 3) {
            int i12 = this.f9463g;
            int i13 = cVar2 != null ? eVar.K.f9169g : 0;
            if (cVar != null) {
                i13 += eVar.M.f9169g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i5 + i13, -1);
        } else if (i11 != 4) {
            iMakeMeasureSpec2 = 0;
        } else {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f9463g, i5, -2);
            boolean z4 = eVar.t == 1;
            int i14 = bVar.f9108j;
            if (i14 == 1 || i14 == 2) {
                boolean z5 = view.getMeasuredWidth() == eVar.s();
                if (bVar.f9108j == 2 || !z4 || ((z4 && z5) || eVar.D())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.m(), 1073741824);
                }
            }
        }
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) eVar.V;
        if (fVar != null && androidx.constraintlayout.core.widgets.l.b(constraintLayout.mOptimizationLevel, 256) && view.getMeasuredWidth() == eVar.s() && view.getMeasuredWidth() < fVar.s() && view.getMeasuredHeight() == eVar.m() && view.getMeasuredHeight() < fVar.m() && view.getBaseline() == eVar.c0 && !eVar.B() && c(eVar.H, iMakeMeasureSpec, eVar.s()) && c(eVar.I, iMakeMeasureSpec2, eVar.m())) {
            bVar.f9103e = eVar.s();
            bVar.f9104f = eVar.m();
            bVar.f9105g = eVar.c0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z6 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3;
        boolean z7 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
        boolean z8 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z9 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z10 = z6 && eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z11 = z7 && eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (view == null) {
            return;
        }
        e eVar2 = (e) view.getLayoutParams();
        int i15 = bVar.f9108j;
        if (i15 != 1 && i15 != 2 && z6 && eVar.s == 0 && z7 && eVar.t == 0) {
            measuredWidth = 0;
            z = false;
            baseline = 0;
            i2 = -1;
            iMax = 0;
        } else {
            if ((view instanceof y) && (eVar instanceof androidx.constraintlayout.core.widgets.n)) {
                ((y) view).n((androidx.constraintlayout.core.widgets.n) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            eVar.H = iMakeMeasureSpec;
            eVar.I = iMakeMeasureSpec2;
            eVar.f9178g = false;
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i16 = eVar.v;
            int iMax2 = i16 > 0 ? Math.max(i16, measuredWidth2) : measuredWidth2;
            int i17 = eVar.w;
            if (i17 > 0) {
                iMax2 = Math.min(i17, iMax2);
            }
            int i18 = eVar.y;
            iMax = i18 > 0 ? Math.max(i18, measuredHeight) : measuredHeight;
            int i19 = eVar.z;
            if (i19 > 0) {
                iMax = Math.min(i19, iMax);
            }
            int i20 = iMakeMeasureSpec2;
            if (!androidx.constraintlayout.core.widgets.l.b(constraintLayout.mOptimizationLevel, 1)) {
                if (z10 && z8) {
                    iMax2 = (int) ((iMax * eVar.Y) + 0.5f);
                } else if (z11 && z9) {
                    iMax = (int) ((iMax2 / eVar.Y) + 0.5f);
                }
            }
            if (measuredWidth2 == iMax2 && measuredHeight == iMax) {
                baseline = baseline2;
                measuredWidth = iMax2;
                z = false;
            } else {
                if (measuredWidth2 != iMax2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax ? View.MeasureSpec.makeMeasureSpec(iMax, 1073741824) : i20;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                eVar.H = iMakeMeasureSpec;
                eVar.I = iMakeMeasureSpec3;
                z = false;
                eVar.f9178g = false;
                measuredWidth = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredHeight2;
            }
            i2 = -1;
        }
        boolean z12 = baseline != i2 ? true : z;
        bVar.f9107i = (measuredWidth == bVar.f9101c && iMax == bVar.f9102d) ? z : true;
        if (eVar2.c0) {
            z12 = true;
        }
        if (z12 && baseline != -1 && eVar.c0 != baseline) {
            bVar.f9107i = true;
        }
        bVar.f9103e = measuredWidth;
        bVar.f9104f = iMax;
        bVar.f9106h = z12;
        bVar.f9105g = baseline;
        ConstraintLayout.access$000(constraintLayout);
    }
}
