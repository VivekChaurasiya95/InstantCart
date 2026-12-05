package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.z;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends z {
    public static final SparseIntArray G;
    public String A;
    public String B;
    public Function0 C;
    public String D;
    public final FrameLayout E;
    public long F;
    public final TextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public Boolean z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.illustration, 4);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.guideline80_1, 5);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.guideline75_2, 6);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.guideline75_1, 7);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.guideline80_2, 8);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.guideline50_vertical, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, G);
        TextView textView = (TextView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = textView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.F = -1L;
        textView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.E = frameLayout;
        frameLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (12 == i2) {
            Z((String) obj);
            return true;
        }
        if (223 == i2) {
            e0((Boolean) obj);
            return true;
        }
        if (30 == i2) {
            a0((Function0) obj);
            return true;
        }
        if (204 == i2) {
            d0((String) obj);
            return true;
        }
        if (45 != i2) {
            return false;
        }
        c0((String) obj);
        return true;
    }

    public final void Z(String str) {
        this.D = str;
        synchronized (this) {
            this.F |= 1;
        }
        c(12);
        C();
    }

    public final void a0(Function0 function0) {
        this.C = function0;
        synchronized (this) {
            this.F |= 4;
        }
        c(30);
        C();
    }

    public final void c0(String str) {
        this.B = str;
        synchronized (this) {
            this.F |= 16;
        }
        c(45);
        C();
    }

    public final void d0(String str) {
        this.A = str;
        synchronized (this) {
            this.F |= 8;
        }
        c(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS);
        C();
    }

    public final void e0(Boolean bool) {
        this.z = bool;
        synchronized (this) {
            this.F |= 2;
        }
        c(223);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        String str = this.D;
        Boolean bool = this.z;
        Function0 function0 = this.C;
        String str2 = this.A;
        String str3 = this.B;
        long j3 = 33 & j2;
        long j4 = 34 & j2;
        long j5 = 36 & j2;
        long j6 = 40 & j2;
        long j7 = j2 & 48;
        if (j5 != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if (j7 != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if (j6 != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.e(this.E, bool);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 32L;
        }
        C();
    }
}
