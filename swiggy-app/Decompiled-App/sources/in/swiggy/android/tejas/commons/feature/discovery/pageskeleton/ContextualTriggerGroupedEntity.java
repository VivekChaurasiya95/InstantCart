package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.GroupedContextualTrigger;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/ContextualTriggerGroupedEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/GroupedContextualTrigger;", "data", "<init>", "(Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/GroupedContextualTrigger;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/GroupedContextualTrigger;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContextualTriggerGroupedEntity extends ListingCardEntity<GroupedContextualTrigger> {

    @NotNull
    private final GroupedContextualTrigger data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualTriggerGroupedEntity(@NotNull GroupedContextualTrigger groupedContextualTrigger) {
        super(null, null, false, null, 15, null);
        groupedContextualTrigger.getClass();
        this.data = groupedContextualTrigger;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public GroupedContextualTrigger getData() {
        return this.data;
    }
}
