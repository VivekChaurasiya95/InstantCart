package in.swiggy.android.tejas.feature.listing.collection.model;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/collection/model/RestaurantCollectionCtaEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", "", "collectionId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", CollectionLinkProcessor.THEME, "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantCollectionCtaEntity extends LabelEntity {

    @NotNull
    private final String collectionId;

    @NotNull
    private final String theme;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantCollectionCtaEntity(SearchLabel searchLabel, String str, String str2) {
        super(searchLabel, null, null, 6, null);
        str.getClass();
        str2.getClass();
        this.collectionId = str;
        this.theme = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }
}
