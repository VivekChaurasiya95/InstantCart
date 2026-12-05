package in.swiggy.android.tejas.im.pdp.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/data/LoudCalloutEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/instamart_base/obd/a;", "", "widgetId", "data", "<init>", "(Ljava/lang/String;Lin/swiggy/android/instamart_base/obd/a;)V", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/instamart_base/obd/a;", "copy", "(Ljava/lang/String;Lin/swiggy/android/instamart_base/obd/a;)Lin/swiggy/android/tejas/im/pdp/data/LoudCalloutEntity;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getWidgetId", "Lin/swiggy/android/instamart_base/obd/a;", "getData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LoudCalloutEntity extends ListingCardEntity<in.swiggy.android.instamart_base.obd.a> {

    @NotNull
    private final in.swiggy.android.instamart_base.obd.a data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoudCalloutEntity(@NotNull String str, @NotNull in.swiggy.android.instamart_base.obd.a aVar) {
        super(null, null, false, null, 15, null);
        str.getClass();
        aVar.getClass();
        this.widgetId = str;
        this.data = aVar;
    }

    public static /* synthetic */ LoudCalloutEntity copy$default(LoudCalloutEntity loudCalloutEntity, String str, in.swiggy.android.instamart_base.obd.a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = loudCalloutEntity.widgetId;
        }
        if ((i2 & 2) != 0) {
            aVar = loudCalloutEntity.data;
        }
        return loudCalloutEntity.copy(str, aVar);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final in.swiggy.android.instamart_base.obd.a getData() {
        return this.data;
    }

    @NotNull
    public final LoudCalloutEntity copy(@NotNull String widgetId, @NotNull in.swiggy.android.instamart_base.obd.a data) {
        widgetId.getClass();
        data.getClass();
        return new LoudCalloutEntity(widgetId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoudCalloutEntity)) {
            return false;
        }
        LoudCalloutEntity loudCalloutEntity = (LoudCalloutEntity) other;
        return Intrinsics.e(this.widgetId, loudCalloutEntity.widgetId) && Intrinsics.e(this.data, loudCalloutEntity.data);
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.widgetId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "LoudCalloutEntity(widgetId=" + this.widgetId + ", data=" + this.data + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public in.swiggy.android.instamart_base.obd.a getData() {
        return this.data;
    }

    public /* synthetic */ LoudCalloutEntity(String str, in.swiggy.android.instamart_base.obd.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "null" : str, aVar);
    }
}
