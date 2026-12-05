package in.swiggy.grouporder.states;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84582a;
    public final a b;

    public s(String str, a aVar) {
        str.getClass();
        this.f84582a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f84582a, sVar.f84582a) && this.b.equals(sVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.f84582a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "SuccessState(message=" + this.f84582a + ", primaryCta=" + this.b + ", secondaryCta=null)";
    }
}
