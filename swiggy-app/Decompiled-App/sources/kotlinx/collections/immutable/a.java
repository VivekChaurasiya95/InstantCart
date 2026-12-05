package kotlinx.collections.immutable;

import kotlin.collections.f;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.collections.immutable.implementations.immutableList.a f87605a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87606c;

    public a(kotlinx.collections.immutable.implementations.immutableList.a aVar, int i2, int i3) {
        this.f87605a = aVar;
        this.b = i2;
        androidx.camera.core.c.j(i2, i3, aVar.size());
        this.f87606c = i3 - i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        androidx.camera.core.c.h(i2, this.f87606c);
        return this.f87605a.get(this.b + i2);
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f87606c;
    }

    @Override // kotlin.collections.f, java.util.List
    public final a subList(int i2, int i3) {
        androidx.camera.core.c.j(i2, i3, this.f87606c);
        int i4 = this.b;
        return new a(this.f87605a, i2 + i4, i4 + i3);
    }
}
