package in.swiggy.android.imOverlay.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.transition.o;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public final AppCompatImageView w;
    public final DlsTextView x;
    public in.swiggy.android.imOverlay.multivariant.viewmodel.h y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.z = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        appCompatImageView.setTag(null);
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
        Z((in.swiggy.android.imOverlay.multivariant.viewmodel.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imOverlay.multivariant.viewmodel.h hVar) {
        this.y = hVar;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.imOverlay.multivariant.viewmodel.h hVar2 = this.y;
        boolean z = false;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) != 0) {
                ObservableField observableField = hVar2 != null ? hVar2.f52617g : null;
                R(0, observableField);
                str = observableField != null ? (String) observableField.e() : null;
                z = !(str != null ? str.isEmpty() : false);
            } else {
                str = null;
            }
            if ((j2 & 14) == 0) {
                hVar = null;
                gVar = null;
            } else {
                ObservableField observableField2 = hVar2 != null ? hVar2.f52616f : null;
                R(1, observableField2);
                in.swiggy.android.dls.imageloading.e eVar = observableField2 != null ? (in.swiggy.android.dls.imageloading.e) observableField2.e() : null;
                if (eVar != null) {
                    in.swiggy.android.dls.imageloading.h hVar3 = eVar.b;
                    gVar = eVar.f45174c;
                    str2 = eVar.f45173a;
                    hVar = hVar3;
                } else {
                    hVar = null;
                    gVar = null;
                }
            }
        } else {
            hVar = null;
            str = null;
            gVar = null;
        }
        if ((14 & j2) != 0) {
            o.B(this.w, str2, hVar, gVar);
        }
        if ((j2 & 13) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            com.facebook.appevents.c.z0(this.x, z);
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
