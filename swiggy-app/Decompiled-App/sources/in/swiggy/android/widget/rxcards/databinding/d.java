package in.swiggy.android.widget.rxcards.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyTextView;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z T;
    public final ConstraintLayout A;
    public final ImageView B;
    public final CardView C;
    public final SwiggyTextView D;
    public final a E;
    public final LinearLayout F;
    public final DlsTextView G;
    public final RelativeLayout H;
    public final DlsTextView I;
    public final AppCompatImageView J;
    public final AppCompatImageView K;
    public final LinearLayout L;
    public in.swiggy.android.widget.rxcards.viewmodels.item.k M;
    public final r N;
    public final q O;
    public final s P;
    public final p Q;
    public final o R;
    public long S;
    public final SwiggyTextView w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final LinearLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(21);
        T = zVar;
        zVar.Q(3, new String[]{"offer_header_new_layout"}, new int[]{15}, new int[]{in.swiggy.android.widget.rxcards.f.offer_header_new_layout});
        zVar.Q(4, new String[]{"one_benefits_top_layout"}, new int[]{16}, new int[]{in.swiggy.android.widget.rxcards.f.one_benefits_top_layout});
        zVar.Q(5, new String[]{"ads_tag_item"}, new int[]{17}, new int[]{in.swiggy.android.widget.rxcards.f.ads_tag_item});
        zVar.Q(8, new String[]{"offer_header_layout"}, new int[]{18}, new int[]{in.swiggy.android.widget.rxcards.f.offer_header_layout});
        zVar.Q(9, new String[]{"offer_header_horizontal_layout"}, new int[]{19}, new int[]{in.swiggy.android.widget.rxcards.f.offer_header_horizontal_layout});
        zVar.Q(14, new String[]{"one_benefits_bottom_layout"}, new int[]{20}, new int[]{in.swiggy.android.widget.rxcards.f.one_benefits_bottom_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 21, T, null);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[8];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[2];
        CardView cardView = (CardView) objArrX[1];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[10];
        a aVar = (a) objArrX[17];
        LinearLayout linearLayout4 = (LinearLayout) objArrX[14];
        DlsTextView dlsTextView = (DlsTextView) objArrX[12];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[13];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[11];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[7];
        LinearLayout linearLayout5 = (LinearLayout) objArrX[4];
        this.w = swiggyTextView;
        this.x = linearLayout;
        this.y = linearLayout2;
        this.z = linearLayout3;
        this.A = constraintLayout;
        this.B = imageView;
        this.C = cardView;
        this.D = swiggyTextView2;
        this.E = aVar;
        this.F = linearLayout4;
        this.G = dlsTextView;
        this.H = relativeLayout;
        this.I = dlsTextView2;
        this.J = appCompatImageView;
        this.K = appCompatImageView2;
        this.L = linearLayout5;
        this.S = -1L;
        swiggyTextView.setTag(null);
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
        linearLayout3.setTag(null);
        constraintLayout.setTag(null);
        imageView.setTag(null);
        cardView.setTag(null);
        r rVar = (r) objArrX[20];
        this.N = rVar;
        if (rVar != null) {
            rVar.f10148k = this;
        }
        q qVar = (q) objArrX[15];
        this.O = qVar;
        if (qVar != null) {
            qVar.f10148k = this;
        }
        s sVar = (s) objArrX[16];
        this.P = sVar;
        if (sVar != null) {
            sVar.f10148k = this;
        }
        p pVar = (p) objArrX[18];
        this.Q = pVar;
        if (pVar != null) {
            pVar.f10148k = this;
        }
        o oVar = (o) objArrX[19];
        this.R = oVar;
        if (oVar != null) {
            oVar.f10148k = this;
        }
        swiggyTextView2.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        linearLayout4.setTag(null);
        dlsTextView.setTag(null);
        relativeLayout.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        linearLayout5.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.S |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.O.J(lifecycleOwner);
        this.P.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.Q.J(lifecycleOwner);
        this.R.J(lifecycleOwner);
        this.N.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.M = (in.swiggy.android.widget.rxcards.viewmodels.item.k) obj;
        synchronized (this) {
            this.S |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        long j4;
        int i2;
        int i3;
        Font font;
        int i4;
        String str;
        int i5;
        Drawable drawable;
        int i6;
        String str2;
        in.swiggy.android.widget.rxcards.viewmodels.item.v vVar;
        int i7;
        Function0 function0;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str3;
        String str4;
        Font font2;
        boolean z6;
        int i10;
        in.swiggy.android.widget.commons.offers.b bVar;
        int i11;
        int i12;
        boolean z7;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str5;
        boolean z8;
        boolean z9;
        boolean z10;
        String str6;
        boolean z11;
        int i18;
        String strF;
        in.swiggy.android.widget.rxcards.viewmodels.item.w wVar;
        in.swiggy.android.widget.rxcards.viewmodels.item.w wVar2;
        Drawable drawable2;
        int i19;
        boolean z12;
        in.swiggy.android.widget.commons.offers.b bVar2;
        String str7;
        boolean z13;
        Function0 function0A1;
        boolean z14;
        int i20;
        boolean z15;
        boolean z16;
        int iV0;
        boolean z17;
        int i21;
        int i22;
        String strR0;
        int i23;
        int i24;
        int iT0;
        in.swiggy.android.widget.rxcards.viewmodels.item.v vVar2;
        boolean z18;
        Font font3;
        String str8;
        int i25;
        int i26;
        int i27;
        int i28;
        synchronized (this) {
            j2 = this.S;
            j3 = 0;
            this.S = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.item.k kVar = this.M;
        long j5 = 6;
        long j6 = j2 & 6;
        if (j6 != 0) {
            if (kVar != null) {
                function0A1 = kVar.a1();
                z14 = kVar.v;
                i20 = kVar.T;
                z15 = kVar.O;
                z16 = kVar.A;
                iV0 = kVar.V0();
                int i29 = kVar.S;
                boolean z19 = kVar.D;
                in.swiggy.android.widget.commons.offers.b bVar3 = kVar.G;
                String str9 = kVar.c0;
                boolean z20 = kVar.F;
                int i30 = kVar.V;
                int iY0 = kVar.Y0();
                in.swiggy.android.widget.rxcards.viewmodels.item.w wVar3 = kVar.X;
                boolean z21 = kVar.E;
                in.swiggy.android.widget.rxcards.viewmodels.item.w wVar4 = kVar.Y;
                int i31 = kVar.W;
                strR0 = kVar.R0();
                i23 = i31;
                i24 = kVar.R;
                in.swiggy.android.widget.rxcards.viewmodels.item.v vVar3 = kVar.H;
                iT0 = kVar.T0();
                vVar2 = vVar3;
                z18 = kVar.P;
                drawable2 = (Drawable) kVar.U.getF87262a();
                wVar = wVar3;
                i21 = i30;
                z13 = z20;
                str7 = str9;
                bVar2 = bVar3;
                z12 = z19;
                i19 = i29;
                z17 = z21;
                wVar2 = wVar4;
                i22 = iY0;
            } else {
                wVar = null;
                wVar2 = null;
                drawable2 = null;
                i19 = 0;
                z12 = false;
                bVar2 = null;
                str7 = null;
                z13 = false;
                function0A1 = null;
                z14 = false;
                i20 = 0;
                z15 = false;
                z16 = false;
                iV0 = 0;
                z17 = false;
                i21 = 0;
                i22 = 0;
                strR0 = null;
                i23 = 0;
                i24 = 0;
                iT0 = 0;
                vVar2 = null;
                z18 = false;
            }
            if (j6 != 0) {
                j2 |= z16 ? 65536L : 32768L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z12 ? 262144L : 131072L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z13 ? 16L : 8L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z17 ? 1052672L : 526336L;
            }
            float dimension = this.C.getResources().getDimension(z16 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
            boolean z22 = bVar2 != null ? bVar2.f69615l : false;
            if ((j2 & j5) != j3) {
                j2 |= z22 ? 16448L : 8224L;
            }
            Drawable drawable3 = drawable2;
            if (wVar != null) {
                i25 = wVar.f77982d;
                i26 = wVar.f77986h;
                i27 = wVar.b;
                i28 = wVar.f77983e;
                str8 = wVar.f77980a;
                font3 = wVar.f77981c;
            } else {
                font3 = null;
                str8 = null;
                i25 = 0;
                i26 = 0;
                i27 = 0;
                i28 = 0;
            }
            Font font4 = font3;
            if (wVar2 != null) {
                Font font5 = wVar2.f77981c;
                int i32 = wVar2.f77982d;
                int i33 = wVar2.f77984f;
                int i34 = wVar2.b;
                int i35 = i20;
                function0 = function0A1;
                vVar = vVar2;
                z6 = z17;
                j4 = j2;
                z2 = z22;
                i9 = i35;
                i13 = i23;
                i14 = i25;
                i15 = i26;
                i16 = i27;
                i17 = i28;
                f2 = dimension;
                str3 = str7;
                i11 = i21;
                i6 = i22;
                i12 = i24;
                z7 = z18;
                drawable = drawable3;
                str4 = str8;
                i10 = i19;
                z3 = z12;
                bVar = bVar2;
                z4 = z15;
                i4 = iT0;
                font2 = font4;
                font = font5;
                i8 = i33;
                str = wVar2.f77980a;
                i5 = wVar2.f77985g;
                i3 = iV0;
                i2 = i32;
                z = z13;
                str2 = strR0;
                z5 = z14;
                i7 = i34;
            } else {
                int i36 = i20;
                function0 = function0A1;
                vVar = vVar2;
                z6 = z17;
                j4 = j2;
                z2 = z22;
                i9 = i36;
                i3 = iV0;
                i13 = i23;
                i14 = i25;
                i15 = i26;
                i16 = i27;
                i17 = i28;
                i2 = 0;
                f2 = dimension;
                str3 = str7;
                z = z13;
                i11 = i21;
                i6 = i22;
                str2 = strR0;
                i12 = i24;
                z7 = z18;
                drawable = drawable3;
                str4 = str8;
                i10 = i19;
                z3 = z12;
                bVar = bVar2;
                z5 = z14;
                z4 = z15;
                i4 = iT0;
                font2 = font4;
                font = null;
                str = null;
                i5 = 0;
                i7 = 0;
                i8 = 0;
            }
        } else {
            j3 = 0;
            j5 = 6;
            f2 = 0.0f;
            j4 = j2;
            i2 = 0;
            i3 = 0;
            font = null;
            i4 = 0;
            str = null;
            i5 = 0;
            drawable = null;
            i6 = 0;
            str2 = null;
            vVar = null;
            i7 = 0;
            function0 = null;
            i8 = 0;
            i9 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            str3 = null;
            str4 = null;
            font2 = null;
            z6 = false;
            i10 = 0;
            bVar = null;
            i11 = 0;
            i12 = 0;
            z7 = false;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
        }
        long j7 = j4 & 4;
        if (j7 != j3 && j7 != j3) {
            j4 |= androidx.transition.o.b ? 256L : 128L;
        }
        if ((j4 & 4096) == j3 || kVar == null) {
            drawable = drawable;
            str5 = null;
        } else {
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = kVar.o;
            if (bVar4 != null) {
                String str10 = kVar.x.getData().mId;
                str10.getClass();
                strF = ((in.swiggy.android.discovery.datamanager.c) bVar4).f(str10);
            } else {
                strF = null;
            }
            if (strF != null && !StringsKt.T(strF)) {
                kVar.p0 = strF;
            }
            str5 = kVar.p0;
        }
        long j8 = j4 & j5;
        if (j8 != j3) {
            boolean z23 = z ? z2 : false;
            boolean z24 = z2 ? z6 : false;
            z8 = z3 ? z : false;
            z9 = z23;
            z10 = z24;
        } else {
            z8 = false;
            z9 = false;
            z10 = false;
        }
        boolean z25 = (j4 & 64) != j3 ? !z6 : false;
        boolean z26 = ((j4 & FileUtils.ONE_MB) == j3 || vVar == null) ? false : vVar.f77978f;
        String strX0 = ((j4 & 2048) == j3 || kVar == 0) ? null : kVar.X0();
        if (r15 != 0) {
            if (!z2) {
                z25 = false;
            }
            if (!z6) {
                str5 = strX0;
            }
            if (!z6) {
                z26 = false;
            }
            if (j8 != j3) {
                j4 = z25 ? j4 | FileUtils.ONE_KB : j4 | 512;
            }
            str6 = str5;
        } else {
            z26 = false;
            z25 = false;
            str6 = null;
        }
        boolean z27 = (j4 & FileUtils.ONE_KB) != j3 ? !z : false;
        long j9 = j4 & j5;
        if (j9 != j3) {
            if (!z25) {
                z27 = false;
            }
            z11 = z27;
        } else {
            z11 = false;
        }
        if (j9 != j3) {
            in.swiggy.android.widget.rxcards.viewmodels.item.v vVar4 = vVar;
            kotlin.jvm.internal.m.X(this.w, i5);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.w, font);
            SwiggyTextView swiggyTextView = this.w;
            int iW = in.swiggy.android.network.interceptors.v.w(i8);
            swiggyTextView.setPadding(iW, iW, iW, iW);
            com.bumptech.glide.d.y0(this.w, str);
            this.w.setTextColor(i7);
            this.w.setTextSize(0, i2);
            com.facebook.appevents.c.z0(this.x, z9);
            com.facebook.appevents.c.z0(this.y, z11);
            com.facebook.appevents.c.z0(this.z, z10);
            com.facebook.appevents.c.o0(this.A, function0);
            com.facebook.appevents.c.k0(this.A, i6);
            com.facebook.appevents.c.k0(this.B, i4);
            com.facebook.appevents.c.l0(this.B, i3);
            com.google.android.play.core.splitinstall.l.J(this.B, str2, drawable, BucketKey$BucketKeyValue.MODERATE_HIGH);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.X(this.B, i9);
            kotlin.jvm.internal.m.j0(this.C, f2);
            float f3 = i12;
            kotlin.jvm.internal.m.i0(this.C, f3);
            this.C.setRadius(i11);
            this.N.Z(vVar4);
            in.swiggy.android.widget.commons.offers.b bVar5 = bVar;
            this.O.Z(bVar5);
            this.P.Z(vVar4);
            this.Q.Z(bVar5);
            this.R.Z(bVar5);
            int i37 = i10;
            this.D.setGravity(i37);
            this.D.setMaxLines(i15);
            kotlin.jvm.internal.m.i0(this.D, f3);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.D, font2);
            kotlin.jvm.internal.m.j0(this.D, i17);
            com.bumptech.glide.d.y0(this.D, str4);
            this.D.setTextColor(i16);
            i18 = 0;
            this.D.setTextSize(0, i14);
            kotlin.jvm.internal.m.i0(this.F, f3);
            com.facebook.appevents.c.z0(this.F, z26);
            this.G.setGravity(i37);
            com.bumptech.glide.d.y0(this.G, str3);
            boolean z28 = z6;
            com.facebook.appevents.c.z0(this.G, z28);
            com.facebook.appevents.c.z0(this.H, z5);
            kotlin.jvm.internal.m.j0(this.H, i13);
            this.I.setGravity(i37);
            com.bumptech.glide.d.y0(this.I, str6);
            DlsTextView dlsTextView = this.I;
            Drawable drawableQ = com.bumptech.glide.e.q(dlsTextView.getContext(), in.swiggy.android.widget.commons.f.ic_bolt_listing);
            if (drawableQ != null) {
                if (!z7) {
                    drawableQ = null;
                }
                dlsTextView.setCompoundDrawablesWithIntrinsicBounds(drawableQ, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            kotlin.jvm.internal.m.i0(this.J, f3);
            com.facebook.appevents.c.z0(this.J, z28);
            com.facebook.appevents.c.z0(this.K, z4);
            com.facebook.appevents.c.z0(this.L, z8);
        } else {
            i18 = 0;
        }
        if ((j4 & 4) != j3) {
            kotlin.jvm.internal.m.d(this.w, androidx.transition.o.b ? 8 : i18);
        }
        this.O.h();
        this.P.h();
        this.E.h();
        this.Q.h();
        this.R.h();
        this.N.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.S != 0) {
                    return true;
                }
                return this.O.p() || this.P.p() || this.E.p() || this.Q.p() || this.R.p() || this.N.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.S = 4L;
        }
        this.O.t();
        this.P.t();
        this.E.t();
        this.Q.t();
        this.R.t();
        this.N.t();
        C();
    }
}
