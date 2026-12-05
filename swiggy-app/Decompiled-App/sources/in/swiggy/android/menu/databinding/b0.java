package in.swiggy.android.menu.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.menu.header.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public final m0 A;
    public in.swiggy.android.menu.header.l0 B;
    public long C;
    public final p w;
    public final b x;
    public final g0 y;
    public final c z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        D = zVar;
        zVar.Q(0, new String[]{"group_order_menu_layout", "menu_orderability_comm", "toing_orderability_comm", "menu_header_closing_time_layout", "layout_social_marker"}, new int[]{1, 2, 3, 4, 5}, new int[]{in.swiggy.android.menu.f.group_order_menu_layout, in.swiggy.android.menu.f.menu_orderability_comm, in.swiggy.android.menu.f.toing_orderability_comm, in.swiggy.android.menu.f.menu_header_closing_time_layout, in.swiggy.android.menu.f.layout_social_marker});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, D, null);
        p pVar = (p) objArrX[4];
        b bVar = (b) objArrX[1];
        g0 g0Var = (g0) objArrX[2];
        c cVar = (c) objArrX[5];
        m0 m0Var = (m0) objArrX[3];
        this.w = pVar;
        this.x = bVar;
        this.y = g0Var;
        this.z = cVar;
        this.A = m0Var;
        this.C = -1L;
        if (pVar != null) {
            pVar.f10148k = this;
        }
        if (bVar != null) {
            bVar.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        if (g0Var != null) {
            g0Var.f10148k = this;
        }
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (m0Var != null) {
            m0Var.f10148k = this;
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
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
        this.A.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.l0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.l0 l0Var) {
        this.B = l0Var;
        synchronized (this) {
            this.C |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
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
        long j3;
        long j4;
        boolean z;
        boolean zBooleanValue;
        in.swiggy.android.menu.header.v vVar;
        o0 o0Var;
        in.swiggy.android.menu.header.a0 a0Var;
        boolean zY3;
        in.swiggy.android.menu.header.v vVar2;
        o0 o0VarX3;
        in.swiggy.android.menu.header.a0 a0VarW3;
        in.swiggy.android.menu.header.j jVar;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.menu.header.l0 l0Var = this.B;
        boolean z2 = false;
        in.swiggy.android.menu.header.j jVar2 = null;
        if ((408 & j2) != 0) {
            if ((j2 & 384) == 0 || l0Var == null) {
                zBooleanValue = false;
                zY3 = false;
                vVar2 = null;
                o0VarX3 = null;
                a0VarW3 = null;
            } else {
                a0VarW3 = l0Var.W3();
                zBooleanValue = ((Boolean) l0Var.r2.getF87262a()).booleanValue();
                vVar2 = (in.swiggy.android.menu.header.v) l0Var.a2.getF87262a();
                o0VarX3 = l0Var.X3();
                zY3 = l0Var.Y3();
            }
            if ((j2 & 392) != j3) {
                j4 = 400;
                ObservableField observableField = l0Var != null ? l0Var.X1 : null;
                R(3, observableField);
                if (observableField != null) {
                    jVar = (in.swiggy.android.menu.header.j) observableField.e();
                }
                if ((j2 & j4) != j3) {
                    observableBoolean = l0Var != null ? l0Var.s2 : null;
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    }
                }
                jVar2 = jVar;
                a0Var = a0VarW3;
                o0Var = o0VarX3;
                vVar = vVar2;
                z = zY3;
            } else {
                j4 = 400;
            }
            jVar = null;
            if ((j2 & j4) != j3) {
                if (l0Var != null) {
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                }
            }
            jVar2 = jVar;
            a0Var = a0VarW3;
            o0Var = o0VarX3;
            vVar = vVar2;
            z = zY3;
        } else {
            j3 = 0;
            j4 = 400;
            z = false;
            zBooleanValue = false;
            vVar = null;
            o0Var = null;
            a0Var = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.w.f10142e, z2);
        }
        if ((j2 & 392) != j3) {
            this.w.Z(jVar2);
        }
        if ((j2 & 384) != j3) {
            this.x.Z(vVar);
            this.y.Z(o0Var);
            com.facebook.appevents.c.z0(this.z.f10142e, zBooleanValue);
            this.z.Z(a0Var);
            com.facebook.appevents.c.z0(this.A.f10142e, z);
            this.A.Z(l0Var);
        }
        this.x.h();
        this.y.h();
        this.A.h();
        this.w.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.x.p() || this.y.p() || this.A.p() || this.w.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 256L;
        }
        this.x.t();
        this.y.t();
        this.A.t();
        this.w.t();
        this.z.t();
        C();
    }
}
