package in.swiggy.android.searchutils;

import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'FOOD' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB7\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\t\u0010\u0017\"\u0004\b\u0018\u0010\u0019j\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"Lin/swiggy/android/searchutils/SearchEntryPoint;", "", "", "Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "marketPlaces", "supportedMarketPlaces", "", "entryPointName", "", "isPreSearchRemoval", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "Ljava/util/List;", "getMarketPlaces", "()Ljava/util/List;", "setMarketPlaces", "(Ljava/util/List;)V", "getSupportedMarketPlaces", "setSupportedMarketPlaces", "Ljava/lang/String;", "getEntryPointName", "()Ljava/lang/String;", "Z", "()Z", "setPreSearchRemoval", "(Z)V", "Companion", "in/swiggy/android/searchutils/a", "FOOD", "GUIDEDSHOPPING", VoucherItemKt.DINEOUT, OrderInfo.JOB_TYPE_INSTAMART, "IRCTC_FOOD_SCREEN", "EVENTS", "GIFTING", "AIP_SEARCH", "searchutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchEntryPoint {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ SearchEntryPoint[] $VALUES;
    public static final SearchEntryPoint AIP_SEARCH;

    @NotNull
    public static final a Companion;
    public static final SearchEntryPoint DINEOUT;
    public static final SearchEntryPoint EVENTS;
    public static final SearchEntryPoint FOOD;
    public static final SearchEntryPoint GIFTING;
    public static final SearchEntryPoint GUIDEDSHOPPING;
    public static final SearchEntryPoint INSTAMART;
    public static final SearchEntryPoint IRCTC_FOOD_SCREEN;

    @NotNull
    private final String entryPointName;
    private boolean isPreSearchRemoval;

    @NotNull
    private List<MarketPlace> marketPlaces;

    @NotNull
    private List<MarketPlace> supportedMarketPlaces;

    private static final /* synthetic */ SearchEntryPoint[] $values() {
        return new SearchEntryPoint[]{FOOD, GUIDEDSHOPPING, DINEOUT, INSTAMART, IRCTC_FOOD_SCREEN, EVENTS, GIFTING, AIP_SEARCH};
    }

    static {
        MarketPlaces marketPlaces = MarketPlaces.FOOD;
        int i2 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        FOOD = new SearchEntryPoint("FOOD", 0, z.c(marketPlaces.getMarketplace()), z.c(marketPlaces.getMarketplace()), "FOOD", z, i2, defaultConstructorMarker);
        int i3 = 8;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z2 = false;
        GUIDEDSHOPPING = new SearchEntryPoint("GUIDEDSHOPPING", 1, z.c(marketPlaces.getMarketplace()), z.c(marketPlaces.getMarketplace()), "guided_shopping", z2, i3, defaultConstructorMarker2);
        MarketPlaces marketPlaces2 = MarketPlaces.DINEOUT;
        DINEOUT = new SearchEntryPoint(VoucherItemKt.DINEOUT, 2, z.c(marketPlaces2.getMarketplace()), z.c(marketPlaces2.getMarketplace()), VoucherItemKt.DINEOUT, z, i2, defaultConstructorMarker);
        MarketPlaces marketPlaces3 = MarketPlaces.INSTAMART;
        INSTAMART = new SearchEntryPoint(OrderInfo.JOB_TYPE_INSTAMART, 3, z.c(marketPlaces3.getMarketplace()), z.c(marketPlaces3.getMarketplace()), OrderInfo.JOB_TYPE_INSTAMART, z2, i3, defaultConstructorMarker2);
        IRCTC_FOOD_SCREEN = new SearchEntryPoint("IRCTC_FOOD_SCREEN", 4, z.c(marketPlaces.getMarketplace()), z.c(marketPlaces.getMarketplace()), "FOOD", z, i2, defaultConstructorMarker);
        MarketPlaces marketPlaces4 = MarketPlaces.EVENTS;
        EVENTS = new SearchEntryPoint("EVENTS", 5, z.c(marketPlaces4.getMarketplace()), z.c(marketPlaces4.getMarketplace()), "EVENTS", z2, i3, defaultConstructorMarker2);
        MarketPlaces marketPlaces5 = MarketPlaces.GIFTING;
        GIFTING = new SearchEntryPoint("GIFTING", 6, z.c(marketPlaces5.getMarketplace()), z.c(marketPlaces5.getMarketplace()), "GIFTING", z, i2, defaultConstructorMarker);
        AIP_SEARCH = new SearchEntryPoint("AIP_SEARCH", 7, z.c(marketPlaces.getMarketplace()), z.c(marketPlaces.getMarketplace()), "AIP_SEARCH", z2, i3, defaultConstructorMarker2);
        SearchEntryPoint[] searchEntryPointArr$values = $values();
        $VALUES = searchEntryPointArr$values;
        $ENTRIES = kotlin.enums.b.a(searchEntryPointArr$values);
        Companion = new a();
    }

    public /* synthetic */ SearchEntryPoint(String str, int i2, List list, List list2, String str2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, list, list2, str2, (i3 & 8) != 0 ? false : z);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static SearchEntryPoint valueOf(String str) {
        return (SearchEntryPoint) Enum.valueOf(SearchEntryPoint.class, str);
    }

    public static SearchEntryPoint[] values() {
        return (SearchEntryPoint[]) $VALUES.clone();
    }

    @NotNull
    public final String getEntryPointName() {
        return this.entryPointName;
    }

    @NotNull
    public final List<MarketPlace> getMarketPlaces() {
        return this.marketPlaces;
    }

    @NotNull
    public final List<MarketPlace> getSupportedMarketPlaces() {
        return this.supportedMarketPlaces;
    }

    /* JADX INFO: renamed from: isPreSearchRemoval, reason: from getter */
    public final boolean getIsPreSearchRemoval() {
        return this.isPreSearchRemoval;
    }

    public final void setMarketPlaces(@NotNull List<MarketPlace> list) {
        list.getClass();
        this.marketPlaces = list;
    }

    public final void setPreSearchRemoval(boolean z) {
        this.isPreSearchRemoval = z;
    }

    public final void setSupportedMarketPlaces(@NotNull List<MarketPlace> list) {
        list.getClass();
        this.supportedMarketPlaces = list;
    }

    private SearchEntryPoint(String str, int i2, List list, List list2, String str2, boolean z) {
        super(str, i2);
        this.marketPlaces = list;
        this.supportedMarketPlaces = list2;
        this.entryPointName = str2;
        this.isPreSearchRemoval = z;
    }
}
