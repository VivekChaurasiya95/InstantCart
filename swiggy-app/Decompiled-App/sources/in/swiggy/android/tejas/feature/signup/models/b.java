package in.swiggy.android.tejas.feature.signup.models;

import androidx.camera.camera2.internal.l;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.tejas.oldapi.network.requests.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final CloningSignals cloningSignals;

    @NotNull
    private final String deviceManufacturer;

    @NotNull
    private final String deviceModelName;

    @NotNull
    private final w signUp;

    public b(CloningSignals cloningSignals, w wVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.cloningSignals = cloningSignals;
        this.signUp = wVar;
        this.deviceManufacturer = str;
        this.deviceModelName = str2;
    }

    public final CloningSignals a() {
        return this.cloningSignals;
    }

    public final String b() {
        return this.deviceManufacturer;
    }

    public final String c() {
        return this.deviceModelName;
    }

    public final w d() {
        return this.signUp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.cloningSignals, bVar.cloningSignals) && Intrinsics.e(this.signUp, bVar.signUp) && Intrinsics.e(this.deviceManufacturer, bVar.deviceManufacturer) && Intrinsics.e(this.deviceModelName, bVar.deviceModelName);
    }

    public final int hashCode() {
        return this.deviceModelName.hashCode() + defpackage.w.b((this.signUp.hashCode() + (this.cloningSignals.hashCode() * 31)) * 31, 31, this.deviceManufacturer);
    }

    public final String toString() {
        CloningSignals cloningSignals = this.cloningSignals;
        w wVar = this.signUp;
        String str = this.deviceManufacturer;
        String str2 = this.deviceModelName;
        StringBuilder sb = new StringBuilder("SignUpData(cloningSignals=");
        sb.append(cloningSignals);
        sb.append(", signUp=");
        sb.append(wVar);
        sb.append(", deviceManufacturer=");
        return l.w(sb, str, ", deviceModelName=", str2, ")");
    }
}
