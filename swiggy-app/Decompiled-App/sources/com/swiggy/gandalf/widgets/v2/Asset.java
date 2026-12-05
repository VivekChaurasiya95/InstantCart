package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$BS\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset;", "Lcom/squareup/wire/Message;", "", "", "asset_id", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/Asset$AssetStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Asset$Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IILcom/swiggy/gandalf/widgets/v2/Asset$AssetStyle;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Asset$Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getAsset_id", "()Ljava/lang/String;", "I", "getWidth", "()I", "getHeight", "Lcom/swiggy/gandalf/widgets/v2/Asset$AssetStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Asset$AssetStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Asset$Cta;", "AssetStyle", "Position", "Cta", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Asset extends Message {

    @NotNull
    public static final ProtoAdapter<Asset> ADAPTER = new a0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Asset.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Asset", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/asset.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String asset_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Asset$Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int height;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Asset$AssetStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final AssetStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int width;

    public /* synthetic */ Asset(String str, int i2, int i3, AssetStyle assetStyle, Analytics analytics, Cta cta, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : assetStyle, (i4 & 16) != 0 ? null : analytics, (i4 & 32) != 0 ? null : cta, (i4 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static Asset a(Asset asset, AssetStyle assetStyle, Analytics analytics, Cta cta, ByteString byteString) {
        String str = asset.asset_id;
        int i2 = asset.width;
        int i3 = asset.height;
        asset.getClass();
        return new Asset(str, i2, i3, assetStyle, analytics, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Asset)) {
            return false;
        }
        Asset asset = (Asset) obj;
        return Intrinsics.e(unknownFields(), asset.unknownFields()) && Intrinsics.e(this.asset_id, asset.asset_id) && this.width == asset.width && this.height == asset.height && Intrinsics.e(this.style, asset.style) && Intrinsics.e(this.analytics, asset.analytics) && Intrinsics.e(this.cta, asset.cta);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getAsset_id() {
        return this.asset_id;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final int getHeight() {
        return this.height;
    }

    public final AssetStyle getStyle() {
        return this.style;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.height, androidx.camera.camera2.internal.l.b(this.width, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.asset_id), 37), 37);
        AssetStyle assetStyle = this.style;
        int iHashCode = (iB + (assetStyle != null ? assetStyle.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = (iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode3 = iHashCode2 + (cta != null ? cta.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        com.appsflyer.internal.k.q(this.height, "height=", arrayList);
        AssetStyle assetStyle = this.style;
        if (assetStyle != null) {
            arrayList.add("style=" + assetStyle);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            arrayList.add("cta=" + cta);
        }
        return CollectionsKt.b0(arrayList, ", ", "Asset{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "POSITION_INVALID", "POSITION_TOP", "POSITION_BOTTOM", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position$POSITION_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position$POSITION_TOP;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Position implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Position> ADAPTER = new c0(kotlin.jvm.internal.q.a(Position.class), Syntax.PROTO_3, POSITION_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26683a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset$Position$POSITION_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_BOTTOM extends Position {

            @NotNull
            public static final POSITION_BOTTOM INSTANCE = new POSITION_BOTTOM();

            private POSITION_BOTTOM() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_BOTTOM);
            }

            public final int hashCode() {
                return -107364451;
            }

            public final String toString() {
                return "POSITION_BOTTOM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_INVALID extends Position {

            @NotNull
            public static final POSITION_INVALID INSTANCE = new POSITION_INVALID();

            private POSITION_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_INVALID);
            }

            public final int hashCode() {
                return -1438090587;
            }

            public final String toString() {
                return "POSITION_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset$Position$POSITION_TOP;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_TOP extends Position {

            @NotNull
            public static final POSITION_TOP INSTANCE = new POSITION_TOP();

            private POSITION_TOP() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_TOP);
            }

            public final int hashCode() {
                return 1800984835;
            }

            public final String toString() {
                return "POSITION_TOP";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset$Position$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Position {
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

            @Override // com.swiggy.gandalf.widgets.v2.Asset.Position, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27132a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Position(int i2) {
            this.f26683a = i2;
        }

        @NotNull
        public static final Position fromValue(int i2) {
            if (i2 == 0) {
                return POSITION_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : POSITION_BOTTOM.INSTANCE;
            }
            return POSITION_TOP.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27132a() {
            return this.f26683a;
        }

        public /* synthetic */ Position(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset$AssetStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "position", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "margin", "Lcom/swiggy/gandalf/widgets/v2/BorderStyleV2;", "border_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Asset$Position;Lcom/swiggy/gandalf/widgets/v2/Margin;Lcom/swiggy/gandalf/widgets/v2/BorderStyleV2;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Asset$Position;", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Margin;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyleV2;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyleV2;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AssetStyle extends Message {

        @NotNull
        public static final ProtoAdapter<AssetStyle> ADAPTER = new z(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AssetStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Asset.AssetStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/asset.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyleV2#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final BorderStyleV2 border_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Margin#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Margin margin;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Asset$Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final Position position;

        public /* synthetic */ AssetStyle(Position position, Margin margin, BorderStyleV2 borderStyleV2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 2) != 0 ? null : margin, (i2 & 4) != 0 ? null : borderStyleV2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static AssetStyle a(AssetStyle assetStyle, Margin margin, BorderStyleV2 borderStyleV2, ByteString byteString) {
            Position position = assetStyle.position;
            assetStyle.getClass();
            return new AssetStyle(position, margin, borderStyleV2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AssetStyle)) {
                return false;
            }
            AssetStyle assetStyle = (AssetStyle) obj;
            return Intrinsics.e(unknownFields(), assetStyle.unknownFields()) && Intrinsics.e(this.position, assetStyle.position) && Intrinsics.e(this.margin, assetStyle.margin) && Intrinsics.e(this.border_style, assetStyle.border_style);
        }

        public final BorderStyleV2 getBorder_style() {
            return this.border_style;
        }

        public final Margin getMargin() {
            return this.margin;
        }

        @NotNull
        public final Position getPosition() {
            return this.position;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.position.hashCode() + (unknownFields().hashCode() * 37)) * 37;
            Margin margin = this.margin;
            int iHashCode2 = (iHashCode + (margin != null ? margin.hashCode() : 0)) * 37;
            BorderStyleV2 borderStyleV2 = this.border_style;
            int iHashCode3 = iHashCode2 + (borderStyleV2 != null ? borderStyleV2.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("position=" + this.position);
            Margin margin = this.margin;
            if (margin != null) {
                arrayList.add("margin=" + margin);
            }
            BorderStyleV2 borderStyleV2 = this.border_style;
            if (borderStyleV2 != null) {
                arrayList.add("border_style=" + borderStyleV2);
            }
            return CollectionsKt.b0(arrayList, ", ", "AssetStyle{", "}", null, 56);
        }

        public AssetStyle() {
            this(null, null, null, null, 15, null);
        }

        public AssetStyle(@NotNull Position position, Margin margin, BorderStyleV2 borderStyleV2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.position = position;
            this.margin = margin;
            this.border_style = borderStyleV2;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Asset$Cta;", "Lcom/squareup/wire/Message;", "", "", "link", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "type", "subtext", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLink", "()Ljava/lang/String;", "getText", "getType", "getSubtext", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Cta extends Message {

        @NotNull
        public static final ProtoAdapter<Cta> ADAPTER = new b0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Cta.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Asset.Cta", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/asset.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String link;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String subtext;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String type;

        public /* synthetic */ Cta(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Cta a(Cta cta, ByteString byteString) {
            String str = cta.link;
            String str2 = cta.text;
            String str3 = cta.type;
            String str4 = cta.subtext;
            cta.getClass();
            return new Cta(str, str2, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Cta)) {
                return false;
            }
            Cta cta = (Cta) obj;
            return Intrinsics.e(unknownFields(), cta.unknownFields()) && Intrinsics.e(this.link, cta.link) && Intrinsics.e(this.text, cta.text) && Intrinsics.e(this.type, cta.type) && Intrinsics.e(this.subtext, cta.subtext);
        }

        @NotNull
        public final String getLink() {
            return this.link;
        }

        @NotNull
        public final String getSubtext() {
            return this.subtext;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.subtext.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.link), 37, this.text), 37, this.type);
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
            com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
            com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Cta{", "}", null, 56);
        }

        public Cta() {
            this(null, null, null, null, null, 31, null);
        }

        public Cta(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.link = str;
            this.text = str2;
            this.type = str3;
            this.subtext = str4;
        }
    }

    public Asset() {
        this(null, 0, 0, null, null, null, null, 127, null);
    }

    public Asset(@NotNull String str, int i2, int i3, AssetStyle assetStyle, Analytics analytics, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.asset_id = str;
        this.width = i2;
        this.height = i3;
        this.style = assetStyle;
        this.analytics = analytics;
        this.cta = cta;
    }
}
