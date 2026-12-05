package in.swiggy.android.tejas.commons.model;

import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final Padding padding;
    private final TextInfoV2 text;

    @NotNull
    private final InlineSeparatorType type;

    public a(InlineSeparatorType inlineSeparatorType, TextInfoV2 textInfoV2, Padding padding) {
        inlineSeparatorType.getClass();
        this.type = inlineSeparatorType;
        this.text = textInfoV2;
        this.padding = padding;
    }

    public final Padding a() {
        return this.padding;
    }

    public final TextInfoV2 b() {
        return this.text;
    }

    public final InlineSeparatorType c() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.type == aVar.type && Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.padding, aVar.padding);
    }

    public final int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        Padding padding = this.padding;
        return iHashCode2 + (padding != null ? padding.hashCode() : 0);
    }

    public final String toString() {
        return "InlineSeparatorConfigModel(type=" + this.type + ", text=" + this.text + ", padding=" + this.padding + ")";
    }
}
