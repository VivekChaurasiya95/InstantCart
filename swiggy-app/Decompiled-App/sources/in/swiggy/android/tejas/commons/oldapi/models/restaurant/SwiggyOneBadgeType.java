package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SwiggyOneBadgeType;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, "<init>", "(Ljava/lang/String;II)V", "I", "getBadgeType", "()I", "Companion", "a", "NOW_ON_ONE_BADGE", "ONE_BENEFIT_BADGE", "ONE_LITE_BADGE", "OFFER_PACK_BADGE", "BADGE_TYPE_ONE_BLACK", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum SwiggyOneBadgeType {
    NOW_ON_ONE_BADGE(1),
    ONE_BENEFIT_BADGE(0),
    ONE_LITE_BADGE(2),
    OFFER_PACK_BADGE(3),
    BADGE_TYPE_ONE_BLACK(4);

    private final int badgeType;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    SwiggyOneBadgeType(int i2) {
        this.badgeType = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getBadgeType() {
        return this.badgeType;
    }
}
