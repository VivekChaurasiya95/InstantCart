package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.mxn.databinding.s1;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public static final SparseIntArray C;
    public long A;
    public final s1 w;
    public final View x;
    public final RecyclerView y;
    public in.swiggy.android.mxn.menu.c z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(0, new String[]{"layout_dots_indicator"}, new int[]{2}, new int[]{in.swiggy.android.mxn.l.layout_dots_indicator});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.fade_gradient, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, B, C);
        s1 s1Var = (s1) objArrX[2];
        View view2 = (View) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.w = s1Var;
        this.x = view2;
        this.y = recyclerView;
        this.A = -1L;
        if (s1Var != null) {
            s1Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        recyclerView.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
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
        Z((in.swiggy.android.mxn.menu.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.menu.c cVar) {
        this.z = cVar;
        synchronized (this) {
            this.A |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [in.swiggy.android.mvvm.recyclerview.adapter.d] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [androidx.recyclerview.widget.i1] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v4, types: [in.swiggy.android.mxn.databinding.s1] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v7, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r32v0, types: [androidx.databinding.z, in.swiggy.android.menu.databinding.t] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [in.swiggy.android.mxn.menu.d] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.databinding.q] */
    /* JADX WARN: Type inference failed for: r9v15 */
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
        GridLayoutOrientation gridLayoutOrientation;
        long j3;
        long j4;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar;
        ?? r5;
        ?? r6;
        Object obj;
        ?? r8;
        ?? r10;
        ?? r11;
        ?? r12;
        boolean z;
        boolean z2;
        boolean z3;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar2;
        boolean z4;
        Object obj2;
        ?? r9;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar3;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        boolean z5;
        Object obj8;
        ?? r0;
        Object obj9;
        ?? r14;
        Object obj10;
        Object obj11;
        Object obj12;
        ObservableBoolean observableBoolean;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mxn.menu.c cVar = this.z;
        long j5 = 96;
        long j6 = 98;
        if ((123 & j2) != 0) {
            if ((j2 & 97) != 0) {
                if (cVar != null) {
                    observableBoolean = cVar.t;
                    lVar2 = null;
                    gridLayoutOrientation = cVar.r;
                    j3 = 112;
                    jVar = cVar.p;
                    if (jVar == null) {
                        Intrinsics.l("gridWidgetViewProviderV2");
                        throw null;
                    }
                } else {
                    lVar2 = null;
                    j3 = 112;
                    gridLayoutOrientation = null;
                    observableBoolean = null;
                    jVar = null;
                }
                R(0, observableBoolean);
                z4 = observableBoolean != null ? observableBoolean.b : false;
                obj2 = jVar != null ? (HashMap) jVar.f59462e.getF87262a() : lVar2;
            } else {
                lVar2 = null;
                j3 = 112;
                z4 = false;
                gridLayoutOrientation = null;
                obj2 = null;
            }
            if ((j2 & 98) != 0) {
                ?? r13 = cVar != null ? cVar.s : lVar2;
                T(1, r13);
                r9 = r13;
            } else {
                r9 = lVar2;
            }
            if ((j2 & 96) != 0) {
                if (cVar != null) {
                    lVar3 = cVar.A;
                    j4 = 104;
                    obj12 = (in.swiggy.android.mxn.menu.a) cVar.w.getF87262a();
                    obj11 = cVar.z;
                    obj10 = cVar.y;
                } else {
                    j4 = 104;
                    lVar3 = lVar2;
                    in.swiggy.android.dash.timeline.list.viewModel.l lVar4 = lVar3;
                    in.swiggy.android.dash.timeline.list.viewModel.l lVar5 = lVar4;
                    obj10 = lVar5;
                    obj12 = lVar4;
                    obj11 = lVar5;
                }
                if (obj12 != null) {
                    androidx.recyclerview.widget.u uVar = new androidx.recyclerview.widget.u(obj12, 27);
                    obj6 = obj12;
                    obj5 = obj11;
                    obj4 = obj10;
                    obj3 = uVar;
                } else {
                    obj3 = lVar2;
                    obj6 = obj12;
                    obj5 = obj11;
                    obj4 = obj10;
                }
            } else {
                j5 = 96;
                j4 = 104;
                lVar3 = lVar2;
                in.swiggy.android.dash.timeline.list.viewModel.l lVar6 = lVar3;
                in.swiggy.android.dash.timeline.list.viewModel.l lVar7 = lVar6;
                in.swiggy.android.dash.timeline.list.viewModel.l lVar8 = lVar7;
                obj3 = lVar8;
                obj6 = lVar6;
                obj5 = lVar7;
                obj4 = lVar8;
            }
            if ((j2 & j4) != 0) {
                if (cVar != null) {
                    r14 = cVar.u;
                    obj9 = cVar.x;
                } else {
                    in.swiggy.android.dash.timeline.list.viewModel.l lVar9 = lVar2;
                    obj9 = lVar9;
                    r14 = lVar9;
                }
                R(3, r14);
                obj7 = obj9;
                if (r14 != 0) {
                    z5 = r14.b;
                    obj8 = obj9;
                }
                if ((j2 & j3) == 0) {
                    lVar = lVar3;
                    z = false;
                } else {
                    if (cVar != null) {
                        r0 = cVar.f60003g;
                    } else {
                        r0 = lVar2;
                    }
                    R(4, r0);
                    if (r0 != 0) {
                        in.swiggy.android.dash.timeline.list.viewModel.l lVar10 = lVar3;
                        z = r0.b;
                        lVar = lVar10;
                    } else {
                        lVar = lVar3;
                        z = false;
                    }
                }
                z2 = z4;
                r6 = obj2;
                obj = obj8;
                z3 = z5;
                r5 = obj6;
                r8 = r9;
                r10 = obj5;
                r11 = obj4;
                r12 = obj3;
            } else {
                obj7 = lVar2;
            }
            z5 = false;
            obj8 = obj7;
            if ((j2 & j3) == 0) {
                lVar = lVar3;
                z = false;
            } else {
                if (cVar != null) {
                    r0 = cVar.f60003g;
                } else {
                    r0 = lVar2;
                }
                R(4, r0);
                if (r0 != 0) {
                    in.swiggy.android.dash.timeline.list.viewModel.l lVar11 = lVar3;
                    z = r0.b;
                    lVar = lVar11;
                } else {
                    lVar = lVar3;
                    z = false;
                }
            }
            z2 = z4;
            r6 = obj2;
            obj = obj8;
            z3 = z5;
            r5 = obj6;
            r8 = r9;
            r10 = obj5;
            r11 = obj4;
            r12 = obj3;
        } else {
            j5 = 96;
            j6 = 98;
            gridLayoutOrientation = null;
            j3 = 112;
            j4 = 104;
            lVar = null;
            r5 = 0;
            r6 = 0;
            obj = null;
            r8 = 0;
            r10 = 0;
            r11 = 0;
            r12 = 0;
            z = false;
            z2 = false;
            z3 = false;
        }
        if ((j2 & j5) != 0) {
            this.w.Z(r5);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.y, r10);
            in.swiggy.android.commonsui.bindingadapters.g.m0(this.y, lVar);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.y, r12);
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.y, r11);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, r8);
            RecyclerView recyclerView = this.y;
            int i2 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            recyclerView.getClass();
            r8.getClass();
            in.swiggy.android.mxn.bindingadapters.u uVar2 = new in.swiggy.android.mxn.bindingadapters.u(r8.size(), 1);
            try {
                i1 i1Var = (i1) recyclerView.getTag(-996);
                if (i1Var != null) {
                    recyclerView.p0(i1Var);
                }
                recyclerView.l(uVar2);
                recyclerView.setTag(-996, uVar2);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("NativeMxNBindingAdapter", e2);
            }
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.n(this.y, z);
        }
        if ((j2 & 97) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.L0(this.y, r6, 1, true, z2, gridLayoutOrientation, null, false, null, null);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.u(this.y, obj, z3);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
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
            this.A = 64L;
        }
        this.w.t();
        C();
    }
}
