package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import android.net.Uri;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f27954a;

    public h(Uri uri) {
        this.f27954a = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f27954a.equals(((h) obj).f27954a);
    }

    public final int hashCode() {
        return this.f27954a.hashCode();
    }

    public final String toString() {
        return "Local(uri=" + this.f27954a + ")";
    }
}
