package kotlinx.serialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements SerialDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f88472a;
    public final kotlin.reflect.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f88473c;

    public b(g gVar, kotlin.reflect.c cVar) {
        cVar.getClass();
        this.f88472a = gVar;
        this.b = cVar;
        this.f88473c = gVar.f88482a + '<' + ((kotlin.jvm.internal.f) cVar).f() + '>';
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean b() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        return this.f88472a.c(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final com.facebook.appevents.internal.e d() {
        return this.f88472a.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.f88472a.f88483c;
    }

    public final boolean equals(Object obj) {
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && this.f88472a.equals(bVar.f88472a) && Intrinsics.e(bVar.b, this.b);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        return this.f88472a.f88486f[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        return this.f88472a.f88488h[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return this.f88472a.f88484d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor h(int i2) {
        return this.f88472a.f88487g[i2];
    }

    public final int hashCode() {
        return this.f88473c.hashCode() + (((kotlin.jvm.internal.f) this.b).hashCode() * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        return this.f88473c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i2) {
        return this.f88472a.f88489i[i2];
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.f88472a + ')';
    }
}
