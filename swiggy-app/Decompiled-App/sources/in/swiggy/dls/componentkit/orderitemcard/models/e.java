package in.swiggy.dls.componentkit.orderitemcard.models;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81374a;
    public final Function1 b;

    public e(String str, Function1 function1) {
        str.getClass();
        this.f81374a = str;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f81374a, eVar.f81374a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + androidx.camera.camera2.internal.l.b(5, this.f81374a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "UnratedSmall(label=" + this.f81374a + ", totalRating=5, onClick=" + this.b + ")";
    }
}
