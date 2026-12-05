package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String deeplink;

    @NotNull
    private final FacetBehaviour facetBehaviour;
    private final int facetIndex;

    public a(FacetBehaviour facetBehaviour, String str, int i2) {
        facetBehaviour.getClass();
        str.getClass();
        this.facetBehaviour = facetBehaviour;
        this.deeplink = str;
        this.facetIndex = i2;
    }

    public final String a() {
        return this.deeplink;
    }

    public final FacetBehaviour b() {
        return this.facetBehaviour;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.facetBehaviour == aVar.facetBehaviour && Intrinsics.e(this.deeplink, aVar.deeplink) && this.facetIndex == aVar.facetIndex;
    }

    public final int hashCode() {
        return Integer.hashCode(this.facetIndex) + w.b(this.facetBehaviour.hashCode() * 31, 31, this.deeplink);
    }

    public final String toString() {
        FacetBehaviour facetBehaviour = this.facetBehaviour;
        String str = this.deeplink;
        int i2 = this.facetIndex;
        StringBuilder sb = new StringBuilder("FacetProperties(facetBehaviour=");
        sb.append(facetBehaviour);
        sb.append(", deeplink=");
        sb.append(str);
        sb.append(", facetIndex=");
        return l.r(sb, i2, ")");
    }
}
