package in.swiggy.android.dls.compose.minorActionButton;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f44441a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f44442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f44443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f44444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f44445f;

    public a(e eVar, String str, i iVar, i iVar2, boolean z, Function0 function0) {
        this.f44441a = eVar;
        this.b = str;
        this.f44442c = iVar;
        this.f44443d = iVar2;
        this.f44444e = z;
        this.f44445f = function0;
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
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f44441a.equals(aVar.f44441a)) {
            return false;
        }
        b bVar = b.f44446a;
        return bVar.equals(bVar) && this.b.equals(aVar.b) && Intrinsics.e(this.f44442c, aVar.f44442c) && Intrinsics.e(this.f44443d, aVar.f44443d) && this.f44444e == aVar.f44444e && Intrinsics.e(this.f44445f, aVar.f44445f);
    }

    public final int hashCode() {
        int iB = w.b(((this.f44441a.hashCode() * 31) - 227926427) * 31, 31, this.b);
        i iVar = this.f44442c;
        int iHashCode = (iB + (iVar == null ? 0 : iVar.hashCode())) * 31;
        i iVar2 = this.f44443d;
        int iC = w.c((iHashCode + (iVar2 == null ? 0 : iVar2.hashCode())) * 31, 31, this.f44444e);
        Function0 function0 = this.f44445f;
        return iC + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MinorActionButtonDataModel(buttonType=");
        sb.append(this.f44441a);
        sb.append(", buttonSize=");
        sb.append(b.f44446a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", leftIconType=");
        sb.append(this.f44442c);
        sb.append(", rightIconType=");
        sb.append(this.f44443d);
        sb.append(", showAnimatedBorder=");
        sb.append(this.f44444e);
        sb.append(", onClick=");
        return x0.o(sb, this.f44445f, ")");
    }
}
