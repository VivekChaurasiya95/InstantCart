package in.swiggy.android.imCart.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.m0;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public in.swiggy.android.imCart.crouton.j B;
    public a C;
    public a D;
    public long E;
    public final MaterialCardView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(m0.fl_rhs_layout, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, F);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = materialCardView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.z = appCompatImageView;
        this.A = dlsTextView2;
        this.E = -1L;
        materialCardView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.imCart.crouton.j) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imCart.crouton.j jVar) {
        this.B = jVar;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        a aVar;
        String str;
        String str2;
        a aVar2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.imCart.crouton.j jVar = this.B;
        boolean z3 = false;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean2 = jVar != null ? jVar.f52133c : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            j3 = 56;
            if ((j2 & 50) == 0) {
                str = null;
            } else {
                ObservableField observableField = jVar != null ? jVar.f52134d : null;
                R(1, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField2 = jVar != null ? jVar.f52136f : null;
                j4 = 48;
                R(2, observableField2);
                str2 = observableField2 != null ? (String) observableField2.e() : null;
                if ((j2 & j4) != 0 || jVar == null) {
                    aVar = null;
                    aVar2 = null;
                } else {
                    aVar2 = this.C;
                    if (aVar2 == null) {
                        aVar2 = new a(1);
                        this.C = aVar2;
                    }
                    aVar2.b = jVar;
                    aVar = this.D;
                    if (aVar == null) {
                        aVar = new a(0);
                        this.D = aVar;
                    }
                    aVar.b = jVar;
                }
                if ((j2 & 56) != 0) {
                    if (jVar != null) {
                        observableBoolean = jVar.f52135e;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    z3 = observableBoolean != null ? observableBoolean.b : false;
                    z = !z3;
                } else {
                    z = false;
                }
            } else {
                j4 = 48;
            }
            if ((j2 & j4) != 0) {
                aVar = null;
                aVar2 = null;
            } else {
                aVar = null;
                aVar2 = null;
            }
            if ((j2 & 56) != 0) {
                if (jVar != null) {
                    observableBoolean = jVar.f52135e;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                }
                z = !z3;
            } else {
                z = false;
            }
        } else {
            j3 = 56;
            j4 = 48;
            z = false;
            z2 = false;
            aVar = null;
            str = null;
            str2 = null;
            aVar2 = null;
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0(this.w, aVar);
            com.facebook.appevents.c.o0(this.z, aVar2);
        }
        if ((j2 & 49) != 0) {
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((j2 & 52) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 50) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 32L;
        }
        C();
    }
}
