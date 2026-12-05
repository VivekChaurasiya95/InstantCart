package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f27929a;
    public final UploadState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27930c;

    public a(Uri uri, UploadState uploadState, String str) {
        uploadState.getClass();
        this.f27929a = uri;
        this.b = uploadState;
        this.f27930c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27929a.equals(aVar.f27929a) && this.b == aVar.b && Intrinsics.e(this.f27930c, aVar.f27930c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f27929a.hashCode() * 31)) * 31;
        String str = this.f27930c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalImage(localUri=");
        sb.append(this.f27929a);
        sb.append(", uploadState=");
        sb.append(this.b);
        sb.append(", tempS3Uri=");
        return l.v(sb, this.f27930c, ")");
    }
}
