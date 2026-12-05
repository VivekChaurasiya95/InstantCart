package in.swiggy.android.web.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.mxn.grid.nativemxn.m;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public long A;
    public in.swiggy.android.web.intentChooser.c w;
    public final RecyclerView x;
    public final FrameLayout y;
    public in.swiggy.android.splash_revamped.databinding.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        this.A = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.x = recyclerView;
        recyclerView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        this.y = frameLayout;
        frameLayout.setTag(null);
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
        Z((in.swiggy.android.web.intentChooser.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.web.intentChooser.c cVar) {
        this.w = cVar;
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
        in.swiggy.android.splash_revamped.databinding.c cVar;
        HashMap map;
        m mVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.web.intentChooser.c cVar2 = this.w;
        long j3 = 7 & j2;
        m mVar2 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || cVar2 == null) {
                cVar = null;
                map = null;
                mVar = null;
            } else {
                cVar = this.z;
                if (cVar == null) {
                    cVar = new in.swiggy.android.splash_revamped.databinding.c(11);
                    this.z = cVar;
                }
                cVar.b = cVar2;
                map = (HashMap) cVar2.f68561e.getF87262a();
                mVar = cVar2.f68562f;
            }
            ObservableArrayList observableArrayList2 = cVar2 != null ? cVar2.f68560d : null;
            T(0, observableArrayList2);
            observableArrayList = observableArrayList2;
            mVar2 = mVar;
        } else {
            observableArrayList = null;
            cVar = null;
            map = null;
        }
        if ((j2 & 6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.x, mVar2);
            in.swiggy.android.mvvm.bindingadapters.b.w0(this.x, map, 3);
            com.facebook.appevents.c.o0(this.y, cVar);
        }
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, observableArrayList);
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
