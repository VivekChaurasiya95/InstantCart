package in.swiggy.android.databinding;

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends androidx.databinding.z implements in.swiggy.android.generated.callback.a {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatImageView w;
    public final TextSwitcher x;
    public in.swiggy.android.discovery.viewmodels.v y;
    public final in.swiggy.android.dish.databinding.w0 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.first_flip_text, 3);
        sparseIntArray.put(in.swiggy.android.s.second_flip_text, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        TextSwitcher textSwitcher = (TextSwitcher) objArrX[2];
        this.w = appCompatImageView;
        this.x = textSwitcher;
        this.A = -1L;
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        textSwitcher.setTag(null);
        K(view);
        this.z = new in.swiggy.android.dish.databinding.w0(this, 17);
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
        this.y = (in.swiggy.android.discovery.viewmodels.v) obj;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.generated.callback.a, in.swiggy.android.instamart_widgets.generated.callback.a
    public final Unit a() {
        ObservableField observableField;
        in.swiggy.android.discovery.viewmodels.v vVar = this.y;
        if (vVar == null || (observableField = vVar.f43309g) == null) {
            return null;
        }
        vVar.S3((CTA) observableField.b);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        SpannableStringBuilder spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2;
        boolean z;
        String str;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.discovery.viewmodels.v vVar = this.y;
        boolean z2 = false;
        String str2 = null;
        spannableStringBuilder = null;
        SpannableStringBuilder spannableStringBuilder3 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || vVar == null) {
                z = false;
                str = null;
            } else {
                str = (String) vVar.s.getF87262a();
                z = vVar.t;
            }
            if ((j2 & 13) != 0) {
                j3 = 0;
                ObservableField observableField2 = vVar != null ? vVar.f43308f : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    spannableStringBuilder2 = (SpannableStringBuilder) observableField2.e();
                }
                if ((j2 & 14) != j3) {
                    if (vVar != null) {
                        observableField = vVar.f43310h;
                    } else {
                        observableField = null;
                    }
                    R(1, observableField);
                    if (observableField != null) {
                        spannableStringBuilder3 = (SpannableStringBuilder) observableField.e();
                    }
                }
                spannableStringBuilder = spannableStringBuilder3;
                z2 = z;
                str2 = str;
            } else {
                j3 = 0;
            }
            spannableStringBuilder2 = null;
            if ((j2 & 14) != j3) {
                if (vVar != null) {
                    observableField = vVar.f43310h;
                } else {
                    observableField = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    spannableStringBuilder3 = (SpannableStringBuilder) observableField.e();
                }
            }
            spannableStringBuilder = spannableStringBuilder3;
            z2 = z;
            str2 = str;
        } else {
            j3 = 0;
            spannableStringBuilder = null;
            spannableStringBuilder2 = null;
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.google.android.play.core.splitinstall.l.K(this.w, str2, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((8 & j2) != j3) {
            com.facebook.appevents.c.o0(this.x, this.z);
        }
        if ((j2 & 14) != j3) {
            TextSwitcher textSwitcher = this.x;
            textSwitcher.getClass();
            if (spannableStringBuilder != null && !StringsKt.T(spannableStringBuilder)) {
                textSwitcher.setText(spannableStringBuilder);
            }
        }
        if ((j2 & 13) != j3) {
            TextSwitcher textSwitcher2 = this.x;
            textSwitcher2.getClass();
            if (spannableStringBuilder2 == null || StringsKt.T(spannableStringBuilder2)) {
                return;
            }
            textSwitcher2.setCurrentText(spannableStringBuilder2);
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
