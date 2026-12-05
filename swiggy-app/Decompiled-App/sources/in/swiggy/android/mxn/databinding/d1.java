package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final SwiggyImageView A;
    public final ConstraintLayout B;
    public final SwiggyImageView C;
    public final SwiggyTextView D;
    public in.swiggy.android.mxn.feature.home.fliptext.c E;
    public c1 F;
    public long G;
    public final DLSLottieAnimationView w;
    public final SwiggyImageView x;
    public final ConstraintLayout y;
    public final DLSLottieAnimationView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.icon_view, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, H);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[6];
        SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[5];
        SwiggyImageView swiggyImageView3 = (SwiggyImageView) objArrX[3];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[4];
        this.w = dLSLottieAnimationView;
        this.x = swiggyImageView;
        this.y = constraintLayout;
        this.z = dLSLottieAnimationView2;
        this.A = swiggyImageView2;
        this.B = constraintLayout2;
        this.C = swiggyImageView3;
        this.D = swiggyTextView;
        this.G = -1L;
        dLSLottieAnimationView.setTag(null);
        swiggyImageView.setTag(null);
        constraintLayout.setTag(null);
        dLSLottieAnimationView2.setTag(null);
        swiggyImageView2.setTag(null);
        constraintLayout2.setTag(null);
        swiggyImageView3.setTag(null);
        swiggyTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.E = (in.swiggy.android.mxn.feature.home.fliptext.c) obj;
        synchronized (this) {
            this.G |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        c1 c1Var;
        String str;
        Drawable drawable;
        String str2;
        String str3;
        Drawable drawable2;
        CharSequence charSequence;
        String str4;
        String str5;
        String str6;
        String str7;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        boolean zBooleanValue;
        int i9;
        boolean z2;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        int i14;
        int i15;
        int i16;
        int i17;
        String str8;
        long j4;
        Drawable drawable3;
        c1 c1Var2;
        String str9;
        Drawable drawable4;
        String str10;
        String str11;
        SpannableStringBuilder spannableStringBuilder;
        String str12;
        String str13;
        String str14;
        String str15;
        int i18;
        int i19;
        boolean z4;
        boolean zBooleanValue2;
        int i20;
        int i21;
        int i22;
        int placeHolderImageRes;
        int i23;
        int i24;
        int i25;
        boolean z5;
        boolean z6;
        int i26;
        int i27;
        boolean zBooleanValue3;
        int i28;
        String str16;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.mxn.feature.home.fliptext.c cVar = this.E;
        long j5 = 3;
        long j6 = j2 & 3;
        CharSequence charSequence2 = null;
        boolean z7 = false;
        Object[] objArr = 0;
        if (j6 != 0) {
            if (cVar != null) {
                charSequence2 = cVar.x;
                drawable4 = (Drawable) cVar.S.getF87262a();
                i20 = cVar.B;
                i21 = cVar.D;
                i6 = cVar.f58964m;
                i7 = cVar.f58963l;
                boolean z8 = cVar.I;
                c1Var2 = this.F;
                if (c1Var2 == null) {
                    c1Var2 = new c1(objArr == true ? 1 : 0);
                    this.F = c1Var2;
                }
                c1Var2.b = cVar;
                str16 = cVar.w;
                zBooleanValue2 = ((Boolean) cVar.U.getF87262a()).booleanValue();
                str9 = (String) cVar.T.getF87262a();
                String str17 = (String) cVar.R.getF87262a();
                boolean zBooleanValue4 = ((Boolean) cVar.W.getF87262a()).booleanValue();
                str10 = str17;
                i22 = cVar.J;
                String str18 = cVar.L;
                placeHolderImageRes = cVar.getPlaceHolderImageRes();
                str11 = str18;
                i23 = cVar.F;
                i24 = cVar.z;
                spannableStringBuilder = cVar.K;
                i25 = cVar.G;
                str12 = cVar.M;
                z5 = zBooleanValue4;
                z6 = z8;
                String strA = in.swiggy.android.commons.utils.contextservice.c.a(cVar.r, cVar.f58962k.a().a(), cVar.A);
                i19 = cVar.Q;
                z4 = cVar.N;
                str13 = strA;
                str14 = cVar.P;
                i26 = cVar.y;
                i27 = cVar.H;
                zBooleanValue = ((Boolean) cVar.X.getF87262a()).booleanValue();
                zBooleanValue3 = ((Boolean) cVar.V.getF87262a()).booleanValue();
                str15 = cVar.O;
                i28 = cVar.C;
                i18 = cVar.E;
                drawable3 = (Drawable) cVar.v.getF87262a();
            } else {
                drawable3 = null;
                c1Var2 = null;
                str9 = null;
                drawable4 = null;
                str10 = null;
                str11 = null;
                spannableStringBuilder = null;
                str12 = null;
                str13 = null;
                str14 = null;
                str15 = null;
                i18 = 0;
                i19 = 0;
                z4 = false;
                zBooleanValue2 = false;
                i20 = 0;
                i21 = 0;
                i6 = 0;
                i7 = 0;
                i22 = 0;
                placeHolderImageRes = 0;
                i23 = 0;
                i24 = 0;
                i25 = 0;
                z5 = false;
                z6 = false;
                i26 = 0;
                i27 = 0;
                zBooleanValue = false;
                zBooleanValue3 = false;
                i28 = 0;
                str16 = null;
            }
            if (j6 != 0) {
                j2 |= z6 ? 40L : 20L;
            }
            i16 = i19;
            z3 = zBooleanValue2;
            i15 = z6 ? 8388629 : 16;
            i12 = i20;
            i9 = i21;
            i14 = i22;
            i10 = placeHolderImageRes;
            i3 = i23;
            str3 = str12;
            i17 = z6 ? 4 : 2;
            i11 = i27;
            z2 = zBooleanValue3;
            i13 = i28;
            drawable = drawable3;
            i5 = i18;
            c1Var = c1Var2;
            str6 = str9;
            charSequence = charSequence2;
            str = str16;
            drawable2 = drawable4;
            j2 = j2;
            str7 = str10;
            i8 = i24;
            charSequence2 = spannableStringBuilder;
            z7 = z5;
            str8 = str13;
            str2 = str14;
            i4 = i26;
            str4 = str15;
            z = z4;
            i2 = i25;
            str5 = str11;
        } else {
            j3 = 0;
            j5 = 3;
            c1Var = null;
            str = null;
            drawable = null;
            str2 = null;
            str3 = null;
            drawable2 = null;
            charSequence = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            z = false;
            zBooleanValue = false;
            i9 = 0;
            z2 = false;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            z3 = false;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
            str8 = null;
        }
        if ((j2 & j5) != j3) {
            j4 = j2;
            com.facebook.appevents.c.z0(this.w, z7);
            com.facebook.appevents.c.k0(this.w, i2);
            com.facebook.appevents.c.l0(this.w, i3);
            int i29 = i5;
            int i30 = i6;
            int i31 = i7;
            int i32 = i8;
            in.swiggy.android.commonsui.bindingadapters.u.v(this.w, str, i32, i4, drawable, "Test", null, str2, Boolean.valueOf(z), str3, null, null);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.x, i31);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.x, i30);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
            com.google.android.play.core.splitinstall.l.F(this.x, str8, i31, i30, drawable2, bucketKey$BucketKeyValue);
            com.facebook.appevents.c.o0(this.y, c1Var);
            com.facebook.appevents.c.k0(this.y, i30);
            com.facebook.appevents.c.l0(this.y, i31);
            com.facebook.appevents.c.z0(this.z, zBooleanValue);
            com.facebook.appevents.c.k0(this.z, i29);
            int i33 = i9;
            com.facebook.appevents.c.l0(this.z, i33);
            in.swiggy.android.commonsui.bindingadapters.u.v(this.z, charSequence, i32, i4, drawable, "Test", null, str4, Boolean.valueOf(z), str5, null, null);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.A, i33);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.A, i29);
            com.facebook.appevents.c.z0(this.A, z2);
            float f2 = i29;
            int i34 = i10;
            com.google.android.play.core.splitinstall.l.F(this.A, str6, i33, f2, new ColorDrawable(i34), bucketKey$BucketKeyValue);
            kotlin.jvm.internal.m.f0(this.B, i11);
            int i35 = i12;
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.C, i35);
            int i36 = i13;
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.C, i36);
            com.facebook.appevents.c.z0(this.C, z3);
            com.google.android.play.core.splitinstall.l.F(this.C, str7, i35, i36, new ColorDrawable(i34), bucketKey$BucketKeyValue);
            kotlin.jvm.internal.m.g0(this.D, i14);
            this.D.setGravity(i15);
            com.bumptech.glide.d.y0(this.D, charSequence2);
            this.D.setTextColor(i16);
            if (androidx.databinding.z.p >= 17) {
                this.D.setTextAlignment(i17);
            }
        } else {
            j4 = j2;
        }
        if ((j4 & 2) != j3) {
            ConstraintLayout constraintLayout = this.y;
            com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.mxn.n.action_open), null, null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 2L;
        }
        C();
    }
}
