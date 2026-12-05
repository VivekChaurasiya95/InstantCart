package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/MediaDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/LottieItem;", "lottie", "Lcom/swiggy/presentation/food/v2/ImageItem;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/swiggy/presentation/food/v2/VideoItem;", CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/LottieItem;Lcom/swiggy/presentation/food/v2/ImageItem;Lcom/swiggy/presentation/food/v2/VideoItem;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/LottieItem;", "getLottie", "()Lcom/swiggy/presentation/food/v2/LottieItem;", "Lcom/swiggy/presentation/food/v2/ImageItem;", "getImage", "()Lcom/swiggy/presentation/food/v2/ImageItem;", "Lcom/swiggy/presentation/food/v2/VideoItem;", "getVideo", "()Lcom/swiggy/presentation/food/v2/VideoItem;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaDetails extends Message {

    @NotNull
    public static final ProtoAdapter<MediaDetails> ADAPTER = new w6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaDetails.class), "type.googleapis.com/swiggy.presentation.food.v2.MediaDetails", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageItem#ADAPTER", oneofName = "media_item", schemaIndex = 1, tag = 2)
    private final ImageItem image;

    @WireField(adapter = "com.swiggy.presentation.food.v2.LottieItem#ADAPTER", oneofName = "media_item", schemaIndex = 0, tag = 1)
    private final LottieItem lottie;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VideoItem#ADAPTER", oneofName = "media_item", schemaIndex = 2, tag = 3)
    private final VideoItem video;

    public /* synthetic */ MediaDetails(LottieItem lottieItem, ImageItem imageItem, VideoItem videoItem, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lottieItem, (i2 & 2) != 0 ? null : imageItem, (i2 & 4) != 0 ? null : videoItem, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaDetails)) {
            return false;
        }
        MediaDetails mediaDetails = (MediaDetails) obj;
        return Intrinsics.e(unknownFields(), mediaDetails.unknownFields()) && Intrinsics.e(this.lottie, mediaDetails.lottie) && Intrinsics.e(this.image, mediaDetails.image) && Intrinsics.e(this.video, mediaDetails.video);
    }

    public final ImageItem getImage() {
        return this.image;
    }

    public final LottieItem getLottie() {
        return this.lottie;
    }

    public final VideoItem getVideo() {
        return this.video;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LottieItem lottieItem = this.lottie;
        int iHashCode2 = (iHashCode + (lottieItem != null ? lottieItem.hashCode() : 0)) * 37;
        ImageItem imageItem = this.image;
        int iHashCode3 = (iHashCode2 + (imageItem != null ? imageItem.hashCode() : 0)) * 37;
        VideoItem videoItem = this.video;
        int iHashCode4 = iHashCode3 + (videoItem != null ? videoItem.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LottieItem lottieItem = this.lottie;
        if (lottieItem != null) {
            arrayList.add("lottie=" + lottieItem);
        }
        ImageItem imageItem = this.image;
        if (imageItem != null) {
            arrayList.add("image=" + imageItem);
        }
        VideoItem videoItem = this.video;
        if (videoItem != null) {
            arrayList.add("video=" + videoItem);
        }
        return CollectionsKt.b0(arrayList, ", ", "MediaDetails{", "}", null, 56);
    }

    public MediaDetails() {
        this(null, null, null, null, 15, null);
    }

    public MediaDetails(LottieItem lottieItem, ImageItem imageItem, VideoItem videoItem, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.lottie = lottieItem;
        this.image = imageItem;
        this.video = videoItem;
        if (Internal.countNonNull(lottieItem, imageItem, videoItem) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of lottie, image, video may be non-null");
        throw null;
    }
}
