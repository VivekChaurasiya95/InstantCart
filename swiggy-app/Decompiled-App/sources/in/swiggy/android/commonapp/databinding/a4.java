package in.swiggy.android.commonapp.databinding;

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableField;
import in.swiggy.android.view.SwiggyImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class a4 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final SwiggyImageView w;
    public final AppCompatTextView x;
    public in.swiggy.android.feature.landing.viewmodel.v y;
    public final CardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.rl_data, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[2];
        this.w = swiggyImageView;
        this.x = appCompatTextView;
        this.A = -1L;
        swiggyImageView.setTag(null);
        CardView cardView = (CardView) objArrX[0];
        this.z = cardView;
        cardView.setTag(null);
        appCompatTextView.setTag(null);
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
        this.y = (in.swiggy.android.feature.landing.viewmodel.v) obj;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int iF;
        String str;
        SpannableStringBuilder spannableStringBuilder;
        in.swiggy.android.feature.landing.viewmodel.i iVar;
        Integer num;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.feature.landing.viewmodel.v vVar = this.y;
        int iF2 = 0;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) != 0) {
                if (vVar != null) {
                    spannableStringBuilder = vVar.n;
                    str = vVar.f49445m;
                    num = vVar.f49442j;
                    j4 = 14;
                    iVar = new in.swiggy.android.feature.landing.viewmodel.i(vVar, 1);
                } else {
                    j4 = 14;
                    str = null;
                    num = null;
                    spannableStringBuilder = null;
                    iVar = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                j3 = 0;
                j4 = 14;
                iF = 0;
                str = null;
                spannableStringBuilder = null;
                iVar = null;
            }
            if ((j2 & 13) != j3) {
                ObservableField observableField = vVar != null ? vVar.f49440h : null;
                R(0, observableField);
                iF2 = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            }
            if ((j2 & j4) != j3) {
                ObservableField observableField2 = vVar != null ? vVar.f49441i : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
            }
        } else {
            j3 = 0;
            j4 = 14;
            iF = 0;
            str = null;
            spannableStringBuilder = null;
            iVar = null;
        }
        if ((j2 & j4) != j3 && androidx.databinding.z.p >= 4) {
            this.w.setContentDescription(str2);
        }
        if ((j2 & 13) != j3) {
            kotlin.jvm.internal.m.d(this.w, iF2);
        }
        if ((j2 & 12) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
            com.facebook.appevents.c.o0(this.z, iVar);
            this.z.setCardBackgroundColor(iF);
            com.bumptech.glide.d.y0(this.x, spannableStringBuilder);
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
