package in.swiggy.android.web.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.mxn.grid.nativemxn.m;
import in.swiggy.android.web.e;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends z {
    public static final SparseIntArray B;
    public long A;
    public final View w;
    public final View x;
    public in.swiggy.android.web.intentChooser.d y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(e.top_divider, 2);
        sparseIntArray.put(e.bottom_divider, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[2];
        this.w = view2;
        this.x = view3;
        this.A = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.z = recyclerView;
        recyclerView.setTag(null);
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
        Z((in.swiggy.android.web.intentChooser.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.web.intentChooser.d dVar) {
        this.y = dVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableArrayList observableArrayList;
        HashMap map;
        in.swiggy.android.commonsui.view.decorations.a aVar;
        m mVar;
        GridLayoutManager gridLayoutManager;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.web.intentChooser.d dVar = this.y;
        long j3 = 7 & j2;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || dVar == null) {
                map = null;
                aVar = null;
                mVar = null;
            } else {
                map = (HashMap) dVar.f68569h.getF87262a();
                aVar = dVar.f68570i;
                mVar = dVar.f68571j;
            }
            observableArrayList = dVar != null ? dVar.f68568g : null;
            T(0, observableArrayList);
        } else {
            observableArrayList = null;
            map = null;
            aVar = null;
            mVar = null;
        }
        if ((j2 & 6) != 0) {
            kotlin.jvm.internal.m.a0(this.z, mVar);
            in.swiggy.android.commonsui.bindingadapters.g.v0(this.z, aVar);
            RecyclerView recyclerView = this.z;
            recyclerView.getClass();
            if (recyclerView.getAdapter() == null || recyclerView.getLayoutManager() == null || !(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                Object tag = recyclerView.getTag(-201);
                Collection collection = tag instanceof Collection ? (Collection) tag : null;
                Object tag2 = recyclerView.getTag(-202);
                in.swiggy.android.mvvm.recyclerview.adapter.d dVar2 = tag2 instanceof in.swiggy.android.mvvm.recyclerview.adapter.d ? (in.swiggy.android.mvvm.recyclerview.adapter.d) tag2 : null;
                in.swiggy.android.mvvm.recyclerview.adapter.c cVar = new in.swiggy.android.mvvm.recyclerview.adapter.c(map, collection);
                if (dVar2 != null) {
                    cVar.f57897h = dVar2;
                }
                recyclerView.setAdapter(cVar);
            } else {
                GridLayoutManager gridLayoutManager2 = (GridLayoutManager) recyclerView.getLayoutManager();
                if ((gridLayoutManager2 == null || gridLayoutManager2.F != 3) && (gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager()) != null) {
                    gridLayoutManager.H1(3);
                }
            }
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.b0(this.z, observableArrayList);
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
