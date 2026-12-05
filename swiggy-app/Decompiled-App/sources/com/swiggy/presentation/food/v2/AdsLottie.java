package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie;", "Lcom/squareup/wire/Message;", "", "", "resource", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "repeat_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;Lokio/ByteString;)V", "Ljava/lang/String;", "getResource", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "getRepeat_mode", "()Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "AdsLottieRepeatMode", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdsLottie extends Message {

    @NotNull
    public static final ProtoAdapter<AdsLottie> ADAPTER = new m(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdsLottie.class), "type.googleapis.com/swiggy.presentation.food.v2.AdsLottie", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsLottie$AdsLottieRepeatMode#ADAPTER", jsonName = "repeatMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final AdsLottieRepeatMode repeat_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String resource;

    public /* synthetic */ AdsLottie(String str, AdsLottieRepeatMode adsLottieRepeatMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE : adsLottieRepeatMode, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static AdsLottie a(AdsLottie adsLottie, ByteString byteString) {
        String str = adsLottie.resource;
        AdsLottieRepeatMode adsLottieRepeatMode = adsLottie.repeat_mode;
        adsLottie.getClass();
        return new AdsLottie(str, adsLottieRepeatMode, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdsLottie)) {
            return false;
        }
        AdsLottie adsLottie = (AdsLottie) obj;
        return Intrinsics.e(unknownFields(), adsLottie.unknownFields()) && Intrinsics.e(this.resource, adsLottie.resource) && Intrinsics.e(this.repeat_mode, adsLottie.repeat_mode);
    }

    @NotNull
    public final AdsLottieRepeatMode getRepeat_mode() {
        return this.repeat_mode;
    }

    @NotNull
    public final String getResource() {
        return this.resource;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.repeat_mode.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.resource);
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
        com.google.android.gms.internal.ads.a.v("resource=", Internal.sanitize(this.resource), arrayList);
        arrayList.add("repeat_mode=" + this.repeat_mode);
        return CollectionsKt.b0(arrayList, ", ", "AdsLottie{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADS_LOTTIE_REPEAT_MODE_INVALID", "ADS_LOTTIE_REPEAT_MODE_ONCE", "ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP", "ADS_LOTTIE_REPEAT_MODE_LOOP", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_LOOP;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_ONCE;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class AdsLottieRepeatMode implements WireEnum {

        @NotNull
        public static final ProtoAdapter<AdsLottieRepeatMode> ADAPTER = new l(kotlin.jvm.internal.q.a(AdsLottieRepeatMode.class), Syntax.PROTO_3, ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27076a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_LOTTIE_REPEAT_MODE_INVALID extends AdsLottieRepeatMode {

            @NotNull
            public static final ADS_LOTTIE_REPEAT_MODE_INVALID INSTANCE = new ADS_LOTTIE_REPEAT_MODE_INVALID();

            private ADS_LOTTIE_REPEAT_MODE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_LOTTIE_REPEAT_MODE_INVALID);
            }

            public final int hashCode() {
                return 944401559;
            }

            public final String toString() {
                return "ADS_LOTTIE_REPEAT_MODE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_LOOP;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_LOTTIE_REPEAT_MODE_LOOP extends AdsLottieRepeatMode {

            @NotNull
            public static final ADS_LOTTIE_REPEAT_MODE_LOOP INSTANCE = new ADS_LOTTIE_REPEAT_MODE_LOOP();

            private ADS_LOTTIE_REPEAT_MODE_LOOP() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_LOTTIE_REPEAT_MODE_LOOP);
            }

            public final int hashCode() {
                return -1044822044;
            }

            public final String toString() {
                return "ADS_LOTTIE_REPEAT_MODE_LOOP";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_ONCE;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_LOTTIE_REPEAT_MODE_ONCE extends AdsLottieRepeatMode {

            @NotNull
            public static final ADS_LOTTIE_REPEAT_MODE_ONCE INSTANCE = new ADS_LOTTIE_REPEAT_MODE_ONCE();

            private ADS_LOTTIE_REPEAT_MODE_ONCE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_LOTTIE_REPEAT_MODE_ONCE);
            }

            public final int hashCode() {
                return -1044734015;
            }

            public final String toString() {
                return "ADS_LOTTIE_REPEAT_MODE_ONCE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP extends AdsLottieRepeatMode {

            @NotNull
            public static final ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP INSTANCE = new ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP();

            private ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP);
            }

            public final int hashCode() {
                return -1801204927;
            }

            public final String toString() {
                return "ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static AdsLottieRepeatMode a(int i2) {
                if (i2 == 0) {
                    return ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return ADS_LOTTIE_REPEAT_MODE_ONCE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : ADS_LOTTIE_REPEAT_MODE_LOOP.INSTANCE;
                }
                return ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode$Unrecognized;", "Lcom/swiggy/presentation/food/v2/AdsLottie$AdsLottieRepeatMode;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends AdsLottieRepeatMode {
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

            @Override // com.swiggy.presentation.food.v2.AdsLottie.AdsLottieRepeatMode, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27076a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private AdsLottieRepeatMode(int i2) {
            this.f27076a = i2;
        }

        @NotNull
        public static final AdsLottieRepeatMode fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27076a() {
            return this.f27076a;
        }

        public /* synthetic */ AdsLottieRepeatMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public AdsLottie() {
        this(null, null, null, 7, null);
    }

    public AdsLottie(@NotNull String str, @NotNull AdsLottieRepeatMode adsLottieRepeatMode, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.resource = str;
        this.repeat_mode = adsLottieRepeatMode;
    }
}
