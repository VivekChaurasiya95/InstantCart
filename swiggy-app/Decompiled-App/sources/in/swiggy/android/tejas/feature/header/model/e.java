package in.swiggy.android.tejas.feature.header.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String backgroundImage;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;

    @NotNull
    private final String lottieUrl;

    public e(String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.lottieUrl = str;
        this.backgroundImage = str2;
        this.dynamicInfoV2 = arrayList;
    }

    public final String a() {
        return this.backgroundImage;
    }

    public final List b() {
        return this.dynamicInfoV2;
    }

    public final String c() {
        return this.lottieUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.lottieUrl, eVar.lottieUrl) && Intrinsics.e(this.backgroundImage, eVar.backgroundImage) && Intrinsics.e(this.dynamicInfoV2, eVar.dynamicInfoV2);
    }

    public final int hashCode() {
        return this.dynamicInfoV2.hashCode() + w.b(this.lottieUrl.hashCode() * 31, 31, this.backgroundImage);
    }

    public final String toString() {
        String str = this.lottieUrl;
        String str2 = this.backgroundImage;
        return a1.m(w.w("StoryWidgetData(lottieUrl=", str, ", backgroundImage=", str2, ", dynamicInfoV2="), this.dynamicInfoV2, ")");
    }
}
