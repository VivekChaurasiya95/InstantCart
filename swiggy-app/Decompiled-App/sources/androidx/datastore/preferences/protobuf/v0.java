package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v0 f10478c = new v0();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f10479a = new j0();

    public final y0 a(Class cls) {
        q qVar;
        y0 y0VarV;
        Class cls2;
        c0.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        y0 y0Var = (y0) concurrentHashMap.get(cls);
        if (y0Var != null) {
            return y0Var;
        }
        j0 j0Var = this.f10479a;
        j0Var.getClass();
        Class cls3 = z0.f10487a;
        if (!z.class.isAssignableFrom(cls) && (cls2 = z0.f10487a) != null && !cls2.isAssignableFrom(cls)) {
            com.google.gson.internal.c.t("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        x0 x0VarA = ((i0) j0Var.f10433a).a(cls);
        if ((x0VarA.f10486d & 2) == 2) {
            if (z.class.isAssignableFrom(cls)) {
                y0VarV = q0.i(z0.f10488c, r.f10472a, x0VarA.f10484a);
            } else {
                e1 e1Var = z0.b;
                q qVar2 = r.b;
                if (qVar2 == null) {
                    defpackage.e.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                y0VarV = q0.i(e1Var, qVar2, x0VarA.f10484a);
            }
        } else if (z.class.isAssignableFrom(cls)) {
            r0 r0Var = s0.b;
            e0 e0Var = f0.b;
            g1 g1Var = z0.f10488c;
            q qVar3 = h0.f10422a[x0VarA.a().ordinal()] != 1 ? r.f10472a : null;
            l0 l0Var = m0.b;
            if (!(x0VarA instanceof x0)) {
                int[] iArr = p0.n;
                defpackage.e.c();
                return null;
            }
            y0VarV = p0.v(x0VarA, r0Var, e0Var, g1Var, qVar3, l0Var);
        } else {
            r0 r0Var2 = s0.f10474a;
            e0 e0Var2 = f0.f10409a;
            e1 e1Var2 = z0.b;
            if (h0.f10422a[x0VarA.a().ordinal()] != 1) {
                q qVar4 = r.b;
                if (qVar4 == null) {
                    defpackage.e.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                qVar = qVar4;
            } else {
                qVar = null;
            }
            l0 l0Var2 = m0.f10446a;
            if (!(x0VarA instanceof x0)) {
                int[] iArr2 = p0.n;
                defpackage.e.c();
                return null;
            }
            y0VarV = p0.v(x0VarA, r0Var2, e0Var2, e1Var2, qVar, l0Var2);
        }
        y0 y0Var2 = (y0) concurrentHashMap.putIfAbsent(cls, y0VarV);
        return y0Var2 != null ? y0Var2 : y0VarV;
    }
}
