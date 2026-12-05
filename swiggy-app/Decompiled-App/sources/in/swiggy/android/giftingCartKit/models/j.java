package in.swiggy.android.giftingCartKit.models;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51684a;
    public final String b;

    public /* synthetic */ j(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, h.f51683a.getDescriptor());
            throw null;
        }
        this.f51684a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f51684a, jVar.f51684a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f51684a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("GiftingReplaceCartModel(olditem=", this.f51684a, ", newitem=", this.b, ")");
    }

    public j(String str, String str2) {
        str.getClass();
        this.f51684a = str;
        this.b = str2;
    }
}
