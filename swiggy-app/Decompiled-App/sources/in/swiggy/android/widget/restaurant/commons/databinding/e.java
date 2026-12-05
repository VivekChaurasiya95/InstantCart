package in.swiggy.android.widget.restaurant.commons.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends z {
    public final DlsTextView w;
    public final AppCompatImageView x;
    public in.swiggy.android.widget.restaurant.commons.k y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.z = -1L;
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.y = kVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        Drawable drawable;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || kVar == null) {
            str = null;
            drawable = null;
        } else {
            str = kVar.o;
            drawable = (Drawable) kVar.C.getF87262a();
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            com.facebook.appevents.c.v0(this.x, drawable);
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
            this.z = 2L;
        }
        C();
    }
}
