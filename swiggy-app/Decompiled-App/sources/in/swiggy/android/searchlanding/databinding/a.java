package in.swiggy.android.searchlanding.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.d;
import com.facebook.appevents.c;
import in.swiggy.android.searchlanding.n;
import in.swiggy.android.searchlanding.p;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray B;
    public long A;
    public final SwiggyTextView w;
    public final View x;
    public in.swiggy.android.searchlanding.recents.a y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(n.searchIcon, 2);
        sparseIntArray.put(n.separator, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[1];
        View view2 = (View) objArrX[3];
        this.w = swiggyTextView;
        this.x = view2;
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        swiggyTextView.setTag(null);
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
        this.y = (in.swiggy.android.searchlanding.recents.a) obj;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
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
        in.swiggy.android.searchlanding.recents.a aVar = this.y;
        long j3 = 3 & j2;
        String str = (j3 == 0 || aVar == null) ? null : aVar.f63732f;
        if (j3 != 0) {
            if (z.p >= 4) {
                this.z.setContentDescription(str);
            }
            d.y0(this.w, str);
        }
        if ((j2 & 2) != 0) {
            ConstraintLayout constraintLayout = this.z;
            c.W(constraintLayout, constraintLayout.getResources().getString(p.action_search_again_content_description), null, null, null, null);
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
            this.A = 2L;
        }
        C();
    }
}
