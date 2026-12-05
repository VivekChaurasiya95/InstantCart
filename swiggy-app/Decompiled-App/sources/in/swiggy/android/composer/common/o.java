package in.swiggy.android.composer.common;

import androidx.compose.runtime.h1;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37730a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ o(int i2, h1 h1Var) {
        this.f37730a = i2;
        this.b = h1Var;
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
    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        Object objE;
        int i3 = this.f37730a;
        h1 h1Var = this.b;
        switch (i3) {
            case 0:
                if (nVar != null) {
                    h1Var.setValue(Integer.valueOf(((ObservableInt) nVar).b));
                    break;
                }
                break;
            case 1:
                nVar.getClass();
                ObservableField observableField = nVar instanceof ObservableField ? (ObservableField) nVar : null;
                if (observableField == null || (objE = observableField.e()) == null) {
                    objE = "";
                }
                h1Var.setValue(objE);
                break;
            default:
                nVar.getClass();
                ObservableField observableField2 = nVar instanceof ObservableField ? (ObservableField) nVar : null;
                h1Var.setValue(observableField2 != null ? observableField2.e() : null);
                break;
        }
    }
}
