package in.swiggy.android.composer.feature.pockethero;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38132a;
    public final String b;

    public b(String str, String str2) {
        this.f38132a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f38132a, bVar.f38132a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        String str = this.f38132a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return l.q("PocketHeroMenuTextUIState(text=", this.f38132a, ", image=", this.b, ")");
    }
}
