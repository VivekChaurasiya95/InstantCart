package in.swiggy.android.commonapp.databinding;

import android.graphics.Rect;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.feature.home.stackedwidget.DineoutSlidingSelectorLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j7 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.mxn.feature.stackedwidget.tabs.r A;
    public long B;
    public final View w;
    public final View x;
    public final SwiggyCommonRecyclerView y;
    public final DineoutSlidingSelectorLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.dineout_selector_track, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, C);
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[2];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[1];
        DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout = (DineoutSlidingSelectorLayout) objArrX[0];
        this.w = view2;
        this.x = view3;
        this.y = swiggyCommonRecyclerView;
        this.z = dineoutSlidingSelectorLayout;
        this.B = -1L;
        view3.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        dineoutSlidingSelectorLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.mxn.feature.stackedwidget.tabs.r) obj;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:41:0x010e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        List<Float> list;
        int i2;
        int i3;
        int iIntValue;
        int iIntValue2;
        in.swiggy.android.listingkit.f fVar;
        int iIntValue3;
        int iIntValue4;
        int i4;
        Rect rect;
        List<Float> list2;
        int iIntValue5;
        ArrayList arrayList;
        int i5;
        int i6;
        int i7;
        int iIntValue6;
        int i8;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.tabs.r rVar = this.A;
        long j4 = 16 & j2;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59452d.getF87262a() : null;
        long j5 = 24;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0 || rVar == null) {
                i7 = 0;
                list = null;
                iIntValue6 = 0;
                iIntValue2 = 0;
                fVar = null;
                iIntValue3 = 0;
                iIntValue = 0;
                iIntValue4 = 0;
                rect = null;
                list2 = null;
                iIntValue5 = 0;
                arrayList = null;
            } else {
                iIntValue3 = ((Number) rVar.N.getF87262a()).intValue();
                list2 = (List) rVar.p0.getF87262a();
                iIntValue5 = ((Number) rVar.W.getF87262a()).intValue();
                arrayList = rVar.P;
                iIntValue6 = ((Number) rVar.L.getF87262a()).intValue();
                iIntValue2 = ((Number) rVar.Z.getF87262a()).intValue();
                fVar = rVar.e1;
                iIntValue4 = ((Number) rVar.c0.getF87262a()).intValue();
                rect = (Rect) rVar.A0.getF87262a();
                iIntValue = ((Number) rVar.X.getF87262a()).intValue();
                i7 = rVar.C0;
                list = (List) rVar.Y.getF87262a();
            }
            if ((j2 & 27) != j3) {
                i2 = i7;
                if (rVar != null) {
                    ObservableInt observableInt4 = rVar.g1;
                    observableInt3 = rVar.p1;
                    observableInt2 = observableInt4;
                } else {
                    observableInt2 = null;
                    observableInt3 = null;
                }
                i8 = iIntValue6;
                R(0, observableInt2);
                R(1, observableInt3);
                i5 = observableInt2 != null ? observableInt2.b : 0;
                int i9 = observableInt3 != null ? observableInt3.b : 0;
                if ((j2 & 28) == j3) {
                    i6 = 0;
                } else {
                    if (rVar != null) {
                        observableInt = rVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
                i4 = i9;
                i3 = i8;
            } else {
                i2 = i7;
                list = list;
                i8 = iIntValue6;
                i5 = 0;
            }
            if ((j2 & 28) == j3) {
                i6 = 0;
            } else {
                if (rVar != null) {
                    observableInt = rVar.O;
                } else {
                    observableInt = null;
                }
                R(2, observableInt);
                if (observableInt != null) {
                    i6 = observableInt.b;
                } else {
                    i6 = 0;
                }
            }
            i4 = i9;
            i3 = i8;
        } else {
            j2 = j2;
            j3 = 0;
            j5 = 24;
            list = null;
            i2 = 0;
            i3 = 0;
            iIntValue = 0;
            iIntValue2 = 0;
            fVar = null;
            iIntValue3 = 0;
            iIntValue4 = 0;
            i4 = 0;
            rect = null;
            list2 = null;
            iIntValue5 = 0;
            arrayList = null;
            i5 = 0;
            i6 = 0;
        }
        if ((j2 & j5) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.x, iIntValue4);
            in.swiggy.android.network.interceptors.v.F(this.y, i2);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.y, fVar);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, arrayList);
            this.z.setDineoutIndicatorColor(iIntValue2);
            this.z.setDineoutIndicatorCornerRadii(list2);
            this.z.setDineoutIndicatorHeight(iIntValue4);
            this.z.setDineoutIndicatorPadding(rect);
            this.z.setDineoutTabSpacing(iIntValue3);
            this.z.setDineoutTabWidth(i3);
            this.z.setDineoutTrackColor(iIntValue5);
            this.z.setDineoutTrackCornerRadii(list);
            this.z.setDineoutTrackHeight(iIntValue);
        }
        if (j4 != 0) {
            in.swiggy.android.g.a(this.y);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 27) != j3) {
            in.swiggy.android.mxn.bindingadapters.w.x(this.y, i5, i4);
        }
        if ((j2 & 28) != j3) {
            this.z.setDineoutSelectedIndex(i6);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 16L;
        }
        C();
    }
}
