package in.swiggy.android.imCart.data.network;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52303a;

    public b(String str) {
        this.f52303a = str;
    }

    public final String a() {
        return this.f52303a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f52303a, ((b) obj).f52303a);
    }

    public final int hashCode() {
        String str = this.f52303a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("ApiFailure(message=", this.f52303a, ")");
    }

    public /* synthetic */ b() {
        this(null);
    }
}
