package in.swiggy.android.menupage.databinding;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends androidx.databinding.z {
    public final ConstraintLayout w;
    public final ComposeView x;
    public in.swiggy.android.mxn.feature.home.offer.g y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ComposeView composeView = (ComposeView) objArrX[1];
        this.w = constraintLayout;
        this.x = composeView;
        this.z = -1L;
        constraintLayout.setTag(null);
        composeView.setTag(null);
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
                this.z |= 1;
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
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.feature.home.offer.g) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.home.offer.g gVar) {
        this.y = gVar;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        in.swiggy.android.composer.feature.menustuboneoffer.a aVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mxn.feature.home.offer.g gVar = this.y;
        boolean z = false;
        if ((15 & j2) != 0) {
            if ((j2 & 13) != 0) {
                ObservableBoolean observableBoolean = gVar != null ? gVar.f59003g : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            }
            aVar = ((j2 & 12) == 0 || gVar == null) ? null : gVar.f59002f;
            if ((j2 & 14) == 0) {
                str = null;
            } else {
                ObservableField observableField = gVar != null ? gVar.f59004h : null;
                R(1, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
        } else {
            str = null;
            aVar = null;
        }
        if ((14 & j2) != 0 && androidx.databinding.z.p >= 4) {
            this.w.setContentDescription(str);
        }
        if ((j2 & 13) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 12) != 0) {
            in.swiggy.android.widget.clustercard.di.a.E(this.x, aVar, null);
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
            this.z = 8L;
        }
        C();
    }
}
