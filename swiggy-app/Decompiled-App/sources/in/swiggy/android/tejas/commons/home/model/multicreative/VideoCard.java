package in.swiggy.android.tejas.commons.home.model.multicreative;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconEntity;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bë\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\u0006\u0010T\u001a\u00020\u000fJ\u0016\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010%\"\u0004\b3\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010%\"\u0004\b6\u00104R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010*\"\u0004\b<\u0010=R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001f\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006Z"}, d2 = {"Lin/swiggy/android/tejas/commons/home/model/multicreative/VideoCard;", "Lin/swiggy/android/tejas/commons/home/model/multicreative/MultiCreativeCard;", "Landroid/os/Parcelable;", "id", "", "thumbnail", "videoId", "entityType", "autoPlay", "", "mute", "showVideoMuteButton", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "playbackTime", "", "repeat", "titleIcon", "fallbackImageId", "autoScrollTimer", "isLoaded", "muteIconEntity", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconEntity;", "mediaInfoOverlay", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;", "mapOfGradientStyle", "", "Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "externalMarketing", "Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "bottomOverlay", "Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;", "themeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconEntity;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;Ljava/util/Map;Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;)V", "getId", "()Ljava/lang/String;", "getThumbnail", "getVideoId", "getEntityType", "getAutoPlay", "()Z", "getMute", "getShowVideoMuteButton", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getPlaybackTime", "()I", "getRepeat", "getTitleIcon", "setTitleIcon", "(Ljava/lang/String;)V", "getFallbackImageId", "setFallbackImageId", "getAutoScrollTimer", "()Ljava/lang/Integer;", "setAutoScrollTimer", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "setLoaded", "(Z)V", "getMuteIconEntity", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconEntity;", "setMuteIconEntity", "(Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MuteIconEntity;)V", "getMediaInfoOverlay", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;", "setMediaInfoOverlay", "(Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/MediaInfoOverlayEntity;)V", "getMapOfGradientStyle", "()Ljava/util/Map;", "getExternalMarketing", "()Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "setExternalMarketing", "(Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;)V", "getBottomOverlay", "()Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;", "setBottomOverlay", "(Lin/swiggy/android/tejas/commons/feature/home/model/BottomOverlay;)V", "getThemeType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "setThemeType", "(Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;)V", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoCard extends MultiCreativeCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<VideoCard> CREATOR = new Creator();
    private final AnalyticsData analytics;
    private final boolean autoPlay;
    private Integer autoScrollTimer;
    private BottomOverlay bottomOverlay;
    private final String entityType;
    private ThirdPartyAdsTracker externalMarketing;
    private String fallbackImageId;

    @NotNull
    private final String id;
    private boolean isLoaded;
    private final Map<Integer, GradientStyle> mapOfGradientStyle;
    private MediaInfoOverlayEntity mediaInfoOverlay;
    private final boolean mute;
    private MuteIconEntity muteIconEntity;
    private final int playbackTime;
    private final boolean repeat;
    private final boolean showVideoMuteButton;
    private ThemeType themeType;

    @NotNull
    private final String thumbnail;
    private String titleIcon;

    @NotNull
    private final String videoId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<VideoCard> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoCard createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            MediaInfoOverlayEntity mediaInfoOverlayEntityCreateFromParcel;
            LinkedHashMap linkedHashMap;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            boolean z3 = false;
            boolean z4 = true;
            boolean z5 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z3 = true;
            }
            if (parcel.readInt() == 0) {
                z4 = z3;
            }
            AnalyticsData analyticsDataCreateFromParcel = parcel.readInt() == 0 ? null : AnalyticsData.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = false;
                z2 = true;
            } else {
                z = z3;
                z2 = z;
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z6 = parcel.readInt() != 0 ? true : z;
            MuteIconEntity muteIconEntityCreateFromParcel = parcel.readInt() == 0 ? null : MuteIconEntity.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                mediaInfoOverlayEntityCreateFromParcel = MediaInfoOverlayEntity.CREATOR.createFromParcel(parcel);
            }
            MediaInfoOverlayEntity mediaInfoOverlayEntity = mediaInfoOverlayEntityCreateFromParcel;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i3 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i3);
                int i4 = 0;
                while (i4 != i3) {
                    linkedHashMap.put(Integer.valueOf(parcel.readInt()), GradientStyle.CREATOR.createFromParcel(parcel));
                    i4++;
                    i3 = i3;
                }
            }
            return new VideoCard(string, string2, string3, string4, z5, z3, z4, analyticsDataCreateFromParcel, i2, z2, string5, string6, numValueOf, z6, muteIconEntityCreateFromParcel, mediaInfoOverlayEntity, linkedHashMap, parcel.readInt() == 0 ? null : ThirdPartyAdsTracker.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BottomOverlay.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ThemeType.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoCard[] newArray(int i2) {
            return new VideoCard[i2];
        }
    }

    public /* synthetic */ VideoCard(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, AnalyticsData analyticsData, int i2, boolean z4, String str5, String str6, Integer num, boolean z5, MuteIconEntity muteIconEntity, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map map, ThirdPartyAdsTracker thirdPartyAdsTracker, BottomOverlay bottomOverlay, ThemeType themeType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? true : z2, (i3 & 64) != 0 ? false : z3, (i3 & 128) != 0 ? null : analyticsData, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? false : z4, (i3 & 1024) != 0 ? null : str5, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : str6, (i3 & 4096) != 0 ? null : num, (i3 & 8192) != 0 ? false : z5, (i3 & 16384) != 0 ? null : muteIconEntity, (32768 & i3) != 0 ? null : mediaInfoOverlayEntity, (65536 & i3) != 0 ? null : map, (131072 & i3) != 0 ? null : thirdPartyAdsTracker, (262144 & i3) != 0 ? null : bottomOverlay, (i3 & 524288) != 0 ? null : themeType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final Integer getAutoScrollTimer() {
        return this.autoScrollTimer;
    }

    public final BottomOverlay getBottomOverlay() {
        return this.bottomOverlay;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final ThirdPartyAdsTracker getExternalMarketing() {
        return this.externalMarketing;
    }

    public final String getFallbackImageId() {
        return this.fallbackImageId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Map<Integer, GradientStyle> getMapOfGradientStyle() {
        return this.mapOfGradientStyle;
    }

    public final MediaInfoOverlayEntity getMediaInfoOverlay() {
        return this.mediaInfoOverlay;
    }

    public final boolean getMute() {
        return this.mute;
    }

    public final MuteIconEntity getMuteIconEntity() {
        return this.muteIconEntity;
    }

    public final int getPlaybackTime() {
        return this.playbackTime;
    }

    public final boolean getRepeat() {
        return this.repeat;
    }

    public final boolean getShowVideoMuteButton() {
        return this.showVideoMuteButton;
    }

    public final ThemeType getThemeType() {
        return this.themeType;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitleIcon() {
        return this.titleIcon;
    }

    @NotNull
    public final String getVideoId() {
        return this.videoId;
    }

    /* JADX INFO: renamed from: isLoaded, reason: from getter */
    public final boolean getIsLoaded() {
        return this.isLoaded;
    }

    public final void setAutoScrollTimer(Integer num) {
        this.autoScrollTimer = num;
    }

    public final void setBottomOverlay(BottomOverlay bottomOverlay) {
        this.bottomOverlay = bottomOverlay;
    }

    public final void setExternalMarketing(ThirdPartyAdsTracker thirdPartyAdsTracker) {
        this.externalMarketing = thirdPartyAdsTracker;
    }

    public final void setFallbackImageId(String str) {
        this.fallbackImageId = str;
    }

    public final void setLoaded(boolean z) {
        this.isLoaded = z;
    }

    public final void setMediaInfoOverlay(MediaInfoOverlayEntity mediaInfoOverlayEntity) {
        this.mediaInfoOverlay = mediaInfoOverlayEntity;
    }

    public final void setMuteIconEntity(MuteIconEntity muteIconEntity) {
        this.muteIconEntity = muteIconEntity;
    }

    public final void setThemeType(ThemeType themeType) {
        this.themeType = themeType;
    }

    public final void setTitleIcon(String str) {
        this.titleIcon = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.id);
        dest.writeString(this.thumbnail);
        dest.writeString(this.videoId);
        dest.writeString(this.entityType);
        dest.writeInt(this.autoPlay ? 1 : 0);
        dest.writeInt(this.mute ? 1 : 0);
        dest.writeInt(this.showVideoMuteButton ? 1 : 0);
        AnalyticsData analyticsData = this.analytics;
        if (analyticsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analyticsData.writeToParcel(dest, flags);
        }
        dest.writeInt(this.playbackTime);
        dest.writeInt(this.repeat ? 1 : 0);
        dest.writeString(this.titleIcon);
        dest.writeString(this.fallbackImageId);
        Integer num = this.autoScrollTimer;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        dest.writeInt(this.isLoaded ? 1 : 0);
        MuteIconEntity muteIconEntity = this.muteIconEntity;
        if (muteIconEntity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            muteIconEntity.writeToParcel(dest, flags);
        }
        MediaInfoOverlayEntity mediaInfoOverlayEntity = this.mediaInfoOverlay;
        if (mediaInfoOverlayEntity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mediaInfoOverlayEntity.writeToParcel(dest, flags);
        }
        Map<Integer, GradientStyle> map = this.mapOfGradientStyle;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<Integer, GradientStyle> entry : map.entrySet()) {
                dest.writeInt(entry.getKey().intValue());
                entry.getValue().writeToParcel(dest, flags);
            }
        }
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.externalMarketing;
        if (thirdPartyAdsTracker == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            thirdPartyAdsTracker.writeToParcel(dest, flags);
        }
        BottomOverlay bottomOverlay = this.bottomOverlay;
        if (bottomOverlay == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bottomOverlay.writeToParcel(dest, flags);
        }
        ThemeType themeType = this.themeType;
        if (themeType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            themeType.writeToParcel(dest, flags);
        }
    }

    public VideoCard(@NotNull String str, @NotNull String str2, @NotNull String str3, String str4, boolean z, boolean z2, boolean z3, AnalyticsData analyticsData, int i2, boolean z4, String str5, String str6, Integer num, boolean z5, MuteIconEntity muteIconEntity, MediaInfoOverlayEntity mediaInfoOverlayEntity, Map<Integer, GradientStyle> map, ThirdPartyAdsTracker thirdPartyAdsTracker, BottomOverlay bottomOverlay, ThemeType themeType) {
        a.u(str, str2, str3);
        this.id = str;
        this.thumbnail = str2;
        this.videoId = str3;
        this.entityType = str4;
        this.autoPlay = z;
        this.mute = z2;
        this.showVideoMuteButton = z3;
        this.analytics = analyticsData;
        this.playbackTime = i2;
        this.repeat = z4;
        this.titleIcon = str5;
        this.fallbackImageId = str6;
        this.autoScrollTimer = num;
        this.isLoaded = z5;
        this.muteIconEntity = muteIconEntity;
        this.mediaInfoOverlay = mediaInfoOverlayEntity;
        this.mapOfGradientStyle = map;
        this.externalMarketing = thirdPartyAdsTracker;
        this.bottomOverlay = bottomOverlay;
        this.themeType = themeType;
    }
}
