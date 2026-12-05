package in.swiggy.android.compose.search.contract;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36068a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36070d;

    public j(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.f36068a = str;
        this.b = str2;
        this.f36069c = str3;
        this.f36070d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f36068a, jVar.f36068a) && Intrinsics.e(this.b, jVar.b) && this.f36069c.equals(jVar.f36069c) && this.f36070d.equals(jVar.f36070d);
    }

    public final int hashCode() {
        return this.f36070d.hashCode() + w.b(w.b(this.f36068a.hashCode() * 31, 31, this.b), 31, this.f36069c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(w.w("SuggestionAggregateImpressed(query=", this.f36068a, ", trackingId=", this.b, ", value="), this.f36069c, ", effectiveTabId=", this.f36070d, ")");
    }
}
