package in.swiggy.address.formV2;

import androidx.compose.runtime.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27838a = 0;
    public final /* synthetic */ AddressFormActivityV2 b;

    public /* synthetic */ b(AddressFormActivityV2 addressFormActivityV2) {
        this.b = addressFormActivityV2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f27838a;
        AddressFormActivityV2 addressFormActivityV2 = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                int i3 = AddressFormActivityV2.G;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.address.formV2.ui.j.e(addressFormActivityV2.D0(), (in.swiggy.address.formV2.actionHandler.b) addressFormActivityV2.q.getF87262a(), i0Var, 0);
                    addressFormActivityV2.H0(i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                int i4 = AddressFormActivityV2.G;
                addressFormActivityV2.H0(mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(AddressFormActivityV2 addressFormActivityV2, int i2) {
        this.b = addressFormActivityV2;
    }
}
