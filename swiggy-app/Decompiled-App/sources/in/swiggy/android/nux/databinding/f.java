package in.swiggy.android.nux.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends androidx.databinding.z {
    public String A;
    public Function0 B;
    public boolean C;
    public long D;
    public final LinearLayout w;
    public final ImageView x;
    public final DlsTextView y;
    public Drawable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = linearLayout;
        this.x = imageView;
        this.y = dlsTextView;
        this.D = -1L;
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
            c0((Drawable) obj);
            return true;
        }
        if (30 == i2) {
            Z((Function0) obj);
            return true;
        }
        if (199 == i2) {
            d0((String) obj);
            return true;
        }
        if (52 != i2) {
            return false;
        }
        a0(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(Function0 function0) {
        this.B = function0;
        synchronized (this) {
            this.D |= 2;
        }
        c(30);
        C();
    }

    public final void a0(boolean z) {
        this.C = z;
        synchronized (this) {
            this.D |= 8;
        }
        c(52);
        C();
    }

    public final void c0(Drawable drawable) {
        this.z = drawable;
        synchronized (this) {
            this.D |= 1;
        }
        c(90);
        C();
    }

    public final void d0(String str) {
        this.A = str;
        synchronized (this) {
            this.D |= 4;
        }
        c(199);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float f2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        Drawable drawable = this.z;
        Function0 function0 = this.B;
        String str = this.A;
        boolean z = this.C;
        long j3 = j2 & 24;
        if (j3 != 0) {
            if (j3 != 0) {
                j2 |= z ? 64L : 32L;
            }
            f2 = z ? 1.0f : 0.4f;
        } else {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((18 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if ((24 & j2) != 0) {
            this.w.setAlpha(f2);
            this.w.setClickable(z);
        }
        if ((17 & j2) != 0) {
            this.x.setImageDrawable(drawable);
        }
        if ((j2 & 20) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 16L;
        }
        C();
    }
}
