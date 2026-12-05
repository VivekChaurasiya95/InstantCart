package in.swiggy.android.foodcommons.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.landing.viewmodel.m;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public long A;
    public final ImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public m z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.A = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i3 != 45) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((m) obj);
        return true;
    }

    public final void Z(m mVar) {
        R(0, mVar);
        this.z = mVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        String str2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        m mVar = this.z;
        String str3 = null;
        if ((15 & j2) != 0) {
            str2 = ((j2 & 11) == 0 || mVar == null) ? null : mVar.f68432g;
            String str4 = ((j2 & 9) == 0 || mVar == null) ? null : (String) mVar.u.getF87262a();
            if ((j2 & 13) != 0 && mVar != null) {
                str3 = mVar.f68433h;
            }
            str = str3;
            str3 = str4;
        } else {
            str = null;
            str2 = null;
        }
        if ((9 & j2) != 0) {
            l.K(this.w, str3, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((13 & j2) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 11) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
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
            this.A = 8L;
        }
        C();
    }
}
