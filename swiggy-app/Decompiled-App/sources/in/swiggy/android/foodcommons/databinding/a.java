package in.swiggy.android.foodcommons.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public long A;
    public final ImageView w;
    public final DlsTextView x;
    public in.swiggy.android.discovery.backToTop.c y;
    public final LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = dlsTextView;
        this.A = -1L;
        imageView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.z = linearLayout;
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
                this.A |= 1;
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
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.backToTop.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.backToTop.c cVar) {
        this.y = cVar;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Drawable drawable;
        String str;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.discovery.backToTop.c cVar = this.y;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = cVar != null ? cVar.f41649g : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 14) != 0) {
                if (cVar != null) {
                    observableField = cVar.f41648f;
                    drawable = cVar.f41653k;
                } else {
                    drawable = null;
                    observableField = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                }
            } else {
                drawable = null;
            }
        } else {
            drawable = null;
            str = null;
        }
        if ((14 & j2) != 0) {
            l.J(this.w, str2, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((8 & j2) != 0) {
            LinearLayout linearLayout = this.z;
            Haptic haptic = Haptic.Weak;
            linearLayout.getClass();
            haptic.getClass();
            linearLayout.setOnTouchListener(new in.swiggy.android.foodcommons.adapters.a(haptic, 0));
        }
        if ((j2 & 13) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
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
