package in.swiggy.android.dash.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commonsui.view.fonts.Font;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z K;
    public Integer A;
    public Font B;
    public String C;
    public Integer D;
    public Font E;
    public String F;
    public Boolean G;
    public Function0 H;
    public Integer I;
    public long J;
    public final h0 w;
    public final TextView x;
    public final TextView y;
    public String z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        K = zVar;
        zVar.Q(0, new String[]{"layout_delivery_image_phone"}, new int[]{3}, new int[]{in.swiggy.android.dash.i.layout_delivery_image_phone});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, K, null);
        h0 h0Var = (h0) objArrX[3];
        TextView textView = (TextView) objArrX[2];
        TextView textView2 = (TextView) objArrX[1];
        this.w = h0Var;
        this.x = textView;
        this.y = textView2;
        this.J = -1L;
        if (h0Var != null) {
            h0Var.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        textView.setTag(null);
        textView2.setTag(null);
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
            this.J |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (207 == i2) {
            m0((String) obj);
            return true;
        }
        if (192 == i2) {
            i0((Boolean) obj);
            return true;
        }
        if (29 == i2) {
            Z((Function0) obj);
            return true;
        }
        if (189 == i2) {
            d0((Font) obj);
            return true;
        }
        if (41 == i2) {
            a0((String) obj);
            return true;
        }
        if (42 == i2) {
            c0((Integer) obj);
            return true;
        }
        if (205 == i2) {
            j0((Font) obj);
            return true;
        }
        if (191 == i2) {
            f0((String) obj);
            return true;
        }
        if (206 == i2) {
            l0((Integer) obj);
            return true;
        }
        if (190 != i2) {
            return false;
        }
        e0((Integer) obj);
        return true;
    }

    public final void Z(Function0 function0) {
        this.H = function0;
        synchronized (this) {
            this.J |= 8;
        }
        c(29);
        C();
    }

    public final void a0(String str) {
        this.F = str;
        synchronized (this) {
            this.J |= 32;
        }
        c(41);
        C();
    }

    public final void c0(Integer num) {
        this.I = num;
        synchronized (this) {
            this.J |= 64;
        }
        c(42);
        C();
    }

    public final void d0(Font font) {
        this.E = font;
        synchronized (this) {
            this.J |= 16;
        }
        c(189);
        C();
    }

    public final void e0(Integer num) {
        this.D = num;
        synchronized (this) {
            this.J |= FileUtils.ONE_KB;
        }
        c(190);
        C();
    }

    public final void f0(String str) {
        this.C = str;
        synchronized (this) {
            this.J |= 256;
        }
        c(191);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e A[PHI: r2
  0x003e: PHI (r2v1 long) = (r2v0 long), (r2v6 long) binds: [B:7:0x0026, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        String str = this.z;
        Boolean bool = this.G;
        Function0 function0 = this.H;
        Font font = this.E;
        String str2 = this.F;
        Integer num = this.I;
        Font font2 = this.B;
        String str3 = this.C;
        Integer num2 = this.A;
        Integer num3 = this.D;
        long j3 = j2 & 2052;
        if (j3 != 0) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j3 != 0) {
                j2 |= zG ? 8192L : 4096L;
            }
            if (zG) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 0;
        }
        long j4 = j2 & 2056;
        long j5 = j2 & 3088;
        int iF = j5 != 0 ? androidx.databinding.z.F(num3) : 0;
        long j6 = j2 & 2080;
        long j7 = j2 & 2112;
        int iF2 = j7 != 0 ? androidx.databinding.z.F(num) : 0;
        long j8 = j2 & 2688;
        int iF3 = j8 != 0 ? androidx.databinding.z.F(num2) : 0;
        long j9 = j2 & 2304;
        if (j7 != 0) {
            kotlin.jvm.internal.m.d(this.w.f10142e, iF2);
        }
        if (j4 != 0) {
            this.w.Z(function0);
        }
        if (j6 != 0) {
            this.w.a0(str2);
        }
        if ((j2 & 2052) != 0) {
            kotlin.jvm.internal.m.d(this.x, i2);
        }
        if (j9 != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.h0(this.x, iF, font);
        }
        if ((j2 & 2050) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.h0(this.y, iF3, font2);
        }
        this.w.h();
    }

    public final void i0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.J |= 4;
        }
        c(192);
        C();
    }

    public final void j0(Font font) {
        this.B = font;
        synchronized (this) {
            this.J |= 128;
        }
        c(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
        C();
    }

    public final void l0(Integer num) {
        this.A = num;
        synchronized (this) {
            this.J |= 512;
        }
        c(MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR);
        C();
    }

    public final void m0(String str) {
        this.z = str;
        synchronized (this) {
            this.J |= 2;
        }
        c(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
        C();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 2048L;
        }
        this.w.t();
        C();
    }
}
