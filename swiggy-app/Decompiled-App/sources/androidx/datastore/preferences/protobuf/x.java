package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class x implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f10483a;
    public z b;

    public x(z zVar) {
        this.f10483a = zVar;
        if (zVar.g()) {
            com.google.gson.internal.c.t("Default instance must be immutable.");
            throw null;
        }
        this.b = zVar.i();
    }

    public final z a() {
        z zVarB = b();
        zVarB.getClass();
        if (z.f(zVarB, true)) {
            return zVarB;
        }
        throw new UninitializedMessageException();
    }

    public final z b() {
        boolean zG = this.b.g();
        z zVar = this.b;
        if (!zG) {
            return zVar;
        }
        zVar.getClass();
        v0 v0Var = v0.f10478c;
        v0Var.getClass();
        v0Var.a(zVar.getClass()).c(zVar);
        zVar.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        z zVarI = this.f10483a.i();
        z zVar = this.b;
        v0 v0Var = v0.f10478c;
        v0Var.getClass();
        v0Var.a(zVarI.getClass()).a(zVarI, zVar);
        this.b = zVarI;
    }

    public final Object clone() {
        z zVar = this.f10483a;
        zVar.getClass();
        x xVar = (x) zVar.c(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
        xVar.b = b();
        return xVar;
    }
}
