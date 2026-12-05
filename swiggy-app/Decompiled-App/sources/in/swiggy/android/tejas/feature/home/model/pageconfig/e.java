package in.swiggy.android.tejas.feature.home.model.pageconfig;

import defpackage.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends d {

    @NotNull
    private final String croutonText;

    @NotNull
    private final String croutonTitle;

    @NotNull
    private final String imageId;

    @NotNull
    private final Map<String, String> metaInfo;

    public e(String str, String str2, String str3, LinkedHashMap linkedHashMap) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.croutonTitle = str;
        this.croutonText = str2;
        this.imageId = str3;
        this.metaInfo = linkedHashMap;
    }

    public final String b() {
        return this.croutonText;
    }

    public final String c() {
        return this.croutonTitle;
    }

    public final String d() {
        return this.imageId;
    }

    public final Map e() {
        return this.metaInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.croutonTitle, eVar.croutonTitle) && Intrinsics.e(this.croutonText, eVar.croutonText) && Intrinsics.e(this.imageId, eVar.imageId) && Intrinsics.e(this.metaInfo, eVar.metaInfo);
    }

    public final int hashCode() {
        return this.metaInfo.hashCode() + w.b(w.b(this.croutonTitle.hashCode() * 31, 31, this.croutonText), 31, this.imageId);
    }

    public final String toString() {
        String str = this.croutonTitle;
        String str2 = this.croutonText;
        String str3 = this.imageId;
        Map<String, String> map = this.metaInfo;
        StringBuilder sbW = w.w("HomeCroutonData(croutonTitle=", str, ", croutonText=", str2, ", imageId=");
        sbW.append(str3);
        sbW.append(", metaInfo=");
        sbW.append(map);
        sbW.append(")");
        return sbW.toString();
    }
}
