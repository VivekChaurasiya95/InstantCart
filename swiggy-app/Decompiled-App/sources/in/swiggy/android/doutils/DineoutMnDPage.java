package in.swiggy.android.doutils;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/doutils/DineoutMnDPage;", "", "pageName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "DINEOUT_MND_PAGE_HOME", "DINEOUT_MND_PAGE_COLLECTION", "DINEOUT_MND_EVENTS_HOME", "DINEOUT_MND_EVENTS_COLLECTION", "DINEOUT_MND_ONBOARDING", "DINEOUT_MND_PAGE_STEAL_DEAL", "DINEOUT_MND_PAGE_STEAL_DEAL_VOUCHER_COLLECTIONS", "DINEOUT_MND_PAGE_UPCOMING_BOOKINGS", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DineoutMnDPage {
    DINEOUT_MND_PAGE_HOME("dineout_home"),
    DINEOUT_MND_PAGE_COLLECTION("dineout_collection"),
    DINEOUT_MND_EVENTS_HOME("events_homepage"),
    DINEOUT_MND_EVENTS_COLLECTION("dineout_events_collection"),
    DINEOUT_MND_ONBOARDING("useronboarding"),
    DINEOUT_MND_PAGE_STEAL_DEAL("dinersonehome"),
    DINEOUT_MND_PAGE_STEAL_DEAL_VOUCHER_COLLECTIONS("dineout_item_collection"),
    DINEOUT_MND_PAGE_UPCOMING_BOOKINGS("user/upcoming-bookings");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String pageName;

    DineoutMnDPage(String str) {
        this.pageName = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }
}
