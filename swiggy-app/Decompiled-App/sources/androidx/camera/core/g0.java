package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.impl.w1;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.camera.core.impl.m0 f1326a;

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
    static {
        Object size = new Size(640, 480);
        Object bVar = new androidx.camera.core.resolutionselector.b(androidx.camera.core.resolutionselector.a.f1872a, new androidx.camera.core.resolutionselector.c(androidx.camera.core.internal.utils.b.b, 1), null);
        f0 f0Var = new f0(0);
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.p0.q0;
        androidx.camera.core.impl.v0 v0Var = f0Var.b;
        v0Var.r(cVar, size);
        v0Var.r(w1.z0, 1);
        v0Var.r(androidx.camera.core.impl.p0.k0, 0);
        v0Var.r(androidx.camera.core.impl.p0.t0, bVar);
        w wVar = w.f1945d;
        if (!wVar.equals(wVar)) {
            kotlinx.io.a.y("ImageAnalysis currently only supports SDR");
        } else {
            v0Var.r(androidx.camera.core.impl.o0.j0, wVar);
            f1326a = new androidx.camera.core.impl.m0(androidx.camera.core.impl.a1.b(v0Var));
        }
    }
}
