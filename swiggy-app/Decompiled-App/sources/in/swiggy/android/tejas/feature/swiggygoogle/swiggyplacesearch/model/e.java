package in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String id;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public e(String str, String str2, String str3) {
        this.title = str;
        this.subtitle = str2;
        this.id = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.title, eVar.title) && Intrinsics.e(this.subtitle, eVar.subtitle) && Intrinsics.e(this.id, eVar.id);
    }

    public final int hashCode() {
        return this.id.hashCode() + w.b(this.title.hashCode() * 31, 31, this.subtitle);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        return l.v(w.w("SwiggyGooglePlace(title=", str, ", subtitle=", str2, ", id="), this.id, ")");
    }
}
