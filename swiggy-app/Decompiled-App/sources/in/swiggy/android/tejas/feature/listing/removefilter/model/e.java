package in.swiggy.android.tejas.feature.listing.removefilter.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends h {

    @NotNull
    private final HighlightedTextType tag;

    @NotNull
    private final String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str) {
        super(0);
        str.getClass();
        this.text = str;
        this.tag = HighlightedTextType.Normal;
    }

    @Override // in.swiggy.android.tejas.feature.listing.removefilter.model.h
    public final String a() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.text, ((e) obj).text);
    }

    public final int hashCode() {
        return this.text.hashCode();
    }

    public final String toString() {
        return w.D("Normal(text=", this.text, ")");
    }
}
