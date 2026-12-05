package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {
    private final CTA cta;

    @NotNull
    private final List<String> description;
    private final String imageId;
    private final LabelEntity subTitle;
    private final LabelEntity title;

    public h(LabelEntity labelEntity, LabelEntity labelEntity2, String str, CTA cta, List list) {
        list.getClass();
        this.title = labelEntity;
        this.subTitle = labelEntity2;
        this.imageId = str;
        this.cta = cta;
        this.description = list;
    }

    public final List a() {
        return this.description;
    }

    public final LabelEntity b() {
        return this.subTitle;
    }

    public final LabelEntity c() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.title, hVar.title) && Intrinsics.e(this.subTitle, hVar.subTitle) && Intrinsics.e(this.imageId, hVar.imageId) && Intrinsics.e(this.cta, hVar.cta) && Intrinsics.e(this.description, hVar.description);
    }

    public final int hashCode() {
        LabelEntity labelEntity = this.title;
        int iHashCode = (labelEntity == null ? 0 : labelEntity.hashCode()) * 31;
        LabelEntity labelEntity2 = this.subTitle;
        int iHashCode2 = (iHashCode + (labelEntity2 == null ? 0 : labelEntity2.hashCode())) * 31;
        String str = this.imageId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CTA cta = this.cta;
        return this.description.hashCode() + ((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 31);
    }

    public final String toString() {
        LabelEntity labelEntity = this.title;
        LabelEntity labelEntity2 = this.subTitle;
        String str = this.imageId;
        CTA cta = this.cta;
        List<String> list = this.description;
        StringBuilder sb = new StringBuilder("PageHeaderV2(title=");
        sb.append(labelEntity);
        sb.append(", subTitle=");
        sb.append(labelEntity2);
        sb.append(", imageId=");
        sb.append(str);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", description=");
        return a1.m(sb, list, ")");
    }

    public h() {
        this(null, null, null, null, EmptyList.f87280a);
    }
}
