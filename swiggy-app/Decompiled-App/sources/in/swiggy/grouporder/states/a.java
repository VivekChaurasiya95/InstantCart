package in.swiggy.grouporder.states;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84542a;
    public final Function0 b;

    public a(String str, Function0 function0) {
        this.f84542a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f84542a.equals(aVar.f84542a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84542a.hashCode() * 31);
    }

    public final String toString() {
        return "ButtonData(text=" + this.f84542a + ", click=" + this.b + ")";
    }
}
