package in.swiggy.klytics.model.output;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84648a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84649c;

    public /* synthetic */ m(int i2, String str, String str2, boolean z) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, k.f84647a.getDescriptor());
            throw null;
        }
        this.f84648a = str;
        this.b = z;
        this.f84649c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f84648a, mVar.f84648a) && this.b == mVar.b && Intrinsics.e(this.f84649c, mVar.f84649c);
    }

    public final int hashCode() {
        return this.f84649c.hashCode() + w.c(this.f84648a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SwiggylyticsExtraParams(advertisingId=");
        sb.append(this.f84648a);
        sb.append(", advertisingOptIn=");
        sb.append(this.b);
        sb.append(", webviewUserAgent=");
        return androidx.camera.camera2.internal.l.t(sb, this.f84649c, ')');
    }

    public m(String str, boolean z, String str2) {
        this.f84648a = str;
        this.b = z;
        this.f84649c = str2;
    }
}
