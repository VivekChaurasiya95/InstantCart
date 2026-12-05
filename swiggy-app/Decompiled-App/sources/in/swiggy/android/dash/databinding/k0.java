package in.swiggy.android.dash.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commonsui.view.fonts.Font;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public Font A;
    public String B;
    public Function0 C;
    public Integer D;
    public long E;
    public final h0 w;
    public final TextView x;
    public String y;
    public Integer z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        F = zVar;
        zVar.Q(0, new String[]{"layout_delivery_image_phone"}, new int[]{2}, new int[]{in.swiggy.android.dash.i.layout_delivery_image_phone});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, F, null);
        h0 h0Var = (h0) objArrX[2];
        TextView textView = (TextView) objArrX[1];
        this.w = h0Var;
        this.x = textView;
        this.E = -1L;
        if (h0Var != null) {
            h0Var.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        textView.setTag(null);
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
            this.E |= 1;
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
        if (42 == i2) {
            c0((Integer) obj);
            return true;
        }
        if (207 == i2) {
            f0((String) obj);
            return true;
        }
        if (205 == i2) {
            d0((Font) obj);
            return true;
        }
        if (206 == i2) {
            e0((Integer) obj);
            return true;
        }
        if (29 == i2) {
            Z((Function0) obj);
            return true;
        }
        if (41 != i2) {
            return false;
        }
        a0((String) obj);
        return true;
    }

    public final void Z(Function0 function0) {
        this.C = function0;
        synchronized (this) {
            this.E |= 32;
        }
        c(29);
        C();
    }

    public final void a0(String str) {
        this.B = str;
        synchronized (this) {
            this.E |= 64;
        }
        c(41);
        C();
    }

    public final void c0(Integer num) {
        this.D = num;
        synchronized (this) {
            this.E |= 2;
        }
        c(42);
        C();
    }

    public final void d0(Font font) {
        this.A = font;
        synchronized (this) {
            this.E |= 8;
        }
        c(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
        C();
    }

    public final void e0(Integer num) {
        this.z = num;
        synchronized (this) {
            this.E |= 16;
        }
        c(MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR);
        C();
    }

    public final void f0(String str) {
        this.y = str;
        synchronized (this) {
            this.E |= 4;
        }
        c(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        Integer num = this.D;
        String str = this.y;
        Font font = this.A;
        Integer num2 = this.z;
        Function0 function0 = this.C;
        String str2 = this.B;
        long j3 = 130 & j2;
        int iF = j3 != 0 ? androidx.databinding.z.F(num) : 0;
        long j4 = 132 & j2;
        long j5 = 152 & j2;
        int iF2 = j5 != 0 ? androidx.databinding.z.F(num2) : 0;
        long j6 = 160 & j2;
        long j7 = j2 & 192;
        if (j3 != 0) {
            kotlin.jvm.internal.m.d(this.w.f10142e, iF);
        }
        if (j6 != 0) {
            this.w.Z(function0);
        }
        if (j7 != 0) {
            this.w.a0(str2);
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.h0(this.x, iF2, font);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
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
            this.E = 128L;
        }
        this.w.t();
        C();
    }
}
