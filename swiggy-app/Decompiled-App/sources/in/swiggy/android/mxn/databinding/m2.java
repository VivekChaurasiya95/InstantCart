package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.dineout.restaurantlisting.ui.RibbonStripView;
import in.swiggy.dls.componentkit.positionrankingwidget.view.PositionRankingWidget;

/* JADX INFO: loaded from: classes6.dex */
public final class m2 extends androidx.databinding.z {
    public static final SparseIntArray K;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final RibbonStripView E;
    public final DlsTextView F;
    public final DlsTextView G;
    public in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n H;
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.g I;
    public long J;
    public final PositionRankingWidget w;
    public final LinearLayout x;
    public final DlsTextView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.media_card_container, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, K);
        PositionRankingWidget positionRankingWidget = (PositionRankingWidget) objArrX[10];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        RibbonStripView ribbonStripView = (RibbonStripView) objArrX[2];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[8];
        this.w = positionRankingWidget;
        this.x = linearLayout;
        this.y = dlsTextView;
        this.z = constraintLayout;
        this.A = appCompatImageView;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.D = dlsTextView4;
        this.E = ribbonStripView;
        this.F = dlsTextView5;
        this.G = dlsTextView6;
        this.J = -1L;
        positionRankingWidget.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        ribbonStripView.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        K(view);
        this.I = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this, 1);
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
            this.J |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar) {
        this.H = nVar;
        synchronized (this) {
            this.J |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        DoTextInfoV2 doTextInfoV2;
        DoTextInfoV2 doTextInfoV3;
        ThemeType themeType;
        Drawable drawable;
        boolean z;
        DoTextInfoV2 doTextInfoV4;
        int iT0;
        in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a aVar;
        DoTextInfoV2 doTextInfoV5;
        boolean z2;
        int i2;
        int i3;
        String str;
        DoTextInfoV2 doTextInfoV6;
        DoTextInfoV2 doTextInfoV7;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar2;
        float fFloatValue;
        float fFloatValue2;
        DoTextInfoV2 doTextInfoV8;
        DoTextInfoV2 doTextInfoV9;
        DoTextInfoV2 doTextInfoV10;
        in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a aVar3;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar4;
        boolean z3;
        int iR0;
        int i4;
        DoTextInfoV2 doTextInfoV11;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar5;
        synchronized (this) {
            j2 = this.J;
            j3 = 0;
            this.J = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar = this.H;
        long j4 = 7 & j2;
        long j5 = 6;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            if ((j2 & 6) != 0) {
                if (nVar != null) {
                    doTextInfoV9 = nVar.c0;
                    fFloatValue = ((Number) nVar.J.getF87262a()).floatValue();
                    aVar4 = nVar.M;
                    aVar5 = nVar.L;
                    str = (String) nVar.U.getF87262a();
                    themeType = nVar.W;
                    drawable = (Drawable) nVar.e1.getF87262a();
                    doTextInfoV4 = nVar.A0;
                    iT0 = nVar.T0();
                    iR0 = nVar.R0();
                    doTextInfoV10 = nVar.p0;
                    aVar3 = nVar.g1;
                    DoTextInfoV2 doTextInfoV12 = nVar.C0;
                    doTextInfoV3 = nVar.Y;
                    fFloatValue2 = ((Number) nVar.K.getF87262a()).floatValue();
                    doTextInfoV11 = nVar.Z;
                    i4 = nVar.c1;
                    doTextInfoV8 = doTextInfoV12;
                } else {
                    fFloatValue = 0.0f;
                    fFloatValue2 = 0.0f;
                    doTextInfoV8 = null;
                    doTextInfoV3 = null;
                    themeType = null;
                    drawable = null;
                    doTextInfoV4 = null;
                    iT0 = 0;
                    doTextInfoV9 = null;
                    doTextInfoV10 = null;
                    aVar3 = null;
                    aVar4 = null;
                    aVar5 = null;
                    str = null;
                    iR0 = 0;
                    i4 = 0;
                    doTextInfoV11 = null;
                }
                z3 = aVar4 != aVar5;
            } else {
                j2 = j2;
                j3 = 0;
                j5 = 6;
                fFloatValue = 0.0f;
                fFloatValue2 = 0.0f;
                doTextInfoV8 = null;
                doTextInfoV3 = null;
                themeType = null;
                drawable = null;
                doTextInfoV4 = null;
                iT0 = 0;
                doTextInfoV9 = null;
                doTextInfoV10 = null;
                aVar3 = null;
                aVar4 = null;
                z3 = false;
                str = null;
                iR0 = 0;
                i4 = 0;
                doTextInfoV11 = null;
            }
            ObservableBoolean observableBoolean = nVar != null ? nVar.p1 : null;
            DoTextInfoV2 doTextInfoV13 = doTextInfoV8;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                float f4 = fFloatValue;
                z2 = observableBoolean.b;
                f2 = fFloatValue2;
                aVar2 = aVar4;
                i2 = i4;
                doTextInfoV7 = doTextInfoV9;
                f3 = f4;
                z = z3;
                i3 = iR0;
                doTextInfoV6 = doTextInfoV10;
                aVar = aVar3;
                doTextInfoV5 = doTextInfoV11;
                doTextInfoV2 = doTextInfoV13;
            } else {
                z = z3;
                i3 = iR0;
                doTextInfoV6 = doTextInfoV10;
                aVar = aVar3;
                f2 = fFloatValue2;
                doTextInfoV5 = doTextInfoV11;
                doTextInfoV2 = doTextInfoV13;
                aVar2 = aVar4;
                i2 = i4;
                doTextInfoV7 = doTextInfoV9;
                f3 = fFloatValue;
                z2 = false;
            }
        } else {
            j2 = j2;
            j3 = 0;
            j5 = 6;
            f2 = 0.0f;
            doTextInfoV2 = null;
            doTextInfoV3 = null;
            themeType = null;
            drawable = null;
            z = false;
            doTextInfoV4 = null;
            iT0 = 0;
            aVar = null;
            doTextInfoV5 = null;
            z2 = false;
            i2 = 0;
            i3 = 0;
            str = null;
            doTextInfoV6 = null;
            doTextInfoV7 = null;
            aVar2 = null;
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j2 & j5) != j3) {
            this.w.setDataModel(aVar);
            kotlin.jvm.internal.m.d(this.x, i2);
            com.facebook.appevents.cloudbridge.c.b0(this.y, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.y, doTextInfoV3, false);
            kotlin.jvm.internal.m.k0(iT0, this.z);
            kotlin.jvm.internal.m.c0(i3, this.z);
            kotlin.jvm.internal.m.i0(this.z, f3);
            kotlin.jvm.internal.m.f0(this.z, f3);
            kotlin.jvm.internal.m.e0(this.z, f2);
            com.google.android.play.core.splitinstall.l.J(this.A, str, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.facebook.appevents.cloudbridge.c.b0(this.B, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.B, doTextInfoV2, false);
            com.facebook.appevents.cloudbridge.c.b0(this.C, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.C, doTextInfoV4, false);
            com.facebook.appevents.cloudbridge.c.b0(this.D, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.D, doTextInfoV5, false);
            com.facebook.appevents.c.z0(this.E, z);
            this.E.setDataModel(aVar2);
            com.facebook.appevents.cloudbridge.c.b0(this.E, themeType);
            com.facebook.appevents.cloudbridge.c.b0(this.F, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.F, doTextInfoV7, false);
            com.facebook.appevents.cloudbridge.c.b0(this.G, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.G, doTextInfoV6, false);
        }
        if ((j2 & 4) != j3) {
            ConstraintLayout constraintLayout = this.z;
            in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = this.I;
            int i5 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            constraintLayout.getClass();
            constraintLayout.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(12, gVar, constraintLayout));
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
            this.J = 4L;
        }
        C();
    }
}
