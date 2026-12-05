package in.swiggy.android.tejas.commons.feature.listing;

import in.swiggy.android.tejas.commons.feature.home.model.ListingCard;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "T", "Lin/swiggy/android/tejas/commons/feature/home/model/ListingCard;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "contextMetadata", "Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/RequestContextMetadata;", "isMenuVisitable", "", "currentPageTab", "", "<init>", "(Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/RequestContextMetadata;ZLjava/lang/String;)V", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "setAnalyticsData", "(Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getContextMetadata", "()Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/RequestContextMetadata;", "setContextMetadata", "(Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/RequestContextMetadata;)V", "()Z", "setMenuVisitable", "(Z)V", "getCurrentPageTab", "()Ljava/lang/String;", "setCurrentPageTab", "(Ljava/lang/String;)V", "data", "getData", "()Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ListingCardEntity<T> extends ListingCard {
    private AnalyticsData analyticsData;
    private RequestContextMetadata contextMetadata;
    private String currentPageTab;
    private boolean isMenuVisitable;

    public /* synthetic */ ListingCardEntity(AnalyticsData analyticsData, RequestContextMetadata requestContextMetadata, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : analyticsData, (i2 & 2) != 0 ? null : requestContextMetadata, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : str);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final RequestContextMetadata getContextMetadata() {
        return this.contextMetadata;
    }

    public final String getCurrentPageTab() {
        return this.currentPageTab;
    }

    public abstract T getData();

    /* JADX INFO: renamed from: isMenuVisitable, reason: from getter */
    public final boolean getIsMenuVisitable() {
        return this.isMenuVisitable;
    }

    public final void setAnalyticsData(AnalyticsData analyticsData) {
        this.analyticsData = analyticsData;
    }

    public final void setContextMetadata(RequestContextMetadata requestContextMetadata) {
        this.contextMetadata = requestContextMetadata;
    }

    public final void setCurrentPageTab(String str) {
        this.currentPageTab = str;
    }

    public final void setMenuVisitable(boolean z) {
        this.isMenuVisitable = z;
    }

    public ListingCardEntity(AnalyticsData analyticsData, RequestContextMetadata requestContextMetadata, boolean z, String str) {
        super(null, 1, null);
        this.analyticsData = analyticsData;
        this.contextMetadata = requestContextMetadata;
        this.isMenuVisitable = z;
        this.currentPageTab = str;
    }

    public ListingCardEntity() {
        this(null, null, false, null, 15, null);
    }
}
