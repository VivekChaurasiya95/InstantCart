package androidx.navigation3.runtime;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.f f11129a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f11130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f11131d;

    public d(kotlin.jvm.internal.f fVar, Function1 function1, Function1 function2, androidx.compose.runtime.internal.f fVar2) {
        this.f11129a = fVar;
        this.b = function1;
        this.f11130c = function2;
        this.f11131d = fVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f11129a.equals(dVar.f11129a) && this.b.equals(dVar.b) && this.f11130c.equals(dVar.f11130c) && this.f11131d == dVar.f11131d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f11131d.hashCode() + androidx.activity.a.b(androidx.activity.a.b(this.f11129a.hashCode() * 31, 31, this.b), 31, this.f11130c);
    }

    public final String toString() {
        return "EntryClassProvider(clazz=" + this.f11129a + ", clazzContentKey=" + this.b + ", metadata=" + this.f11130c + ", content=" + this.f11131d + ')';
    }
}
