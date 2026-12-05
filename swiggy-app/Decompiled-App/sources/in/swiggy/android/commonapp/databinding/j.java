package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import in.swiggy.android.view.SwiggyToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final ComposeView w;
    public final DlsTitleBar x;
    public final SwiggyToolbar y;
    public Boolean z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.compose_setting_view, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        ComposeView composeView = (ComposeView) objArrX[3];
        DlsTitleBar dlsTitleBar = (DlsTitleBar) objArrX[1];
        SwiggyToolbar swiggyToolbar = (SwiggyToolbar) objArrX[2];
        this.w = composeView;
        this.x = dlsTitleBar;
        this.y = swiggyToolbar;
        this.A = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        dlsTitleBar.setTag(null);
        swiggyToolbar.setTag(null);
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
        if (225 == i2) {
            return true;
        }
        if (108 != i2) {
            return false;
        }
        this.z = (Boolean) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        Boolean bool = this.z;
        long j3 = j2 & 6;
        if (j3 != 0) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j3 != 0) {
                j2 |= zG ? 80L : 40L;
            }
            i2 = 8;
            i3 = zG ? 8 : 0;
            if (zG) {
                i2 = 0;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        if ((j2 & 6) != 0) {
            kotlin.jvm.internal.m.d(this.x, i2);
            kotlin.jvm.internal.m.d(this.y, i3);
        }
        if ((j2 & 4) != 0) {
            kotlin.jvm.internal.u.h(this.x, true, false, false);
            kotlin.jvm.internal.u.h(this.y, true, false, false);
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
