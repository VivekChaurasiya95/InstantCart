package in.swiggy.android.databinding;

import android.view.View;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends androidx.databinding.z {
    public long A;
    public String w;
    public Function0 x;
    public boolean y;
    public final NormalButton z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
        this.A = -1L;
        NormalButton normalButton = (NormalButton) objArrX[0];
        this.z = normalButton;
        normalButton.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (1 == i2) {
            return true;
        }
        if (30 == i2) {
            this.x = (Function0) obj;
            synchronized (this) {
                this.A |= 2;
            }
            c(30);
            C();
            return true;
        }
        if (33 == i2) {
            return true;
        }
        if (2 == i2) {
            ((Boolean) obj).booleanValue();
            return true;
        }
        if (199 == i2) {
            this.w = (String) obj;
            synchronized (this) {
                this.A |= 16;
            }
            c(199);
            C();
            return true;
        }
        if (52 != i2) {
            return false;
        }
        this.y = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.A |= 32;
        }
        c(52);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        Function0 function0 = this.x;
        String str = this.w;
        boolean z = this.y;
        long j3 = 66 & j2;
        long j4 = 80 & j2;
        if ((96 & j2) != 0) {
            this.z.setEnabled(z);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.z, function0);
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & 64) != 0) {
            this.z.setButtonSize(NormalButtonSize.Large);
            this.z.setButtonType(ButtonType.Primary);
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
            this.A = 64L;
        }
        C();
    }
}
