package in.swiggy.android.searchpagecommons.gifting;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f63846a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63847c;

    public /* synthetic */ h(int i2, e eVar, int i3, String str) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, f.f63845a.getDescriptor());
            throw null;
        }
        this.f63846a = eVar;
        this.b = i3;
        this.f63847c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f63846a, hVar.f63846a) && this.b == hVar.b && Intrinsics.e(this.f63847c, hVar.f63847c);
    }

    public final int hashCode() {
        return this.f63847c.hashCode() + l.b(this.b, this.f63846a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchBarConfig(placeHolder=");
        sb.append(this.f63846a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", searchLink=");
        return l.v(sb, this.f63847c, ")");
    }
}
