package in.swiggy.android.dodineoutwidgets.databinding;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends androidx.databinding.z {
    public static final SparseIntArray P;
    public final DlsTextView A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final CoordinatorLayout D;
    public final DlsTextView E;
    public final View F;
    public final DlsTextView G;
    public final CardView H;
    public in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.c I;
    public final ConstraintLayout J;
    public final NormalButton K;
    public d L;
    public d M;
    public d N;
    public long O;
    public final AppCompatImageView w;
    public final CardView x;
    public final View y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.container, 11);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.top_card, 12);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.tnc_separator, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, P);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[8];
        CardView cardView = (CardView) objArrX[11];
        View view2 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[9];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        View view3 = (View) objArrX[13];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        CardView cardView2 = (CardView) objArrX[12];
        this.w = appCompatImageView;
        this.x = cardView;
        this.y = view2;
        this.z = constraintLayout;
        this.A = dlsTextView;
        this.B = appCompatImageView2;
        this.C = dlsTextView2;
        this.D = coordinatorLayout;
        this.E = dlsTextView3;
        this.F = view3;
        this.G = dlsTextView4;
        this.H = cardView2;
        this.O = -1L;
        appCompatImageView.setTag(null);
        view2.setTag(null);
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        this.J = constraintLayout2;
        constraintLayout2.setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[10];
        this.K = normalButton;
        normalButton.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView2.setTag(null);
        coordinatorLayout.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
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
                this.O |= 1;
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
            this.O |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.c) obj;
        synchronized (this) {
            this.O |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0165  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        boolean z;
        int iF;
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        d dVar;
        d dVar2;
        CharSequence charSequence;
        d dVar3;
        Integer num;
        String str5;
        float f3;
        String str6;
        String str7;
        d dVar4;
        boolean zBooleanValue;
        d dVar5;
        String str8;
        String str9;
        boolean zBooleanValue2;
        d dVar6;
        DineoutOfferDetailsBottomSheetConfig dineoutOfferDetailsBottomSheetConfig;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.c cVar = this.I;
        long j6 = 15 & j2;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        long j7 = 12;
        if (j6 != 0) {
            long j8 = j2 & 12;
            j3 = 0;
            if (j8 != 0) {
                if (cVar != null) {
                    dVar6 = this.L;
                    if (dVar6 == null) {
                        dVar6 = new d(2);
                        this.L = dVar6;
                    }
                    dVar6.b = cVar;
                    charSequence = (CharSequence) cVar.f46845j.getF87262a();
                    j4 = 14;
                    str3 = (String) cVar.o.getF87262a();
                    zBooleanValue = ((Boolean) cVar.f46848m.getF87262a()).booleanValue();
                    j5 = 13;
                    dVar = this.M;
                    if (dVar == null) {
                        dVar = new d(0);
                        this.M = dVar;
                    }
                    dVar.b = cVar;
                    dVar5 = this.N;
                    if (dVar5 == null) {
                        dVar5 = new d(1);
                        this.N = dVar5;
                    }
                    dVar5.b = cVar;
                    DineoutOfferDetailsBottomSheetConfig dineoutOfferDetailsBottomSheetConfigR3 = cVar.R3();
                    zBooleanValue2 = ((Boolean) cVar.f46847l.getF87262a()).booleanValue();
                    dineoutOfferDetailsBottomSheetConfig = dineoutOfferDetailsBottomSheetConfigR3;
                } else {
                    j4 = 14;
                    j5 = 13;
                    zBooleanValue = false;
                    zBooleanValue2 = false;
                    dVar6 = null;
                    str3 = null;
                    dVar = null;
                    dVar5 = null;
                    charSequence = null;
                    dineoutOfferDetailsBottomSheetConfig = null;
                }
                if (j8 != 0) {
                    j2 |= zBooleanValue ? 32L : 16L;
                }
                if ((j2 & j7) != 0) {
                    j2 |= zBooleanValue2 ? 128L : 64L;
                }
                float dimension = this.B.getResources().getDimension(zBooleanValue ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_18dp);
                ConstraintLayout constraintLayout = this.J;
                float dimension2 = zBooleanValue2 ? constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_52dp) : constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                if (dineoutOfferDetailsBottomSheetConfig != null) {
                    String str10 = dineoutOfferDetailsBottomSheetConfig.f46830d;
                    String str11 = dineoutOfferDetailsBottomSheetConfig.f46828a;
                    long j9 = j2;
                    String str12 = dineoutOfferDetailsBottomSheetConfig.f46832f;
                    String str13 = dineoutOfferDetailsBottomSheetConfig.b;
                    f3 = dimension2;
                    str6 = str12;
                    d dVar7 = dVar6;
                    str7 = str13;
                    j2 = j9;
                    str9 = str10;
                    str8 = str11;
                    z = zBooleanValue2;
                    f2 = dimension;
                    dVar4 = dVar7;
                } else {
                    f3 = dimension2;
                    z = zBooleanValue2;
                    str6 = null;
                    str8 = null;
                    str9 = null;
                    f2 = dimension;
                    dVar4 = dVar6;
                    str7 = null;
                }
            } else {
                j7 = 12;
                j4 = 14;
                j5 = 13;
                f2 = 0.0f;
                f3 = 0.0f;
                str6 = null;
                str7 = null;
                dVar4 = null;
                str3 = null;
                zBooleanValue = false;
                dVar = null;
                dVar5 = null;
                charSequence = null;
                z = false;
                str8 = null;
                str9 = null;
            }
            if ((j2 & j5) != 0) {
                ObservableField observableField = cVar != null ? cVar.p : null;
                R(0, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & j4) == 0) {
                str5 = str6;
                f4 = f3;
                num = null;
            } else {
                ObservableField observableField2 = cVar != null ? cVar.f46846k : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str5 = str6;
                    f4 = f3;
                    num = (Integer) observableField2.e();
                } else {
                    str5 = str6;
                    f4 = f3;
                    num = null;
                }
            }
            z2 = zBooleanValue;
            str4 = str8;
            dVar3 = dVar5;
            dVar2 = dVar4;
            str2 = str7;
            str = str9;
        } else {
            j3 = 0;
            j7 = 12;
            j4 = 14;
            j5 = 13;
            f2 = 0.0f;
            z = false;
            iF = 0;
            z2 = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            dVar = null;
            dVar2 = null;
            charSequence = null;
            dVar3 = null;
            num = null;
            j2 = j2;
            str5 = null;
        }
        if ((j2 & j7) != j3) {
            com.facebook.appevents.c.o0(this.w, dVar3);
            com.facebook.appevents.c.z0(this.y, z2);
            com.facebook.appevents.c.z0(this.z, z);
            in.swiggy.android.network.interceptors.v.A(this.J, f4);
            com.facebook.appevents.c.o0(this.K, dVar);
            com.bumptech.glide.d.y0(this.K, str);
            com.bumptech.glide.d.y0(this.A, str2);
            com.facebook.appevents.c.z0(this.A, z2);
            kotlin.jvm.internal.m.e0(this.B, f2);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.B, str3);
            com.bumptech.glide.d.y0(this.C, str4);
            com.facebook.appevents.c.o0(this.D, dVar2);
            com.bumptech.glide.d.y0(this.E, charSequence);
            com.bumptech.glide.d.y0(this.G, str5);
        }
        if ((j2 & j5) != j3) {
            kotlin.jvm.internal.m.d(this.w, iF);
        }
        if ((j2 & 8) != j3) {
            this.K.setButtonType(ButtonType.Primary);
        }
        if ((j2 & j4) == j3 || androidx.databinding.z.p < 16) {
            return;
        }
        this.D.setBackground(new ColorDrawable(num.intValue()));
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 8L;
        }
        C();
    }
}
