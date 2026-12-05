package in.swiggy.android.activities;

import android.view.View;
import android.view.ViewStub;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commonapp.databinding.g1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29866a = 0;
    public final /* synthetic */ HomeActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.b f29867c;

    public /* synthetic */ r(androidx.compose.runtime.internal.b bVar, HomeActivity homeActivity) {
        this.f29867c = bVar;
        this.b = homeActivity;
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
    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i2 = this.f29866a;
        androidx.compose.runtime.internal.b bVar = this.f29867c;
        HomeActivity homeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = HomeActivity.r2;
                androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
                g1 g1Var = zVar instanceof g1 ? (g1) zVar : null;
                if (g1Var != null) {
                    g1Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).j5());
                    g1Var.J(homeActivity);
                    g1Var.j();
                }
                break;
            default:
                int i4 = HomeActivity.r2;
                androidx.databinding.z zVar2 = (androidx.databinding.z) bVar.b;
                homeActivity.J1(zVar2 instanceof a5 ? (a5) zVar2 : null);
                break;
        }
    }

    public /* synthetic */ r(HomeActivity homeActivity, androidx.compose.runtime.internal.b bVar) {
        this.b = homeActivity;
        this.f29867c = bVar;
    }
}
