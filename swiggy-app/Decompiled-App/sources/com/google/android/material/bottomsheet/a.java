package com.google.android.material.bottomsheet;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends in.swiggy.android.commons.utils.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f21951d;

    public a(BottomSheetBehavior bottomSheetBehavior) {
        this.f21951d = bottomSheetBehavior;
    }

    @Override // in.swiggy.android.commons.utils.c
    public final int C() {
        BottomSheetBehavior bottomSheetBehavior = this.f21951d;
        return bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A;
    }

    @Override // in.swiggy.android.commons.utils.c
    public final void O(int i2) {
        if (i2 == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.f21951d;
            if (bottomSheetBehavior.E) {
                bottomSheetBehavior.M(1);
            }
        }
    }

    @Override // in.swiggy.android.commons.utils.c
    public final void P(View view, int i2, int i3) {
        this.f21951d.w(i3);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // in.swiggy.android.commons.utils.c
    public final void Q(View view, float f2, float f3) {
        int iZ;
        int i2 = 6;
        BottomSheetBehavior bottomSheetBehavior = this.f21951d;
        if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (bottomSheetBehavior.b) {
                iZ = bottomSheetBehavior.x;
            } else {
                int top = view.getTop();
                int i3 = bottomSheetBehavior.y;
                if (top > i3) {
                    iZ = i3;
                } else {
                    iZ = bottomSheetBehavior.z();
                }
            }
            i2 = 3;
        } else if (bottomSheetBehavior.C && bottomSheetBehavior.P(view, f3)) {
            if (Math.abs(f2) >= Math.abs(f3) || f3 <= 500.0f) {
                if (view.getTop() > (bottomSheetBehavior.z() + bottomSheetBehavior.M) / 2) {
                    iZ = bottomSheetBehavior.M;
                    i2 = 5;
                } else {
                    if (bottomSheetBehavior.b) {
                        iZ = bottomSheetBehavior.x;
                    } else if (Math.abs(view.getTop() - bottomSheetBehavior.z()) < Math.abs(view.getTop() - bottomSheetBehavior.y)) {
                        iZ = bottomSheetBehavior.z();
                    } else {
                        iZ = bottomSheetBehavior.y;
                    }
                    i2 = 3;
                }
            } else {
                iZ = bottomSheetBehavior.M;
                i2 = 5;
            }
        } else if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Math.abs(f2) > Math.abs(f3)) {
            int top2 = view.getTop();
            if (!bottomSheetBehavior.b) {
                int i4 = bottomSheetBehavior.y;
                if (top2 < i4) {
                    if (top2 < Math.abs(top2 - bottomSheetBehavior.A)) {
                        iZ = bottomSheetBehavior.z();
                        i2 = 3;
                    } else {
                        iZ = bottomSheetBehavior.y;
                    }
                } else if (Math.abs(top2 - i4) < Math.abs(top2 - bottomSheetBehavior.A)) {
                    iZ = bottomSheetBehavior.y;
                } else {
                    iZ = bottomSheetBehavior.A;
                    i2 = 4;
                }
            } else if (Math.abs(top2 - bottomSheetBehavior.x) < Math.abs(top2 - bottomSheetBehavior.A)) {
                iZ = bottomSheetBehavior.x;
                i2 = 3;
            } else {
                iZ = bottomSheetBehavior.A;
                i2 = 4;
            }
        } else {
            if (bottomSheetBehavior.b) {
                iZ = bottomSheetBehavior.A;
            } else {
                int top3 = view.getTop();
                if (Math.abs(top3 - bottomSheetBehavior.y) < Math.abs(top3 - bottomSheetBehavior.A)) {
                    iZ = bottomSheetBehavior.y;
                } else {
                    iZ = bottomSheetBehavior.A;
                }
            }
            i2 = 4;
        }
        bottomSheetBehavior.Q(i2, iZ, view, true);
    }

    @Override // in.swiggy.android.commons.utils.c
    public final boolean c0(View view, int i2) {
        BottomSheetBehavior bottomSheetBehavior = this.f21951d;
        int i3 = bottomSheetBehavior.F;
        if (i3 == 1 || bottomSheetBehavior.T) {
            return false;
        }
        if (i3 == 3 && bottomSheetBehavior.R == i2) {
            WeakReference weakReference = bottomSheetBehavior.O;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        WeakReference weakReference2 = bottomSheetBehavior.N;
        return weakReference2 != null && weakReference2.get() == view;
    }

    @Override // in.swiggy.android.commons.utils.c
    public final int r(View view, int i2) {
        return view.getLeft();
    }

    @Override // in.swiggy.android.commons.utils.c
    public final int s(View view, int i2) {
        BottomSheetBehavior bottomSheetBehavior = this.f21951d;
        return u.t(i2, bottomSheetBehavior.z(), bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A);
    }
}
