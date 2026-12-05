package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.b2;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements androidx.compose.ui.layout.b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f4073a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f4074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.b0 f4075d;

    public t0(n0 n0Var, b2 b2Var) {
        this.f4073a = n0Var;
        this.b = b2Var;
        this.f4074c = (o0) n0Var.b.invoke();
        androidx.collection.q.a();
        this.f4075d = new androidx.collection.b0();
    }

    @Override // androidx.compose.ui.unit.d
    public final long B(float f2) {
        return this.b.B(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int B0(long j2) {
        return this.b.B0(j2);
    }

    @Override // androidx.compose.ui.layout.b1
    public final androidx.compose.ui.layout.a1 C0(int i2, int i3, Map map, Function1 function1, Function1 function2) {
        return this.b.C0(i2, i3, map, function1, function2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long H0(long j2) {
        return this.b.H0(j2);
    }

    @Override // androidx.compose.ui.layout.w
    public final boolean M() {
        return this.b.M();
    }

    @Override // androidx.compose.ui.unit.d
    public final int S(float f2) {
        return this.b.S(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float U(long j2) {
        return this.b.U(j2);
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
    public final List a(int i2) {
        androidx.collection.b0 b0Var = this.f4075d;
        List list = (List) b0Var.b(i2);
        if (list != null) {
            return list;
        }
        o0 o0Var = this.f4074c;
        Object objD = o0Var.d(i2);
        List listN = this.b.n(objD, this.f4073a.a(i2, objD, o0Var.a(i2)));
        b0Var.i(i2, listN);
        return listN;
    }

    @Override // androidx.compose.ui.layout.b1
    public final androidx.compose.ui.layout.a1 c0(int i2, int i3, Map map, Function1 function1) {
        return this.b.c0(i2, i3, map, function1);
    }

    @Override // androidx.compose.ui.layout.w
    public final LayoutDirection getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.b.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float n0(int i2) {
        return this.b.n0(i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float o0(float f2) {
        return this.b.o0(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return this.b.p(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long q(long j2) {
        return this.b.q(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.b.s0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        return this.b.v(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v0(float f2) {
        return this.b.v0(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long z(int i2) {
        return this.b.z(i2);
    }
}
