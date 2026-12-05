package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements ServiceConnection {
    public static final String b = androidx.work.r.g("ListenableWorkerImplSession");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.h f12865a = new androidx.work.impl.utils.futures.h();

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        androidx.work.r.e().h(b, "Binding died");
        this.f12865a.g(new RuntimeException("Binding died"));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        androidx.work.r.e().c(b, "Unable to bind to service");
        this.f12865a.g(new RuntimeException("Cannot bind to service " + componentName));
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
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar;
        androidx.work.r.e().a(b, "Service connected");
        int i2 = b.f12861a;
        if (iBinder == null) {
            cVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(c.V0);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) {
                a aVar = new a();
                aVar.f12860a = iBinder;
                cVar = aVar;
            } else {
                cVar = (c) iInterfaceQueryLocalInterface;
            }
        }
        androidx.work.impl.utils.futures.h hVar = this.f12865a;
        hVar.getClass();
        Object obj = cVar;
        if (cVar == null) {
            obj = androidx.work.impl.utils.futures.g.f12752g;
        }
        if (androidx.work.impl.utils.futures.g.f12751f.h(hVar, null, obj)) {
            androidx.work.impl.utils.futures.g.b(hVar);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        androidx.work.r.e().h(b, "Service disconnected");
        this.f12865a.g(new RuntimeException("Service disconnected"));
    }
}
