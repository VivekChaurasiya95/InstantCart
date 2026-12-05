package io.ktor.client.statement;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.util.reflect.a f86097a;
    public final Object b;

    public c(io.ktor.util.reflect.a aVar, Object obj) {
        aVar.getClass();
        obj.getClass();
        this.f86097a = aVar;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f86097a, cVar.f86097a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f86097a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpResponseContainer(expectedType=");
        sb.append(this.f86097a);
        sb.append(", response=");
        return l.s(sb, this.b, ')');
    }
}
