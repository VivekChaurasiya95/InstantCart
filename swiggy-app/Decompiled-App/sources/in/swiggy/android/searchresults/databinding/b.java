package in.swiggy.android.searchresults.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.searchresults.j;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final ConstraintLayout x;
    public final SwiggyCommonRecyclerView y;
    public in.swiggy.android.searchresults.instamartoos.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(j.header_container, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        this.w = dlsTextView;
        this.x = constraintLayout;
        this.y = swiggyCommonRecyclerView;
        this.A = -1L;
        dlsTextView.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.searchresults.instamartoos.a) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ArrayList arrayList;
        HashMap mapA;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.searchresults.instamartoos.a aVar = this.z;
        long j3 = 7 & j2;
        String str = null;
        if (j3 != 0) {
            ObservableField observableField = aVar != null ? aVar.f64065l : null;
            R(0, observableField);
            String str2 = observableField != null ? (String) observableField.e() : null;
            if ((j2 & 6) != 0) {
                if (aVar != null) {
                    arrayList = aVar.f64066m;
                    jVar = aVar.f64060g;
                    if (jVar == null) {
                        Intrinsics.l("gridWidgetViewProviderV2");
                        throw null;
                    }
                } else {
                    jVar = null;
                    arrayList = null;
                }
                mapA = jVar != null ? jVar.a() : null;
            } else {
                arrayList = null;
                mapA = null;
            }
            str = str2;
        } else {
            arrayList = null;
            mapA = null;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, arrayList);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, mapA, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 4) != 0) {
            this.y.setOverScrollMode(2);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.y, true);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 4L;
        }
        C();
    }
}
