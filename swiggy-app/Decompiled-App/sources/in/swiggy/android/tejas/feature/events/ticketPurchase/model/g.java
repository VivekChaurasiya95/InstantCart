package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private final String description;

    @NotNull
    private final String imgUrl;

    @NotNull
    private final List<TextInfoV2> texts;
    private final TextInfoV2 title;

    public g(TextInfoV2 textInfoV2, ArrayList arrayList, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.title = textInfoV2;
        this.texts = arrayList;
        this.description = str;
        this.imgUrl = str2;
    }

    public final String a() {
        return this.description;
    }

    public final String b() {
        return this.imgUrl;
    }

    public final List c() {
        return this.texts;
    }

    public final TextInfoV2 d() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.title, gVar.title) && Intrinsics.e(this.texts, gVar.texts) && Intrinsics.e(this.description, gVar.description) && Intrinsics.e(this.imgUrl, gVar.imgUrl);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        return this.imgUrl.hashCode() + w.b(androidx.camera.camera2.internal.l.d((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31, this.texts), 31, this.description);
    }

    public final String toString() {
        TextInfoV2 textInfoV2 = this.title;
        List<TextInfoV2> list = this.texts;
        String str = this.description;
        String str2 = this.imgUrl;
        StringBuilder sb = new StringBuilder("OfferTermsAndConditionsV2(title=");
        sb.append(textInfoV2);
        sb.append(", texts=");
        sb.append(list);
        sb.append(", description=");
        return androidx.camera.camera2.internal.l.w(sb, str, ", imgUrl=", str2, ")");
    }
}
