package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomeConfig {

    @NotNull
    private final String description;

    @NotNull
    private final String url;

    @NotNull
    private final CreativeType urlType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2, CreativeType creativeType) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        str.getClass();
        str2.getClass();
        creativeType.getClass();
        this.description = str;
        this.url = str2;
        this.urlType = creativeType;
    }

    public final String b() {
        return this.description;
    }

    public final String c() {
        return this.url;
    }

    public final CreativeType d() {
        return this.urlType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.description, aVar.description) && Intrinsics.e(this.url, aVar.url) && this.urlType == aVar.urlType;
    }

    public final int hashCode() {
        return this.urlType.hashCode() + w.b(this.description.hashCode() * 31, 31, this.url);
    }

    public final String toString() {
        String str = this.description;
        String str2 = this.url;
        CreativeType creativeType = this.urlType;
        StringBuilder sbW = w.w("ShimmerCommsDataModel(description=", str, ", url=", str2, ", urlType=");
        sbW.append(creativeType);
        sbW.append(")");
        return sbW.toString();
    }
}
