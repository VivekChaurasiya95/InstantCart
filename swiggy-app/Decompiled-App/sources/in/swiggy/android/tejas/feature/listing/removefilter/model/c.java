package in.swiggy.android.tejas.feature.listing.removefilter.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends h {

    @NotNull
    private final HighlightedTextType tag;

    @NotNull
    private final String text;

    public c(String str) {
        super(0);
        this.text = str;
        this.tag = HighlightedTextType.Image;
    }

    @Override // in.swiggy.android.tejas.feature.listing.removefilter.model.h
    public final String a() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.text, ((c) obj).text);
    }

    public final int hashCode() {
        return this.text.hashCode();
    }

    public final String toString() {
        return w.D("Image(text=", this.text, ")");
    }
}
