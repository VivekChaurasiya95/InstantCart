package in.swiggy.dls.common_component_kit.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f79684a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f79686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f79687e;

    public t(boolean z, Long l2, String str, s sVar, s sVar2) {
        this.f79684a = z;
        this.b = l2;
        this.f79685c = str;
        this.f79686d = sVar;
        this.f79687e = sVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f79684a == tVar.f79684a && Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f79685c, tVar.f79685c) && this.f79686d.equals(tVar.f79686d) && this.f79687e.equals(tVar.f79687e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f79684a) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f79685c;
        return this.f79687e.hashCode() + ((this.f79686d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "TimerData(isTimerEnabled=" + this.f79684a + ", endTimeStamp=" + this.b + ", format=" + this.f79685c + ", defaultText=" + this.f79686d + ", expiredText=" + this.f79687e + ")";
    }
}
