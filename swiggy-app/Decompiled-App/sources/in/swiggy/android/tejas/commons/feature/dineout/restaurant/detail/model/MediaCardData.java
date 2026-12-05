package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;", "", EntityTileTextContainer.TITLE, "", "countDescription", "autoPlayDuration", "", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "mediaFiles", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "analyticsInfo", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getTitle", "()Ljava/lang/String;", "getCountDescription", "getAutoPlayDuration", "()I", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getMediaFiles", "()Ljava/util/List;", "getAnalyticsInfo", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MediaCardData {
    private final AnalyticsData analyticsInfo;
    private final int autoPlayDuration;
    private final String countDescription;
    private final CTA cta;

    @NotNull
    private final List<Media> mediaFiles;

    @NotNull
    private final String title;

    public MediaCardData(@NotNull String str, String str2, int i2, CTA cta, @NotNull List<Media> list, AnalyticsData analyticsData) {
        str.getClass();
        list.getClass();
        this.title = str;
        this.countDescription = str2;
        this.autoPlayDuration = i2;
        this.cta = cta;
        this.mediaFiles = list;
        this.analyticsInfo = analyticsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaCardData copy$default(MediaCardData mediaCardData, String str, String str2, int i2, CTA cta, List list, AnalyticsData analyticsData, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mediaCardData.title;
        }
        if ((i3 & 2) != 0) {
            str2 = mediaCardData.countDescription;
        }
        if ((i3 & 4) != 0) {
            i2 = mediaCardData.autoPlayDuration;
        }
        if ((i3 & 8) != 0) {
            cta = mediaCardData.cta;
        }
        if ((i3 & 16) != 0) {
            list = mediaCardData.mediaFiles;
        }
        if ((i3 & 32) != 0) {
            analyticsData = mediaCardData.analyticsInfo;
        }
        List list2 = list;
        AnalyticsData analyticsData2 = analyticsData;
        return mediaCardData.copy(str, str2, i2, cta, list2, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountDescription() {
        return this.countDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAutoPlayDuration() {
        return this.autoPlayDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final List<Media> component5() {
        return this.mediaFiles;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    @NotNull
    public final MediaCardData copy(@NotNull String title, String countDescription, int autoPlayDuration, CTA cta, @NotNull List<Media> mediaFiles, AnalyticsData analyticsInfo) {
        title.getClass();
        mediaFiles.getClass();
        return new MediaCardData(title, countDescription, autoPlayDuration, cta, mediaFiles, analyticsInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaCardData)) {
            return false;
        }
        MediaCardData mediaCardData = (MediaCardData) other;
        return Intrinsics.e(this.title, mediaCardData.title) && Intrinsics.e(this.countDescription, mediaCardData.countDescription) && this.autoPlayDuration == mediaCardData.autoPlayDuration && Intrinsics.e(this.cta, mediaCardData.cta) && Intrinsics.e(this.mediaFiles, mediaCardData.mediaFiles) && Intrinsics.e(this.analyticsInfo, mediaCardData.analyticsInfo);
    }

    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    public final int getAutoPlayDuration() {
        return this.autoPlayDuration;
    }

    public final String getCountDescription() {
        return this.countDescription;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final List<Media> getMediaFiles() {
        return this.mediaFiles;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.countDescription;
        int iB = l.b(this.autoPlayDuration, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        CTA cta = this.cta;
        int iD = l.d((iB + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.mediaFiles);
        AnalyticsData analyticsData = this.analyticsInfo;
        return iD + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.countDescription;
        int i2 = this.autoPlayDuration;
        CTA cta = this.cta;
        List<Media> list = this.mediaFiles;
        AnalyticsData analyticsData = this.analyticsInfo;
        StringBuilder sbW = w.w("MediaCardData(title=", str, ", countDescription=", str2, ", autoPlayDuration=");
        sbW.append(i2);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", mediaFiles=");
        sbW.append(list);
        sbW.append(", analyticsInfo=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }

    public MediaCardData(String str, String str2, int i2, CTA cta, List list, AnalyticsData analyticsData, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i2, cta, (i3 & 16) != 0 ? EmptyList.f87280a : list, analyticsData);
    }
}
