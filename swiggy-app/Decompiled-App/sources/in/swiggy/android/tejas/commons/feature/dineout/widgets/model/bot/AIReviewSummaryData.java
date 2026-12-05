package in.swiggy.android.tejas.commons.feature.dineout.widgets.model.bot;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardEntity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.gradient.b;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0084\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b2\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b:\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\b;\u0010 R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010#¨\u0006>"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/bot/AIReviewSummaryData;", "", "", EntityTileTextContainer.TITLE, "titleLogo", "ratingImageId", t.TYPE_SUMMARY, "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;", CardContainer.Types.TYPE_MEDIA, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyle", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/gradient/b;", "backgroundGradient", "ctaGradient", "", "titleLogosList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/gradient/b;Lin/swiggy/android/tejas/commons/gradient/b;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;", "component6", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "component7", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component8", "()Lin/swiggy/android/tejas/commons/gradient/b;", "component9", "component10", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/gradient/b;Lin/swiggy/android/tejas/commons/gradient/b;Ljava/util/List;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/bot/AIReviewSummaryData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getTitleLogo", "getRatingImageId", "getSummary", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;", "getMediaCard", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getItemStyle", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "Lin/swiggy/android/tejas/commons/gradient/b;", "getBackgroundGradient", "getCtaGradient", "Ljava/util/List;", "getTitleLogosList", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AIReviewSummaryData {
    private final b backgroundGradient;
    private final CTA cta;
    private final b ctaGradient;
    private final ItemStyle itemStyle;
    private final MediaCardEntity mediaCard;

    @NotNull
    private final String ratingImageId;

    @NotNull
    private final String summary;

    @NotNull
    private final String title;

    @NotNull
    private final String titleLogo;

    @NotNull
    private final List<String> titleLogosList;

    public AIReviewSummaryData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, MediaCardEntity mediaCardEntity, ItemStyle itemStyle, CTA cta, b bVar, b bVar2, @NotNull List<String> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        this.title = str;
        this.titleLogo = str2;
        this.ratingImageId = str3;
        this.summary = str4;
        this.mediaCard = mediaCardEntity;
        this.itemStyle = itemStyle;
        this.cta = cta;
        this.backgroundGradient = bVar;
        this.ctaGradient = bVar2;
        this.titleLogosList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIReviewSummaryData copy$default(AIReviewSummaryData aIReviewSummaryData, String str, String str2, String str3, String str4, MediaCardEntity mediaCardEntity, ItemStyle itemStyle, CTA cta, b bVar, b bVar2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aIReviewSummaryData.title;
        }
        if ((i2 & 2) != 0) {
            str2 = aIReviewSummaryData.titleLogo;
        }
        if ((i2 & 4) != 0) {
            str3 = aIReviewSummaryData.ratingImageId;
        }
        if ((i2 & 8) != 0) {
            str4 = aIReviewSummaryData.summary;
        }
        if ((i2 & 16) != 0) {
            mediaCardEntity = aIReviewSummaryData.mediaCard;
        }
        if ((i2 & 32) != 0) {
            itemStyle = aIReviewSummaryData.itemStyle;
        }
        if ((i2 & 64) != 0) {
            cta = aIReviewSummaryData.cta;
        }
        if ((i2 & 128) != 0) {
            bVar = aIReviewSummaryData.backgroundGradient;
        }
        if ((i2 & 256) != 0) {
            bVar2 = aIReviewSummaryData.ctaGradient;
        }
        if ((i2 & 512) != 0) {
            list = aIReviewSummaryData.titleLogosList;
        }
        b bVar3 = bVar2;
        List list2 = list;
        CTA cta2 = cta;
        b bVar4 = bVar;
        MediaCardEntity mediaCardEntity2 = mediaCardEntity;
        ItemStyle itemStyle2 = itemStyle;
        return aIReviewSummaryData.copy(str, str2, str3, str4, mediaCardEntity2, itemStyle2, cta2, bVar4, bVar3, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> component10() {
        return this.titleLogosList;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleLogo() {
        return this.titleLogo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRatingImageId() {
        return this.ratingImageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MediaCardEntity getMediaCard() {
        return this.mediaCard;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final b getBackgroundGradient() {
        return this.backgroundGradient;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final b getCtaGradient() {
        return this.ctaGradient;
    }

    @NotNull
    public final AIReviewSummaryData copy(@NotNull String title, @NotNull String titleLogo, @NotNull String ratingImageId, @NotNull String summary, MediaCardEntity mediaCard, ItemStyle itemStyle, CTA cta, b backgroundGradient, b ctaGradient, @NotNull List<String> titleLogosList) {
        title.getClass();
        titleLogo.getClass();
        ratingImageId.getClass();
        summary.getClass();
        titleLogosList.getClass();
        return new AIReviewSummaryData(title, titleLogo, ratingImageId, summary, mediaCard, itemStyle, cta, backgroundGradient, ctaGradient, titleLogosList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIReviewSummaryData)) {
            return false;
        }
        AIReviewSummaryData aIReviewSummaryData = (AIReviewSummaryData) other;
        return Intrinsics.e(this.title, aIReviewSummaryData.title) && Intrinsics.e(this.titleLogo, aIReviewSummaryData.titleLogo) && Intrinsics.e(this.ratingImageId, aIReviewSummaryData.ratingImageId) && Intrinsics.e(this.summary, aIReviewSummaryData.summary) && Intrinsics.e(this.mediaCard, aIReviewSummaryData.mediaCard) && Intrinsics.e(this.itemStyle, aIReviewSummaryData.itemStyle) && Intrinsics.e(this.cta, aIReviewSummaryData.cta) && Intrinsics.e(this.backgroundGradient, aIReviewSummaryData.backgroundGradient) && Intrinsics.e(this.ctaGradient, aIReviewSummaryData.ctaGradient) && Intrinsics.e(this.titleLogosList, aIReviewSummaryData.titleLogosList);
    }

    public final b getBackgroundGradient() {
        return this.backgroundGradient;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final b getCtaGradient() {
        return this.ctaGradient;
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final MediaCardEntity getMediaCard() {
        return this.mediaCard;
    }

    @NotNull
    public final String getRatingImageId() {
        return this.ratingImageId;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleLogo() {
        return this.titleLogo;
    }

    @NotNull
    public final List<String> getTitleLogosList() {
        return this.titleLogosList;
    }

    public int hashCode() {
        int iB = w.b(w.b(w.b(this.title.hashCode() * 31, 31, this.titleLogo), 31, this.ratingImageId), 31, this.summary);
        MediaCardEntity mediaCardEntity = this.mediaCard;
        int iHashCode = (iB + (mediaCardEntity == null ? 0 : mediaCardEntity.hashCode())) * 31;
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode2 = (iHashCode + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        b bVar = this.backgroundGradient;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        b bVar2 = this.ctaGradient;
        return this.titleLogosList.hashCode() + ((iHashCode4 + (bVar2 != null ? bVar2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.titleLogo;
        String str3 = this.ratingImageId;
        String str4 = this.summary;
        MediaCardEntity mediaCardEntity = this.mediaCard;
        ItemStyle itemStyle = this.itemStyle;
        CTA cta = this.cta;
        b bVar = this.backgroundGradient;
        b bVar2 = this.ctaGradient;
        List<String> list = this.titleLogosList;
        StringBuilder sbW = w.w("AIReviewSummaryData(title=", str, ", titleLogo=", str2, ", ratingImageId=");
        a.z(sbW, str3, ", summary=", str4, ", mediaCard=");
        sbW.append(mediaCardEntity);
        sbW.append(", itemStyle=");
        sbW.append(itemStyle);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", backgroundGradient=");
        sbW.append(bVar);
        sbW.append(", ctaGradient=");
        sbW.append(bVar2);
        sbW.append(", titleLogosList=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }
}
