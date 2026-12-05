package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f88280a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f88281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f88282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f88283e;

    public /* synthetic */ u(Object obj, k kVar, kotlin.jvm.functions.c cVar, Throwable th, int i2) {
        this(obj, (i2 & 2) != 0 ? null : kVar, (i2 & 4) != 0 ? null : cVar, (Object) null, (i2 & 16) != 0 ? null : th);
    }

    public static u a(u uVar, k kVar, Throwable th, int i2) {
        Object obj = uVar.f88280a;
        if ((i2 & 2) != 0) {
            kVar = uVar.b;
        }
        k kVar2 = kVar;
        kotlin.jvm.functions.c cVar = uVar.f88281c;
        Object obj2 = uVar.f88282d;
        if ((i2 & 16) != 0) {
            th = uVar.f88283e;
        }
        return new u(obj, kVar2, cVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f88280a, uVar.f88280a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f88281c, uVar.f88281c) && Intrinsics.e(this.f88282d, uVar.f88282d) && Intrinsics.e(this.f88283e, uVar.f88283e);
    }

    public final int hashCode() {
        Object obj = this.f88280a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        k kVar = this.b;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        kotlin.jvm.functions.c cVar = this.f88281c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Object obj2 = this.f88282d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f88283e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f88280a + ", cancelHandler=" + this.b + ", onCancellation=" + this.f88281c + ", idempotentResume=" + this.f88282d + ", cancelCause=" + this.f88283e + ')';
    }

    public u(Object obj, k kVar, kotlin.jvm.functions.c cVar, Object obj2, Throwable th) {
        this.f88280a = obj;
        this.b = kVar;
        this.f88281c = cVar;
        this.f88282d = obj2;
        this.f88283e = th;
    }
}
