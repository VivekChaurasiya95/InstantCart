package in.swiggy.android.accounts.fragment;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29582a;
    public final /* synthetic */ AccountFragment b;

    public /* synthetic */ a(AccountFragment accountFragment, int i2) {
        this.f29582a = i2;
        this.b = accountFragment;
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
        int i2 = this.f29582a;
        int i3 = 2;
        AccountFragment accountFragment = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                int i4 = AccountFragment.U1;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) accountFragment.v1()).a();
                    accountFragment.F1();
                    e.e(in.swiggy.android.apputils.c.h(null, appTypeA, ThemeType.DEFAULT, 17), g.d(188438627, new a(accountFragment, 3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                int i5 = AccountFragment.U1;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) accountFragment.v1()).a();
                    accountFragment.F1();
                    e.e(in.swiggy.android.apputils.c.h(null, appTypeA2, ThemeType.DEFAULT, 17), g.d(110448356, new a(accountFragment, i3), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                int iIntValue3 = num.intValue();
                int i6 = AccountFragment.U1;
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    accountFragment.C1(i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                int iIntValue4 = num.intValue();
                int i7 = AccountFragment.U1;
                i0 i0Var4 = (i0) mVar;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    j.a(s.f37745a.a((ThemeType) accountFragment.C1.getF87262a()), g.d(494009635, new a(accountFragment, 5), i0Var4), i0Var4, 56);
                } else {
                    i0Var4.c0();
                }
                break;
            case 4:
                num.getClass();
                int i8 = AccountFragment.U1;
                accountFragment.C1(mVar, j.t(1));
                break;
            case 5:
                int iIntValue5 = num.intValue();
                int i9 = AccountFragment.U1;
                i0 i0Var5 = (i0) mVar;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    accountFragment.D1(i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                break;
            default:
                num.getClass();
                int i10 = AccountFragment.U1;
                accountFragment.D1(mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(AccountFragment accountFragment, int i2, int i3) {
        this.f29582a = i3;
        this.b = accountFragment;
    }
}
