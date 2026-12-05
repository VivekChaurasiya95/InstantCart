package in.swiggy.android.dochatbot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dochatbot.shimmer.ShimmerTextView;
import in.swiggy.android.dochatbot.viewmodels.q;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends z {
    public static final SparseIntArray B;
    public long A;
    public final ShimmerTextView w;
    public final FrameLayout x;
    public final FrameLayout y;
    public in.swiggy.android.dochatbot.viewmodels.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dochatbot.d.nextText, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        ShimmerTextView shimmerTextView = (ShimmerTextView) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        this.w = shimmerTextView;
        this.x = frameLayout;
        this.y = frameLayout2;
        this.A = -1L;
        shimmerTextView.setTag(null);
        frameLayout.setTag(null);
        frameLayout2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.dochatbot.viewmodels.a) obj;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dochatbot.viewmodels.a aVar = this.z;
        int i2 = 0;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.f45616c : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt = aVar != null ? aVar.f45619f : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
            str2 = str;
        }
        if ((13 & j2) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((12 & j2) != 0) {
            q.d(this.x, aVar);
        }
        if ((j2 & 14) != 0) {
            m.c0(i2, this.y);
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
            this.A = 8L;
        }
        C();
    }
}
