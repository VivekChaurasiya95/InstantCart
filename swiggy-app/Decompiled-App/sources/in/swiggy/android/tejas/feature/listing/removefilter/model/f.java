package in.swiggy.android.tejas.feature.listing.removefilter.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends h {

    @NotNull
    private final HighlightedTextType tag;

    @NotNull
    private final String text;

    public f(String str) {
        super(0);
        this.text = str;
        this.tag = HighlightedTextType.Orange;
    }

    @Override // in.swiggy.android.tejas.feature.listing.removefilter.model.h
    public final String a() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.text, ((f) obj).text);
    }

    public final int hashCode() {
        return this.text.hashCode();
    }

    public final String toString() {
        return w.D("Orange(text=", this.text, ")");
    }
}
