package in.swiggy.android.searchpagecommons.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.searchpagecommons.h;
import in.swiggy.android.view.SwiggyRecyclerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends z {
    public final SwiggyRecyclerView w;
    public final ConstraintLayout x;
    public in.swiggy.android.searchpagecommons.filterpopup.e y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = swiggyRecyclerView;
        this.x = constraintLayout;
        this.z = -1L;
        swiggyRecyclerView.setTag(null);
        constraintLayout.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.searchpagecommons.filterpopup.e) obj);
        return true;
    }

    public final void Z(in.swiggy.android.searchpagecommons.filterpopup.e eVar) {
        this.y = eVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableArrayList observableArrayList;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.searchpagecommons.filterpopup.e eVar = this.y;
        long j3 = 7 & j2;
        if (j3 != 0) {
            observableArrayList = eVar != null ? eVar.f63838f : null;
            T(0, observableArrayList);
        } else {
            observableArrayList = null;
        }
        long j4 = j2 & 4;
        HashMap map = j4 != 0 ? (HashMap) h.f63849a.getF87262a() : null;
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, observableArrayList);
        }
        if (j4 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, null, true, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
