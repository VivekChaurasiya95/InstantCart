package in.swiggy.android.mxn.databinding;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class o2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z N;
    public final s2 A;
    public final AppCompatImageView B;
    public final DlsIcon C;
    public final p2 D;
    public final LinearLayout E;
    public final in.swiggy.android.widget.commons.databinding.h F;
    public final DlsTextView G;
    public final DlsTextView H;
    public Integer I;
    public in.swiggy.android.mxn.feature.stackedwidget.cta.a J;
    public in.swiggy.android.widget.commons.cardheader.b K;
    public final Space L;
    public long M;
    public final in.swiggy.android.widget.commons.databinding.h w;
    public final LinearLayout x;
    public final q2 y;
    public final t2 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(14);
        N = zVar;
        int i2 = in.swiggy.android.widget.commons.g.separator_config;
        zVar.Q(1, new String[]{"separator_config", "separator_config"}, new int[]{8, 13}, new int[]{i2, i2});
        zVar.Q(2, new String[]{"stacked_widget_dineout_inline_cta", "stacked_widget_im_cta", "stacked_widget_im_gradient_cta", "stacked_widget_food_cta"}, new int[]{9, 10, 11, 12}, new int[]{in.swiggy.android.mxn.l.stacked_widget_dineout_inline_cta, in.swiggy.android.mxn.l.stacked_widget_im_cta, in.swiggy.android.mxn.l.stacked_widget_im_gradient_cta, in.swiggy.android.mxn.l.stacked_widget_food_cta});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, N, null);
        in.swiggy.android.widget.commons.databinding.h hVar = (in.swiggy.android.widget.commons.databinding.h) objArrX[13];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        q2 q2Var = (q2) objArrX[12];
        t2 t2Var = (t2) objArrX[11];
        s2 s2Var = (s2) objArrX[10];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        DlsIcon dlsIcon = (DlsIcon) objArrX[6];
        p2 p2Var = (p2) objArrX[9];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[2];
        in.swiggy.android.widget.commons.databinding.h hVar2 = (in.swiggy.android.widget.commons.databinding.h) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        this.w = hVar;
        this.x = linearLayout;
        this.y = q2Var;
        this.z = t2Var;
        this.A = s2Var;
        this.B = appCompatImageView;
        this.C = dlsIcon;
        this.D = p2Var;
        this.E = linearLayout2;
        this.F = hVar2;
        this.G = dlsTextView;
        this.H = dlsTextView2;
        this.M = -1L;
        if (hVar != null) {
            hVar.f10148k = this;
        }
        linearLayout.setTag(null);
        if (q2Var != null) {
            q2Var.f10148k = this;
        }
        if (t2Var != null) {
            t2Var.f10148k = this;
        }
        if (s2Var != null) {
            s2Var.f10148k = this;
        }
        appCompatImageView.setTag(null);
        dlsIcon.setTag(null);
        if (p2Var != null) {
            p2Var.f10148k = this;
        }
        linearLayout2.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        Space space = (Space) objArrX[3];
        this.L = space;
        space.setTag(null);
        if (hVar2 != null) {
            hVar2.f10148k = this;
        }
        dlsTextView.setTag(null);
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
                this.M |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (172 == i2) {
            this.I = (Integer) obj;
            synchronized (this) {
                this.M |= 64;
            }
            c(172);
            C();
            return true;
        }
        if (225 == i2) {
            this.J = (in.swiggy.android.mxn.feature.stackedwidget.cta.a) obj;
            synchronized (this) {
                this.M |= 128;
            }
            c(225);
            C();
            return true;
        }
        if (3 != i2) {
            return false;
        }
        this.K = (in.swiggy.android.widget.commons.cardheader.b) obj;
        synchronized (this) {
            this.M |= 256;
        }
        c(3);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        float f2;
        float f3;
        float f4;
        TextStyleV2 textStyleV2;
        Drawable drawable;
        in.swiggy.android.mxn.bindingadapters.x xVar;
        in.swiggy.android.widget.commons.i iVar;
        TextColor textColor;
        in.swiggy.android.widget.commons.i iVar2;
        String str;
        String str2;
        IconColor iconColor;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        long j5;
        boolean z11;
        boolean z12;
        boolean z13;
        TextColor textColor2;
        float dimension;
        boolean z14;
        long j6;
        boolean z15;
        float f5;
        in.swiggy.android.mxn.bindingadapters.x xVar2;
        in.swiggy.android.widget.commons.i iVar3;
        String str3;
        in.swiggy.android.widget.commons.i iVar4;
        String str4;
        TextColor textColor3;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        Resources resources;
        int i2;
        Resources resources2;
        int i3;
        synchronized (this) {
            j2 = this.M;
            j3 = 0;
            this.M = 0L;
        }
        Integer num = this.I;
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar = this.J;
        in.swiggy.android.widget.commons.cardheader.b bVar = this.K;
        long j7 = 576;
        int iF = (j2 & 576) != 0 ? androidx.databinding.z.F(num) : 0;
        long j8 = 640;
        long j9 = j2 & 640;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if (aVar != null) {
                xVar2 = aVar.J;
                iVar3 = aVar.F;
                str3 = aVar.y;
                z17 = aVar.f59148m;
                in.swiggy.android.widget.commons.i iVar5 = aVar.G;
                boolean z24 = aVar.r;
                float f7 = aVar.q;
                j4 = 134217728;
                boolean z25 = aVar.z;
                TextColor textColor4 = aVar.w;
                z21 = aVar.A;
                z22 = aVar.B;
                str4 = aVar.x;
                z16 = aVar.C;
                z23 = z25;
                textColor3 = textColor4;
                z20 = z24;
                f5 = f7;
                iVar4 = iVar5;
                z19 = z20;
                z18 = z17;
            } else {
                j4 = 134217728;
                f5 = 0.0f;
                xVar2 = null;
                iVar3 = null;
                str3 = null;
                iVar4 = null;
                str4 = null;
                textColor3 = null;
                z16 = false;
                z17 = false;
                z18 = false;
                z19 = false;
                z20 = false;
                z21 = false;
                z22 = false;
                z23 = false;
            }
            if (j9 != 0) {
                j2 |= z17 ? 137438961664L : 68719480832L;
            }
            if ((j2 & j8) != j3) {
                j2 |= z19 ? 2717908992L : 1358954496L;
            }
            if ((j2 & 4194304) != j3) {
                j2 = z18 ? j2 | 34359738368L : j2 | 17179869184L;
            }
            if ((j2 & j8) != j3) {
                j2 |= z20 ? 131072L : 65536L;
            }
            if ((j2 & j8) != j3) {
                j2 |= z16 ? 8390656L : 4195328L;
            }
            boolean z26 = z16;
            LinearLayout linearLayout = this.x;
            if (z19) {
                resources = linearLayout.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.margin_16dp;
            } else {
                resources = linearLayout.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            }
            float dimension2 = resources.getDimension(i2);
            TextStyleV2 textStyleV3 = z19 ? TextStyleV2.BODY1_NEUTRAL_BOLD : TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            Drawable drawableQ = z19 ? com.bumptech.glide.e.q(this.x.getContext(), in.swiggy.android.mxn.j.giftable_stack_footer_cta_bg) : null;
            boolean z27 = !z18;
            boolean z28 = !z23;
            IconColor iconColor2 = z20 ? IconColor.GIFTABLE_SECONDARY : IconColor.COLOR_PRIMARY;
            LinearLayout linearLayout2 = this.E;
            if (z26) {
                resources2 = linearLayout2.getResources();
                i3 = in.swiggy.android.commonsui.ui.g.dimen_8dp;
            } else {
                resources2 = linearLayout2.getResources();
                i3 = in.swiggy.android.mxn.i.dimen_16dp;
            }
            float dimension3 = resources2.getDimension(i3);
            if ((j2 & j8) != j3) {
                j2 = !z18 ? j2 | 32768 : j2 | 16384;
            }
            if ((j2 & j8) != j3) {
                j2 = !z23 ? j2 | j4 : j2 | 67108864;
            }
            z = z26;
            z7 = z28;
            z4 = z17;
            iconColor = iconColor2;
            z3 = z22;
            iVar = iVar3;
            z5 = z18;
            f4 = f5;
            str = str4;
            drawable = drawableQ;
            z6 = z27;
            f3 = dimension3;
            iVar2 = iVar4;
            z2 = z21;
            f2 = dimension2;
            str2 = str3;
            textColor = textColor3;
            xVar = xVar2;
            textStyleV2 = textStyleV3;
        } else {
            j3 = 0;
            j7 = 576;
            j8 = 640;
            j4 = 134217728;
            j2 = j2;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            textStyleV2 = null;
            drawable = null;
            xVar = null;
            iVar = null;
            textColor = null;
            iVar2 = null;
            str = null;
            str2 = null;
            iconColor = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        }
        String str5 = ((j2 & 768) == j3 || bVar == null) ? null : bVar.s;
        boolean z29 = (j2 & 32768) != j3 ? !z : false;
        boolean z30 = (j2 & j4) != j3 ? !z3 : false;
        if ((j2 & 85899354112L) != j3) {
            z9 = ((j2 & 68719476736L) == j3 || aVar == null) ? false : aVar.n;
            boolean z31 = ((j2 & 17179869184L) == j3 || aVar == null) ? false : aVar.n;
            if ((j2 & 8192) == j3 || aVar == null) {
                z10 = z31;
                z8 = false;
            } else {
                z10 = z31;
                z8 = aVar.s;
            }
        } else {
            str5 = str5;
            z8 = false;
            z9 = false;
            z10 = false;
        }
        long j10 = j2 & j8;
        if (j10 != j3) {
            boolean z32 = z4 ? z8 : false;
            boolean z33 = z6 ? z29 : false;
            if (!z7) {
                z30 = false;
            }
            if (z4) {
                z9 = true;
            }
            if (j10 != j3) {
                j2 = z9 ? j2 | 8589934592L : j2 | 4294967296L;
            }
            z12 = z30;
            z11 = z33;
            j5 = j2;
            z13 = z32;
        } else {
            j5 = j2;
            z11 = false;
            z12 = false;
            z9 = false;
            z13 = false;
        }
        long j11 = j5 & 4194304;
        if (j11 != j3) {
            if (z5) {
                z10 = true;
            }
            if (j11 != j3) {
                j5 |= z10 ? 524288L : 262144L;
            }
            textColor2 = textColor;
            LinearLayout linearLayout3 = this.E;
            dimension = z10 ? linearLayout3.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp) : linearLayout3.getResources().getDimension(in.swiggy.android.commonsui.ui.g.margin_16dp);
        } else {
            textColor2 = textColor;
            dimension = 0.0f;
        }
        int i4 = ((j5 & j8) > j3 ? 1 : ((j5 & j8) == j3 ? 0 : -1));
        if (i4 != 0) {
            if (z) {
                dimension = this.E.getResources().getDimension(in.swiggy.android.commonsui.ui.g.margin_16dp);
            }
            f6 = dimension;
        } else {
            i4 = i4;
        }
        float f8 = f6;
        if ((j5 & 8589934592L) != j3) {
            if (aVar != null) {
                z8 = aVar.s;
            }
            z14 = !z8;
        } else {
            z14 = false;
        }
        if (i4 != 0) {
            if (!z9) {
                z14 = false;
            }
            if (i4 != 0) {
                j5 = z14 ? j5 | 2097152 : j5 | FileUtils.ONE_MB;
            }
            j6 = j5;
        } else {
            j6 = j5;
            z14 = false;
        }
        if ((j6 & 2097152) != j3) {
            z29 = !z;
        }
        long j12 = j6 & j8;
        if (j12 != j3) {
            if (!z14) {
                z29 = false;
            }
            z15 = z29;
        } else {
            z15 = false;
        }
        if (j12 != j3) {
            boolean z34 = z11;
            this.w.Z(iVar2);
            kotlin.jvm.internal.m.i0(this.x, f2);
            kotlin.jvm.internal.m.f0(this.x, f2);
            this.x.setBackground(drawable);
            com.facebook.appevents.c.o0(this.x, xVar);
            in.swiggy.android.network.interceptors.v.A(this.x, f4);
            com.facebook.appevents.c.W(this.x, str2, null, null, null, null);
            com.facebook.appevents.c.z0(this.y.f10142e, z3);
            this.y.Z(aVar);
            com.facebook.appevents.c.z0(this.z.f10142e, z13);
            this.z.a0(aVar);
            com.facebook.appevents.c.z0(this.A.f10142e, z15);
            this.A.a0(aVar);
            AppCompatImageView appCompatImageView = this.B;
            int i5 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            appCompatImageView.getClass();
            iconColor.getClass();
            try {
                Resources.Theme theme = appCompatImageView.getContext().getTheme();
                theme.getClass();
                int color = appCompatImageView.getContext().getColor(kotlin.jvm.internal.m.O(theme, iconColor.getColorAttr()));
                appCompatImageView.setImageTintList(ColorStateList.valueOf(color));
                appCompatImageView.setColorFilter(color);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("NativeMxNBindingAdapter", e2);
            }
            com.facebook.appevents.c.z0(this.B, z2);
            com.facebook.appevents.c.z0(this.C, z12);
            com.facebook.appevents.c.z0(this.D.f10142e, z);
            in.swiggy.android.network.interceptors.v.F(this.E, f8);
            in.swiggy.android.network.interceptors.v.A(this.E, f8);
            in.swiggy.android.network.interceptors.v.E(this.E, f3);
            com.facebook.appevents.c.z0(this.L, z34);
            this.F.Z(iVar);
            com.facebook.appevents.c.z0(this.G, z12);
            com.facebook.appevents.c.z0(this.H, z2);
            com.facebook.appevents.c.e0(this.H, textColor2);
            in.swiggy.android.commons.utils.c.X(this.H, textStyleV2);
            if (androidx.databinding.z.p >= 4) {
                this.x.setContentDescription(str);
            }
        }
        if ((j6 & j7) != j3) {
            int i6 = iF;
            kotlin.jvm.internal.m.d(this.x, i6);
            kotlin.jvm.internal.m.d(this.E, i6);
        }
        if ((j6 & 768) != j3) {
            this.y.getClass();
            this.z.Z(bVar);
            this.A.Z(bVar);
            this.D.Z(bVar);
            String str6 = str5;
            com.bumptech.glide.d.y0(this.G, str6);
            com.bumptech.glide.d.y0(this.H, str6);
        }
        this.F.h();
        this.D.h();
        this.A.h();
        this.z.h();
        this.y.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.M != 0) {
                    return true;
                }
                return this.F.p() || this.D.p() || this.A.p() || this.z.p() || this.y.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 512L;
        }
        this.F.t();
        this.D.t();
        this.A.t();
        this.z.t();
        this.y.t();
        this.w.t();
        C();
    }
}
