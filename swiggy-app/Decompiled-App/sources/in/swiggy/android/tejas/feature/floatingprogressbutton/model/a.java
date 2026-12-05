package in.swiggy.android.tejas.feature.floatingprogressbutton.model;

import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final Integer cornerRadius;
    private final TextInfoV2 text;

    public a(TextInfoV2 textInfoV2, Integer num) {
        this.text = textInfoV2;
        this.cornerRadius = num;
    }

    public final Integer a() {
        return this.cornerRadius;
    }

    public final TextInfoV2 b() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.cornerRadius, aVar.cornerRadius);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        Integer num = this.cornerRadius;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "FloatingButton(text=" + this.text + ", cornerRadius=" + this.cornerRadius + ")";
    }

    public a() {
        this(null, null);
    }
}
