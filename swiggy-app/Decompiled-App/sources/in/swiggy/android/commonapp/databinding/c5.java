package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyRoundImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c5 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final DlsTextView A;
    public final SwiggyRoundImageView B;
    public in.swiggy.android.feature.search.instamart.h C;
    public b5 D;
    public b5 E;
    public long F;
    public final CardView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.instamartImage, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.checkoutContainer, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.seperatorLine, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.checkoutText, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, G);
        CardView cardView = (CardView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX[1];
        this.w = cardView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = constraintLayout;
        this.A = dlsTextView3;
        this.B = swiggyRoundImageView;
        this.F = -1L;
        cardView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView3.setTag(null);
        swiggyRoundImageView.setTag(null);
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 8;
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
            this.F |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.search.instamart.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.search.instamart.h hVar) {
        this.C = hVar;
        synchronized (this) {
            this.F |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        String str;
        b5 b5Var;
        String str2;
        String str3;
        b5 b5Var2;
        Drawable drawable;
        b5 b5Var3;
        String str4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.feature.search.instamart.h hVar = this.C;
        long j5 = 98;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = hVar != null ? hVar.n : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 96) == 0 || hVar == null) {
                j3 = 112;
                b5Var3 = null;
                b5Var2 = null;
            } else {
                j3 = 112;
                b5Var3 = this.D;
                if (b5Var3 == null) {
                    b5Var3 = new b5(1);
                    this.D = b5Var3;
                }
                b5Var3.b = hVar;
                b5Var2 = this.E;
                if (b5Var2 == null) {
                    b5Var2 = new b5(0);
                    this.E = b5Var2;
                }
                b5Var2.b = hVar;
            }
            j4 = 108;
            if ((j2 & 98) != 0) {
                if (hVar != null) {
                    observableField = hVar.p;
                    drawable = hVar.r;
                    if (drawable == null) {
                        Intrinsics.l("placeHolderImageRes");
                        throw null;
                    }
                } else {
                    observableField = null;
                    drawable = null;
                }
                R(1, observableField);
                str4 = observableField != null ? (String) observableField.e() : null;
            } else {
                str4 = null;
                drawable = null;
            }
            if ((j2 & 108) != 0) {
                if (hVar != null) {
                    observableBoolean = hVar.o;
                    observableBoolean2 = hVar.q;
                } else {
                    observableBoolean = null;
                    observableBoolean2 = null;
                }
                R(2, observableBoolean);
                R(3, observableBoolean2);
                z = observableBoolean != null ? observableBoolean.b : false;
                z2 = observableBoolean2 != null ? observableBoolean2.b : false;
            } else {
                j5 = 98;
                z = false;
                z2 = false;
            }
            if ((j2 & j3) == 0) {
                b5 b5Var4 = b5Var3;
                str3 = str4;
                b5Var = b5Var4;
                str = null;
            } else {
                ObservableField observableField3 = hVar != null ? hVar.f50420m : null;
                R(4, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                    b5 b5Var5 = b5Var3;
                    str3 = str4;
                    b5Var = b5Var5;
                } else {
                    b5 b5Var6 = b5Var3;
                    str3 = str4;
                    b5Var = b5Var6;
                    str = null;
                }
            }
        } else {
            j5 = 98;
            j3 = 112;
            j4 = 108;
            z = false;
            z2 = false;
            str = null;
            b5Var = null;
            str2 = null;
            str3 = null;
            b5Var2 = null;
            drawable = null;
        }
        if ((j2 & 96) != 0) {
            com.facebook.appevents.c.o0(this.w, b5Var);
            com.facebook.appevents.c.o0(this.z, b5Var2);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 97) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.feature.egregiouscart.d.g(this.z, z, z2, false, false);
        }
        if ((64 & j2) != 0) {
            com.facebook.appevents.cloudbridge.c.F(this.A);
        }
        if ((j2 & j5) != 0) {
            com.google.android.play.core.splitinstall.l.J(this.B, str3, drawable, BucketKey$BucketKeyValue.PASSIVE);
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
            this.F = 64L;
        }
        C();
    }
}
