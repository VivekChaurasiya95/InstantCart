package coil.compose;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f13112a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.layout.p f13114d;

    public r(v vVar, j jVar, String str, androidx.compose.ui.layout.p pVar) {
        this.f13112a = vVar;
        this.b = jVar;
        this.f13113c = str;
        this.f13114d = pVar;
    }

    @Override // androidx.compose.foundation.layout.v
    public final androidx.compose.ui.q a(androidx.compose.ui.q qVar, androidx.compose.ui.c cVar) {
        return this.f13112a.a(qVar, cVar);
    }

    @Override // androidx.compose.foundation.layout.v
    public final androidx.compose.ui.q b(androidx.compose.ui.q qVar) {
        return this.f13112a.b(androidx.compose.ui.n.b);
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
        Object objValueOf = Float.valueOf(1.0f);
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (Intrinsics.e(this.f13112a, rVar.f13112a) && this.b == rVar.b && Intrinsics.e(this.f13113c, rVar.f13113c)) {
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                if (gVar.equals(gVar) && this.f13114d.equals(rVar.f13114d) && objValueOf.equals(objValueOf)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f13112a.hashCode() * 31)) * 31;
        String str = this.f13113c;
        return a1.c(1.0f, (this.f13114d.hashCode() + ((Float.hashCode(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + (Float.hashCode(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * 31) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.f13112a + ", painter=" + this.b + ", contentDescription=" + ((Object) this.f13113c) + ", alignment=" + androidx.compose.ui.b.f6882e + ", contentScale=" + this.f13114d + ", alpha=1.0, colorFilter=null)";
    }
}
