package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    @NotNull
    private final String category;

    @NotNull
    private final String imgUrl;
    private final TextInfoV2 text;

    @NotNull
    private final String title;

    public j(TextInfoV2 textInfoV2, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.category = str;
        this.title = str2;
        this.imgUrl = str3;
        this.text = textInfoV2;
    }

    public final String a() {
        return this.category;
    }

    public final String b() {
        return this.imgUrl;
    }

    public final TextInfoV2 c() {
        return this.text;
    }

    public final String d() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.category, jVar.category) && Intrinsics.e(this.title, jVar.title) && Intrinsics.e(this.imgUrl, jVar.imgUrl) && Intrinsics.e(this.text, jVar.text);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.category.hashCode() * 31, 31, this.title), 31, this.imgUrl);
        TextInfoV2 textInfoV2 = this.text;
        return iB + (textInfoV2 == null ? 0 : textInfoV2.hashCode());
    }

    public final String toString() {
        String str = this.category;
        String str2 = this.title;
        String str3 = this.imgUrl;
        TextInfoV2 textInfoV2 = this.text;
        StringBuilder sbW = w.w("TagsV2(category=", str, ", title=", str2, ", imgUrl=");
        sbW.append(str3);
        sbW.append(", text=");
        sbW.append(textInfoV2);
        sbW.append(")");
        return sbW.toString();
    }
}
