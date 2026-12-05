package in.swiggy.android.vegmode;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68131a;
    public final String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f68130a.getDescriptor());
            throw null;
        }
        this.f68131a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f68131a, cVar.f68131a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f68131a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("VegModeToggleContext(toggleIdentifier=", this.f68131a, ", toggleSTate=", this.b, ")");
    }

    public c(String str) {
        this.f68131a = "veg mode";
        this.b = str;
    }
}
