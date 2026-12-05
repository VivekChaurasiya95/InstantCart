package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77680a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77681c;

    public e(String str, in.swiggy.android.dls.imageloading.a aVar, String str2) {
        str.getClass();
        this.f77680a = str;
        this.b = aVar;
        this.f77681c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f77680a, eVar.f77680a) && this.b.equals(eVar.b) && Intrinsics.e(this.f77681c, eVar.f77681c);
    }

    public final int hashCode() {
        int iB = com.swiggy.assure.v1.x0.b(this.b, this.f77680a.hashCode() * 31, 31);
        String str = this.f77681c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigBaseImageUiModel(assetId=");
        sb.append(this.f77680a);
        sb.append(", imageBuilder=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f77681c, ")");
    }
}
