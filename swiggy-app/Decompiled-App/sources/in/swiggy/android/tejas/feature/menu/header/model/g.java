package in.swiggy.android.tejas.feature.menu.header.model;

import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private final String data;
    private final TextStyle textStyle;

    @NotNull
    private final TokenType tokenType;

    public g(String str, TextStyle textStyle, TokenType tokenType) {
        str.getClass();
        tokenType.getClass();
        this.data = str;
        this.textStyle = textStyle;
        this.tokenType = tokenType;
    }

    public final String a() {
        return this.data;
    }

    public final TextStyle b() {
        return this.textStyle;
    }

    public final TokenType c() {
        return this.tokenType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.data, gVar.data) && Intrinsics.e(this.textStyle, gVar.textStyle) && this.tokenType == gVar.tokenType;
    }

    public final int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        TextStyle textStyle = this.textStyle;
        return this.tokenType.hashCode() + ((iHashCode + (textStyle == null ? 0 : textStyle.hashCode())) * 31);
    }

    public final String toString() {
        return "Token(data=" + this.data + ", textStyle=" + this.textStyle + ", tokenType=" + this.tokenType + ")";
    }
}
