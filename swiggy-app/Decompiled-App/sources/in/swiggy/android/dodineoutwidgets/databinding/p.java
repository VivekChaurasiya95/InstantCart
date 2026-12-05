package in.swiggy.android.dodineoutwidgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.DineoutMediaContainerView;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends androidx.databinding.z {
    public static final SparseIntArray L;
    public final MaterialCardView A;
    public final DineoutMediaContainerView B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final DlsTextView E;
    public final DlsTextView F;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t G;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.l H;
    public final DlsTextView I;
    public final DlsTextView J;
    public long K;
    public final AppCompatImageView w;
    public final LinearLayout x;
    public final ConstraintLayout y;
    public final DLSLottieAnimationView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.image_aux_container, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[4];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        DineoutMediaContainerView dineoutMediaContainerView = (DineoutMediaContainerView) objArrX[2];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[10];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        this.w = appCompatImageView;
        this.x = linearLayout;
        this.y = constraintLayout;
        this.z = dLSLottieAnimationView;
        this.A = materialCardView;
        this.B = dineoutMediaContainerView;
        this.C = linearLayout2;
        this.D = linearLayout3;
        this.E = dlsTextView;
        this.F = dlsTextView2;
        this.K = -1L;
        appCompatImageView.setTag(null);
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
        materialCardView.setTag(null);
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[11];
        this.I = dlsTextView3;
        dlsTextView3.setTag(null);
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        this.J = dlsTextView4;
        dlsTextView4.setTag(null);
        dineoutMediaContainerView.setTag(null);
        linearLayout2.setTag(null);
        linearLayout3.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t) obj);
            return true;
        }
        if (69 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.l) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.l lVar) {
        this.H = lVar;
        synchronized (this) {
            this.K |= 2;
        }
        c(69);
        C();
    }

    public final void a0(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t tVar) {
        this.G = tVar;
        synchronized (this) {
            this.K |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        CornerRadius cornerRadius;
        int i2;
        int i3;
        int i4;
        DoTextInfoV2 doTextInfoV2;
        DoTextInfoV2 doTextInfoV3;
        int i5;
        String str;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar;
        DoTextInfoV2 doTextInfoV4;
        int i6;
        int i7;
        int i8;
        int i9;
        DoTextInfoV2 doTextInfoV5;
        DoTextInfoV2 doTextInfoV6;
        int i10;
        String str2;
        DoTextInfoV2 doTextInfoV7;
        int i11;
        int i12;
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t tVar = this.G;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.l lVar = this.H;
        long j6 = 7;
        long j7 = 5;
        if ((j2 & 7) != 0) {
            long j8 = j2 & 5;
            j3 = 0;
            if (j8 != 0) {
                if (tVar != null) {
                    z = tVar.B;
                    z2 = tVar.D;
                    doTextInfoV5 = tVar.I;
                    doTextInfoV6 = tVar.z;
                    j4 = 6;
                    str2 = tVar.A;
                    z3 = tVar.H;
                    doTextInfoV7 = tVar.G;
                } else {
                    j4 = 6;
                    z = false;
                    z2 = false;
                    doTextInfoV5 = null;
                    doTextInfoV6 = null;
                    str2 = null;
                    z3 = false;
                    doTextInfoV7 = null;
                }
                if (j8 != 0) {
                    j2 |= z ? 64L : 32L;
                }
                if ((j2 & j7) != 0) {
                    j2 |= z2 ? 16L : 8L;
                }
                if ((j2 & j7) != 0) {
                    j2 |= z3 ? 256L : 128L;
                }
                i10 = 8;
                i8 = z ? 0 : 8;
                i9 = z2 ? 0 : 8;
                if (z3) {
                    i10 = 0;
                }
            } else {
                j6 = 7;
                j7 = 5;
                j4 = 6;
                i8 = 0;
                i9 = 0;
                doTextInfoV5 = null;
                doTextInfoV6 = null;
                i10 = 0;
                str2 = null;
                doTextInfoV7 = null;
            }
            in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar2 = tVar != null ? tVar.R : null;
            if (lVar != null) {
                i11 = lVar.b;
                i12 = lVar.f46948c;
            } else {
                i11 = 0;
                i12 = 0;
            }
            if ((j2 & j4) == 0 || lVar == null) {
                j5 = j2;
                i7 = i12;
                cornerRadius = null;
                i6 = i11;
                doTextInfoV4 = doTextInfoV7;
                cVar = cVar2;
                str = str2;
                i5 = i10;
                doTextInfoV3 = doTextInfoV6;
                doTextInfoV2 = doTextInfoV5;
                i4 = i9;
                i3 = i8;
                i2 = 0;
            } else {
                CornerRadius cornerRadius2 = lVar.f46949d;
                j5 = j2;
                int i13 = i8;
                i2 = lVar.f46950e;
                cornerRadius = cornerRadius2;
                i7 = i12;
                i6 = i11;
                doTextInfoV4 = doTextInfoV7;
                cVar = cVar2;
                str = str2;
                i5 = i10;
                doTextInfoV3 = doTextInfoV6;
                doTextInfoV2 = doTextInfoV5;
                i4 = i9;
                i3 = i13;
            }
        } else {
            j3 = 0;
            j6 = 7;
            j7 = 5;
            j4 = 6;
            j5 = j2;
            cornerRadius = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            doTextInfoV2 = null;
            doTextInfoV3 = null;
            i5 = 0;
            str = null;
            cVar = null;
            doTextInfoV4 = null;
            i6 = 0;
            i7 = 0;
        }
        if ((j5 & j7) != j3) {
            kotlin.jvm.internal.m.d(this.w, i4);
            ConstraintLayout constraintLayout = this.y;
            constraintLayout.getClass();
            constraintLayout.setOnClickListener(new com.google.android.exoplayer2.ui.b0(tVar, 28));
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.g(this.z, tVar);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.o(this.I, doTextInfoV2);
            com.bumptech.glide.d.y0(this.J, str);
            kotlin.jvm.internal.m.d(this.C, i5);
            kotlin.jvm.internal.m.d(this.D, i3);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.o(this.E, doTextInfoV4);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.o(this.F, doTextInfoV3);
        }
        if ((j5 & j4) != j3) {
            kotlin.jvm.internal.m.i0(this.x, i2);
            ConstraintLayout constraintLayout2 = this.y;
            constraintLayout2.getClass();
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.a(constraintLayout2, lVar != null ? lVar.f46947a : null, false);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.h(this.A, cornerRadius);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.i(this.A, i6, i7);
        }
        if ((j5 & j6) != j3) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.n(this.B, cVar, Integer.valueOf(i6), Integer.valueOf(i7));
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 4L;
        }
        C();
    }
}
