package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.f;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\u0011¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionDiscoveryCard;", "", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/commons/f;", "Lkotlin/collections/ArrayList;", "restaurantList", "Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionThumbnail;", "thumbnail", "", "collectionId", "<init>", "(Ljava/util/ArrayList;Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionThumbnail;Ljava/lang/String;)V", "component1", "()Ljava/util/ArrayList;", "component2", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionThumbnail;", "component3", "()Ljava/lang/String;", "copy", "(Ljava/util/ArrayList;Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionThumbnail;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionDiscoveryCard;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getRestaurantList", "Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionThumbnail;", "getThumbnail", "Ljava/lang/String;", "getCollectionId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CollectionDiscoveryCard {

    @NotNull
    private final String collectionId;

    @NotNull
    private final ArrayList<f> restaurantList;

    @NotNull
    private final CollectionThumbnail thumbnail;

    public CollectionDiscoveryCard(@NotNull ArrayList<f> arrayList, @NotNull CollectionThumbnail collectionThumbnail, @NotNull String str) {
        arrayList.getClass();
        collectionThumbnail.getClass();
        str.getClass();
        this.restaurantList = arrayList;
        this.thumbnail = collectionThumbnail;
        this.collectionId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionDiscoveryCard copy$default(CollectionDiscoveryCard collectionDiscoveryCard, ArrayList arrayList, CollectionThumbnail collectionThumbnail, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = collectionDiscoveryCard.restaurantList;
        }
        if ((i2 & 2) != 0) {
            collectionThumbnail = collectionDiscoveryCard.thumbnail;
        }
        if ((i2 & 4) != 0) {
            str = collectionDiscoveryCard.collectionId;
        }
        return collectionDiscoveryCard.copy(arrayList, collectionThumbnail, str);
    }

    @NotNull
    public final ArrayList<f> component1() {
        return this.restaurantList;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CollectionThumbnail getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final CollectionDiscoveryCard copy(@NotNull ArrayList<f> restaurantList, @NotNull CollectionThumbnail thumbnail, @NotNull String collectionId) {
        restaurantList.getClass();
        thumbnail.getClass();
        collectionId.getClass();
        return new CollectionDiscoveryCard(restaurantList, thumbnail, collectionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionDiscoveryCard)) {
            return false;
        }
        CollectionDiscoveryCard collectionDiscoveryCard = (CollectionDiscoveryCard) other;
        return Intrinsics.e(this.restaurantList, collectionDiscoveryCard.restaurantList) && Intrinsics.e(this.thumbnail, collectionDiscoveryCard.thumbnail) && Intrinsics.e(this.collectionId, collectionDiscoveryCard.collectionId);
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final ArrayList<f> getRestaurantList() {
        return this.restaurantList;
    }

    @NotNull
    public final CollectionThumbnail getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        return this.collectionId.hashCode() + ((this.thumbnail.hashCode() + (this.restaurantList.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        ArrayList<f> arrayList = this.restaurantList;
        CollectionThumbnail collectionThumbnail = this.thumbnail;
        String str = this.collectionId;
        StringBuilder sb = new StringBuilder("CollectionDiscoveryCard(restaurantList=");
        sb.append(arrayList);
        sb.append(", thumbnail=");
        sb.append(collectionThumbnail);
        sb.append(", collectionId=");
        return l.v(sb, str, ")");
    }
}
