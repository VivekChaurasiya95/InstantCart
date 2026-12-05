package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27931a;
    public final LoadState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27932c;

    public b(String str, LoadState loadState, String str2) {
        str.getClass();
        loadState.getClass();
        this.f27931a = str;
        this.b = loadState;
        this.f27932c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f27931a, bVar.f27931a) && this.b == bVar.b && Intrinsics.e(this.f27932c, bVar.f27932c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f27931a.hashCode() * 31)) * 31;
        String str = this.f27932c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteImage(mainS3Uri=");
        sb.append(this.f27931a);
        sb.append(", loadState=");
        sb.append(this.b);
        sb.append(", presignedUrl=");
        return l.v(sb, this.f27932c, ")");
    }
}
