package in.swiggy.android.tejas.commons.feature.listing.searchbar.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/SearchBarEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/SearchBarItem;", "data", "widgetId", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/SearchBarItem;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/SearchBarItem;", "getWidgetId", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchBarEntity extends ListingCardEntity<SearchBarItem> {

    @NotNull
    private final SearchBarItem data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBarEntity(@NotNull SearchBarItem searchBarItem, @NotNull String str) {
        super(null, null, false, null, 15, null);
        searchBarItem.getClass();
        str.getClass();
        this.data = searchBarItem;
        this.widgetId = str;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public SearchBarItem getData() {
        return this.data;
    }

    public /* synthetic */ SearchBarEntity(SearchBarItem searchBarItem, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(searchBarItem, (i2 & 2) != 0 ? "null" : str);
    }
}
