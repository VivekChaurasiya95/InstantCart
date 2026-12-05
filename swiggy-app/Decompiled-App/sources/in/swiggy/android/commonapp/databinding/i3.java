package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import in.swiggy.dls.componentkit.tabs.TabsComponent;

/* JADX INFO: loaded from: classes4.dex */
public final class i3 extends androidx.databinding.z {
    public final TabsComponent w;
    public in.swiggy.android.feature.collection.n0 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        TabsComponent tabsComponent = (TabsComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = tabsComponent;
        this.y = -1L;
        tabsComponent.setTag(null);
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
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.collection.n0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.collection.n0 n0Var) {
        this.x = n0Var;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.collection.n0 n0Var = this.x;
        long j3 = j2 & 7;
        boolean z = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = n0Var != null ? n0Var.t : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z = observableBoolean.b;
            }
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 4L;
        }
        C();
    }
}
