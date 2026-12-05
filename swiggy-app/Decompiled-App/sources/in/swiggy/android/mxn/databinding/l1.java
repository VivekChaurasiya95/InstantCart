package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z G;
    public final m2 A;
    public in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m B;
    public final Space C;
    public final Space D;
    public final Space E;
    public long F;
    public final LinearLayout w;
    public final m2 x;
    public final m2 y;
    public final m2 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        G = zVar;
        int i2 = in.swiggy.android.mxn.l.small_entity_tile_v2;
        zVar.Q(0, new String[]{"small_entity_tile_v2", "small_entity_tile_v2", "small_entity_tile_v2", "small_entity_tile_v2"}, new int[]{4, 5, 6, 7}, new int[]{i2, i2, i2, i2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, G, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        m2 m2Var = (m2) objArrX[4];
        m2 m2Var2 = (m2) objArrX[5];
        m2 m2Var3 = (m2) objArrX[6];
        m2 m2Var4 = (m2) objArrX[7];
        this.w = linearLayout;
        this.x = m2Var;
        this.y = m2Var2;
        this.z = m2Var3;
        this.A = m2Var4;
        this.F = -1L;
        linearLayout.setTag(null);
        Space space = (Space) objArrX[1];
        this.C = space;
        space.setTag(null);
        Space space2 = (Space) objArrX[2];
        this.D = space2;
        space2.setTag(null);
        Space space3 = (Space) objArrX[3];
        this.E = space3;
        space3.setTag(null);
        if (m2Var != null) {
            m2Var.f10148k = this;
        }
        if (m2Var2 != null) {
            m2Var2.f10148k = this;
        }
        if (m2Var3 != null) {
            m2Var3.f10148k = this;
        }
        if (m2Var4 != null) {
            m2Var4.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) obj;
        synchronized (this) {
            this.F |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        int i2;
        int iF;
        int i3;
        int iVisibility;
        int i4;
        int i5;
        int i6;
        int i7;
        int iVisibility2;
        int iVisibility3;
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar;
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar2;
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar3;
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar4;
        int iVisibility4;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m mVar = this.B;
        if ((440 & j2) != 0) {
            j4 = 0;
            if ((j2 & 384) == 0 || mVar == null) {
                j3 = j2;
                j5 = 384;
                j6 = 416;
                j7 = 400;
                j8 = 392;
                iVisibility = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                iVisibility2 = 0;
                iVisibility3 = 0;
                iVisibility4 = 0;
                nVar = null;
                nVar4 = null;
                nVar2 = null;
                nVar3 = null;
            } else {
                in.swiggy.android.widget.commons.d dVar = mVar.f58554g;
                dVar.getClass();
                nVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) dVar;
                j6 = 416;
                in.swiggy.android.widget.commons.d dVar2 = mVar.f58551d;
                dVar2.getClass();
                nVar4 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) dVar2;
                in.swiggy.android.widget.commons.d dVar3 = mVar.f58552e;
                dVar3.getClass();
                nVar2 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) dVar3;
                j7 = 400;
                in.swiggy.android.widget.commons.d dVar4 = mVar.f58553f;
                dVar4.getClass();
                nVar3 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) dVar4;
                i5 = mVar.f58558k;
                j8 = 392;
                i6 = mVar.o;
                i7 = mVar.p;
                j5 = 384;
                iVisibility4 = 8;
                iVisibility2 = 1 > mVar.f58555h ? 8 : mVar.f58551d.visibility();
                iVisibility3 = 3 > mVar.f58555h ? 8 : mVar.f58553f.visibility();
                iVisibility = 2 > mVar.f58555h ? 8 : mVar.f58552e.visibility();
                in.swiggy.android.widget.commons.d dVar5 = mVar.f58554g;
                j3 = j2;
                if (4 <= mVar.f58555h) {
                    iVisibility4 = dVar5.visibility();
                }
            }
            if ((j3 & j8) != 0) {
                ObservableField observableField = mVar != null ? mVar.f58559l : null;
                R(3, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j3 & j7) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = mVar != null ? mVar.n : null;
                R(4, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j3 & j6) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt2 = mVar != null ? mVar.q : null;
                R(5, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            i2 = iVisibility4;
        } else {
            j3 = j2;
            j4 = 0;
            j5 = 384;
            j6 = 416;
            j7 = 400;
            j8 = 392;
            i2 = 0;
            iF = 0;
            i3 = 0;
            iVisibility = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            iVisibility2 = 0;
            iVisibility3 = 0;
            nVar = null;
            nVar2 = null;
            nVar3 = null;
            nVar4 = null;
        }
        if ((j3 & j8) != j4) {
            this.w.setBackgroundColor(iF);
        }
        if ((j3 & j5) != j4) {
            in.swiggy.android.network.interceptors.v.E(this.w, i6);
            in.swiggy.android.network.interceptors.v.B(this.w, i7);
            com.facebook.appevents.c.l0(this.C, i5);
            kotlin.jvm.internal.m.d(this.C, iVisibility);
            com.facebook.appevents.c.l0(this.D, i5);
            kotlin.jvm.internal.m.d(this.D, iVisibility3);
            com.facebook.appevents.c.l0(this.E, i5);
            kotlin.jvm.internal.m.d(this.E, i2);
            kotlin.jvm.internal.m.d(this.x.f10142e, iVisibility2);
            this.x.Z(nVar4);
            kotlin.jvm.internal.m.d(this.y.f10142e, iVisibility);
            this.y.Z(nVar2);
            kotlin.jvm.internal.m.d(this.z.f10142e, iVisibility3);
            this.z.Z(nVar3);
            kotlin.jvm.internal.m.d(this.A.f10142e, i2);
            this.A.Z(nVar);
        }
        if ((j3 & j7) != j4) {
            LinearLayout linearLayout = this.w;
            int i8 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            linearLayout.getClass();
            linearLayout.setPadding(linearLayout.getPaddingStart(), i3, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        }
        if ((j3 & j6) != j4) {
            LinearLayout linearLayout2 = this.w;
            int i9 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            linearLayout2.getClass();
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), i4);
        }
        this.x.h();
        this.y.h();
        this.z.h();
        this.A.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.x.p() || this.y.p() || this.z.p() || this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 256L;
        }
        this.x.t();
        this.y.t();
        this.z.t();
        this.A.t();
        C();
    }
}
