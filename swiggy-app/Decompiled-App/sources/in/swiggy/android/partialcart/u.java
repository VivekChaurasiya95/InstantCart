package in.swiggy.android.partialcart;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class u {

    @NotNull
    public static final t Companion = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61712a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61713c;

    public /* synthetic */ u(int i2, String str, String str2, String str3) {
        if ((i2 & 1) == 0) {
            this.f61712a = "";
        } else {
            this.f61712a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f61713c = "";
        } else {
            this.f61713c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f61712a, uVar.f61712a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f61713c, uVar.f61713c);
    }

    public final int hashCode() {
        return this.f61713c.hashCode() + defpackage.w.b(this.f61712a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("CollectionExitDialogContent(title=", this.f61712a, ", subtitle=", this.b, ", iconUrl="), this.f61713c, ")");
    }
}
