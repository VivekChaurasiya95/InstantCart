package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f16807f = new a(200, 10000, 10485760, 604800000, 81920);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16808a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16811e;

    public a(int i2, int i3, long j2, long j3, int i4) {
        this.f16808a = j2;
        this.b = i2;
        this.f16809c = i3;
        this.f16810d = j3;
        this.f16811e = i4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f16808a == aVar.f16808a && this.b == aVar.b && this.f16809c == aVar.f16809c && this.f16810d == aVar.f16810d && this.f16811e == aVar.f16811e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f16808a;
        int i2 = (((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f16809c) * 1000003;
        long j3 = this.f16810d;
        return this.f16811e ^ ((i2 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f16808a);
        sb.append(", loadBatchSize=");
        sb.append(this.b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f16809c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f16810d);
        sb.append(", maxBlobByteSizePerRow=");
        return androidx.camera.camera2.internal.l.r(sb, this.f16811e, "}");
    }
}
