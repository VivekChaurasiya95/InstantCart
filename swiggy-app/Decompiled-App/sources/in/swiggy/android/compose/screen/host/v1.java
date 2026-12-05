package in.swiggy.android.compose.screen.host;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public final class v1 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f35762a;

    public v1(Intent intent) {
        this.f35762a = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v1) && this.f35762a.equals(((v1) obj).f35762a);
    }

    public final int hashCode() {
        return this.f35762a.hashCode() + (Integer.hashCode(-1) * 31);
    }

    public final String toString() {
        return "FinishWithResult(resultCode=-1, data=" + this.f35762a + ")";
    }
}
