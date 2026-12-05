package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public final LinearLayout A;
    public final LinearLayout B;
    public in.swiggy.android.mxn.grid.nativemxn.o C;
    public long D;
    public final View w;
    public final in.swiggy.android.widget.commons.databinding.b x;
    public final t y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        E = zVar;
        zVar.Q(2, new String[]{"card_header", "grid_card_recycler"}, new int[]{4, 5}, new int[]{in.swiggy.android.widget.commons.g.card_header, in.swiggy.android.mxn.l.grid_card_recycler});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, E, null);
        View view2 = (View) objArrX[3];
        in.swiggy.android.widget.commons.databinding.b bVar = (in.swiggy.android.widget.commons.databinding.b) objArrX[4];
        t tVar = (t) objArrX[5];
        View view3 = (View) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[2];
        this.w = view2;
        this.x = bVar;
        this.y = tVar;
        this.z = view3;
        this.A = linearLayout;
        this.B = linearLayout2;
        this.D = -1L;
        view2.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (tVar != null) {
            tVar.f10148k = this;
        }
        view3.setTag(null);
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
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
                this.D |= 1;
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
            this.D |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.nativemxn.o) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.nativemxn.o oVar) {
        this.C = oVar;
        synchronized (this) {
            this.D |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        in.swiggy.android.widget.commons.cardheader.b bVar;
        int i2;
        int i3;
        int iIntValue;
        boolean z;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int iIntValue2;
        boolean z4;
        int i8;
        boolean z5;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        int i9;
        int i10;
        int i11;
        int iIntValue3;
        boolean z6;
        int i12;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.mxn.grid.nativemxn.o oVar = this.C;
        int i13 = ((j2 & 12) > 0L ? 1 : ((j2 & 12) == 0L ? 0 : -1));
        in.swiggy.android.widget.commons.cardheader.g gVar2 = null;
        in.swiggy.android.widget.commons.cardheader.b bVar2 = null;
        int i14 = 0;
        boolean z7 = 0;
        if (i13 != 0) {
            if (oVar != null) {
                int i15 = oVar.w2;
                int i16 = oVar.v2;
                int iIntValue4 = ((Number) oVar.T1.getF87262a()).intValue();
                boolean z8 = oVar.g2;
                iIntValue = ((Number) oVar.X1.getF87262a()).intValue();
                z = oVar.A1;
                i11 = oVar.x2;
                iIntValue3 = ((Number) oVar.U1.getF87262a()).intValue();
                in.swiggy.android.widget.commons.cardheader.b bVar3 = oVar.a2;
                gVar = oVar.Z1;
                z6 = oVar.f2;
                i7 = oVar.R2;
                iIntValue2 = ((Number) oVar.W1.getF87262a()).intValue();
                i12 = oVar.y2;
                i8 = oVar.S2;
                z3 = oVar.y1;
                i9 = i15;
                z7 = z8;
                i3 = iIntValue4;
                i10 = i16;
                bVar2 = bVar3;
            } else {
                gVar = null;
                i9 = 0;
                i10 = 0;
                i3 = 0;
                iIntValue = 0;
                z = false;
                i11 = 0;
                iIntValue3 = 0;
                z3 = false;
                z6 = false;
                i7 = 0;
                iIntValue2 = 0;
                i12 = 0;
                i8 = 0;
            }
            boolean z9 = !z7;
            in.swiggy.android.widget.commons.cardheader.g gVar3 = gVar;
            i5 = i9;
            bVar = bVar2;
            gVar2 = gVar3;
            int i17 = i12;
            z4 = z7;
            i14 = iIntValue3;
            i4 = i10;
            i2 = i11;
            z2 = z9 ? 1 : 0;
            z5 = z6;
            i6 = i17;
        } else {
            i13 = i13;
            bVar = null;
            i2 = 0;
            i3 = 0;
            iIntValue = 0;
            z = false;
            z2 = false;
            i4 = 0;
            z3 = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            iIntValue2 = 0;
            z4 = false;
            i8 = 0;
            z5 = false;
        }
        if (i13 != 0) {
            this.w.setBackgroundColor(i14);
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.k0(this.w, iIntValue);
            this.x.getClass();
            this.x.d0(Boolean.valueOf(z5));
            this.x.c0(Boolean.valueOf(z4));
            this.x.e0(gVar2);
            this.x.a0(Integer.valueOf(i8));
            this.x.Z(bVar);
            this.y.Z(oVar);
            this.z.setBackgroundColor(i3);
            com.facebook.appevents.c.z0(this.z, z3);
            com.facebook.appevents.c.k0(this.z, iIntValue2);
            this.A.setBackgroundColor(i7);
            com.facebook.appevents.c.Q(this.A, z2);
            in.swiggy.android.network.interceptors.v.E(this.B, i4);
            in.swiggy.android.network.interceptors.v.F(this.B, i5);
            in.swiggy.android.network.interceptors.v.B(this.B, i2);
            in.swiggy.android.network.interceptors.v.A(this.B, i6);
        }
        this.x.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.x.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 8L;
        }
        this.x.t();
        this.y.t();
        C();
    }
}
