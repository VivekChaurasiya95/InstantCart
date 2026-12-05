package in.swiggy.android.tejas.commons.feature.home;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/PaginationEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/home/b;", "data", "", "widgetId", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/b;Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/feature/home/b;", "getData", "()Lin/swiggy/android/tejas/commons/feature/home/b;", "Ljava/lang/String;", "getWidgetId", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PaginationEntity extends ListingCardEntity<b> {

    @NotNull
    private final b data;

    @NotNull
    private final String widgetId;

    public /* synthetic */ PaginationEntity(b bVar, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i2 & 2) != 0 ? "null" : str);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public /* bridge */ /* synthetic */ b getData() {
        getData();
        return null;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public b getData() {
        return null;
    }

    public PaginationEntity(@NotNull b bVar, @NotNull String str) {
        throw null;
    }
}
