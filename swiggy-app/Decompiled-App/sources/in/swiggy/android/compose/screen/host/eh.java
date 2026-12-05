package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class eh {

    @NotNull
    public static final dh Companion = new dh();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34886a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34887c;

    public /* synthetic */ eh(int i2, String str, String str2, String str3) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, ch.f34760a.getDescriptor());
            throw null;
        }
        this.f34886a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f34887c = null;
        } else {
            this.f34887c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eh)) {
            return false;
        }
        eh ehVar = (eh) obj;
        return Intrinsics.e(this.f34886a, ehVar.f34886a) && Intrinsics.e(this.b, ehVar.b) && Intrinsics.e(this.f34887c, ehVar.f34887c);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f34886a.hashCode() * 31, 31, this.b);
        String str = this.f34887c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("SearchGuidedFacetData(id=", this.f34886a, ", label=", this.b, ", operator="), this.f34887c, ")");
    }

    public eh(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f34886a = str;
        this.b = str2;
        this.f34887c = str3;
    }
}
