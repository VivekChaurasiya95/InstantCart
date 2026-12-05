package in.swiggy.android.tejas.feature.bot;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;
    private final LabelEntity labelEntity;

    @NotNull
    private final List<String> sourcesImageId;

    @NotNull
    private final SummaryType summaryType;

    public a(String str, String str2, SummaryType summaryType, LabelEntity labelEntity, List list) {
        str.getClass();
        str2.getClass();
        summaryType.getClass();
        list.getClass();
        this.id = str;
        this.imageId = str2;
        this.summaryType = summaryType;
        this.labelEntity = labelEntity;
        this.sourcesImageId = list;
    }

    public final String a() {
        return this.imageId;
    }

    public final LabelEntity b() {
        return this.labelEntity;
    }

    public final List c() {
        return this.sourcesImageId;
    }

    public final SummaryType d() {
        return this.summaryType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.imageId, aVar.imageId) && this.summaryType == aVar.summaryType && Intrinsics.e(this.labelEntity, aVar.labelEntity) && Intrinsics.e(this.sourcesImageId, aVar.sourcesImageId);
    }

    public final int hashCode() {
        int iHashCode = (this.summaryType.hashCode() + w.b(this.id.hashCode() * 31, 31, this.imageId)) * 31;
        LabelEntity labelEntity = this.labelEntity;
        return this.sourcesImageId.hashCode() + ((iHashCode + (labelEntity == null ? 0 : labelEntity.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.imageId;
        SummaryType summaryType = this.summaryType;
        LabelEntity labelEntity = this.labelEntity;
        List<String> list = this.sourcesImageId;
        StringBuilder sbW = w.w("BotSummary(id=", str, ", imageId=", str2, ", summaryType=");
        sbW.append(summaryType);
        sbW.append(", labelEntity=");
        sbW.append(labelEntity);
        sbW.append(", sourcesImageId=");
        return a1.m(sbW, list, ")");
    }
}
