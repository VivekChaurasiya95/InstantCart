package in.swiggy.android.commonapp_kit.databinding;

import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.appevents.j;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.crouton.h;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends z {
    public final AppCompatImageView A;
    public h B;
    public long C;
    public final AppCompatImageView w;
    public final ImageCard x;
    public final DlsTextView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[5];
        ImageCard imageCard = (ImageCard) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[4];
        this.w = appCompatImageView;
        this.x = imageCard;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = appCompatImageView2;
        this.C = -1L;
        appCompatImageView.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        imageCard.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView2.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((h) obj);
        return true;
    }

    public final void Z(h hVar) {
        this.B = hVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        Spanned spanned;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        String str;
        in.swiggy.android.commonsui.utils.dls.g gVar;
        in.swiggy.android.imCart.crouton.g gVar2;
        String str2;
        in.swiggy.android.imCart.crouton.g gVar3;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        h hVar = this.B;
        in.swiggy.android.imCart.crouton.g gVar4 = null;
        spanned = null;
        Spanned spanned2 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                if (hVar != null) {
                    gVar = hVar.f52118c;
                    aVar = hVar.f52119d;
                    observableField2 = hVar.f52125j;
                } else {
                    aVar = null;
                    observableField2 = null;
                    gVar = null;
                }
                j5 = 28;
                R(0, observableField2);
                str = observableField2 != null ? (String) observableField2.e() : null;
            } else {
                j3 = 0;
                j5 = 28;
                aVar = null;
                str = null;
                gVar = null;
            }
            if ((j2 & 24) == j3 || hVar == null) {
                gVar3 = null;
                gVar2 = null;
            } else {
                gVar3 = hVar.r;
                gVar2 = hVar.s;
            }
            if ((j2 & 26) != j3) {
                j4 = 26;
                ObservableField observableField3 = hVar != null ? hVar.f52127l : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                }
                if ((j2 & j5) != j3) {
                    if (hVar != null) {
                        observableField = hVar.f52126k;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        spanned2 = (Spanned) observableField.e();
                    }
                }
                spanned = spanned2;
                gVar4 = gVar3;
            } else {
                j4 = 26;
            }
            str2 = null;
            if ((j2 & j5) != j3) {
                if (hVar != null) {
                    observableField = hVar.f52126k;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    spanned2 = (Spanned) observableField.e();
                }
            }
            spanned = spanned2;
            gVar4 = gVar3;
        } else {
            j3 = 0;
            j4 = 26;
            j5 = 28;
            spanned = null;
            aVar = null;
            str = null;
            gVar = null;
            gVar2 = null;
            str2 = null;
        }
        if ((j2 & 24) != j3) {
            com.facebook.appevents.c.o0(this.w, gVar4);
            com.facebook.appevents.c.o0(this.z, gVar2);
            com.facebook.appevents.c.o0(this.A, gVar2);
        }
        if ((j2 & 25) != j3) {
            ImageCard imageCard = this.x;
            imageCard.getClass();
            str.getClass();
            aVar.getClass();
            gVar.getClass();
            if (j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
                gVar.a(aVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release(), new com.google.android.gms.dynamic.d(imageCard, 22));
            }
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.y, spanned);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.z, str2);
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
            this.C = 16L;
        }
        C();
    }
}
