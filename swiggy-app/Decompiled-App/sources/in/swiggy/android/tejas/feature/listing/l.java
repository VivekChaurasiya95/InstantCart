package in.swiggy.android.tejas.feature.listing;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l {
    private final String blSelectedTab;
    private final ListingCardEntity<?> blSkeleton;
    private final Integer cacheExpiryTime;
    private final String encodedIrctcInfo;
    private final boolean firstOffsetRequest;
    private final List<HomeConfig> homeConfigList;
    private final Boolean isOnboarded;
    private final boolean isSwiggyNotPresent;
    private final in.swiggy.android.tejas.feature.home.model.m paginationResponse;
    private final String requestId;

    @NotNull
    private final List<ListingCardEntity<?>> results;
    private final Long serverTimestamp;

    public /* synthetic */ l(List list, in.swiggy.android.tejas.feature.home.model.m mVar, List list2, Integer num, String str, Long l2, boolean z, boolean z2, String str2, int i2) {
        this(list, (i2 & 2) != 0 ? null : mVar, (i2 & 4) != 0 ? null : list2, num, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? null : l2, z, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? null : str2, Boolean.FALSE, null, null);
    }

    public final String a() {
        return this.blSelectedTab;
    }

    public final ListingCardEntity b() {
        return this.blSkeleton;
    }

    public final Integer c() {
        return this.cacheExpiryTime;
    }

    public final String d() {
        return this.encodedIrctcInfo;
    }

    public final boolean e() {
        return this.firstOffsetRequest;
    }

    public final List f() {
        return this.homeConfigList;
    }

    public final in.swiggy.android.tejas.feature.home.model.m g() {
        return this.paginationResponse;
    }

    public final String h() {
        return this.requestId;
    }

    public final List i() {
        return this.results;
    }

    public final Long j() {
        return this.serverTimestamp;
    }

    public final Boolean k() {
        return this.isOnboarded;
    }

    public final boolean l() {
        return this.isSwiggyNotPresent;
    }

    public l(List list, in.swiggy.android.tejas.feature.home.model.m mVar, List list2, Integer num, String str, Long l2, boolean z, boolean z2, String str2, Boolean bool, ListingCardEntity listingCardEntity, String str3) {
        list.getClass();
        this.results = list;
        this.paginationResponse = mVar;
        this.homeConfigList = list2;
        this.cacheExpiryTime = num;
        this.requestId = str;
        this.serverTimestamp = l2;
        this.firstOffsetRequest = z;
        this.isSwiggyNotPresent = z2;
        this.encodedIrctcInfo = str2;
        this.isOnboarded = bool;
        this.blSkeleton = listingCardEntity;
        this.blSelectedTab = str3;
    }
}
