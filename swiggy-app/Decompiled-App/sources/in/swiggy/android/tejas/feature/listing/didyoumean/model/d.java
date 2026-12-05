package in.swiggy.android.tejas.feature.listing.didyoumean.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends f {

    @NotNull
    private final String fontColor;

    @NotNull
    private final LabelFont fontType;

    @NotNull
    private final String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, LabelFont labelFont, String str2) {
        super(str);
        str.getClass();
        str2.getClass();
        this.text = str;
        this.fontType = labelFont;
        this.fontColor = str2;
    }

    @Override // in.swiggy.android.tejas.feature.listing.didyoumean.model.f
    public final String a() {
        return this.text;
    }

    public final String b() {
        return this.fontColor;
    }

    public final LabelFont c() {
        return this.fontType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.text, dVar.text) && this.fontType == dVar.fontType && Intrinsics.e(this.fontColor, dVar.fontColor);
    }

    public final int hashCode() {
        return this.fontColor.hashCode() + ((this.fontType.hashCode() + (this.text.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.text;
        LabelFont labelFont = this.fontType;
        String str2 = this.fontColor;
        StringBuilder sb = new StringBuilder("Custom(text=");
        sb.append(str);
        sb.append(", fontType=");
        sb.append(labelFont);
        sb.append(", fontColor=");
        return l.v(sb, str2, ")");
    }
}
