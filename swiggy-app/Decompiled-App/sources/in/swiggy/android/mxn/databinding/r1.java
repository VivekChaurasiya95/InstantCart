package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.dineout.restaurantlisting.ui.RibbonStripView;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 extends androidx.databinding.z {
    public static final SparseIntArray L;
    public final View A;
    public final MaterialCardView B;
    public final DlsTextView C;
    public final RibbonStripView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final MaterialCardView G;
    public final androidx.compose.runtime.internal.b H;
    public in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k I;
    public q1 J;
    public long K;
    public final View w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.video_card_view, 1);
        sparseIntArray.put(in.swiggy.android.mxn.k.image, 4);
        sparseIntArray.put(in.swiggy.android.mxn.k.mute_icon_overlay, 5);
        sparseIntArray.put(in.swiggy.android.mxn.k.text_container, 6);
        sparseIntArray.put(in.swiggy.android.mxn.k.primary_text, 7);
        sparseIntArray.put(in.swiggy.android.mxn.k.secondary_container, 8);
        sparseIntArray.put(in.swiggy.android.mxn.k.secondary_text, 9);
        sparseIntArray.put(in.swiggy.android.mxn.k.complimentary_secondary_text, 10);
        sparseIntArray.put(in.swiggy.android.mxn.k.tertiary_text, 11);
        sparseIntArray.put(in.swiggy.android.mxn.k.complimentary_tertiary_text, 12);
        sparseIntArray.put(in.swiggy.android.mxn.k.right_arrow, 13);
    }

    public r1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, L);
        View view2 = (View) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[12];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        View view3 = (View) objArrX[5];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        RibbonStripView ribbonStripView = (RibbonStripView) objArrX[3];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[11];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrX[6];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(0, view, gVar);
        this.w = view2;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = appCompatImageView;
        this.A = view3;
        this.B = materialCardView;
        this.C = dlsTextView3;
        this.D = ribbonStripView;
        this.E = dlsTextView4;
        this.F = dlsTextView5;
        this.G = materialCardView2;
        this.H = bVar;
        this.K = -1L;
        view2.setTag(null);
        materialCardView.setTag(null);
        ribbonStripView.setTag(null);
        bVar.f6555e = this;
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
        Z((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k kVar) {
        this.I = kVar;
        synchronized (this) {
            this.K |= 1;
        }
        c(225);
        C();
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
        boolean z;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar;
        String str;
        com.google.android.material.shape.o oVar;
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar;
        String str2;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar2;
        q1 q1Var;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k kVar = this.I;
        long j3 = j2 & 3;
        boolean z2 = false;
        q1 q1Var2 = null;
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar3 = null;
        if (j3 != 0) {
            if (kVar != null) {
                aVar3 = kVar.M;
                z = kVar.Q;
                aVar2 = kVar.L;
                q1Var = this.J;
                if (q1Var == null) {
                    q1Var = new q1(2);
                    this.J = q1Var;
                }
                q1Var.b = kVar;
                oVar = (com.google.android.material.shape.o) kVar.N.getF87262a();
                eVar = kVar.V;
                str2 = kVar.p0;
            } else {
                z = false;
                str2 = null;
                aVar2 = null;
                q1Var = null;
                oVar = null;
                eVar = null;
            }
            z2 = aVar3 != aVar2;
            str = str2;
            aVar = aVar3;
            q1Var2 = q1Var;
        } else {
            z = false;
            aVar = null;
            str = null;
            oVar = null;
            eVar = null;
        }
        if (j3 != 0) {
            androidx.transition.h.S(this.w, Haptic.Weak, q1Var2);
            this.B.setShapeAppearanceModel(oVar);
            com.facebook.appevents.c.z0(this.D, z2);
            this.D.setDataModel(aVar);
            if (!this.H.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.H.f6552a, z);
            }
            if (this.H.m()) {
                ((androidx.databinding.z) this.H.b).N(225, eVar);
            }
            if (androidx.databinding.z.p >= 4) {
                this.B.setContentDescription(str);
            }
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.H.b;
        if (zVar != null) {
            zVar.h();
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
            this.K = 2L;
        }
        C();
    }
}
