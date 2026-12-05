package in.swiggy.android.widget.stackedDiscovery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends z {
    public static final SparseIntArray z;
    public final NormalButton w;
    public in.swiggy.android.widget.stackedDiscovery.viewmodels.c x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.icon, 2);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.text_1, 3);
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.text_2, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, z);
        NormalButton normalButton = (NormalButton) objArrX[1];
        this.w = normalButton;
        this.y = -1L;
        normalButton.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.widget.stackedDiscovery.viewmodels.c) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.widget.stackedDiscovery.viewmodels.c cVar = this.x;
        long j3 = 3 & j2;
        Function0 function0 = (j3 == 0 || cVar == null) ? null : cVar.f78626a;
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if ((j2 & 2) != 0) {
            this.w.setButtonSize(NormalButtonSize.Small);
            this.w.setButtonType(ButtonType.Tertiary);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
