package kotlinx.serialization.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements kotlin.reflect.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.l f88564a;

    public p0(kotlin.reflect.l lVar) {
        lVar.getClass();
        this.f88564a = lVar;
    }

    @Override // kotlin.reflect.l
    public final List a() {
        return this.f88564a.a();
    }

    @Override // kotlin.reflect.l
    public final boolean b() {
        return this.f88564a.b();
    }

    @Override // kotlin.reflect.l
    public final kotlin.reflect.d c() {
        return this.f88564a.c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        p0 p0Var = obj instanceof p0 ? (p0) obj : null;
        kotlin.reflect.l lVar = p0Var != null ? p0Var.f88564a : null;
        kotlin.reflect.l lVar2 = this.f88564a;
        if (!Intrinsics.e(lVar2, lVar)) {
            return false;
        }
        kotlin.reflect.d dVarC = lVar2.c();
        if (dVarC instanceof kotlin.reflect.c) {
            kotlin.reflect.l lVar3 = obj instanceof kotlin.reflect.l ? (kotlin.reflect.l) obj : null;
            kotlin.reflect.d dVarC2 = lVar3 != null ? lVar3.c() : null;
            if (dVarC2 != null && (dVarC2 instanceof kotlin.reflect.c)) {
                return com.facebook.appevents.internal.e.u((kotlin.reflect.c) dVarC).equals(com.facebook.appevents.internal.e.u((kotlin.reflect.c) dVarC2));
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f88564a.hashCode();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.f88564a;
    }
}
