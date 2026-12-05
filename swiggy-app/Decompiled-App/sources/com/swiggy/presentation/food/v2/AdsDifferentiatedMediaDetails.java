package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails;", "Lcom/squareup/wire/Message;", "", "", "max_duration", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "media_type", "Lcom/swiggy/presentation/food/v2/AdsLottie;", "lottie", "Lcom/swiggy/presentation/food/v2/AdsVideo;", CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails;", "image_animation", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;Lcom/swiggy/presentation/food/v2/AdsLottie;Lcom/swiggy/presentation/food/v2/AdsVideo;Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails;Lokio/ByteString;)V", "J", "getMax_duration", "()J", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "getMedia_type", "()Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "Lcom/swiggy/presentation/food/v2/AdsLottie;", "getLottie", "()Lcom/swiggy/presentation/food/v2/AdsLottie;", "Lcom/swiggy/presentation/food/v2/AdsVideo;", "getVideo", "()Lcom/swiggy/presentation/food/v2/AdsVideo;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails;", "getImage_animation", "()Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails;", "AdsMediaEnum", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdsDifferentiatedMediaDetails extends Message {

    @NotNull
    public static final ProtoAdapter<AdsDifferentiatedMediaDetails> ADAPTER = new i(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdsDifferentiatedMediaDetails.class), "type.googleapis.com/swiggy.presentation.food.v2.AdsDifferentiatedMediaDetails", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsImageAnimationDetails#ADAPTER", jsonName = "imageAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final AdsImageAnimationDetails image_animation;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsLottie#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final AdsLottie lottie;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "maxDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long max_duration;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsDifferentiatedMediaDetails$AdsMediaEnum#ADAPTER", jsonName = "mediaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final AdsMediaEnum media_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsVideo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final AdsVideo video;

    public /* synthetic */ AdsDifferentiatedMediaDetails(long j2, AdsMediaEnum adsMediaEnum, AdsLottie adsLottie, AdsVideo adsVideo, AdsImageAnimationDetails adsImageAnimationDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? AdsMediaEnum.ADS_MEDIA_ENUM_INVALID.INSTANCE : adsMediaEnum, (i2 & 4) != 0 ? null : adsLottie, (i2 & 8) != 0 ? null : adsVideo, (i2 & 16) == 0 ? adsImageAnimationDetails : null, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static AdsDifferentiatedMediaDetails a(AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails, AdsLottie adsLottie, AdsVideo adsVideo, AdsImageAnimationDetails adsImageAnimationDetails, ByteString byteString) {
        long j2 = adsDifferentiatedMediaDetails.max_duration;
        AdsMediaEnum adsMediaEnum = adsDifferentiatedMediaDetails.media_type;
        adsDifferentiatedMediaDetails.getClass();
        return new AdsDifferentiatedMediaDetails(j2, adsMediaEnum, adsLottie, adsVideo, adsImageAnimationDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdsDifferentiatedMediaDetails)) {
            return false;
        }
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails = (AdsDifferentiatedMediaDetails) obj;
        return Intrinsics.e(unknownFields(), adsDifferentiatedMediaDetails.unknownFields()) && this.max_duration == adsDifferentiatedMediaDetails.max_duration && Intrinsics.e(this.media_type, adsDifferentiatedMediaDetails.media_type) && Intrinsics.e(this.lottie, adsDifferentiatedMediaDetails.lottie) && Intrinsics.e(this.video, adsDifferentiatedMediaDetails.video) && Intrinsics.e(this.image_animation, adsDifferentiatedMediaDetails.image_animation);
    }

    public final AdsImageAnimationDetails getImage_animation() {
        return this.image_animation;
    }

    public final AdsLottie getLottie() {
        return this.lottie;
    }

    public final long getMax_duration() {
        return this.max_duration;
    }

    @NotNull
    public final AdsMediaEnum getMedia_type() {
        return this.media_type;
    }

    public final AdsVideo getVideo() {
        return this.video;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.media_type.hashCode() + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.max_duration)) * 37;
        AdsLottie adsLottie = this.lottie;
        int iHashCode2 = (iHashCode + (adsLottie != null ? adsLottie.hashCode() : 0)) * 37;
        AdsVideo adsVideo = this.video;
        int iHashCode3 = (iHashCode2 + (adsVideo != null ? adsVideo.hashCode() : 0)) * 37;
        AdsImageAnimationDetails adsImageAnimationDetails = this.image_animation;
        int iHashCode4 = iHashCode3 + (adsImageAnimationDetails != null ? adsImageAnimationDetails.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.o(this.max_duration, "max_duration=", arrayList);
        arrayList.add("media_type=" + this.media_type);
        AdsLottie adsLottie = this.lottie;
        if (adsLottie != null) {
            arrayList.add("lottie=" + adsLottie);
        }
        AdsVideo adsVideo = this.video;
        if (adsVideo != null) {
            arrayList.add("video=" + adsVideo);
        }
        AdsImageAnimationDetails adsImageAnimationDetails = this.image_animation;
        if (adsImageAnimationDetails != null) {
            arrayList.add("image_animation=" + adsImageAnimationDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "AdsDifferentiatedMediaDetails{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADS_MEDIA_ENUM_INVALID", "ADS_MEDIA_ENUM_IMAGE", "ADS_MEDIA_ENUM_LOTTIE", "ADS_MEDIA_ENUM_VIDEO", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_IMAGE;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_LOTTIE;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_VIDEO;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class AdsMediaEnum implements WireEnum {

        @NotNull
        public static final ProtoAdapter<AdsMediaEnum> ADAPTER = new h(kotlin.jvm.internal.q.a(AdsMediaEnum.class), Syntax.PROTO_3, ADS_MEDIA_ENUM_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27074a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_IMAGE;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_MEDIA_ENUM_IMAGE extends AdsMediaEnum {

            @NotNull
            public static final ADS_MEDIA_ENUM_IMAGE INSTANCE = new ADS_MEDIA_ENUM_IMAGE();

            private ADS_MEDIA_ENUM_IMAGE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_MEDIA_ENUM_IMAGE);
            }

            public final int hashCode() {
                return -1450432199;
            }

            public final String toString() {
                return "ADS_MEDIA_ENUM_IMAGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_MEDIA_ENUM_INVALID extends AdsMediaEnum {

            @NotNull
            public static final ADS_MEDIA_ENUM_INVALID INSTANCE = new ADS_MEDIA_ENUM_INVALID();

            private ADS_MEDIA_ENUM_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_MEDIA_ENUM_INVALID);
            }

            public final int hashCode() {
                return 2046881365;
            }

            public final String toString() {
                return "ADS_MEDIA_ENUM_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_LOTTIE;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_MEDIA_ENUM_LOTTIE extends AdsMediaEnum {

            @NotNull
            public static final ADS_MEDIA_ENUM_LOTTIE INSTANCE = new ADS_MEDIA_ENUM_LOTTIE();

            private ADS_MEDIA_ENUM_LOTTIE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_MEDIA_ENUM_LOTTIE);
            }

            public final int hashCode() {
                return -1925411999;
            }

            public final String toString() {
                return "ADS_MEDIA_ENUM_LOTTIE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$ADS_MEDIA_ENUM_VIDEO;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_MEDIA_ENUM_VIDEO extends AdsMediaEnum {

            @NotNull
            public static final ADS_MEDIA_ENUM_VIDEO INSTANCE = new ADS_MEDIA_ENUM_VIDEO();

            private ADS_MEDIA_ENUM_VIDEO() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_MEDIA_ENUM_VIDEO);
            }

            public final int hashCode() {
                return -1438542759;
            }

            public final String toString() {
                return "ADS_MEDIA_ENUM_VIDEO";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static AdsMediaEnum a(int i2) {
                if (i2 == 0) {
                    return ADS_MEDIA_ENUM_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return ADS_MEDIA_ENUM_IMAGE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : ADS_MEDIA_ENUM_VIDEO.INSTANCE;
                }
                return ADS_MEDIA_ENUM_LOTTIE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum$Unrecognized;", "Lcom/swiggy/presentation/food/v2/AdsDifferentiatedMediaDetails$AdsMediaEnum;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends AdsMediaEnum {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.food.v2.AdsDifferentiatedMediaDetails.AdsMediaEnum, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27074a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private AdsMediaEnum(int i2) {
            this.f27074a = i2;
        }

        @NotNull
        public static final AdsMediaEnum fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27074a() {
            return this.f27074a;
        }

        public /* synthetic */ AdsMediaEnum(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public AdsDifferentiatedMediaDetails() {
        this(0L, null, null, null, null, null, 63, null);
    }

    public AdsDifferentiatedMediaDetails(long j2, @NotNull AdsMediaEnum adsMediaEnum, AdsLottie adsLottie, AdsVideo adsVideo, AdsImageAnimationDetails adsImageAnimationDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.max_duration = j2;
        this.media_type = adsMediaEnum;
        this.lottie = adsLottie;
        this.video = adsVideo;
        this.image_animation = adsImageAnimationDetails;
    }
}
