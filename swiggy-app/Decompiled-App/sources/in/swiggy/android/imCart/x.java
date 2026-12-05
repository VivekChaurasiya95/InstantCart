package in.swiggy.android.imCart;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.i1;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52509a;
    public final /* synthetic */ in.swiggy.android.listingkit.interfaces.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f52510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52511d;

    public x(RecyclerView recyclerView, in.swiggy.android.listingkit.rv.b bVar, boolean z) {
        this.f52509a = 2;
        this.f52510c = recyclerView;
        this.b = bVar;
        this.f52511d = z;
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
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f52509a;
        boolean z = this.f52511d;
        in.swiggy.android.listingkit.interfaces.l lVar = this.b;
        RecyclerView recyclerView = this.f52510c;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                if (lVar != null) {
                    Object tag = recyclerView.getTag(-999);
                    if (!lVar.equals(tag)) {
                        i1 i1Var = tag instanceof i1 ? (i1) tag : null;
                        if (i1Var != null) {
                            recyclerView.p0(i1Var);
                        }
                        f1 f1Var = tag instanceof f1 ? (f1) tag : null;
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
            case 1:
                view.removeOnLayoutChangeListener(this);
                if (lVar != null) {
                    int i11 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
                    in.swiggy.android.mxn.bindingadapters.w.c(recyclerView, lVar, z);
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                androidx.compose.ui.graphics.v0.b(recyclerView, (in.swiggy.android.listingkit.rv.b) lVar, z);
                break;
        }
    }

    public /* synthetic */ x(int i2, RecyclerView recyclerView, in.swiggy.android.listingkit.interfaces.l lVar, boolean z) {
        this.f52509a = i2;
        this.b = lVar;
        this.f52510c = recyclerView;
        this.f52511d = z;
    }
}
