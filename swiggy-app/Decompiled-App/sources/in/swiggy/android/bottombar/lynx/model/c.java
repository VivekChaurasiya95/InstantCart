package in.swiggy.android.bottombar.lynx.model;

import com.swiggy.lynx.model.request.f;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@g
public final class c extends f {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30818a;
    public final l b;

    public c(int i2, String str, l lVar) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.f30817a.getDescriptor());
            throw null;
        }
        this.f30818a = str;
        if ((i2 & 2) == 0) {
            this.b = new z(new HashMap());
        } else {
            this.b = lVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f30818a, cVar.f30818a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f30818a.hashCode() * 31);
    }

    public final String toString() {
        return "SwitchBottomBarTabRequestPayload(tabIdentifier=" + this.f30818a + ", params=" + this.b + ")";
    }
}
