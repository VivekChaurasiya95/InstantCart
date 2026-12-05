package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperData;", "data", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperData;)V", "getData", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryParentTypeMapperEntity extends ListingCardEntity<CategoryParentTypeMapperData> {

    @NotNull
    private final CategoryParentTypeMapperData data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryParentTypeMapperEntity(@NotNull CategoryParentTypeMapperData categoryParentTypeMapperData) {
        super(null, null, false, null, 15, null);
        categoryParentTypeMapperData.getClass();
        this.data = categoryParentTypeMapperData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public CategoryParentTypeMapperData getData() {
        return this.data;
    }
}
