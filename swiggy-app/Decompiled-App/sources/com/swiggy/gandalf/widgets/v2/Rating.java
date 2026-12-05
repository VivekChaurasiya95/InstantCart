package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Rating;", "Lcom/squareup/wire/Message;", "", "", "value_", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "count", "count_description", "icon", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getValue_", "()Ljava/lang/String;", "getDescription", "I", "getCount", "()I", "getCount_description", "getIcon", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;", "RatingStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Rating extends Message {

    @NotNull
    public static final ProtoAdapter<Rating> ADAPTER = new hj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Rating.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Rating", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/rating.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "countDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String count_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Rating$RatingStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final RatingStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String value_;

    public /* synthetic */ Rating(String str, String str2, int i2, String str3, String str4, RatingStyle ratingStyle, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? RatingStyle.RATING_STYLE_INVALID.INSTANCE : ratingStyle, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static Rating a(Rating rating, ByteString byteString) {
        String str = rating.value_;
        String str2 = rating.description;
        int i2 = rating.count;
        String str3 = rating.count_description;
        String str4 = rating.icon;
        RatingStyle ratingStyle = rating.style;
        rating.getClass();
        return new Rating(str, str2, i2, str3, str4, ratingStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Rating)) {
            return false;
        }
        Rating rating = (Rating) obj;
        return Intrinsics.e(unknownFields(), rating.unknownFields()) && Intrinsics.e(this.value_, rating.value_) && Intrinsics.e(this.description, rating.description) && this.count == rating.count && Intrinsics.e(this.count_description, rating.count_description) && Intrinsics.e(this.icon, rating.icon) && Intrinsics.e(this.style, rating.style);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getCount_description() {
        return this.count_description;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final RatingStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.style.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.count, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.value_), 37, this.description), 37), 37, this.count_description), 37, this.icon);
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
        com.google.android.gms.internal.ads.a.v("value_=", Internal.sanitize(this.value_), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.appsflyer.internal.k.q(this.count, "count=", arrayList);
        com.google.android.gms.internal.ads.a.v("count_description=", Internal.sanitize(this.count_description), arrayList);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        arrayList.add("style=" + this.style);
        return CollectionsKt.b0(arrayList, ", ", "Rating{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RATING_STYLE_INVALID", "RATING_STYLE_V2", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle$RATING_STYLE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle$RATING_STYLE_V2;", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class RatingStyle implements WireEnum {

        @NotNull
        public static final ProtoAdapter<RatingStyle> ADAPTER = new ij(kotlin.jvm.internal.q.a(RatingStyle.class), Syntax.PROTO_3, RATING_STYLE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26785a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle$RATING_STYLE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RATING_STYLE_INVALID extends RatingStyle {

            @NotNull
            public static final RATING_STYLE_INVALID INSTANCE = new RATING_STYLE_INVALID();

            private RATING_STYLE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RATING_STYLE_INVALID);
            }

            public final int hashCode() {
                return 1518096463;
            }

            public final String toString() {
                return "RATING_STYLE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle$RATING_STYLE_V2;", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RATING_STYLE_V2 extends RatingStyle {

            @NotNull
            public static final RATING_STYLE_V2 INSTANCE = new RATING_STYLE_V2();

            private RATING_STYLE_V2() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RATING_STYLE_V2);
            }

            public final int hashCode() {
                return 1997770020;
            }

            public final String toString() {
                return "RATING_STYLE_V2";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Rating$RatingStyle;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends RatingStyle {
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

            @Override // com.swiggy.gandalf.widgets.v2.Rating.RatingStyle, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26640a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private RatingStyle(int i2) {
            this.f26785a = i2;
        }

        @NotNull
        public static final RatingStyle fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : RATING_STYLE_V2.INSTANCE;
            }
            return RATING_STYLE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26640a() {
            return this.f26785a;
        }

        public /* synthetic */ RatingStyle(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Rating() {
        this(null, null, 0, null, null, null, null, 127, null);
    }

    public Rating(@NotNull String str, @NotNull String str2, int i2, @NotNull String str3, @NotNull String str4, @NotNull RatingStyle ratingStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.value_ = str;
        this.description = str2;
        this.count = i2;
        this.count_description = str3;
        this.icon = str4;
        this.style = ratingStyle;
    }
}
