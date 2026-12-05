package com.swiggy.ugc.rnr.v1;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "type", "", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition;", "dispositions", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "getType", "()Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "Ljava/util/List;", "getDispositions", "()Ljava/util/List;", "Type", "Disposition", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingDisposition extends Message {

    @NotNull
    public static final ProtoAdapter<RatingDisposition> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, q.a(RatingDisposition.class), "type.googleapis.com/swiggy.ugc.rnr.v1.RatingDisposition", Syntax.PROTO_3, null, "swiggy/ugc/rnr/v1/rnr_context.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.ugc.rnr.v1.RatingDisposition$Disposition#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Disposition> dispositions;

    @WireField(adapter = "com.swiggy.ugc.rnr.v1.RatingDisposition$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Type type;

    public RatingDisposition(Type type, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static RatingDisposition a(RatingDisposition ratingDisposition, List list, ByteString byteString) {
        Type type = ratingDisposition.type;
        ratingDisposition.getClass();
        return new RatingDisposition(type, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingDisposition)) {
            return false;
        }
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        return Intrinsics.e(unknownFields(), ratingDisposition.unknownFields()) && Intrinsics.e(this.type, ratingDisposition.type) && Intrinsics.e(this.dispositions, ratingDisposition.dispositions);
    }

    @NotNull
    public final List<Disposition> getDispositions() {
        return this.dispositions;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.dispositions.hashCode() + ((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("type=" + this.type);
        if (!this.dispositions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dispositions=", arrayList, this.dispositions);
        }
        return CollectionsKt.b0(arrayList, ", ", "RatingDisposition{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition;", "Lcom/squareup/wire/Message;", "", "", "id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "possible_ratings", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getText", "Ljava/util/List;", "getPossible_ratings", "()Ljava/util/List;", "PossibleRatings", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Disposition extends Message {

        @NotNull
        public static final ProtoAdapter<Disposition> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, q.a(Disposition.class), "type.googleapis.com/swiggy.ugc.rnr.v1.RatingDisposition.Disposition", Syntax.PROTO_3, null, "swiggy/ugc/rnr/v1/rnr_context.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.swiggy.ugc.rnr.v1.RatingDisposition$Disposition$PossibleRatings#ADAPTER", jsonName = "possibleRatings", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<PossibleRatings> possible_ratings;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text;

        public Disposition(String str, String str2, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Disposition a(Disposition disposition, ByteString byteString) {
            String str = disposition.id;
            String str2 = disposition.text;
            List<PossibleRatings> list = disposition.possible_ratings;
            disposition.getClass();
            return new Disposition(str, str2, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Disposition)) {
                return false;
            }
            Disposition disposition = (Disposition) obj;
            return Intrinsics.e(unknownFields(), disposition.unknownFields()) && Intrinsics.e(this.id, disposition.id) && Intrinsics.e(this.text, disposition.text) && Intrinsics.e(this.possible_ratings, disposition.possible_ratings);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final List<PossibleRatings> getPossible_ratings() {
            return this.possible_ratings;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.possible_ratings.hashCode() + w.b(w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.text);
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
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            if (!this.possible_ratings.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("possible_ratings=", arrayList, this.possible_ratings);
            }
            return CollectionsKt.b0(arrayList, ", ", "Disposition{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "POSSIBLE_RATINGS_INVALID", "POSSIBLE_RATINGS_ONE_STAR", "POSSIBLE_RATINGS_TWO_STAR", "POSSIBLE_RATINGS_THREE_STAR", "POSSIBLE_RATINGS_FOUR_STAR", "POSSIBLE_RATINGS_FIVE_STAR", "Unrecognized", "Companion", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_FIVE_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_FOUR_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_INVALID;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_ONE_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_THREE_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_TWO_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$Unrecognized;", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class PossibleRatings implements WireEnum {

            @NotNull
            public static final ProtoAdapter<PossibleRatings> ADAPTER = new h(q.a(PossibleRatings.class), Syntax.PROTO_3, POSSIBLE_RATINGS_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f27168a;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static PossibleRatings a(int i2) {
                    if (i2 == 0) {
                        return POSSIBLE_RATINGS_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return POSSIBLE_RATINGS_ONE_STAR.INSTANCE;
                    }
                    if (i2 == 2) {
                        return POSSIBLE_RATINGS_TWO_STAR.INSTANCE;
                    }
                    if (i2 == 3) {
                        return POSSIBLE_RATINGS_THREE_STAR.INSTANCE;
                    }
                    if (i2 != 4) {
                        return i2 != 5 ? new Unrecognized(i2) : POSSIBLE_RATINGS_FIVE_STAR.INSTANCE;
                    }
                    return POSSIBLE_RATINGS_FOUR_STAR.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_FIVE_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSSIBLE_RATINGS_FIVE_STAR extends PossibleRatings {

                @NotNull
                public static final POSSIBLE_RATINGS_FIVE_STAR INSTANCE = new POSSIBLE_RATINGS_FIVE_STAR();

                private POSSIBLE_RATINGS_FIVE_STAR() {
                    super(5, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSSIBLE_RATINGS_FIVE_STAR);
                }

                public final int hashCode() {
                    return 970704813;
                }

                public final String toString() {
                    return "POSSIBLE_RATINGS_FIVE_STAR";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_FOUR_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSSIBLE_RATINGS_FOUR_STAR extends PossibleRatings {

                @NotNull
                public static final POSSIBLE_RATINGS_FOUR_STAR INSTANCE = new POSSIBLE_RATINGS_FOUR_STAR();

                private POSSIBLE_RATINGS_FOUR_STAR() {
                    super(4, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSSIBLE_RATINGS_FOUR_STAR);
                }

                public final int hashCode() {
                    return -1972659783;
                }

                public final String toString() {
                    return "POSSIBLE_RATINGS_FOUR_STAR";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_INVALID;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSSIBLE_RATINGS_INVALID extends PossibleRatings {

                @NotNull
                public static final POSSIBLE_RATINGS_INVALID INSTANCE = new POSSIBLE_RATINGS_INVALID();

                private POSSIBLE_RATINGS_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSSIBLE_RATINGS_INVALID);
                }

                public final int hashCode() {
                    return -894025403;
                }

                public final String toString() {
                    return "POSSIBLE_RATINGS_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_ONE_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSSIBLE_RATINGS_ONE_STAR extends PossibleRatings {

                @NotNull
                public static final POSSIBLE_RATINGS_ONE_STAR INSTANCE = new POSSIBLE_RATINGS_ONE_STAR();

                private POSSIBLE_RATINGS_ONE_STAR() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSSIBLE_RATINGS_ONE_STAR);
                }

                public final int hashCode() {
                    return -536827139;
                }

                public final String toString() {
                    return "POSSIBLE_RATINGS_ONE_STAR";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_THREE_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSSIBLE_RATINGS_THREE_STAR extends PossibleRatings {

                @NotNull
                public static final POSSIBLE_RATINGS_THREE_STAR INSTANCE = new POSSIBLE_RATINGS_THREE_STAR();

                private POSSIBLE_RATINGS_THREE_STAR() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSSIBLE_RATINGS_THREE_STAR);
                }

                public final int hashCode() {
                    return -31250875;
                }

                public final String toString() {
                    return "POSSIBLE_RATINGS_THREE_STAR";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$POSSIBLE_RATINGS_TWO_STAR;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSSIBLE_RATINGS_TWO_STAR extends PossibleRatings {

                @NotNull
                public static final POSSIBLE_RATINGS_TWO_STAR INSTANCE = new POSSIBLE_RATINGS_TWO_STAR();

                private POSSIBLE_RATINGS_TWO_STAR() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSSIBLE_RATINGS_TWO_STAR);
                }

                public final int hashCode() {
                    return -728820009;
                }

                public final String toString() {
                    return "POSSIBLE_RATINGS_TWO_STAR";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings$Unrecognized;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Disposition$PossibleRatings;", "", "value", "<init>", "(I)V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends PossibleRatings {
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

                @Override // com.swiggy.ugc.rnr.v1.RatingDisposition.Disposition.PossibleRatings, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF27169a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private PossibleRatings(int i2) {
                this.f27168a = i2;
            }

            @NotNull
            public static final PossibleRatings fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF27169a() {
                return this.f27168a;
            }

            public /* synthetic */ PossibleRatings(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public Disposition() {
            this(null, null, null, null, 15, null);
        }

        public Disposition(@NotNull String str, @NotNull String str2, @NotNull List<? extends PossibleRatings> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.text = str2;
            this.possible_ratings = Internal.immutableCopyOf("possible_ratings", list);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_DE", "TYPE_SPIN", "Unrecognized", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$TYPE_DE;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$TYPE_INVALID;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$TYPE_SPIN;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$Unrecognized;", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new i(q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27169a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$TYPE_DE;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_DE extends Type {

            @NotNull
            public static final TYPE_DE INSTANCE = new TYPE_DE();

            private TYPE_DE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_DE);
            }

            public final int hashCode() {
                return -1136528745;
            }

            public final String toString() {
                return "TYPE_DE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$TYPE_INVALID;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_INVALID extends Type {

            @NotNull
            public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

            private TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_INVALID);
            }

            public final int hashCode() {
                return -679054975;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$TYPE_SPIN;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_SPIN extends Type {

            @NotNull
            public static final TYPE_SPIN INSTANCE = new TYPE_SPIN();

            private TYPE_SPIN() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_SPIN);
            }

            public final int hashCode() {
                return -1281970984;
            }

            public final String toString() {
                return "TYPE_SPIN";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type$Unrecognized;", "Lcom/swiggy/ugc/rnr/v1/RatingDisposition$Type;", "", "value", "<init>", "(I)V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Type {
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

            @Override // com.swiggy.ugc.rnr.v1.RatingDisposition.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27169a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Type(int i2) {
            this.f27169a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            if (i2 == 0) {
                return TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : TYPE_SPIN.INSTANCE;
            }
            return TYPE_DE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27169a() {
            return this.f27169a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public RatingDisposition() {
        this(null, null, null, 7, null);
    }

    public RatingDisposition(@NotNull Type type, @NotNull List<Disposition> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = type;
        this.dispositions = Internal.immutableCopyOf("dispositions", list);
    }
}
