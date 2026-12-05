package com.swiggy.presentation.dinersone.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "name", FirebaseAnalytics.Param.LOCATION, "Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Distance;", FeeDetail.FEE_TYPE_LONG_DISTANCE, "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "location_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Background;Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Distance;Lcom/swiggy/presentation/dinersone/v1/LocationInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getName", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getLocation", "getLocation$annotations", "()V", "Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Background;", "getBackground", "()Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Background;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Distance;", "getDistance", "()Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Distance;", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "getLocation_info", "()Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "Distance", "Background", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantInfo extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantInfo> ADAPTER = new y2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.RestaurantInfo$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Background background;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.RestaurantInfo$Distance#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Distance distance;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo location;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LocationInfo#ADAPTER", jsonName = "locationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final LocationInfo location_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo name;

    public /* synthetic */ RestaurantInfo(TextInfo textInfo, TextInfo textInfo2, Background background, Distance distance, LocationInfo locationInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : background, (i2 & 8) != 0 ? null : distance, (i2 & 16) != 0 ? null : locationInfo, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getLocation$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantInfo)) {
            return false;
        }
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        return Intrinsics.e(unknownFields(), restaurantInfo.unknownFields()) && Intrinsics.e(this.name, restaurantInfo.name) && Intrinsics.e(this.location, restaurantInfo.location) && Intrinsics.e(this.background, restaurantInfo.background) && Intrinsics.e(this.distance, restaurantInfo.distance) && Intrinsics.e(this.location_info, restaurantInfo.location_info);
    }

    public final Background getBackground() {
        return this.background;
    }

    public final Distance getDistance() {
        return this.distance;
    }

    public final TextInfo getLocation() {
        return this.location;
    }

    public final LocationInfo getLocation_info() {
        return this.location_info;
    }

    public final TextInfo getName() {
        return this.name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.name;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.location;
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Background background = this.background;
        int iHashCode4 = (iHashCode3 + (background != null ? background.hashCode() : 0)) * 37;
        Distance distance = this.distance;
        int iHashCode5 = (iHashCode4 + (distance != null ? distance.hashCode() : 0)) * 37;
        LocationInfo locationInfo = this.location_info;
        int iHashCode6 = iHashCode5 + (locationInfo != null ? locationInfo.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.name;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("name=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.location;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("location=", textInfo2, arrayList);
        }
        Background background = this.background;
        if (background != null) {
            arrayList.add("background=" + background);
        }
        Distance distance = this.distance;
        if (distance != null) {
            arrayList.add("distance=" + distance);
        }
        LocationInfo locationInfo = this.location_info;
        if (locationInfo != null) {
            arrayList.add("location_info=" + locationInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "RestaurantInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Distance;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Distance extends Message {

        @NotNull
        public static final ProtoAdapter<Distance> ADAPTER = new z2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Distance.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantInfo.Distance", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo text;

        public /* synthetic */ Distance(TextInfo textInfo, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Distance a(Distance distance, TextInfo textInfo, ByteString byteString) {
            String str = distance.icon;
            distance.getClass();
            return new Distance(textInfo, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Distance)) {
                return false;
            }
            Distance distance = (Distance) obj;
            return Intrinsics.e(unknownFields(), distance.unknownFields()) && Intrinsics.e(this.text, distance.text) && Intrinsics.e(this.icon, distance.icon);
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.text;
            int iHashCode2 = this.icon.hashCode() + ((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Distance{", "}", null, 56);
        }

        public Distance() {
            this(null, null, null, 7, null);
        }

        public Distance(TextInfo textInfo, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = textInfo;
            this.icon = str;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Background;", "Lcom/squareup/wire/Message;", "", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "color", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage", "()Ljava/lang/String;", "getColor", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Background extends Message {

        @NotNull
        public static final ProtoAdapter<Background> ADAPTER = new x2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Background.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantInfo.Background", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Dimension height;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image;

        public /* synthetic */ Background(String str, String str2, Dimension dimension, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : dimension, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Background a(Background background, Dimension dimension, ByteString byteString) {
            String str = background.image;
            String str2 = background.color;
            background.getClass();
            return new Background(str, str2, dimension, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Background)) {
                return false;
            }
            Background background = (Background) obj;
            return Intrinsics.e(unknownFields(), background.unknownFields()) && Intrinsics.e(this.image, background.image) && Intrinsics.e(this.color, background.color) && Intrinsics.e(this.height, background.height);
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        public final Dimension getHeight() {
            return this.height;
        }

        @NotNull
        public final String getImage() {
            return this.image;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image), 37, this.color);
            Dimension dimension = this.height;
            int iHashCode = iB + (dimension != null ? dimension.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
            Dimension dimension = this.height;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Background{", "}", null, 56);
        }

        public Background() {
            this(null, null, null, null, 15, null);
        }

        public Background(@NotNull String str, @NotNull String str2, Dimension dimension, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image = str;
            this.color = str2;
            this.height = dimension;
        }
    }

    public RestaurantInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public RestaurantInfo(TextInfo textInfo, TextInfo textInfo2, Background background, Distance distance, LocationInfo locationInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = textInfo;
        this.location = textInfo2;
        this.background = background;
        this.distance = distance;
        this.location_info = locationInfo;
    }
}
