package in.swiggy.android.commonsui.ui.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.SwiggyFontTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends z {
    public String A;
    public Integer B;
    public Integer C;
    public Integer D;
    public Integer E;
    public Drawable F;
    public Function0 G;
    public Float H;
    public final ConstraintLayout I;
    public long J;
    public final IconTextView w;
    public final SwiggyFontTextView x;
    public final SwiggyFontTextView y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        IconTextView iconTextView = (IconTextView) objArrX[1];
        SwiggyFontTextView swiggyFontTextView = (SwiggyFontTextView) objArrX[3];
        SwiggyFontTextView swiggyFontTextView2 = (SwiggyFontTextView) objArrX[2];
        this.w = iconTextView;
        this.x = swiggyFontTextView;
        this.y = swiggyFontTextView2;
        this.J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        iconTextView.setTag(null);
        swiggyFontTextView.setTag(null);
        swiggyFontTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (194 == i2) {
            this.E = (Integer) obj;
            synchronized (this) {
                this.J |= 1;
            }
            c(194);
            C();
            return true;
        }
        if (83 == i2) {
            d0((Integer) obj);
            return true;
        }
        if (31 == i2) {
            c0((Integer) obj);
            return true;
        }
        if (16 == i2) {
            a0((Drawable) obj);
            return true;
        }
        if (84 == i2) {
            e0((Integer) obj);
            return true;
        }
        if (204 == i2) {
            i0((String) obj);
            return true;
        }
        if (11 == i2) {
            Z((Function0) obj);
            return true;
        }
        if (193 != i2) {
            if (181 != i2) {
                return false;
            }
            f0((Float) obj);
            return true;
        }
        this.A = (String) obj;
        synchronized (this) {
            this.J |= 128;
        }
        c(193);
        C();
        return true;
    }

    public final void Z(Function0 function0) {
        this.G = function0;
        synchronized (this) {
            this.J |= 64;
        }
        c(11);
        C();
    }

    public final void a0(Drawable drawable) {
        this.F = drawable;
        synchronized (this) {
            this.J |= 8;
        }
        c(16);
        C();
    }

    public final void c0(Integer num) {
        this.D = num;
        synchronized (this) {
            this.J |= 4;
        }
        c(31);
        C();
    }

    public final void d0(Integer num) {
        this.B = num;
        synchronized (this) {
            this.J |= 2;
        }
        c(83);
        C();
    }

    public final void e0(Integer num) {
        this.C = num;
        synchronized (this) {
            this.J |= 16;
        }
        c(84);
        C();
    }

    public final void f0(Float f2) {
        this.H = f2;
        synchronized (this) {
            this.J |= 256;
        }
        c(181);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        Integer num = this.E;
        Integer num2 = this.B;
        Integer num3 = this.D;
        Drawable drawable = this.F;
        Integer num4 = this.C;
        String str = this.z;
        Function0 function0 = this.G;
        String str2 = this.A;
        Float f2 = this.H;
        long j3 = 513 & j2;
        int iF = j3 != 0 ? z.F(num) : 0;
        long j4 = j2 & 514;
        int iF2 = j4 != 0 ? z.F(num2) : 0;
        long j5 = j2 & 516;
        int iF3 = j5 != 0 ? z.F(num3) : 0;
        long j6 = j2 & 520;
        long j7 = j2 & 528;
        int iF4 = j7 != 0 ? z.F(num4) : 0;
        long j8 = j2 & 544;
        long j9 = j2 & 576;
        long j10 = j2 & 640;
        if (j10 == 0) {
            z = false;
        } else {
            if ((str2 != null ? str2.length() : 0) > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        long j11 = j2 & 768;
        float fD = j11 != 0 ? z.D(f2) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            this.I.setBackground(drawable);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if (j7 != 0) {
            this.w.setTextColor(iF4);
        }
        if (j4 != 0) {
            this.w.setFontIcon(iF2);
        }
        if (j10 != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
            kotlin.jvm.internal.m.e(this.x, Boolean.valueOf(z));
        }
        if (j3 != 0) {
            this.x.setTextColor(iF);
        }
        if (j8 != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if (j5 != 0) {
            this.y.setTextColor(iF3);
        }
        if (j11 != 0) {
            this.y.setTextSize(0, fD);
        }
    }

    public final void i0(String str) {
        this.z = str;
        synchronized (this) {
            this.J |= 32;
        }
        c(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS);
        C();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 512L;
        }
        C();
    }
}
