package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class kg implements ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35168a;
    public final String b;

    public kg(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f35168a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kg)) {
            return false;
        }
        kg kgVar = (kg) obj;
        return Intrinsics.e(this.f35168a, kgVar.f35168a) && Intrinsics.e(this.b, kgVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35168a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RegisterRichCandidate(filterId=", this.f35168a, ", assetId=", this.b, ")");
    }
}
