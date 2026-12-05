package in.swiggy.android.commonsui.view.video;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 p2\u00020\u0001:\u0001pB«\u0001\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aBW\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001cB\u009d\u0001\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b.\u0010&\"\u0004\b/\u0010(R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b3\u0010+R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b4\u0010+R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b5\u0010+R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010$\u001a\u0004\b;\u0010&\"\u0004\b<\u0010(R*\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010C\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010M\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\bV\u0010+R\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010)\u001a\u0004\bW\u0010+\"\u0004\bX\u0010-R\"\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010)\u001a\u0004\b\u0013\u0010+\"\u0004\bY\u0010-R\"\u0010Z\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010)\u001a\u0004\b[\u0010+\"\u0004\b\\\u0010-R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010c\u001a\u0004\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010i\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010)\u001a\u0004\bi\u0010+\"\u0004\bj\u0010-R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "", "", "videoId", "thumbnailId", "", "forceShowThumbnail", "playWhenReady", "shouldLoop", "hideControls", "", "delayInitialization", "addDimensionsToVideoUrl", "", "volume", "Lin/swiggy/android/commonsui/view/video/VideoState;", "videoState", "muteVideo", "showFullScreenIcon", "isFromDoGallery", "saveBitMap", "", "resizeMode", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "businessLine", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZZJZFLin/swiggy/android/commonsui/view/video/VideoState;ZZZZILin/swiggy/android/commons/utils/imageutil/BusinessLine;)V", "localFileNameInAssets", "(Ljava/lang/String;ZZZJZFLin/swiggy/android/commonsui/view/video/VideoState;)V", "Landroidx/databinding/ObservableField;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "sealedPlayerEvents", "Lkotlin/Function0;", "", "fullScreenClickAction", "(Ljava/lang/String;Ljava/lang/String;ZZZJLandroidx/databinding/ObservableField;ZLkotlin/jvm/functions/Function0;ZFLin/swiggy/android/commonsui/view/video/VideoState;Lin/swiggy/android/commons/utils/imageutil/BusinessLine;)V", "Ljava/lang/String;", "getThumbnailId", "()Ljava/lang/String;", "setThumbnailId", "(Ljava/lang/String;)V", "Z", "getForceShowThumbnail", "()Z", "setForceShowThumbnail", "(Z)V", "getVideoId", "setVideoId", "Lin/swiggy/android/commonsui/view/video/VideoState;", "getVideoState", "()Lin/swiggy/android/commonsui/view/video/VideoState;", "getPlayWhenReady", "getShouldLoop", "getHideControls", "F", "getVolume", "()F", "setVolume", "(F)V", "getLocalFileNameInAssets", "setLocalFileNameInAssets", "Lkotlin/jvm/functions/Function0;", "getFullScreenClickAction", "()Lkotlin/jvm/functions/Function0;", "setFullScreenClickAction", "(Lkotlin/jvm/functions/Function0;)V", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayerEvents;", "playerEvents", "Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayerEvents;", "getPlayerEvents", "()Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayerEvents;", "setPlayerEvents", "(Lin/swiggy/android/commonsui/view/video/ExoPlayerVideoViewHandler$PlayerEvents;)V", "J", "getDelayInitialization", "()J", "Landroidx/databinding/ObservableBoolean;", "overlayIsShown", "Landroidx/databinding/ObservableBoolean;", "getOverlayIsShown", "()Landroidx/databinding/ObservableBoolean;", "Landroidx/databinding/ObservableField;", "getSealedPlayerEvents", "()Landroidx/databinding/ObservableField;", "setSealedPlayerEvents", "(Landroidx/databinding/ObservableField;)V", "getAddDimensionsToVideoUrl", "getShowFullScreenIcon", "setShowFullScreenIcon", "setFromDoGallery", "saveBitmap", "getSaveBitmap", "setSaveBitmap", "I", "getResizeMode", "()I", "setResizeMode", "(I)V", "Lin/swiggy/android/commonsui/exoplayerpool/c;", "reusablePlayerProvider", "Lin/swiggy/android/commonsui/exoplayerpool/c;", "getReusablePlayerProvider", "()Lin/swiggy/android/commonsui/exoplayerpool/c;", "setReusablePlayerProvider", "(Lin/swiggy/android/commonsui/exoplayerpool/c;)V", "isPauseEventPending", "setPauseEventPending", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "getBusinessLine", "()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "setBusinessLine", "(Lin/swiggy/android/commons/utils/imageutil/BusinessLine;)V", "Companion", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExoPlayerCustomVideoModel {
    public static final long DEFAULT_DELAY = 300;
    private final boolean addDimensionsToVideoUrl;

    @NotNull
    private BusinessLine businessLine;
    private final long delayInitialization;
    private boolean forceShowThumbnail;
    private Function0<Unit> fullScreenClickAction;
    private final boolean hideControls;
    private boolean isFromDoGallery;
    private boolean isPauseEventPending;
    private String localFileNameInAssets;

    @NotNull
    private final ObservableBoolean overlayIsShown;
    private final boolean playWhenReady;
    private ExoPlayerVideoViewHandler.PlayerEvents playerEvents;
    private int resizeMode;
    private in.swiggy.android.commonsui.exoplayerpool.c reusablePlayerProvider;
    private boolean saveBitmap;
    private ObservableField<SealedExoPlayerEvents> sealedPlayerEvents;
    private final boolean shouldLoop;
    private boolean showFullScreenIcon;
    private String thumbnailId;
    private String videoId;

    @NotNull
    private final VideoState videoState;
    private float volume;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "ExoPlayerCustomVideoModel";

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel$Companion;", "", "<init>", "()V", "DEFAULT_DELAY", "", "TAG", "", "getTAG", "()Ljava/lang/String;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getTAG() {
            return ExoPlayerCustomVideoModel.TAG;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ExoPlayerCustomVideoModel(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, long j2, boolean z5, float f2, VideoState videoState, boolean z6, boolean z7, boolean z8, boolean z9, int i2, BusinessLine businessLine, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? false : z4, (i3 & 64) != 0 ? 300L : j2, (i3 & 128) != 0 ? false : z5, (i3 & 256) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i3 & 512) != 0 ? new VideoState(0, 0L) : videoState, (i3 & 1024) != 0 ? true : z6, (i3 & Barcode.FORMAT_PDF417) != 0 ? true : z7, (i3 & 4096) == 0 ? z8 : false, (i3 & 8192) == 0 ? z9 : true, (i3 & 16384) != 0 ? 3 : i2, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? BusinessLine.Food : businessLine);
    }

    public final boolean getAddDimensionsToVideoUrl() {
        return this.addDimensionsToVideoUrl;
    }

    @NotNull
    public final BusinessLine getBusinessLine() {
        return this.businessLine;
    }

    public final long getDelayInitialization() {
        return this.delayInitialization;
    }

    public final boolean getForceShowThumbnail() {
        return this.forceShowThumbnail;
    }

    public final Function0<Unit> getFullScreenClickAction() {
        return this.fullScreenClickAction;
    }

    public final boolean getHideControls() {
        return this.hideControls;
    }

    public final String getLocalFileNameInAssets() {
        return this.localFileNameInAssets;
    }

    @NotNull
    public final ObservableBoolean getOverlayIsShown() {
        return this.overlayIsShown;
    }

    public final boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    public final ExoPlayerVideoViewHandler.PlayerEvents getPlayerEvents() {
        return this.playerEvents;
    }

    public final int getResizeMode() {
        return this.resizeMode;
    }

    public final in.swiggy.android.commonsui.exoplayerpool.c getReusablePlayerProvider() {
        return this.reusablePlayerProvider;
    }

    public final boolean getSaveBitmap() {
        return this.saveBitmap;
    }

    public final ObservableField<SealedExoPlayerEvents> getSealedPlayerEvents() {
        return this.sealedPlayerEvents;
    }

    public final boolean getShouldLoop() {
        return this.shouldLoop;
    }

    public final boolean getShowFullScreenIcon() {
        return this.showFullScreenIcon;
    }

    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    @NotNull
    public final VideoState getVideoState() {
        return this.videoState;
    }

    public final float getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: isFromDoGallery, reason: from getter */
    public final boolean getIsFromDoGallery() {
        return this.isFromDoGallery;
    }

    /* JADX INFO: renamed from: isPauseEventPending, reason: from getter */
    public final boolean getIsPauseEventPending() {
        return this.isPauseEventPending;
    }

    public final void setBusinessLine(@NotNull BusinessLine businessLine) {
        businessLine.getClass();
        this.businessLine = businessLine;
    }

    public final void setForceShowThumbnail(boolean z) {
        this.forceShowThumbnail = z;
    }

    public final void setFromDoGallery(boolean z) {
        this.isFromDoGallery = z;
    }

    public final void setFullScreenClickAction(Function0<Unit> function0) {
        this.fullScreenClickAction = function0;
    }

    public final void setLocalFileNameInAssets(String str) {
        this.localFileNameInAssets = str;
    }

    public final void setPauseEventPending(boolean z) {
        this.isPauseEventPending = z;
    }

    public final void setPlayerEvents(ExoPlayerVideoViewHandler.PlayerEvents playerEvents) {
        this.playerEvents = playerEvents;
    }

    public final void setResizeMode(int i2) {
        this.resizeMode = i2;
    }

    public final void setReusablePlayerProvider(in.swiggy.android.commonsui.exoplayerpool.c cVar) {
        this.reusablePlayerProvider = cVar;
    }

    public final void setSaveBitmap(boolean z) {
        this.saveBitmap = z;
    }

    public final void setSealedPlayerEvents(ObservableField<SealedExoPlayerEvents> observableField) {
        this.sealedPlayerEvents = observableField;
    }

    public final void setShowFullScreenIcon(boolean z) {
        this.showFullScreenIcon = z;
    }

    public final void setThumbnailId(String str) {
        this.thumbnailId = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVolume(float f2) {
        this.volume = f2;
    }

    public ExoPlayerCustomVideoModel(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, long j2, boolean z5, float f2, @NotNull VideoState videoState, boolean z6, boolean z7, boolean z8, boolean z9, int i2, @NotNull BusinessLine businessLine) {
        videoState.getClass();
        businessLine.getClass();
        this.overlayIsShown = new ObservableBoolean(false);
        this.showFullScreenIcon = true;
        this.saveBitmap = true;
        this.resizeMode = 3;
        this.businessLine = BusinessLine.Food;
        this.videoId = str;
        this.thumbnailId = str2;
        this.forceShowThumbnail = z;
        this.playWhenReady = z2;
        this.shouldLoop = z3;
        this.hideControls = z4;
        this.delayInitialization = j2;
        this.videoState = videoState;
        videoState.isVideoMuted = z6;
        this.addDimensionsToVideoUrl = z5;
        this.volume = f2;
        this.showFullScreenIcon = z7;
        this.isFromDoGallery = z8;
        this.saveBitmap = z9;
        this.resizeMode = i2;
        this.businessLine = businessLine;
    }

    public ExoPlayerCustomVideoModel(@NotNull String str, boolean z, boolean z2, boolean z3, long j2, boolean z4, float f2, @NotNull VideoState videoState) {
        str.getClass();
        videoState.getClass();
        this.overlayIsShown = new ObservableBoolean(false);
        this.showFullScreenIcon = true;
        this.saveBitmap = true;
        this.resizeMode = 3;
        this.businessLine = BusinessLine.Food;
        this.localFileNameInAssets = str;
        this.playWhenReady = z;
        this.shouldLoop = z2;
        this.hideControls = z3;
        this.delayInitialization = j2;
        this.videoState = videoState;
        this.addDimensionsToVideoUrl = z4;
        this.volume = f2;
    }

    public /* synthetic */ ExoPlayerCustomVideoModel(String str, boolean z, boolean z2, boolean z3, long j2, boolean z4, float f2, VideoState videoState, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? 300L : j2, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 128) != 0 ? new VideoState(0, 0L) : videoState);
    }

    public /* synthetic */ ExoPlayerCustomVideoModel(String str, String str2, boolean z, boolean z2, boolean z3, long j2, ObservableField observableField, boolean z4, Function0 function0, boolean z5, float f2, VideoState videoState, BusinessLine businessLine, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? 300L : j2, (i2 & 64) != 0 ? null : observableField, (i2 & 128) != 0 ? true : z4, (i2 & 256) == 0 ? function0 : null, (i2 & 512) != 0 ? false : z5, (i2 & 1024) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & Barcode.FORMAT_PDF417) != 0 ? new VideoState(0, 0L) : videoState, (i2 & 4096) != 0 ? BusinessLine.Food : businessLine);
    }

    public ExoPlayerCustomVideoModel(String str, String str2, boolean z, boolean z2, boolean z3, long j2, ObservableField<SealedExoPlayerEvents> observableField, boolean z4, Function0<Unit> function0, boolean z5, float f2, @NotNull VideoState videoState, @NotNull BusinessLine businessLine) {
        videoState.getClass();
        businessLine.getClass();
        this.overlayIsShown = new ObservableBoolean(false);
        this.showFullScreenIcon = true;
        this.saveBitmap = true;
        this.resizeMode = 3;
        this.businessLine = BusinessLine.Food;
        this.videoId = str;
        this.thumbnailId = str2;
        this.playWhenReady = z;
        this.shouldLoop = z2;
        this.hideControls = z3;
        this.delayInitialization = j2;
        this.videoState = videoState;
        videoState.isVideoMuted = z4;
        this.sealedPlayerEvents = observableField;
        this.fullScreenClickAction = function0;
        this.addDimensionsToVideoUrl = z5;
        this.volume = f2;
        this.businessLine = businessLine;
    }
}
