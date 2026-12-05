package in.swiggy.android.searchpagecommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.mxn.databinding.c1;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray C;
    public c1 A;
    public long B;
    public final View w;
    public final ConstraintLayout x;
    public final TextView y;
    public in.swiggy.android.searchpagecommons.filterpopup.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.searchpagecommons.d.clear_text, 2);
        sparseIntArray.put(in.swiggy.android.searchpagecommons.d.cancel_icon, 3);
        sparseIntArray.put(in.swiggy.android.searchpagecommons.d.bottom_line, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, C);
        View view2 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        TextView textView = (TextView) objArrX[1];
        this.w = view2;
        this.x = constraintLayout;
        this.y = textView;
        this.B = -1L;
        constraintLayout.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.searchpagecommons.filterpopup.a) obj;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        c1 c1Var;
        String str;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.searchpagecommons.filterpopup.a aVar = this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            c1Var = null;
            str = null;
        } else {
            c1Var = this.A;
            if (c1Var == null) {
                c1Var = new c1(23);
                this.A = c1Var;
            }
            c1Var.b = aVar;
            str = aVar.f63823a;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.x, c1Var);
            com.bumptech.glide.d.y0(this.y, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 2L;
        }
        C();
    }
}
