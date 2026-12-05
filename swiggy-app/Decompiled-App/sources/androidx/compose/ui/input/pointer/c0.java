package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.text.t0;
import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/input/pointer/d0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c0 extends y0 {
    public final androidx.compose.ui.node.n b;

    public c0(androidx.compose.ui.node.n nVar) {
        this.b = nVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new d0(t0.f5240a, this.b);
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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        a aVar = t0.f5240a;
        return aVar.equals(aVar) && Intrinsics.e(this.b, c0Var.b);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(1022 * 31, 31, false);
        androidx.compose.ui.node.n nVar = this.b;
        return iC + (nVar != null ? nVar.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        d0 d0Var = (d0) pVar;
        a aVar = d0Var.p;
        a aVar2 = t0.f5240a;
        if (!Intrinsics.e(aVar, aVar2)) {
            d0Var.p = aVar2;
            if (d0Var.q) {
                d0Var.c1();
            }
        }
        d0Var.o = this.b;
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + t0.f5240a + ", overrideDescendants=false, touchBoundsExpansion=" + this.b + ')';
    }
}
