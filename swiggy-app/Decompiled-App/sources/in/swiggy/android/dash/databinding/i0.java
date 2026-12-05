package in.swiggy.android.dash.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends androidx.databinding.z {
    public String A;
    public String B;
    public Integer C;
    public Integer D;
    public Float E;
    public Integer F;
    public Integer G;
    public final View H;
    public long I;
    public final View w;
    public final View x;
    public final ImageView y;
    public final TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, null);
        View view2 = (View) objArrX[5];
        View view3 = (View) objArrX[4];
        ImageView imageView = (ImageView) objArrX[1];
        TextView textView = (TextView) objArrX[2];
        this.w = view2;
        this.x = view3;
        this.y = imageView;
        this.z = textView;
        this.I = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        View view4 = (View) objArrX[3];
        this.H = view4;
        view4.setTag(null);
        view2.setTag(null);
        view3.setTag(null);
        imageView.setTag(null);
        textView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (86 == i2) {
            Z((String) obj);
            return true;
        }
        if (151 == i2) {
            d0((Float) obj);
            return true;
        }
        if (93 == i2) {
            a0((String) obj);
            return true;
        }
        if (153 == i2) {
            e0((Integer) obj);
            return true;
        }
        if (200 == i2) {
            f0((Integer) obj);
            return true;
        }
        if (201 == i2) {
            i0((Integer) obj);
            return true;
        }
        if (116 != i2) {
            return false;
        }
        c0((Integer) obj);
        return true;
    }

    public final void Z(String str) {
        this.B = str;
        synchronized (this) {
            this.I |= 1;
        }
        c(86);
        C();
    }

    public final void a0(String str) {
        this.A = str;
        synchronized (this) {
            this.I |= 4;
        }
        c(93);
        C();
    }

    public final void c0(Integer num) {
        this.F = num;
        synchronized (this) {
            this.I |= 64;
        }
        c(116);
        C();
    }

    public final void d0(Float f2) {
        this.E = f2;
        synchronized (this) {
            this.I |= 2;
        }
        c(151);
        C();
    }

    public final void e0(Integer num) {
        this.G = num;
        synchronized (this) {
            this.I |= 8;
        }
        c(153);
        C();
    }

    public final void f0(Integer num) {
        this.C = num;
        synchronized (this) {
            this.I |= 16;
        }
        c(200);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        String str = this.B;
        Float f2 = this.E;
        String str2 = this.A;
        Integer num = this.G;
        Integer num2 = this.C;
        Integer num3 = this.D;
        Integer num4 = this.F;
        long j3 = 129 & j2;
        long j4 = 130 & j2;
        float fD = j4 != 0 ? androidx.databinding.z.D(f2) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        long j5 = 132 & j2;
        long j6 = 136 & j2;
        int iF = j6 != 0 ? androidx.databinding.z.F(num) : 0;
        long j7 = j2 & 144;
        int iF2 = j7 != 0 ? androidx.databinding.z.F(num2) : 0;
        long j8 = j2 & 160;
        int iF3 = j8 != 0 ? androidx.databinding.z.F(num3) : 0;
        long j9 = j2 & 192;
        int iF4 = j9 != 0 ? androidx.databinding.z.F(num4) : 0;
        if (j6 != 0) {
            kotlin.jvm.internal.m.d(this.H, iF);
        }
        if ((j2 & 128) != 0) {
            androidx.camera.core.impl.utils.executor.i.f0(this.H);
        }
        if (j4 != 0 && androidx.databinding.z.p >= 11) {
            this.w.setScaleY(fD);
        }
        if (j9 != 0) {
            kotlin.jvm.internal.m.d(this.w, iF4);
            kotlin.jvm.internal.m.d(this.x, iF4);
        }
        if (j5 != 0) {
            com.google.android.play.core.splitinstall.l.K(this.y, str2, BucketKey$BucketKeyValue.PASSIVE);
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if (j7 != 0) {
            TextView textView = this.z;
            try {
                textView.setBackgroundResource(iF2);
            } catch (Exception unused) {
                textView.setBackgroundResource(0);
            }
        }
        if (j8 != 0) {
            TextView textView2 = this.z;
            textView2.getClass();
            textView2.setTextColor(textView2.getContext().getColor(iF3));
        }
    }

    public final void i0(Integer num) {
        this.D = num;
        synchronized (this) {
            this.I |= 32;
        }
        c(MlKitException.CODE_SCANNER_CANCELLED);
        C();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 128L;
        }
        C();
    }
}
