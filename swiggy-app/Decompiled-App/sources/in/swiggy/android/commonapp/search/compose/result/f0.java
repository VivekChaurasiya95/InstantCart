package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.label.compose.factory.b f31504a;
    public final kotlin.jvm.internal.f b = kotlin.jvm.internal.q.a(LabelEntity.class);

    public f0(in.swiggy.android.widget.label.compose.factory.b bVar) {
        this.f31504a = bVar;
    }

    public final in.swiggy.android.widget.compose.kit.h0 a(int i2, ListingCardEntity listingCardEntity, in.swiggy.android.compose.search.result.b0 b0Var) {
        b0Var.getClass();
        LabelEntity labelEntity = listingCardEntity instanceof LabelEntity ? (LabelEntity) listingCardEntity : null;
        if (labelEntity == null) {
            return null;
        }
        return this.f31504a.e(labelEntity, new in.swiggy.android.widget.compose.kit.h(i2, i2 + 1, "explore", false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554424), new in.swiggy.android.widget.label.compose.factory.c(BusinessLine.Food));
    }
}
