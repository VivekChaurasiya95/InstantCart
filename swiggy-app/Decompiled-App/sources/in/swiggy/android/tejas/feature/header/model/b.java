package in.swiggy.android.tejas.feature.header.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String logoUrl;

    @NotNull
    private final List<String> text;

    public b(String str, List list) {
        str.getClass();
        list.getClass();
        this.logoUrl = str;
        this.text = list;
    }

    public final String a() {
        return this.logoUrl;
    }

    public final List b() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.logoUrl, bVar.logoUrl) && Intrinsics.e(this.text, bVar.text);
    }

    public final int hashCode() {
        return this.text.hashCode() + (this.logoUrl.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("ElongatedLogoData(logoUrl=", this.logoUrl, ", text=", this.text, ")");
    }
}
