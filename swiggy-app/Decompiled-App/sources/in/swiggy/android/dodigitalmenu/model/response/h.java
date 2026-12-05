package in.swiggy.android.dodigitalmenu.model.response;

import androidx.camera.camera2.internal.l;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f46032a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46033c;

    public h(int i2, String str, LinkedHashMap linkedHashMap) {
        str.getClass();
        this.f46032a = linkedHashMap;
        this.b = i2;
        this.f46033c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f46032a.equals(hVar.f46032a) && this.b == hVar.b && Intrinsics.e(this.f46033c, hVar.f46033c);
    }

    public final int hashCode() {
        return this.f46033c.hashCode() + l.b(this.b, this.f46032a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserSessionConfigResponse(sessionConfigs=");
        sb.append(this.f46032a);
        sb.append(", statusCode=");
        sb.append(this.b);
        sb.append(", statusMessage=");
        return l.v(sb, this.f46033c, ")");
    }
}
