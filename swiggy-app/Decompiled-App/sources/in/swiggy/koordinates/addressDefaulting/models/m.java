package in.swiggy.koordinates.addressDefaulting.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.a f84807a;
    public final LastKnownLocationType b;

    public m(in.swiggy.koordinates.core.a aVar, LastKnownLocationType lastKnownLocationType) {
        aVar.getClass();
        lastKnownLocationType.getClass();
        this.f84807a = aVar;
        this.b = lastKnownLocationType;
    }

    public final in.swiggy.koordinates.core.a a() {
        return this.f84807a;
    }

    public final LastKnownLocationType b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f84807a, mVar.f84807a) && this.b == mVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84807a.hashCode() * 31);
    }

    public final String toString() {
        return "Address(addressMetaData=" + this.f84807a + ", type=" + this.b + ')';
    }
}
