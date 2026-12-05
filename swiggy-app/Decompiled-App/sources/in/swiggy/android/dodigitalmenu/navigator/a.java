package in.swiggy.android.dodigitalmenu.navigator;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46038a;
    public final HashMap b;

    public a(String str, HashMap map) {
        this.f46038a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f46038a, aVar.f46038a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        String str = this.f46038a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "LaunchDeeplink(uri=" + this.f46038a + ", meta=" + this.b + ")";
    }
}
