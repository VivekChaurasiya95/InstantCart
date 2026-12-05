package in.swiggy.android.compose.navigation.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33847a;
    public final String b;

    public a(String str) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        str.getClass();
        this.f33847a = str;
        this.b = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f33847a, aVar.f33847a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return w.b(this.f33847a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.q("NavigationRequest(deeplink=", this.f33847a, ", requestId=", this.b, ", extras=null)");
    }
}
