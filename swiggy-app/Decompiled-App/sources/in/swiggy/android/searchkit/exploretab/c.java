package in.swiggy.android.searchkit.exploretab;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63583a;
    public final String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f63582a.getDescriptor());
            throw null;
        }
        this.f63583a = str;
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
        return Intrinsics.e(this.f63583a, cVar.f63583a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f63583a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("EmojiModel(emoji=", this.f63583a, ", description=", this.b, ")");
    }
}
