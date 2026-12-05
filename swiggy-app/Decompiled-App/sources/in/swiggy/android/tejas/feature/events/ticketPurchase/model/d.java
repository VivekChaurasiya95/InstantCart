package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final String backgroundColor;
    private final TextInfoV2 code;

    @NotNull
    private final String description;

    @NotNull
    private final String logo;

    public d(TextInfoV2 textInfoV2, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.code = textInfoV2;
        this.backgroundColor = str;
        this.logo = str2;
        this.description = str3;
    }

    public final String a() {
        return this.backgroundColor;
    }

    public final TextInfoV2 b() {
        return this.code;
    }

    public final String c() {
        return this.description;
    }

    public final String d() {
        return this.logo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.code, dVar.code) && Intrinsics.e(this.backgroundColor, dVar.backgroundColor) && Intrinsics.e(this.logo, dVar.logo) && Intrinsics.e(this.description, dVar.description);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.code;
        return this.description.hashCode() + w.b(w.b((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31, this.backgroundColor), 31, this.logo);
    }

    public final String toString() {
        TextInfoV2 textInfoV2 = this.code;
        String str = this.backgroundColor;
        String str2 = this.logo;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("OfferCouponV2(code=");
        sb.append(textInfoV2);
        sb.append(", backgroundColor=");
        sb.append(str);
        sb.append(", logo=");
        return androidx.camera.camera2.internal.l.w(sb, str2, ", description=", str3, ")");
    }
}
