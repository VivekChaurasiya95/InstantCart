package in.swiggy.android.tejas.im.configs;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final String body;

    @NotNull
    private final CTA cta;

    @NotNull
    private final String leadingImageId;

    public o(String str, String str2, String str3, CTA cta) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.cta = cta;
        this.backgroundColor = str;
        this.body = str2;
        this.leadingImageId = str3;
    }

    public final String a() {
        return this.body;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.cta, oVar.cta) && Intrinsics.e(this.backgroundColor, oVar.backgroundColor) && Intrinsics.e(this.body, oVar.body) && Intrinsics.e(this.leadingImageId, oVar.leadingImageId);
    }

    public final int hashCode() {
        return this.leadingImageId.hashCode() + w.b(w.b(this.cta.hashCode() * 31, 31, this.backgroundColor), 31, this.body);
    }

    public final String toString() {
        CTA cta = this.cta;
        String str = this.backgroundColor;
        String str2 = this.body;
        String str3 = this.leadingImageId;
        StringBuilder sb = new StringBuilder("StripWidget(cta=");
        sb.append(cta);
        sb.append(", backgroundColor=");
        sb.append(str);
        sb.append(", body=");
        return androidx.camera.camera2.internal.l.w(sb, str2, ", leadingImageId=", str3, ")");
    }
}
