package in.swiggy.android.tejas.feature.listing.searchbarhint.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String text;

    public a(String str) {
        str.getClass();
        this.text = str;
    }

    public final String a() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.text, ((a) obj).text);
    }

    public final int hashCode() {
        return this.text.hashCode();
    }

    public final String toString() {
        return w.D("SearchBarHint(text=", this.text, ")");
    }
}
