package in.swiggy.android.dish.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z z;
    public final r0 w;
    public in.swiggy.android.dish.search.e x;
    public long y;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        z = zVar;
        zVar.Q(0, new String[]{"menu_pre_search_item"}, new int[]{1}, new int[]{in.swiggy.android.dish.h.menu_pre_search_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, z, null);
        r0 r0Var = (r0) objArrX[1];
        this.w = r0Var;
        this.y = -1L;
        if (r0Var != null) {
            r0Var.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
                this.y |= 1;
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
            this.y |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.dish.search.e) obj;
        synchronized (this) {
            this.y |= 4;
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
        int iIntValue;
        in.swiggy.android.dish.search.b bVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dish.search.e eVar = this.x;
        long j3 = 14 & j2;
        in.swiggy.android.dish.search.b bVar2 = null;
        int i2 = 0;
        if (j3 != 0) {
            if ((j2 & 12) == 0 || eVar == null) {
                bVar = null;
                iIntValue = 0;
            } else {
                iIntValue = ((Number) eVar.f43833h.getF87262a()).intValue();
                bVar = eVar.f43831f;
            }
            ObservableInt observableInt = eVar != null ? eVar.f43832g : null;
            R(1, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            bVar2 = bVar;
        } else {
            iIntValue = 0;
        }
        if (j3 != 0) {
            this.w.Z(i2);
        }
        if ((j2 & 12) != 0) {
            this.w.a0(iIntValue);
            this.w.c0(bVar2);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 8L;
        }
        this.w.t();
        C();
    }
}
