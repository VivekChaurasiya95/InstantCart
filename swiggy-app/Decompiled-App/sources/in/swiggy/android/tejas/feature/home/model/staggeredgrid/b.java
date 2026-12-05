package in.swiggy.android.tejas.feature.home.model.staggeredgrid;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String background;
    private final String iconUrl;
    private final TextInfoV2 textInfo;

    public b(TextInfoV2 textInfoV2, String str, String str2) {
        this.textInfo = textInfoV2;
        this.background = str;
        this.iconUrl = str2;
    }

    public final String a() {
        return this.background;
    }

    public final String b() {
        return this.iconUrl;
    }

    public final TextInfoV2 c() {
        return this.textInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.textInfo, bVar.textInfo) && Intrinsics.e(this.background, bVar.background) && Intrinsics.e(this.iconUrl, bVar.iconUrl);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.textInfo;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        String str = this.background;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        TextInfoV2 textInfoV2 = this.textInfo;
        String str = this.background;
        String str2 = this.iconUrl;
        StringBuilder sb = new StringBuilder("Overlay(textInfo=");
        sb.append(textInfoV2);
        sb.append(", background=");
        sb.append(str);
        sb.append(", iconUrl=");
        return l.v(sb, str2, ")");
    }
}
