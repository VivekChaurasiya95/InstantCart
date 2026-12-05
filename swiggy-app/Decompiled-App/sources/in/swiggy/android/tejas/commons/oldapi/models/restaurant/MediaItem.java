package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\t\nR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "size", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "a", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "b", "(Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;)V", "ImageMediaItem", "LottieMediaItem", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem$ImageMediaItem;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem$LottieMediaItem;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MediaItem implements Serializable {
    private ItemStyle size = null;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem$ImageMediaItem;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;", "", "assetId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ImageMediaItem extends MediaItem {

        @NotNull
        private final String assetId;

        public ImageMediaItem(String str) {
            str.getClass();
            this.assetId = str;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ImageMediaItem) && Intrinsics.e(this.assetId, ((ImageMediaItem) obj).assetId);
        }

        public final int hashCode() {
            return this.assetId.hashCode();
        }

        public final String toString() {
            return w.D("ImageMediaItem(assetId=", this.assetId, ")");
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem$LottieMediaItem;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;", "", "resource", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "", "repeatCount", "I", "c", "()I", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/LottieRepeatMode;", "repeatMode", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/LottieRepeatMode;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/LottieRepeatMode;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LottieMediaItem extends MediaItem {
        private final int repeatCount;

        @NotNull
        private final LottieRepeatMode repeatMode;

        @NotNull
        private final String resource;

        public LottieMediaItem(String str, int i2, LottieRepeatMode lottieRepeatMode) {
            lottieRepeatMode.getClass();
            this.resource = str;
            this.repeatCount = i2;
            this.repeatMode = lottieRepeatMode;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getRepeatCount() {
            return this.repeatCount;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final LottieRepeatMode getRepeatMode() {
            return this.repeatMode;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LottieMediaItem)) {
                return false;
            }
            LottieMediaItem lottieMediaItem = (LottieMediaItem) obj;
            return Intrinsics.e(this.resource, lottieMediaItem.resource) && this.repeatCount == lottieMediaItem.repeatCount && this.repeatMode == lottieMediaItem.repeatMode;
        }

        public final int hashCode() {
            return this.repeatMode.hashCode() + androidx.camera.camera2.internal.l.b(this.repeatCount, this.resource.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.resource;
            int i2 = this.repeatCount;
            LottieRepeatMode lottieRepeatMode = this.repeatMode;
            StringBuilder sbR = androidx.activity.a.r(i2, "LottieMediaItem(resource=", str, ", repeatCount=", ", repeatMode=");
            sbR.append(lottieRepeatMode);
            sbR.append(")");
            return sbR.toString();
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ItemStyle getSize() {
        return this.size;
    }

    public final void b(ItemStyle itemStyle) {
        this.size = itemStyle;
    }
}
