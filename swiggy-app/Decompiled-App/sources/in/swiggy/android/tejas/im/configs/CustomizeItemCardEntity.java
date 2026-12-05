package in.swiggy.android.tejas.im.configs;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/im/configs/CustomizeItemCardEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "", "data", "<init>", "(Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CustomizeItemCardEntity extends ListingCardEntity<String> {

    @NotNull
    private final String data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizeItemCardEntity(@NotNull String str) {
        super(null, null, false, null, 15, null);
        str.getClass();
        this.data = str;
    }

    public static /* synthetic */ CustomizeItemCardEntity copy$default(CustomizeItemCardEntity customizeItemCardEntity, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = customizeItemCardEntity.data;
        }
        return customizeItemCardEntity.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final CustomizeItemCardEntity copy(@NotNull String data) {
        data.getClass();
        return new CustomizeItemCardEntity(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomizeItemCardEntity) && Intrinsics.e(this.data, ((CustomizeItemCardEntity) other).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return w.D("CustomizeItemCardEntity(data=", this.data, ")");
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public String getData() {
        return this.data;
    }
}
