package com.swiggy.sf.foundation.gateway.v1;

import com.newrelic.agent.android.util.Constants;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001b\u001cB;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo;", "Lcom/squareup/wire/Message;", "", "", "rating", "", "review", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Comms;", "comms", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "signal", "Lokio/ByteString;", "unknownFields", "<init>", "(FLjava/lang/String;Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Comms;Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;Lokio/ByteString;)V", "F", "getRating", "()F", "Ljava/lang/String;", "getReview", "()Ljava/lang/String;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Comms;", "getComms", "()Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Comms;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "getSignal", "()Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "Comms", "Signal", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReviewInfo extends Message {

    @NotNull
    public static final ProtoAdapter<ReviewInfo> ADAPTER = new s0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReviewInfo.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.ReviewInfo", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/ratings_context.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.ReviewInfo$Comms#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Comms comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final float rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String review;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.ReviewInfo$Signal#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final Signal signal;

    public /* synthetic */ ReviewInfo(float f2, String str, Comms comms, Signal signal, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : comms, (i2 & 8) != 0 ? Signal.SIGNAL_INVALID.INSTANCE : signal, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReviewInfo a(ReviewInfo reviewInfo, Comms comms, ByteString byteString) {
        float f2 = reviewInfo.rating;
        String str = reviewInfo.review;
        Signal signal = reviewInfo.signal;
        reviewInfo.getClass();
        return new ReviewInfo(f2, str, comms, signal, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReviewInfo)) {
            return false;
        }
        ReviewInfo reviewInfo = (ReviewInfo) obj;
        return Intrinsics.e(unknownFields(), reviewInfo.unknownFields()) && this.rating == reviewInfo.rating && Intrinsics.e(this.review, reviewInfo.review) && Intrinsics.e(this.comms, reviewInfo.comms) && Intrinsics.e(this.signal, reviewInfo.signal);
    }

    public final Comms getComms() {
        return this.comms;
    }

    public final float getRating() {
        return this.rating;
    }

    @NotNull
    public final String getReview() {
        return this.review;
    }

    @NotNull
    public final Signal getSignal() {
        return this.signal;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.appcompat.widget.a1.c(this.rating, unknownFields().hashCode() * 37, 37), 37, this.review);
        Comms comms = this.comms;
        int iHashCode = this.signal.hashCode() + ((iB + (comms != null ? comms.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.p("rating=", this.rating, arrayList);
        com.google.android.gms.internal.ads.a.v("review=", Internal.sanitize(this.review), arrayList);
        Comms comms = this.comms;
        if (comms != null) {
            arrayList.add("comms=" + comms);
        }
        arrayList.add("signal=" + this.signal);
        return CollectionsKt.b0(arrayList, ", ", "ReviewInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SIGNAL_INVALID", "SIGNAL_LIKE", "SIGNAL_DISLIKE", "Unrecognized", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$SIGNAL_DISLIKE;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$SIGNAL_INVALID;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$SIGNAL_LIKE;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$Unrecognized;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Signal implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Signal> ADAPTER = new t0(kotlin.jvm.internal.q.a(Signal.class), Syntax.PROTO_3, SIGNAL_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27159a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$SIGNAL_DISLIKE;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SIGNAL_DISLIKE extends Signal {

            @NotNull
            public static final SIGNAL_DISLIKE INSTANCE = new SIGNAL_DISLIKE();

            private SIGNAL_DISLIKE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SIGNAL_DISLIKE);
            }

            public final int hashCode() {
                return -1875711320;
            }

            public final String toString() {
                return "SIGNAL_DISLIKE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$SIGNAL_INVALID;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SIGNAL_INVALID extends Signal {

            @NotNull
            public static final SIGNAL_INVALID INSTANCE = new SIGNAL_INVALID();

            private SIGNAL_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SIGNAL_INVALID);
            }

            public final int hashCode() {
                return -1587568774;
            }

            public final String toString() {
                return "SIGNAL_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$SIGNAL_LIKE;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SIGNAL_LIKE extends Signal {

            @NotNull
            public static final SIGNAL_LIKE INSTANCE = new SIGNAL_LIKE();

            private SIGNAL_LIKE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SIGNAL_LIKE);
            }

            public final int hashCode() {
                return 44867796;
            }

            public final String toString() {
                return "SIGNAL_LIKE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal$Unrecognized;", "Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Signal;", "", "value", "<init>", "(I)V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Signal {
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

            @Override // com.swiggy.sf.foundation.gateway.v1.ReviewInfo.Signal, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27159a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Signal(int i2) {
            this.f27159a = i2;
        }

        @NotNull
        public static final Signal fromValue(int i2) {
            if (i2 == 0) {
                return SIGNAL_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : SIGNAL_DISLIKE.INSTANCE;
            }
            return SIGNAL_LIKE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27159a() {
            return this.f27159a;
        }

        public /* synthetic */ Signal(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ReviewInfo$Comms;", "Lcom/squareup/wire/Message;", "", "", "message", "", "timestamp", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLokio/ByteString;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "J", "getTimestamp", "()J", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Comms extends Message {

        @NotNull
        public static final ProtoAdapter<Comms> ADAPTER = new r0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Comms.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.ReviewInfo.Comms", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/ratings_context.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String message;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long timestamp;

        public /* synthetic */ Comms(String str, long j2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Comms a(Comms comms, ByteString byteString) {
            String str = comms.message;
            long j2 = comms.timestamp;
            comms.getClass();
            return new Comms(str, j2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Comms)) {
                return false;
            }
            Comms comms = (Comms) obj;
            return Intrinsics.e(unknownFields(), comms.unknownFields()) && Intrinsics.e(this.message, comms.message) && this.timestamp == comms.timestamp;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Long.hashCode(this.timestamp) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.message);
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
            com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
            com.google.android.gms.internal.ads.a.o(this.timestamp, Constants.SessionReplay.URL_TIMESTAMP_PARAM, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Comms{", "}", null, 56);
        }

        public Comms() {
            this(null, 0L, null, 7, null);
        }

        public Comms(@NotNull String str, long j2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.message = str;
            this.timestamp = j2;
        }
    }

    public ReviewInfo() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, 31, null);
    }

    public ReviewInfo(float f2, @NotNull String str, Comms comms, @NotNull Signal signal, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.rating = f2;
        this.review = str;
        this.comms = comms;
        this.signal = signal;
    }
}
