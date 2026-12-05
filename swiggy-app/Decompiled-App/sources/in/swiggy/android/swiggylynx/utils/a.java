package in.swiggy.android.swiggylynx.utils;

import android.content.Intent;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66054a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f66055c;

    public a(int i2, int i3, Intent intent) {
        this.f66054a = i2;
        this.b = i3;
        this.f66055c = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f66054a == aVar.f66054a && this.b == aVar.b && Intrinsics.e(this.f66055c, aVar.f66055c);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f66054a) * 31, 31);
        Intent intent = this.f66055c;
        return iB + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = w.u("ActivityResultData(requestCode=", ", resultCode=", this.f66054a, this.b, ", data=");
        sbU.append(this.f66055c);
        sbU.append(")");
        return sbU.toString();
    }
}
