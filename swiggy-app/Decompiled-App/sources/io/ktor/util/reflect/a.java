package io.ktor.util.reflect;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.f;
import kotlin.reflect.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f86303a;
    public final l b;

    public a(f fVar, a0 a0Var) {
        this.f86303a = fVar;
        this.b = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        l lVar = this.b;
        if (lVar == null) {
            a aVar = (a) obj;
            if (aVar.b == null) {
                return this.f86303a.equals(aVar.f86303a);
            }
        }
        return Intrinsics.e(lVar, ((a) obj).b);
    }

    public final int hashCode() {
        l lVar = this.b;
        return lVar != null ? lVar.hashCode() : this.f86303a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.b;
        if (obj == null) {
            obj = this.f86303a;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
