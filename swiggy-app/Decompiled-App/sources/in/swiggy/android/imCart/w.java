package in.swiggy.android.imCart;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.i1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52506a;
    public final /* synthetic */ RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.interfaces.l f52507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52508d;

    public /* synthetic */ w(int i2, RecyclerView recyclerView, in.swiggy.android.listingkit.interfaces.l lVar, boolean z) {
        this.f52506a = i2;
        this.b = recyclerView;
        this.f52507c = lVar;
        this.f52508d = z;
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
    @Override // java.lang.Runnable
    public final void run() {
        f1 f1Var;
        int i2 = this.f52506a;
        boolean z = this.f52508d;
        in.swiggy.android.listingkit.interfaces.l lVar = this.f52507c;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                if (recyclerView.getTag(-997) == null) {
                    recyclerView.setTag(-997, Boolean.TRUE);
                    if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
                        recyclerView.addOnLayoutChangeListener(new x(0, recyclerView, lVar, z));
                    } else if (lVar != null) {
                        Object tag = recyclerView.getTag(-999);
                        if (!lVar.equals(tag)) {
                            i1 i1Var = tag instanceof i1 ? (i1) tag : null;
                            if (i1Var != null) {
                                recyclerView.p0(i1Var);
                            }
                            f1Var = tag instanceof f1 ? (f1) tag : null;
                            if (f1Var != null) {
                                recyclerView.n0(f1Var);
                            }
                            recyclerView.l(lVar);
                            recyclerView.j(lVar);
                        }
                        lVar.f(recyclerView);
                        recyclerView.setTag(-999, lVar);
                        if (z) {
                            lVar.e(recyclerView);
                        }
                    }
                } else if (lVar != null) {
                    Object tag2 = recyclerView.getTag(-999);
                    if (!lVar.equals(tag2)) {
                        i1 i1Var2 = tag2 instanceof i1 ? (i1) tag2 : null;
                        if (i1Var2 != null) {
                            recyclerView.p0(i1Var2);
                        }
                        f1Var = tag2 instanceof f1 ? (f1) tag2 : null;
                        if (f1Var != null) {
                            recyclerView.n0(f1Var);
                        }
                        recyclerView.l(lVar);
                        recyclerView.j(lVar);
                    }
                    lVar.f(recyclerView);
                    recyclerView.setTag(-999, lVar);
                    if (z) {
                        lVar.e(recyclerView);
                    }
                }
                break;
            default:
                int i3 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
                if (recyclerView.getTag(-997) == null) {
                    recyclerView.setTag(-997, Boolean.TRUE);
                    if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
                        recyclerView.addOnLayoutChangeListener(new x(1, recyclerView, lVar, z));
                    } else if (lVar != null) {
                        in.swiggy.android.mxn.bindingadapters.w.c(recyclerView, lVar, z);
                    }
                } else if (lVar != null) {
                    in.swiggy.android.mxn.bindingadapters.w.c(recyclerView, lVar, z);
                }
                break;
        }
    }
}
