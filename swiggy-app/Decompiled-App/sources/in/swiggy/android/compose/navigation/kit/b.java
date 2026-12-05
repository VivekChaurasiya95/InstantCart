package in.swiggy.android.compose.navigation.kit;

import android.content.Intent;
import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33848a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f33849c;

    public b(int i2, Intent intent, String str) {
        str.getClass();
        this.f33848a = str;
        this.b = i2;
        this.f33849c = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f33848a, bVar.f33848a) && this.b == bVar.b && Intrinsics.e(this.f33849c, bVar.f33849c);
    }

    public final int hashCode() {
        int iB = l.b(this.b, this.f33848a.hashCode() * 31, 31);
        Intent intent = this.f33849c;
        return iB + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "NavigationResult(requestId=", this.f33848a, ", resultCode=", ", data=");
        sbR.append(this.f33849c);
        sbR.append(")");
        return sbR.toString();
    }
}
