package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class k1 extends androidx.databinding.z {
    public final LinearLayout A;
    public long B;
    public final FrameLayout w;
    public final RecyclerView x;
    public final DlsTextView y;
    public in.swiggy.android.smart_filters.localsearch.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = frameLayout;
        this.x = recyclerView;
        this.y = dlsTextView;
        this.B = -1L;
        frameLayout.setTag(null);
        recyclerView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.A = linearLayout;
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.smart_filters.localsearch.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.smart_filters.localsearch.c cVar) {
        this.z = cVar;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        boolean z;
        ObservableArrayList observableArrayList;
        boolean z2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.smart_filters.localsearch.c cVar = this.z;
        boolean z3 = false;
        i = 0;
        int i3 = 0;
        if ((63 & j2) != 0) {
            if ((j2 & 53) != 0) {
                if (cVar != null) {
                    observableBoolean = cVar.f64489h;
                    observableArrayList = cVar.f64488g;
                } else {
                    observableArrayList = null;
                    observableBoolean = null;
                }
                R(0, observableBoolean);
                T(2, observableArrayList);
                z2 = observableBoolean != null ? observableBoolean.b : false;
            } else {
                j3 = 0;
                z2 = false;
                observableArrayList = null;
            }
            if ((j2 & 50) == j3) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = cVar != null ? cVar.f64490i : null;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 56) != j3) {
                ObservableInt observableInt = cVar != null ? cVar.f64493l : null;
                j4 = 56;
                R(3, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            } else {
                j4 = 56;
            }
            i2 = i3;
            z3 = z2;
        } else {
            j3 = 0;
            j4 = 56;
            i2 = 0;
            z = false;
            observableArrayList = null;
        }
        long j5 = 32 & j2;
        HashMap map = j5 != j3 ? (HashMap) in.swiggy.android.commonapp.a.f31307k.getF87262a() : null;
        if ((53 & j2) != j3) {
            com.payu.otpparser.d.Z(this.w, z3, observableArrayList);
        }
        if (j5 != j3) {
            com.facebook.appevents.c.n0(this.x, true);
            in.swiggy.android.mvvm.bindingadapters.b.t0(this.x, map);
            RecyclerView recyclerView = this.x;
            androidx.transition.o.J(recyclerView, null, Float.valueOf(recyclerView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_6dp)));
        }
        if ((52 & j2) != j3) {
            kotlin.jvm.internal.m.b0(this.x, observableArrayList);
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.j0(this.A, i2);
        }
        if ((j2 & 50) != j3) {
            com.facebook.appevents.c.z0(this.y, z);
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
            this.B = 32L;
        }
        C();
    }
}
