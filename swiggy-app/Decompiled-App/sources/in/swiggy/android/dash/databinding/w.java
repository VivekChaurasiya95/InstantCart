package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.SwiggyFontTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final FrameLayout A;
    public final SwiggyFontTextView B;
    public long C;
    public final SwiggyFontTextView w;
    public final CardView x;
    public final View y;
    public in.swiggy.android.dash.orderdetails.viewmodels.u z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.top_border, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        SwiggyFontTextView swiggyFontTextView = (SwiggyFontTextView) objArrX[1];
        CardView cardView = (CardView) objArrX[2];
        View view2 = (View) objArrX[4];
        this.w = swiggyFontTextView;
        this.x = cardView;
        this.y = view2;
        this.C = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.A = frameLayout;
        frameLayout.setTag(null);
        SwiggyFontTextView swiggyFontTextView2 = (SwiggyFontTextView) objArrX[3];
        this.B = swiggyFontTextView2;
        swiggyFontTextView2.setTag(null);
        swiggyFontTextView.setTag(null);
        cardView.setTag(null);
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
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.dash.orderdetails.viewmodels.u) obj;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        boolean z;
        boolean z2;
        String str2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.u uVar = this.z;
        long j3 = 7 & j2;
        String str3 = null;
        int i2 = 0;
        if (j3 != 0) {
            ObservableInt observableInt = uVar != null ? uVar.f40927c : null;
            R(0, observableInt);
            int i3 = observableInt != null ? observableInt.b : 0;
            if ((j2 & 6) != 0) {
                if (uVar != null) {
                    str3 = uVar.f40926a;
                    str2 = uVar.b;
                } else {
                    str2 = null;
                }
                boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
                boolean zIsEmpty2 = str2 != null ? str2.isEmpty() : 0;
                z2 = !zIsEmpty;
                String str4 = str3;
                str3 = str2;
                str = str4;
                int i4 = i3;
                z = zIsEmpty2 ^ 1 ? 1 : 0;
                i2 = i4;
            } else {
                str = null;
                z2 = false;
                i2 = i3;
                z = false;
            }
        } else {
            str = null;
            z = false;
            z2 = false;
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0(this.B, str3);
            com.bumptech.glide.d.y0(this.w, str);
            com.google.android.gms.common.wrappers.b.e(this.w, z2);
            com.google.android.gms.common.wrappers.b.e(this.x, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 4L;
        }
        C();
    }
}
