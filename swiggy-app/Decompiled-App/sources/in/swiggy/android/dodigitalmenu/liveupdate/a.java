package in.swiggy.android.dodigitalmenu.liveupdate;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45930a;
    public final Uri b;

    public a(Uri uri, String str) {
        uri.getClass();
        this.f45930a = str;
        this.b = uri;
    }

    public final String a() {
        return this.f45930a;
    }

    public final Uri b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45930a.equals(aVar.f45930a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45930a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredLiveAction(actionKey=" + this.f45930a + ", uri=" + this.b + ")";
    }
}
