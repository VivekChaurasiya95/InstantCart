package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.transition.o;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final SparseIntArray K;
    public final DlsTextView A;
    public final View B;
    public final DlsIcon C;
    public final DlsTextView D;
    public boolean E;
    public in.swiggy.android.imOverlay.multivariant.viewmodel.c F;
    public final LinearLayout G;
    public final MaterialCardView H;
    public w0 I;
    public long J;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.details_container, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, K);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[4];
        View view2 = (View) objArrX[6];
        DlsIcon dlsIcon = (DlsIcon) objArrX[9];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[8];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = dlsTextView3;
        this.A = dlsTextView4;
        this.B = view2;
        this.C = dlsIcon;
        this.D = dlsTextView5;
        this.J = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.G = linearLayout;
        linearLayout.setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        this.H = materialCardView;
        materialCardView.setTag(null);
        dlsTextView4.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView5.setTag(null);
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
                this.J |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 8;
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
            this.J |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.imOverlay.multivariant.viewmodel.c) obj);
            return true;
        }
        if (96 != i2) {
            return false;
        }
        Z(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z) {
        this.E = z;
        synchronized (this) {
            this.J |= 64;
        }
        c(96);
        C();
    }

    public final void a0(in.swiggy.android.imOverlay.multivariant.viewmodel.c cVar) {
        this.F = cVar;
        synchronized (this) {
            this.J |= 32;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        float f2;
        boolean z;
        boolean z2;
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        String str2;
        w0 w0Var;
        int i2;
        TextStyleV2 textStyleV2;
        boolean z3;
        String str3;
        ObservableField observableField;
        String str4;
        boolean z4;
        boolean z5;
        boolean zIsEmpty;
        boolean z6;
        String str5;
        boolean z7;
        long j5;
        int i3;
        int i4;
        boolean z8;
        boolean z9;
        String str6;
        String str7;
        boolean z10;
        ObservableField observableField2;
        boolean zIsEmpty2;
        boolean z11;
        boolean z12;
        w0 w0Var2;
        boolean z13;
        int i5;
        int i6;
        int i7;
        boolean z14;
        w0 w0Var3;
        boolean z15;
        float f3;
        int i8;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.imOverlay.multivariant.viewmodel.c cVar = this.F;
        boolean z16 = this.E;
        long j6 = 191 & j2;
        long j7 = 168;
        long j8 = 164;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            if ((j2 & 161) != 0) {
                ObservableField observableField4 = cVar != null ? cVar.w : null;
                R(0, observableField4);
                str6 = observableField4 != null ? (String) observableField4.e() : null;
                z9 = !(str6 != null ? str6.isEmpty() : false);
            } else {
                z9 = false;
                str6 = null;
            }
            long j9 = j2 & 166;
            if (j9 != 0) {
                ObservableField observableField5 = cVar != null ? cVar.z : null;
                R(1, observableField5);
                str7 = observableField5 != null ? (String) observableField5.e() : null;
                boolean zIsEmpty3 = str7 != null ? str7.isEmpty() : false;
                z10 = !zIsEmpty3;
                if (j9 != 0) {
                    j2 = !zIsEmpty3 ? j2 | 512 : j2 | 256;
                }
            } else {
                str7 = null;
                z10 = false;
            }
            if ((j2 & 164) != 0) {
                observableField2 = cVar != null ? cVar.y : null;
                R(2, observableField2);
                str4 = observableField2 != null ? (String) observableField2.e() : null;
                zIsEmpty2 = str4 != null ? str4.isEmpty() : false;
                z11 = !zIsEmpty2;
            } else {
                observableField2 = null;
                str4 = null;
                zIsEmpty2 = false;
                z11 = false;
            }
            if ((j2 & 168) != 0) {
                j3 = 176;
                if (cVar != null) {
                    gVar = (in.swiggy.android.dls.imageloading.g) cVar.C.getF87262a();
                    hVar = (in.swiggy.android.dls.imageloading.h) cVar.B.getF87262a();
                    j4 = 160;
                    observableField3 = cVar.x;
                } else {
                    j4 = 160;
                    gVar = null;
                    hVar = null;
                    observableField3 = null;
                }
                R(3, observableField3);
                str2 = observableField3 != null ? (String) observableField3.e() : null;
                z12 = !(str2 != null ? str2.isEmpty() : false);
            } else {
                j3 = 176;
                j4 = 160;
                gVar = null;
                hVar = null;
                str2 = null;
                z12 = false;
            }
            if ((j2 & j4) != 0) {
                if (cVar != null) {
                    TextStyleV2 textStyleV3 = cVar.f52588i;
                    int i9 = cVar.f52583d;
                    int i10 = cVar.f52589j;
                    String str8 = cVar.f52586g;
                    w0 w0Var4 = this.I;
                    if (w0Var4 == null) {
                        w0Var4 = new w0(22);
                        this.I = w0Var4;
                    }
                    w0Var4.b = cVar;
                    int i11 = cVar.f52584e;
                    f3 = cVar.f52585f;
                    z13 = cVar.f52587h;
                    w0Var2 = w0Var4;
                    i8 = i10;
                    str3 = str8;
                    i6 = i9;
                    textStyleV2 = textStyleV3;
                    i5 = i11;
                } else {
                    f3 = 0.0f;
                    w0Var2 = null;
                    z13 = false;
                    i5 = 0;
                    textStyleV2 = null;
                    i6 = 0;
                    str3 = null;
                    i8 = 0;
                }
                z14 = !(str3 != null ? str3.isEmpty() : false);
                float f5 = f3;
                i7 = i8;
                f4 = f5;
            } else {
                j2 = j2;
                j7 = 168;
                j8 = 164;
                w0Var2 = null;
                z13 = false;
                i5 = 0;
                textStyleV2 = null;
                i6 = 0;
                str3 = null;
                i7 = 0;
                z14 = false;
            }
            if ((j2 & j3) != 0) {
                w0Var3 = w0Var2;
                ObservableBoolean observableBoolean = cVar != null ? cVar.A : null;
                z15 = z13;
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    observableField = observableField2;
                    i4 = i6;
                    f2 = f4;
                    z3 = z12;
                    w0Var = w0Var3;
                    boolean z17 = z10;
                    z4 = observableBoolean.b;
                    i3 = i5;
                    i2 = i7;
                    str5 = str6;
                    str = str7;
                    z = z15;
                    z2 = z14;
                    z7 = z17;
                    boolean z18 = z11;
                    z5 = z9;
                    j5 = j2;
                    zIsEmpty = zIsEmpty2;
                    z6 = z18;
                }
            } else {
                w0Var3 = w0Var2;
                z15 = z13;
            }
            observableField = observableField2;
            i3 = i5;
            i4 = i6;
            f2 = f4;
            i2 = i7;
            str5 = str6;
            z3 = z12;
            w0Var = w0Var3;
            str = str7;
            z = z15;
            z2 = z14;
            z7 = z10;
            z4 = false;
            boolean z19 = z11;
            z5 = z9;
            j5 = j2;
            zIsEmpty = zIsEmpty2;
            z6 = z19;
        } else {
            j7 = 168;
            j8 = 164;
            j3 = 176;
            j4 = 160;
            f2 = 0.0f;
            z = false;
            z2 = false;
            str = null;
            gVar = null;
            hVar = null;
            str2 = null;
            w0Var = null;
            i2 = 0;
            textStyleV2 = null;
            z3 = false;
            str3 = null;
            observableField = null;
            str4 = null;
            z4 = false;
            z5 = false;
            zIsEmpty = false;
            z6 = false;
            str5 = null;
            z7 = false;
            j5 = j2;
            i3 = 0;
            i4 = 0;
        }
        long j10 = j5 & 192;
        if ((j5 & 512) != 0) {
            ObservableField observableField6 = cVar != null ? cVar.y : observableField;
            R(2, observableField6);
            if (observableField6 != null) {
                str4 = (String) observableField6.e();
            }
            if (str4 != null) {
                zIsEmpty = str4.isEmpty();
            }
            z6 = !zIsEmpty;
        }
        String str9 = str4;
        boolean z20 = z6;
        long j11 = j5 & 166;
        if (j11 != 0) {
            z8 = z7 ? z20 : false;
        } else {
            z8 = false;
        }
        if ((j5 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.w, i4);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.w, i3);
            this.z.setMaxLines(i2);
            in.swiggy.android.commons.utils.c.X(this.z, textStyleV2);
            com.facebook.appevents.c.o0(this.G, w0Var);
            this.H.setRadius(f2);
            com.facebook.appevents.c.z0(this.C, z);
            com.bumptech.glide.d.y0(this.D, str3);
            com.facebook.appevents.c.z0(this.D, z2);
        }
        if ((j5 & j7) != 0) {
            o.B(this.w, str2, hVar, gVar);
            com.facebook.appevents.c.z0(this.H, z3);
        }
        if ((j5 & j8) != 0) {
            com.bumptech.glide.d.y0(this.x, str9);
            com.facebook.appevents.c.z0(this.x, z20);
        }
        if ((j5 & 162) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
            com.facebook.appevents.c.z0(this.y, z7);
        }
        if ((j5 & 161) != 0) {
            com.bumptech.glide.d.y0(this.z, str5);
            com.facebook.appevents.c.z0(this.z, z5);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.G, z16);
        }
        if ((j5 & j3) != 0) {
            com.facebook.appevents.c.z0(this.A, z4);
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0(this.B, z8);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 128L;
        }
        C();
    }
}
