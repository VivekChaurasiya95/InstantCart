package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails;", "Lcom/squareup/wire/Message;", "", "", "delay", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "repeat_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;Lokio/ByteString;)V", "J", "getDelay", "()J", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "getRepeat_mode", "()Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "AdsAnimationRepeatMode", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdsImageAnimationDetails extends Message {

    @NotNull
    public static final ProtoAdapter<AdsImageAnimationDetails> ADAPTER = new k(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdsImageAnimationDetails.class), "type.googleapis.com/swiggy.presentation.food.v2.AdsImageAnimationDetails", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long delay;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsImageAnimationDetails$AdsAnimationRepeatMode#ADAPTER", jsonName = "repeatMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final AdsAnimationRepeatMode repeat_mode;

    public /* synthetic */ AdsImageAnimationDetails(long j2, AdsAnimationRepeatMode adsAnimationRepeatMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE : adsAnimationRepeatMode, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static AdsImageAnimationDetails a(AdsImageAnimationDetails adsImageAnimationDetails, ByteString byteString) {
        long j2 = adsImageAnimationDetails.delay;
        AdsAnimationRepeatMode adsAnimationRepeatMode = adsImageAnimationDetails.repeat_mode;
        adsImageAnimationDetails.getClass();
        return new AdsImageAnimationDetails(j2, adsAnimationRepeatMode, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdsImageAnimationDetails)) {
            return false;
        }
        AdsImageAnimationDetails adsImageAnimationDetails = (AdsImageAnimationDetails) obj;
        return Intrinsics.e(unknownFields(), adsImageAnimationDetails.unknownFields()) && this.delay == adsImageAnimationDetails.delay && Intrinsics.e(this.repeat_mode, adsImageAnimationDetails.repeat_mode);
    }

    public final long getDelay() {
        return this.delay;
    }

    @NotNull
    public final AdsAnimationRepeatMode getRepeat_mode() {
        return this.repeat_mode;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.repeat_mode.hashCode() + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.delay);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.o(this.delay, "delay=", arrayList);
        arrayList.add("repeat_mode=" + this.repeat_mode);
        return CollectionsKt.b0(arrayList, ", ", "AdsImageAnimationDetails{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADS_ANIMATION_REPEAT_MODE_INVALID", "ADS_ANIMATION_REPEAT_MODE_ONCE", "ADS_ANIMATION_REPEAT_MODE_LOOP", "ADS_ANIMATION_REPEAT_MODE_NONE", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_LOOP;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_NONE;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_ONCE;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class AdsAnimationRepeatMode implements WireEnum {

        @NotNull
        public static final ProtoAdapter<AdsAnimationRepeatMode> ADAPTER = new j(kotlin.jvm.internal.q.a(AdsAnimationRepeatMode.class), Syntax.PROTO_3, ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27075a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_ANIMATION_REPEAT_MODE_INVALID extends AdsAnimationRepeatMode {

            @NotNull
            public static final ADS_ANIMATION_REPEAT_MODE_INVALID INSTANCE = new ADS_ANIMATION_REPEAT_MODE_INVALID();

            private ADS_ANIMATION_REPEAT_MODE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_ANIMATION_REPEAT_MODE_INVALID);
            }

            public final int hashCode() {
                return 517023285;
            }

            public final String toString() {
                return "ADS_ANIMATION_REPEAT_MODE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_LOOP;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_ANIMATION_REPEAT_MODE_LOOP extends AdsAnimationRepeatMode {

            @NotNull
            public static final ADS_ANIMATION_REPEAT_MODE_LOOP INSTANCE = new ADS_ANIMATION_REPEAT_MODE_LOOP();

            private ADS_ANIMATION_REPEAT_MODE_LOOP() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_ANIMATION_REPEAT_MODE_LOOP);
            }

            public final int hashCode() {
                return 923804422;
            }

            public final String toString() {
                return "ADS_ANIMATION_REPEAT_MODE_LOOP";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_NONE;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_ANIMATION_REPEAT_MODE_NONE extends AdsAnimationRepeatMode {

            @NotNull
            public static final ADS_ANIMATION_REPEAT_MODE_NONE INSTANCE = new ADS_ANIMATION_REPEAT_MODE_NONE();

            private ADS_ANIMATION_REPEAT_MODE_NONE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_ANIMATION_REPEAT_MODE_NONE);
            }

            public final int hashCode() {
                return 923863962;
            }

            public final String toString() {
                return "ADS_ANIMATION_REPEAT_MODE_NONE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$ADS_ANIMATION_REPEAT_MODE_ONCE;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_ANIMATION_REPEAT_MODE_ONCE extends AdsAnimationRepeatMode {

            @NotNull
            public static final ADS_ANIMATION_REPEAT_MODE_ONCE INSTANCE = new ADS_ANIMATION_REPEAT_MODE_ONCE();

            private ADS_ANIMATION_REPEAT_MODE_ONCE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_ANIMATION_REPEAT_MODE_ONCE);
            }

            public final int hashCode() {
                return 923892451;
            }

            public final String toString() {
                return "ADS_ANIMATION_REPEAT_MODE_ONCE";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static AdsAnimationRepeatMode a(int i2) {
                if (i2 == 0) {
                    return ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return ADS_ANIMATION_REPEAT_MODE_ONCE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : ADS_ANIMATION_REPEAT_MODE_NONE.INSTANCE;
                }
                return ADS_ANIMATION_REPEAT_MODE_LOOP.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode$Unrecognized;", "Lcom/swiggy/presentation/food/v2/AdsImageAnimationDetails$AdsAnimationRepeatMode;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends AdsAnimationRepeatMode {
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

            @Override // com.swiggy.presentation.food.v2.AdsImageAnimationDetails.AdsAnimationRepeatMode, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26754a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private AdsAnimationRepeatMode(int i2) {
            this.f27075a = i2;
        }

        @NotNull
        public static final AdsAnimationRepeatMode fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26754a() {
            return this.f27075a;
        }

        public /* synthetic */ AdsAnimationRepeatMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public AdsImageAnimationDetails() {
        this(0L, null, null, 7, null);
    }

    public AdsImageAnimationDetails(long j2, @NotNull AdsAnimationRepeatMode adsAnimationRepeatMode, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.delay = j2;
        this.repeat_mode = adsAnimationRepeatMode;
    }
}
