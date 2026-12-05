package coil.request;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.memory.MemoryCache$Key;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f13379a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DataSource f13380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MemoryCache$Key f13381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13384g;

    public s(Drawable drawable, k kVar, DataSource dataSource, MemoryCache$Key memoryCache$Key, String str, boolean z, boolean z2) {
        this.f13379a = drawable;
        this.b = kVar;
        this.f13380c = dataSource;
        this.f13381d = memoryCache$Key;
        this.f13382e = str;
        this.f13383f = z;
        this.f13384g = z2;
    }

    @Override // coil.request.l
    public final Drawable a() {
        return this.f13379a;
    }

    @Override // coil.request.l
    public final k b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f13379a, sVar.f13379a) && Intrinsics.e(this.b, sVar.b) && this.f13380c == sVar.f13380c && Intrinsics.e(this.f13381d, sVar.f13381d) && Intrinsics.e(this.f13382e, sVar.f13382e) && this.f13383f == sVar.f13383f && this.f13384g == sVar.f13384g;
    }

    public final int hashCode() {
        int iHashCode = (this.f13380c.hashCode() + ((this.b.hashCode() + (this.f13379a.hashCode() * 31)) * 31)) * 31;
        MemoryCache$Key memoryCache$Key = this.f13381d;
        int iHashCode2 = (iHashCode + (memoryCache$Key == null ? 0 : memoryCache$Key.hashCode())) * 31;
        String str = this.f13382e;
        return Boolean.hashCode(this.f13384g) + defpackage.w.c((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f13383f);
    }
}
