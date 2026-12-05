package in.swiggy.android.menu.databinding;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.menu.header.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends androidx.databinding.z {
    public long A;
    public final ImageView w;
    public final DlsTextView x;
    public final LinearLayout y;
    public in.swiggy.android.menu.header.l0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        ImageView imageView = (ImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = linearLayout;
        this.A = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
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
        Z((in.swiggy.android.menu.header.l0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.l0 l0Var) {
        this.z = l0Var;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        TextColor textColor;
        String str;
        GradientDrawable gradientDrawable;
        String str2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.menu.header.l0 l0Var = this.z;
        long j3 = 7 & j2;
        String str3 = null;
        if (j3 != 0) {
            o0 o0VarX3 = l0Var != null ? l0Var.X3() : null;
            if ((j2 & 6) == 0 || o0VarX3 == null) {
                str = null;
                gradientDrawable = null;
                str2 = null;
            } else {
                str = o0VarX3.f55962h;
                gradientDrawable = (GradientDrawable) o0VarX3.f55965k.getF87262a();
                str2 = (String) o0VarX3.f55964j.getF87262a();
            }
            ObservableField observableField = o0VarX3 != null ? o0VarX3.n : null;
            R(0, observableField);
            textColor = observableField != null ? (TextColor) observableField.e() : null;
            str3 = str2;
        } else {
            textColor = null;
            str = null;
            gradientDrawable = null;
        }
        if ((j2 & 6) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.w, str3, BucketKey$BucketKeyValue.PASSIVE);
            com.bumptech.glide.d.y0(this.x, str);
            this.y.setBackground(gradientDrawable);
        }
        if (j3 != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.x, textColor);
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
