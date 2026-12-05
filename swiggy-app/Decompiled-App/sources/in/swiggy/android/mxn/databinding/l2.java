package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.dineout.restaurantlisting.ui.RibbonStripView;

/* JADX INFO: loaded from: classes6.dex */
public final class l2 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o C;
    public c1 D;
    public long E;
    public final ConstraintLayout w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final RibbonStripView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.media_card_container, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        RibbonStripView ribbonStripView = (RibbonStripView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        this.w = constraintLayout;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.z = ribbonStripView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.E = -1L;
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        ribbonStripView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
        this.C = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o) obj;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float fFloatValue;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar;
        DoTextInfoV2 doTextInfoV2;
        DoTextInfoV2 doTextInfoV3;
        String str;
        String str2;
        ThemeType themeType;
        DoTextInfoV2 doTextInfoV4;
        Drawable drawable;
        boolean z;
        int i2;
        int iR0;
        DoTextInfoV2 doTextInfoV5;
        String str3;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar2;
        c1 c1Var;
        int iT0;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o oVar = this.C;
        long j3 = j2 & 3;
        float fFloatValue2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        c1 c1Var2 = null;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar3 = null;
        if (j3 != 0) {
            if (oVar != null) {
                DoTextInfoV2 doTextInfoV6 = oVar.Y;
                fFloatValue2 = ((Number) oVar.J.getF87262a()).floatValue();
                in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar4 = oVar.M;
                aVar2 = oVar.L;
                str2 = (String) oVar.U.getF87262a();
                themeType = oVar.W;
                iT0 = oVar.T0();
                c1Var = this.D;
                if (c1Var == null) {
                    c1Var = new c1(9);
                    this.D = c1Var;
                }
                c1Var.b = oVar;
                iR0 = oVar.R0();
                doTextInfoV4 = oVar.Z;
                drawable = (Drawable) oVar.O.getF87262a();
                fFloatValue = ((Number) oVar.K.getF87262a()).floatValue();
                str3 = oVar.c0;
                doTextInfoV3 = oVar.X;
                doTextInfoV5 = doTextInfoV6;
                aVar3 = aVar4;
            } else {
                fFloatValue = 0.0f;
                doTextInfoV5 = null;
                str3 = null;
                doTextInfoV3 = null;
                aVar2 = null;
                str2 = null;
                themeType = null;
                c1Var = null;
                doTextInfoV4 = null;
                drawable = null;
                iT0 = 0;
                iR0 = 0;
            }
            boolean z2 = aVar3 != aVar2;
            String str4 = str3;
            doTextInfoV2 = doTextInfoV5;
            aVar = aVar3;
            c1Var2 = c1Var;
            i2 = iT0;
            z = z2;
            str = str4;
        } else {
            fFloatValue = 0.0f;
            aVar = null;
            doTextInfoV2 = null;
            doTextInfoV3 = null;
            str = null;
            str2 = null;
            themeType = null;
            doTextInfoV4 = null;
            drawable = null;
            z = false;
            i2 = 0;
            iR0 = 0;
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.k0(i2, this.w);
            kotlin.jvm.internal.m.c0(iR0, this.w);
            kotlin.jvm.internal.m.i0(this.w, fFloatValue2);
            kotlin.jvm.internal.m.f0(this.w, fFloatValue2);
            kotlin.jvm.internal.m.e0(this.w, fFloatValue);
            androidx.transition.h.S(this.w, Haptic.Weak, c1Var2);
            com.google.android.play.core.splitinstall.l.J(this.x, str2, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.facebook.appevents.cloudbridge.c.b0(this.y, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.y, doTextInfoV3, false);
            com.facebook.appevents.c.z0(this.z, z);
            this.z.setDataModel(aVar);
            com.facebook.appevents.cloudbridge.c.b0(this.A, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.A, doTextInfoV2, false);
            com.facebook.appevents.cloudbridge.c.b0(this.B, themeType);
            in.swiggy.android.menupage.fragment.g.z(this.B, doTextInfoV4, false);
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(str);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 2L;
        }
        C();
    }
}
