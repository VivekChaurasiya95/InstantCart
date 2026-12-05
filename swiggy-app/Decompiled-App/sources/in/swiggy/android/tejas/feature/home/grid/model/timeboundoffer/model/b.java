package in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String description;

    @NotNull
    private final String expiryColor;

    @NotNull
    private final String expiryText;

    @NotNull
    private final String header;

    @NotNull
    private final String imageId;

    public b(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.header = str;
        this.description = str2;
        this.imageId = str3;
        this.expiryText = str4;
        this.expiryColor = str5;
    }

    public final String a() {
        return this.description;
    }

    public final String b() {
        return this.expiryColor;
    }

    public final String c() {
        return this.expiryText;
    }

    public final String d() {
        return this.header;
    }

    public final String e() {
        return this.imageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.header, bVar.header) && Intrinsics.e(this.description, bVar.description) && Intrinsics.e(this.imageId, bVar.imageId) && Intrinsics.e(this.expiryText, bVar.expiryText) && Intrinsics.e(this.expiryColor, bVar.expiryColor);
    }

    public final int hashCode() {
        return this.expiryColor.hashCode() + w.b(w.b(w.b(this.header.hashCode() * 31, 31, this.description), 31, this.imageId), 31, this.expiryText);
    }

    public final String toString() {
        String str = this.header;
        String str2 = this.description;
        String str3 = this.imageId;
        String str4 = this.expiryText;
        String str5 = this.expiryColor;
        StringBuilder sbW = w.w("TimeBoundOffer(header=", str, ", description=", str2, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", expiryText=", str4, ", expiryColor=");
        return l.v(sbW, str5, ")");
    }
}
