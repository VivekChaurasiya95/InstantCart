package in.swiggy.android.food.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dish.databinding.w0;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z implements in.swiggy.android.food.generated.callback.a {
    public static final androidx.work.impl.model.z C;
    public final w0 A;
    public long B;
    public final View w;
    public final d x;
    public in.swiggy.android.smart_filters.localsearch.c y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        C = zVar;
        zVar.Q(0, new String[]{"food_filter_suggestions_container"}, new int[]{2}, new int[]{in.swiggy.android.food.e.food_filter_suggestions_container});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, C, null);
        View view2 = (View) objArrX[1];
        d dVar = (d) objArrX[2];
        this.w = view2;
        this.x = dVar;
        this.B = -1L;
        view2.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        K(view);
        this.A = new w0(this, 16);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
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
        this.y = cVar;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.food.generated.callback.a
    public final Unit a() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.smart_filters.localsearch.c cVar = this.y;
        long j3 = 14 & j2;
        if (j3 == 0) {
            z = false;
        } else {
            ObservableBoolean observableBoolean = cVar != null ? cVar.f64489h : null;
            R(1, observableBoolean);
            if (observableBoolean != null) {
                z = observableBoolean.b;
            } else {
                z = false;
            }
        }
        if ((8 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, this.A);
        }
        if ((j2 & 12) != 0) {
            this.x.Z(cVar);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.z, z);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 8L;
        }
        this.x.t();
        C();
    }
}
