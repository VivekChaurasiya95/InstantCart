package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.CircleView;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class b4 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final SwiggyTextView A;
    public in.swiggy.android.mvvm.viewmodels.account.l B;
    public long C;
    public final ConstraintLayout w;
    public final ImageView x;
    public final View y;
    public final CircleView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.greyView, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.icon, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        View view2 = (View) objArrX[4];
        CircleView circleView = (CircleView) objArrX[3];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        this.w = constraintLayout;
        this.x = imageView;
        this.y = view2;
        this.z = circleView;
        this.A = swiggyTextView;
        this.C = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        circleView.setTag(null);
        swiggyTextView.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.viewmodels.account.l lVar = (in.swiggy.android.mvvm.viewmodels.account.l) obj;
        R(2, lVar);
        this.B = lVar;
        synchronized (this) {
            this.C |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090 A[PHI: r2
  0x0090: PHI (r2v4 long) = (r2v0 long), (r2v6 long) binds: [B:32:0x006d, B:45:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int iF;
        int i2;
        in.swiggy.android.mvvm.viewmodels.account.e eVar;
        String str;
        String str2;
        String str3;
        String str4;
        int i3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.account.l lVar = this.B;
        if ((63 & j2) != 0) {
            if ((j2 & 37) == 0) {
                str3 = null;
            } else {
                ObservableField observableField = lVar != null ? lVar.w : null;
                R(0, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 38) == 0) {
                str4 = null;
            } else {
                ObservableField observableField2 = lVar != null ? lVar.y : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 36) == 0 || lVar == null) {
                j4 = 52;
                eVar = null;
            } else {
                j4 = 52;
                eVar = new in.swiggy.android.mvvm.viewmodels.account.e(lVar, 12);
            }
            long j5 = j2 & 44;
            j3 = 44;
            if (j5 == 0) {
                i3 = 0;
            } else {
                ObservableBoolean observableBoolean = lVar != null ? lVar.z : null;
                R(3, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 |= z ? 128L : 64L;
                }
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableField observableField3 = lVar != null ? lVar.A : null;
                R(4, observableField3);
                iF = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
                String str5 = str3;
                str = str4;
                i2 = i3;
                str2 = str5;
            } else {
                String str6 = str3;
                str = str4;
                i2 = i3;
                str2 = str6;
                iF = 0;
            }
        } else {
            j3 = 44;
            j4 = 52;
            iF = 0;
            i2 = 0;
            eVar = null;
            str = null;
            str2 = null;
        }
        if ((j2 & 36) != 0) {
            com.facebook.appevents.c.o0(this.w, eVar);
        }
        if ((j2 & 38) != 0) {
            ImageView imageView = this.x;
            com.google.android.play.core.splitinstall.l.Q(imageView, str, com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.commonsui.ui.h.delivery_boy_placeholder), BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.z, i2);
        }
        if ((j2 & 37) != 0) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.y0(this.A, iF);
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
            this.C = 32L;
        }
        C();
    }
}
