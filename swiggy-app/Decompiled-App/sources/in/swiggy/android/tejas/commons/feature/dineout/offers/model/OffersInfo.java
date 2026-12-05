package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "", EntityTileTextContainer.TITLE, "", "offers", "", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DineoutOffer;", "dotIndicator", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "autoscrollConfig", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "nudge", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;)V", "getTitle", "()Ljava/lang/String;", "getOffers", "()Ljava/util/List;", "getDotIndicator", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "getAutoscrollConfig", "()Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "getNudge", "()Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OffersInfo {
    private final AutoscrollConfig autoscrollConfig;
    private final GridScrollDotIndicator dotIndicator;
    private final NudgeData nudge;

    @NotNull
    private final List<DineoutOffer> offers;

    @NotNull
    private final String title;

    public OffersInfo(@NotNull String str, @NotNull List<DineoutOffer> list, GridScrollDotIndicator gridScrollDotIndicator, AutoscrollConfig autoscrollConfig, NudgeData nudgeData) {
        str.getClass();
        list.getClass();
        this.title = str;
        this.offers = list;
        this.dotIndicator = gridScrollDotIndicator;
        this.autoscrollConfig = autoscrollConfig;
        this.nudge = nudgeData;
    }

    public final AutoscrollConfig getAutoscrollConfig() {
        return this.autoscrollConfig;
    }

    public final GridScrollDotIndicator getDotIndicator() {
        return this.dotIndicator;
    }

    public final NudgeData getNudge() {
        return this.nudge;
    }

    @NotNull
    public final List<DineoutOffer> getOffers() {
        return this.offers;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
