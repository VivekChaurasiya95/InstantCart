package in.swiggy.android.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends androidx.databinding.z {
    public String A;
    public Function0 B;
    public boolean C;
    public String D;
    public String E;
    public boolean F;
    public long G;
    public final LinearLayout w;
    public final ImageView x;
    public final DlsTextView y;
    public Drawable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = linearLayout;
        this.x = imageView;
        this.y = dlsTextView;
        this.G = -1L;
        linearLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (90 == i2) {
            this.z = (Drawable) obj;
            synchronized (this) {
                this.G |= 1;
            }
            c(90);
            C();
            return true;
        }
        if (1 == i2) {
            this.E = (String) obj;
            synchronized (this) {
                this.G |= 2;
            }
            c(1);
            C();
            return true;
        }
        if (30 == i2) {
            this.B = (Function0) obj;
            synchronized (this) {
                this.G |= 4;
            }
            c(30);
            C();
            return true;
        }
        if (33 == i2) {
            this.D = (String) obj;
            synchronized (this) {
                this.G |= 8;
            }
            c(33);
            C();
            return true;
        }
        if (2 == i2) {
            this.F = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.G |= 16;
            }
            c(2);
            C();
            return true;
        }
        if (199 == i2) {
            this.A = (String) obj;
            synchronized (this) {
                this.G |= 32;
            }
            c(199);
            C();
            return true;
        }
        if (52 != i2) {
            return false;
        }
        this.C = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.G |= 64;
        }
        c(52);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float f2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        Drawable drawable = this.z;
        String str = this.E;
        Function0 function0 = this.B;
        String str2 = this.D;
        boolean z = this.F;
        String str3 = this.A;
        boolean z2 = this.C;
        long j3 = j2 & 192;
        if (j3 != 0) {
            if (j3 != 0) {
                j2 |= z2 ? 512L : 256L;
            }
            f2 = z2 ? 1.0f : 0.4f;
        } else {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((132 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if ((192 & j2) != 0) {
            this.w.setAlpha(f2);
            this.w.setClickable(z2);
        }
        if ((136 & j2) != 0 && androidx.databinding.z.p >= 4) {
            this.w.setContentDescription(str2);
        }
        if ((146 & j2) != 0) {
            LinearLayout linearLayout = this.w;
            com.facebook.appevents.c.W(linearLayout, str, linearLayout.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, Boolean.valueOf(z), null);
        }
        if ((129 & j2) != 0) {
            this.x.setImageDrawable(drawable);
        }
        if ((j2 & 160) != 0) {
            com.bumptech.glide.d.y0(this.y, str3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 128L;
        }
        C();
    }
}
