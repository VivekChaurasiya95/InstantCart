package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\b\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001eB7\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", "getWidget_type", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "ImageCardInfo", "TextDecoration", "TextStyle", "ItemStyle", "Accessibility", "SlaDetails", "WidgetType", "OverlayIcon", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageInfoLayoutCard extends Message {

    @NotNull
    public static final ProtoAdapter<ImageInfoLayoutCard> ADAPTER = new xa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageInfoLayoutCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageInfoLayoutCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ImageCardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<ImageCardInfo> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 3)
    private final ItemStyle style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
    @NotNull
    private final WidgetType widget_type;

    public ImageInfoLayoutCard(List list, ItemStyle itemStyle, WidgetType widgetType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ImageInfoLayoutCard a(ImageInfoLayoutCard imageInfoLayoutCard, List list, ItemStyle itemStyle, ByteString byteString) {
        WidgetType widgetType = imageInfoLayoutCard.widget_type;
        imageInfoLayoutCard.getClass();
        return new ImageInfoLayoutCard(list, itemStyle, widgetType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageInfoLayoutCard)) {
            return false;
        }
        ImageInfoLayoutCard imageInfoLayoutCard = (ImageInfoLayoutCard) obj;
        return Intrinsics.e(unknownFields(), imageInfoLayoutCard.unknownFields()) && Intrinsics.e(this.info, imageInfoLayoutCard.info) && Intrinsics.e(this.style, imageInfoLayoutCard.style) && Intrinsics.e(this.widget_type, imageInfoLayoutCard.widget_type);
    }

    @NotNull
    public final List<ImageCardInfo> getInfo() {
        return this.info;
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        ItemStyle itemStyle = this.style;
        int iHashCode = this.widget_type.hashCode() + ((iD + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37);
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
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        arrayList.add("widget_type=" + this.widget_type);
        return CollectionsKt.b0(arrayList, ", ", "ImageInfoLayoutCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "position", "", "image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Margin;", "margin", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/Margin;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Margin;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Position", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OverlayIcon extends Message {

        @NotNull
        public static final ProtoAdapter<OverlayIcon> ADAPTER = new ab(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OverlayIcon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.OverlayIcon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta action;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final BorderStyle border_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Margin#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Margin margin;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$OverlayIcon$Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final Position position;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final ItemStyle style;

        public /* synthetic */ OverlayIcon(Position position, String str, Cta cta, ItemStyle itemStyle, Margin margin, BorderStyle borderStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : itemStyle, (i2 & 16) != 0 ? null : margin, (i2 & 32) != 0 ? null : borderStyle, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static OverlayIcon a(OverlayIcon overlayIcon, Cta cta, ItemStyle itemStyle, Margin margin, BorderStyle borderStyle, ByteString byteString) {
            Position position = overlayIcon.position;
            String str = overlayIcon.image_id;
            overlayIcon.getClass();
            return new OverlayIcon(position, str, cta, itemStyle, margin, borderStyle, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OverlayIcon)) {
                return false;
            }
            OverlayIcon overlayIcon = (OverlayIcon) obj;
            return Intrinsics.e(unknownFields(), overlayIcon.unknownFields()) && Intrinsics.e(this.position, overlayIcon.position) && Intrinsics.e(this.image_id, overlayIcon.image_id) && Intrinsics.e(this.action, overlayIcon.action) && Intrinsics.e(this.style, overlayIcon.style) && Intrinsics.e(this.margin, overlayIcon.margin) && Intrinsics.e(this.border_style, overlayIcon.border_style);
        }

        public final Cta getAction() {
            return this.action;
        }

        public final BorderStyle getBorder_style() {
            return this.border_style;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final Margin getMargin() {
            return this.margin;
        }

        @NotNull
        public final Position getPosition() {
            return this.position;
        }

        public final ItemStyle getStyle() {
            return this.style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b((this.position.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.image_id);
            Cta cta = this.action;
            int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
            ItemStyle itemStyle = this.style;
            int iHashCode2 = (iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
            Margin margin = this.margin;
            int iHashCode3 = (iHashCode2 + (margin != null ? margin.hashCode() : 0)) * 37;
            BorderStyle borderStyle = this.border_style;
            int iHashCode4 = iHashCode3 + (borderStyle != null ? borderStyle.hashCode() : 0);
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
            arrayList.add("position=" + this.position);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            ItemStyle itemStyle = this.style;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
            }
            Margin margin = this.margin;
            if (margin != null) {
                arrayList.add("margin=" + margin);
            }
            BorderStyle borderStyle = this.border_style;
            if (borderStyle != null) {
                arrayList.add("border_style=" + borderStyle);
            }
            return CollectionsKt.b0(arrayList, ", ", "OverlayIcon{", "}", null, 56);
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "POSITION_INVALID", "POSITION_TOP_LEFT", "POSITION_TOP_RIGHT", "POSITION_BOTTOM_LEFT", "POSITION_BOTTOM_RIGHT", "POSITION_TOP_CENTER", "POSITION_BOTTOM_CENTER", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_BOTTOM_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_TOP_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class Position implements WireEnum {

            @NotNull
            public static final ProtoAdapter<Position> ADAPTER = new bb(kotlin.jvm.internal.q.a(Position.class), Syntax.PROTO_3, POSITION_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26743a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_BOTTOM_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSITION_BOTTOM_CENTER extends Position {

                @NotNull
                public static final POSITION_BOTTOM_CENTER INSTANCE = new POSITION_BOTTOM_CENTER();

                private POSITION_BOTTOM_CENTER() {
                    super(6, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSITION_BOTTOM_CENTER);
                }

                public final int hashCode() {
                    return 94008389;
                }

                public final String toString() {
                    return "POSITION_BOTTOM_CENTER";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSITION_BOTTOM_LEFT extends Position {

                @NotNull
                public static final POSITION_BOTTOM_LEFT INSTANCE = new POSITION_BOTTOM_LEFT();

                private POSITION_BOTTOM_LEFT() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSITION_BOTTOM_LEFT);
                }

                public final int hashCode() {
                    return 1072990199;
                }

                public final String toString() {
                    return "POSITION_BOTTOM_LEFT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSITION_BOTTOM_RIGHT extends Position {

                @NotNull
                public static final POSITION_BOTTOM_RIGHT INSTANCE = new POSITION_BOTTOM_RIGHT();

                private POSITION_BOTTOM_RIGHT() {
                    super(4, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSITION_BOTTOM_RIGHT);
                }

                public final int hashCode() {
                    return -1091381236;
                }

                public final String toString() {
                    return "POSITION_BOTTOM_RIGHT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                    return 2060496435;
                }

                public final String toString() {
                    return "POSITION_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_TOP_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSITION_TOP_CENTER extends Position {

                @NotNull
                public static final POSITION_TOP_CENTER INSTANCE = new POSITION_TOP_CENTER();

                private POSITION_TOP_CENTER() {
                    super(5, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSITION_TOP_CENTER);
                }

                public final int hashCode() {
                    return -370031421;
                }

                public final String toString() {
                    return "POSITION_TOP_CENTER";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSITION_TOP_LEFT extends Position {

                @NotNull
                public static final POSITION_TOP_LEFT INSTANCE = new POSITION_TOP_LEFT();

                private POSITION_TOP_LEFT() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSITION_TOP_LEFT);
                }

                public final int hashCode() {
                    return -2109612043;
                }

                public final String toString() {
                    return "POSITION_TOP_LEFT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class POSITION_TOP_RIGHT extends Position {

                @NotNull
                public static final POSITION_TOP_RIGHT INSTANCE = new POSITION_TOP_RIGHT();

                private POSITION_TOP_RIGHT() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof POSITION_TOP_RIGHT);
                }

                public final int hashCode() {
                    return -967802930;
                }

                public final String toString() {
                    return "POSITION_TOP_RIGHT";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon$Position;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

                @Override // com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.OverlayIcon.Position, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26789a() {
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
                this.f26743a = i2;
            }

            @NotNull
            public static final Position fromValue(int i2) {
                switch (i2) {
                    case 0:
                        return POSITION_INVALID.INSTANCE;
                    case 1:
                        return POSITION_TOP_LEFT.INSTANCE;
                    case 2:
                        return POSITION_TOP_RIGHT.INSTANCE;
                    case 3:
                        return POSITION_BOTTOM_LEFT.INSTANCE;
                    case 4:
                        return POSITION_BOTTOM_RIGHT.INSTANCE;
                    case 5:
                        return POSITION_TOP_CENTER.INSTANCE;
                    case 6:
                        return POSITION_BOTTOM_CENTER.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26789a() {
                return this.f26743a;
            }

            public /* synthetic */ Position(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public OverlayIcon() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public OverlayIcon(@NotNull Position position, @NotNull String str, Cta cta, ItemStyle itemStyle, Margin margin, BorderStyle borderStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.position = position;
            this.image_id = str;
            this.action = cta;
            this.style = itemStyle;
            this.margin = margin;
            this.border_style = borderStyle;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "block_position", "", "background_colour", "text_colour", "text_string", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "getBlock_position", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "Ljava/lang/String;", "getBackground_colour", "()Ljava/lang/String;", "getText_colour", "getText_string", "BlockPosition", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SlaDetails extends Message {

        @NotNull
        public static final ProtoAdapter<SlaDetails> ADAPTER = new db(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlaDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.SlaDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String background_colour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$SlaDetails$BlockPosition#ADAPTER", jsonName = "blockPosition", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final BlockPosition block_position;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text_string;

        public /* synthetic */ SlaDetails(BlockPosition blockPosition, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? BlockPosition.BLOCK_POSITION_INVALID.INSTANCE : blockPosition, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static SlaDetails a(SlaDetails slaDetails, ByteString byteString) {
            BlockPosition blockPosition = slaDetails.block_position;
            String str = slaDetails.background_colour;
            String str2 = slaDetails.text_colour;
            String str3 = slaDetails.text_string;
            slaDetails.getClass();
            return new SlaDetails(blockPosition, str, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SlaDetails)) {
                return false;
            }
            SlaDetails slaDetails = (SlaDetails) obj;
            return Intrinsics.e(unknownFields(), slaDetails.unknownFields()) && Intrinsics.e(this.block_position, slaDetails.block_position) && Intrinsics.e(this.background_colour, slaDetails.background_colour) && Intrinsics.e(this.text_colour, slaDetails.text_colour) && Intrinsics.e(this.text_string, slaDetails.text_string);
        }

        @NotNull
        public final String getBackground_colour() {
            return this.background_colour;
        }

        @NotNull
        public final BlockPosition getBlock_position() {
            return this.block_position;
        }

        @NotNull
        public final String getText_colour() {
            return this.text_colour;
        }

        @NotNull
        public final String getText_string() {
            return this.text_string;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.text_string.hashCode() + defpackage.w.b(defpackage.w.b((this.block_position.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.background_colour), 37, this.text_colour);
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
            arrayList.add("block_position=" + this.block_position);
            com.google.android.gms.internal.ads.a.v("background_colour=", Internal.sanitize(this.background_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("text_colour=", Internal.sanitize(this.text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("text_string=", Internal.sanitize(this.text_string), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "SlaDetails{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BLOCK_POSITION_INVALID", "BLOCK_POSITION_BOTTOM_CENTRE", "BLOCK_POSITION_TOP_RIGHT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$BLOCK_POSITION_BOTTOM_CENTRE;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$BLOCK_POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$BLOCK_POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class BlockPosition implements WireEnum {

            @NotNull
            public static final ProtoAdapter<BlockPosition> ADAPTER = new cb(kotlin.jvm.internal.q.a(BlockPosition.class), Syntax.PROTO_3, BLOCK_POSITION_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26744a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$BLOCK_POSITION_BOTTOM_CENTRE;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BLOCK_POSITION_BOTTOM_CENTRE extends BlockPosition {

                @NotNull
                public static final BLOCK_POSITION_BOTTOM_CENTRE INSTANCE = new BLOCK_POSITION_BOTTOM_CENTRE();

                private BLOCK_POSITION_BOTTOM_CENTRE() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BLOCK_POSITION_BOTTOM_CENTRE);
                }

                public final int hashCode() {
                    return -1493838135;
                }

                public final String toString() {
                    return "BLOCK_POSITION_BOTTOM_CENTRE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$BLOCK_POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BLOCK_POSITION_INVALID extends BlockPosition {

                @NotNull
                public static final BLOCK_POSITION_INVALID INSTANCE = new BLOCK_POSITION_INVALID();

                private BLOCK_POSITION_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BLOCK_POSITION_INVALID);
                }

                public final int hashCode() {
                    return -1735383631;
                }

                public final String toString() {
                    return "BLOCK_POSITION_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$BLOCK_POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BLOCK_POSITION_TOP_RIGHT extends BlockPosition {

                @NotNull
                public static final BLOCK_POSITION_TOP_RIGHT INSTANCE = new BLOCK_POSITION_TOP_RIGHT();

                private BLOCK_POSITION_TOP_RIGHT() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BLOCK_POSITION_TOP_RIGHT);
                }

                public final int hashCode() {
                    return 1913655244;
                }

                public final String toString() {
                    return "BLOCK_POSITION_TOP_RIGHT";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails$BlockPosition;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends BlockPosition {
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

                @Override // com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.SlaDetails.BlockPosition, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26789a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private BlockPosition(int i2) {
                this.f26744a = i2;
            }

            @NotNull
            public static final BlockPosition fromValue(int i2) {
                if (i2 == 0) {
                    return BLOCK_POSITION_INVALID.INSTANCE;
                }
                if (i2 != 1) {
                    return i2 != 2 ? new Unrecognized(i2) : BLOCK_POSITION_TOP_RIGHT.INSTANCE;
                }
                return BLOCK_POSITION_BOTTOM_CENTRE.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26789a() {
                return this.f26744a;
            }

            public /* synthetic */ BlockPosition(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public SlaDetails() {
            this(null, null, null, null, null, 31, null);
        }

        public SlaDetails(@NotNull BlockPosition blockPosition, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.block_position = blockPosition;
            this.background_colour = str;
            this.text_colour = str2;
            this.text_string = str3;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TEXT_DECORATION_INVALID", "TEXT_DECORATION_STRIKE_THROUGH", "TEXT_DECORATION_UNDERLINE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$TEXT_DECORATION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$TEXT_DECORATION_STRIKE_THROUGH;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$TEXT_DECORATION_UNDERLINE;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class TextDecoration implements WireEnum {

        @NotNull
        public static final ProtoAdapter<TextDecoration> ADAPTER = new eb(kotlin.jvm.internal.q.a(TextDecoration.class), Syntax.PROTO_3, TEXT_DECORATION_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26745a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$TEXT_DECORATION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TEXT_DECORATION_INVALID extends TextDecoration {

            @NotNull
            public static final TEXT_DECORATION_INVALID INSTANCE = new TEXT_DECORATION_INVALID();

            private TEXT_DECORATION_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TEXT_DECORATION_INVALID);
            }

            public final int hashCode() {
                return -2087975305;
            }

            public final String toString() {
                return "TEXT_DECORATION_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$TEXT_DECORATION_STRIKE_THROUGH;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TEXT_DECORATION_STRIKE_THROUGH extends TextDecoration {

            @NotNull
            public static final TEXT_DECORATION_STRIKE_THROUGH INSTANCE = new TEXT_DECORATION_STRIKE_THROUGH();

            private TEXT_DECORATION_STRIKE_THROUGH() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TEXT_DECORATION_STRIKE_THROUGH);
            }

            public final int hashCode() {
                return -1271020936;
            }

            public final String toString() {
                return "TEXT_DECORATION_STRIKE_THROUGH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$TEXT_DECORATION_UNDERLINE;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TEXT_DECORATION_UNDERLINE extends TextDecoration {

            @NotNull
            public static final TEXT_DECORATION_UNDERLINE INSTANCE = new TEXT_DECORATION_UNDERLINE();

            private TEXT_DECORATION_UNDERLINE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TEXT_DECORATION_UNDERLINE);
            }

            public final int hashCode() {
                return 315799372;
            }

            public final String toString() {
                return "TEXT_DECORATION_UNDERLINE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends TextDecoration {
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

            @Override // com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.TextDecoration, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26789a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private TextDecoration(int i2) {
            this.f26745a = i2;
        }

        @NotNull
        public static final TextDecoration fromValue(int i2) {
            if (i2 == 0) {
                return TEXT_DECORATION_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : TEXT_DECORATION_UNDERLINE.INSTANCE;
            }
            return TEXT_DECORATION_STRIKE_THROUGH.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26789a() {
            return this.f26745a;
        }

        public /* synthetic */ TextDecoration(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "WIDGET_TYPE_INVALID", "WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION", "WIDGET_TYPE_IMAGE_WITH_TEXT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$WIDGET_TYPE_IMAGE_WITH_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$WIDGET_TYPE_INVALID;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class WidgetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<WidgetType> ADAPTER = new gb(kotlin.jvm.internal.q.a(WidgetType.class), Syntax.PROTO_3, WIDGET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26746a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends WidgetType {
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

            @Override // com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.WidgetType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26789a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$WIDGET_TYPE_IMAGE_WITH_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_IMAGE_WITH_TEXT extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_IMAGE_WITH_TEXT INSTANCE = new WIDGET_TYPE_IMAGE_WITH_TEXT();

            private WIDGET_TYPE_IMAGE_WITH_TEXT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_IMAGE_WITH_TEXT);
            }

            public final int hashCode() {
                return -1478492458;
            }

            public final String toString() {
                return "WIDGET_TYPE_IMAGE_WITH_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION INSTANCE = new WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION();

            private WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION);
            }

            public final int hashCode() {
                return -218488005;
            }

            public final String toString() {
                return "WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_INVALID extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_INVALID INSTANCE = new WIDGET_TYPE_INVALID();

            private WIDGET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_INVALID);
            }

            public final int hashCode() {
                return 514005419;
            }

            public final String toString() {
                return "WIDGET_TYPE_INVALID";
            }
        }

        private WidgetType(int i2) {
            this.f26746a = i2;
        }

        @NotNull
        public static final WidgetType fromValue(int i2) {
            if (i2 == 0) {
                return WIDGET_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : WIDGET_TYPE_IMAGE_WITH_TEXT.INSTANCE;
            }
            return WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26789a() {
            return this.f26746a;
        }

        public /* synthetic */ WidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bK\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u009f\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0010\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020/0.\u0012\b\b\u0002\u00102\u001a\u000201\u0012\b\b\u0002\u00103\u001a\u00020\u0003\u0012\b\b\u0002\u00104\u001a\u00020\u0003\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\b\b\u0002\u00106\u001a\u00020\u0010\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\b\b\u0002\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\bB\u0010AR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\bF\u0010AR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\b\n\u0010HR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\bL\u0010AR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\bS\u0010AR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010T\u001a\u0004\bU\u0010VR\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010?\u001a\u0004\bW\u0010AR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010\u0018\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010G\u001a\u0004\b\u0018\u0010HR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010[\u001a\u0004\b\\\u0010]R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010?\u001a\u0004\b^\u0010AR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010?\u001a\u0004\bh\u0010AR\u001a\u0010#\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010?\u001a\u0004\bi\u0010AR\u001a\u0010$\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010?\u001a\u0004\bj\u0010AR\u001a\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010?\u001a\u0004\bk\u0010AR\u001a\u0010&\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010?\u001a\u0004\bl\u0010AR\u001a\u0010'\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010?\u001a\u0004\bm\u0010AR\u001a\u0010(\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010?\u001a\u0004\bn\u0010AR\u001a\u0010)\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010P\u001a\u0004\bo\u0010RR\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010p\u001a\u0004\bq\u0010rR\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010s\u001a\u0004\bt\u0010uR\u001a\u00102\u001a\u0002018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010v\u001a\u0004\bw\u0010xR\u001a\u00103\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010?\u001a\u0004\by\u0010AR\u001a\u00104\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010?\u001a\u0004\bz\u0010AR\u001a\u00105\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010?\u001a\u0004\b{\u0010AR\u001a\u00106\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010P\u001a\u0004\b|\u0010RR\u001c\u00108\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010}\u001a\u0004\b~\u0010\u007fR\u001f\u0010:\u001a\u0004\u0018\u0001098\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b:\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R#\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b0\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "entity_type", "", "is_frequency_capping_enabled", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "alt_text", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "", "entity_count", "entity_count_description", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails;", "sla_details", "entity_id", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "is_manual_ads", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "external_marketing", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "description_style", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "theme_type", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "ad_provider_type", "tag", "thumbnail", "background_image", EntityTileTextContainer.TITLE, "sub_title", "title_icon", "aspect_ratio", "auto_scroll_timer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "overlay_icon", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "overlay", "", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_config", "Lcom/swiggy/gandalf/widgets/v2/ScaleType;", "scale_type", "ad_unit_id", "title_color", "sub_title_color", "max_count", "Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "footer_overlay", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;ZLcom/swiggy/gandalf/widgets/v2/ExternalMarketing;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Lcom/swiggy/gandalf/widgets/v2/AdProviderType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ScaleType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/FooterOverlay;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getImage_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getEntity_type", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAlt_text", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "I", "getEntity_count", "()I", "getEntity_count_description", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails;", "getSla_details", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$SlaDetails;", "getEntity_id", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "getExternal_marketing", "()Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "getDescription_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "getAd_provider_type", "()Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "getTag", "getThumbnail", "getBackground_image", "getTitle", "getSub_title", "getTitle_icon", "getAspect_ratio", "getAuto_scroll_timer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "getOverlay_icon", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "getOverlay", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "Lcom/swiggy/gandalf/widgets/v2/ScaleType;", "getScale_type", "()Lcom/swiggy/gandalf/widgets/v2/ScaleType;", "getAd_unit_id", "getTitle_color", "getSub_title_color", "getMax_count", "Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "getFooter_overlay", "()Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Ljava/util/List;", "getGradient_config", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ImageCardInfo extends Message {

        @NotNull
        public static final ProtoAdapter<ImageCardInfo> ADAPTER = new ya(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.ImageCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Accessibility accessibility;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta action;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdProviderType#ADAPTER", jsonName = "adProviderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
        @NotNull
        private final AdProviderType ad_provider_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adUnitId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
        @NotNull
        private final String ad_unit_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String alt_text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
        @NotNull
        private final String aspect_ratio;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoScrollTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
        private final int auto_scroll_timer;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
        @NotNull
        private final String background_image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
        private final BorderStyle border_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
        @NotNull
        private final String description;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$TextStyle#ADAPTER", jsonName = "descriptionStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
        private final TextStyle description_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "entityCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final int entity_count;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityCountDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String entity_count_description;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final String entity_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String entity_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExternalMarketing#ADAPTER", jsonName = "externalMarketing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
        private final ExternalMarketing external_marketing;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FooterOverlay#ADAPTER", jsonName = "footerOverlay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
        private final FooterOverlay footer_overlay;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        private final FrequencyCapping frequency_capping;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientConfig", label = WireField.Label.REPEATED, schemaIndex = 29, tag = 30)
        @NotNull
        private final List<GradientStyle> gradient_config;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFrequencyCappingEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final boolean is_frequency_capping_enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isManualAds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
        private final boolean is_manual_ads;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
        private final int max_count;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoOverlay#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
        private final MediaInfoOverlay overlay;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$OverlayIcon#ADAPTER", jsonName = "overlayIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
        private final OverlayIcon overlay_icon;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScaleType#ADAPTER", jsonName = "scaleType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
        @NotNull
        private final ScaleType scale_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$SlaDetails#ADAPTER", jsonName = "slaDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final SlaDetails sla_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
        @NotNull
        private final String sub_title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
        @NotNull
        private final String sub_title_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
        @NotNull
        private final String tag;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
        @NotNull
        private final ThemeType theme_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
        @NotNull
        private final String thumbnail;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
        @NotNull
        private final String title_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
        @NotNull
        private final String title_icon;

        public ImageCardInfo(String str, String str2, Cta cta, String str3, boolean z, Analytics analytics, String str4, Accessibility accessibility, int i2, String str5, SlaDetails slaDetails, String str6, FrequencyCapping frequencyCapping, boolean z2, ExternalMarketing externalMarketing, String str7, TextStyle textStyle, ThemeType themeType, AdProviderType adProviderType, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i3, OverlayIcon overlayIcon, MediaInfoOverlay mediaInfoOverlay, List list, ScaleType scaleType, String str15, String str16, String str17, int i4, FooterOverlay footerOverlay, BorderStyle borderStyle, ByteString byteString, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? null : cta, (i5 & 8) != 0 ? "" : str3, (i5 & 16) != 0 ? false : z, (i5 & 32) != 0 ? null : analytics, (i5 & 64) != 0 ? "" : str4, (i5 & 128) != 0 ? null : accessibility, (i5 & 256) != 0 ? 0 : i2, (i5 & 512) != 0 ? "" : str5, (i5 & 1024) != 0 ? null : slaDetails, (i5 & Barcode.FORMAT_PDF417) != 0 ? "" : str6, (i5 & 4096) != 0 ? null : frequencyCapping, (i5 & 8192) != 0 ? false : z2, (i5 & 16384) != 0 ? null : externalMarketing, (i5 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str7, (i5 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : textStyle, (i5 & 131072) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i5 & 262144) != 0 ? AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE : adProviderType, (i5 & 524288) != 0 ? "" : str8, (i5 & 1048576) != 0 ? "" : str9, (i5 & 2097152) != 0 ? "" : str10, (i5 & 4194304) != 0 ? "" : str11, (i5 & 8388608) != 0 ? "" : str12, (i5 & 16777216) != 0 ? "" : str13, (i5 & 33554432) != 0 ? "" : str14, (i5 & 67108864) != 0 ? 0 : i3, (i5 & 134217728) != 0 ? null : overlayIcon, (i5 & 268435456) != 0 ? null : mediaInfoOverlay, (i5 & 536870912) != 0 ? EmptyList.f87280a : list, (i5 & 1073741824) != 0 ? ScaleType.SCALE_TYPE_INVALID.INSTANCE : scaleType, (i5 & Integer.MIN_VALUE) != 0 ? "" : str15, (i6 & 1) != 0 ? "" : str16, (i6 & 2) == 0 ? str17 : "", (i6 & 4) != 0 ? 0 : i4, (i6 & 8) != 0 ? null : footerOverlay, (i6 & 16) != 0 ? null : borderStyle, (i6 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static ImageCardInfo a(ImageCardInfo imageCardInfo, Cta cta, Analytics analytics, Accessibility accessibility, SlaDetails slaDetails, FrequencyCapping frequencyCapping, ExternalMarketing externalMarketing, TextStyle textStyle, OverlayIcon overlayIcon, MediaInfoOverlay mediaInfoOverlay, List list, FooterOverlay footerOverlay, BorderStyle borderStyle, ByteString byteString) {
            String str = imageCardInfo.id;
            String str2 = imageCardInfo.image_id;
            String str3 = imageCardInfo.entity_type;
            boolean z = imageCardInfo.is_frequency_capping_enabled;
            String str4 = imageCardInfo.alt_text;
            int i2 = imageCardInfo.entity_count;
            String str5 = imageCardInfo.entity_count_description;
            String str6 = imageCardInfo.entity_id;
            boolean z2 = imageCardInfo.is_manual_ads;
            String str7 = imageCardInfo.description;
            ThemeType themeType = imageCardInfo.theme_type;
            AdProviderType adProviderType = imageCardInfo.ad_provider_type;
            String str8 = imageCardInfo.tag;
            String str9 = imageCardInfo.thumbnail;
            String str10 = imageCardInfo.background_image;
            String str11 = imageCardInfo.title;
            String str12 = imageCardInfo.sub_title;
            String str13 = imageCardInfo.title_icon;
            String str14 = imageCardInfo.aspect_ratio;
            int i3 = imageCardInfo.auto_scroll_timer;
            ScaleType scaleType = imageCardInfo.scale_type;
            String str15 = imageCardInfo.ad_unit_id;
            String str16 = imageCardInfo.title_color;
            String str17 = imageCardInfo.sub_title_color;
            int i4 = imageCardInfo.max_count;
            imageCardInfo.getClass();
            return new ImageCardInfo(str, str2, cta, str3, z, analytics, str4, accessibility, i2, str5, slaDetails, str6, frequencyCapping, z2, externalMarketing, str7, textStyle, themeType, adProviderType, str8, str9, str10, str11, str12, str13, str14, i3, overlayIcon, mediaInfoOverlay, list, scaleType, str15, str16, str17, i4, footerOverlay, borderStyle, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ImageCardInfo)) {
                return false;
            }
            ImageCardInfo imageCardInfo = (ImageCardInfo) obj;
            return Intrinsics.e(unknownFields(), imageCardInfo.unknownFields()) && Intrinsics.e(this.id, imageCardInfo.id) && Intrinsics.e(this.image_id, imageCardInfo.image_id) && Intrinsics.e(this.action, imageCardInfo.action) && Intrinsics.e(this.entity_type, imageCardInfo.entity_type) && this.is_frequency_capping_enabled == imageCardInfo.is_frequency_capping_enabled && Intrinsics.e(this.analytics, imageCardInfo.analytics) && Intrinsics.e(this.alt_text, imageCardInfo.alt_text) && Intrinsics.e(this.accessibility, imageCardInfo.accessibility) && this.entity_count == imageCardInfo.entity_count && Intrinsics.e(this.entity_count_description, imageCardInfo.entity_count_description) && Intrinsics.e(this.sla_details, imageCardInfo.sla_details) && Intrinsics.e(this.entity_id, imageCardInfo.entity_id) && Intrinsics.e(this.frequency_capping, imageCardInfo.frequency_capping) && this.is_manual_ads == imageCardInfo.is_manual_ads && Intrinsics.e(this.external_marketing, imageCardInfo.external_marketing) && Intrinsics.e(this.description, imageCardInfo.description) && Intrinsics.e(this.description_style, imageCardInfo.description_style) && Intrinsics.e(this.theme_type, imageCardInfo.theme_type) && Intrinsics.e(this.ad_provider_type, imageCardInfo.ad_provider_type) && Intrinsics.e(this.tag, imageCardInfo.tag) && Intrinsics.e(this.thumbnail, imageCardInfo.thumbnail) && Intrinsics.e(this.background_image, imageCardInfo.background_image) && Intrinsics.e(this.title, imageCardInfo.title) && Intrinsics.e(this.sub_title, imageCardInfo.sub_title) && Intrinsics.e(this.title_icon, imageCardInfo.title_icon) && Intrinsics.e(this.aspect_ratio, imageCardInfo.aspect_ratio) && this.auto_scroll_timer == imageCardInfo.auto_scroll_timer && Intrinsics.e(this.overlay_icon, imageCardInfo.overlay_icon) && Intrinsics.e(this.overlay, imageCardInfo.overlay) && Intrinsics.e(this.gradient_config, imageCardInfo.gradient_config) && Intrinsics.e(this.scale_type, imageCardInfo.scale_type) && Intrinsics.e(this.ad_unit_id, imageCardInfo.ad_unit_id) && Intrinsics.e(this.title_color, imageCardInfo.title_color) && Intrinsics.e(this.sub_title_color, imageCardInfo.sub_title_color) && this.max_count == imageCardInfo.max_count && Intrinsics.e(this.footer_overlay, imageCardInfo.footer_overlay) && Intrinsics.e(this.border_style, imageCardInfo.border_style);
        }

        public final Accessibility getAccessibility() {
            return this.accessibility;
        }

        public final Cta getAction() {
            return this.action;
        }

        @NotNull
        public final AdProviderType getAd_provider_type() {
            return this.ad_provider_type;
        }

        @NotNull
        public final String getAd_unit_id() {
            return this.ad_unit_id;
        }

        @NotNull
        public final String getAlt_text() {
            return this.alt_text;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final String getAspect_ratio() {
            return this.aspect_ratio;
        }

        public final int getAuto_scroll_timer() {
            return this.auto_scroll_timer;
        }

        @NotNull
        public final String getBackground_image() {
            return this.background_image;
        }

        public final BorderStyle getBorder_style() {
            return this.border_style;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public final TextStyle getDescription_style() {
            return this.description_style;
        }

        public final int getEntity_count() {
            return this.entity_count;
        }

        @NotNull
        public final String getEntity_count_description() {
            return this.entity_count_description;
        }

        @NotNull
        public final String getEntity_id() {
            return this.entity_id;
        }

        @NotNull
        public final String getEntity_type() {
            return this.entity_type;
        }

        public final ExternalMarketing getExternal_marketing() {
            return this.external_marketing;
        }

        public final FooterOverlay getFooter_overlay() {
            return this.footer_overlay;
        }

        public final FrequencyCapping getFrequency_capping() {
            return this.frequency_capping;
        }

        @NotNull
        public final List<GradientStyle> getGradient_config() {
            return this.gradient_config;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final int getMax_count() {
            return this.max_count;
        }

        public final MediaInfoOverlay getOverlay() {
            return this.overlay;
        }

        public final OverlayIcon getOverlay_icon() {
            return this.overlay_icon;
        }

        @NotNull
        public final ScaleType getScale_type() {
            return this.scale_type;
        }

        public final SlaDetails getSla_details() {
            return this.sla_details;
        }

        @NotNull
        public final String getSub_title() {
            return this.sub_title;
        }

        @NotNull
        public final String getSub_title_color() {
            return this.sub_title_color;
        }

        @NotNull
        public final String getTag() {
            return this.tag;
        }

        @NotNull
        public final ThemeType getTheme_type() {
            return this.theme_type;
        }

        @NotNull
        public final String getThumbnail() {
            return this.thumbnail;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitle_color() {
            return this.title_color;
        }

        @NotNull
        public final String getTitle_icon() {
            return this.title_icon;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.image_id);
            Cta cta = this.action;
            int iC = defpackage.w.c(defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.entity_type), 37, this.is_frequency_capping_enabled);
            Analytics analytics = this.analytics;
            int iB2 = defpackage.w.b((iC + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.alt_text);
            Accessibility accessibility = this.accessibility;
            int iB3 = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.entity_count, (iB2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37), 37, this.entity_count_description);
            SlaDetails slaDetails = this.sla_details;
            int iB4 = defpackage.w.b((iB3 + (slaDetails != null ? slaDetails.hashCode() : 0)) * 37, 37, this.entity_id);
            FrequencyCapping frequencyCapping = this.frequency_capping;
            int iC2 = defpackage.w.c((iB4 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.is_manual_ads);
            ExternalMarketing externalMarketing = this.external_marketing;
            int iB5 = defpackage.w.b((iC2 + (externalMarketing != null ? externalMarketing.hashCode() : 0)) * 37, 37, this.description);
            TextStyle textStyle = this.description_style;
            int iB6 = androidx.camera.camera2.internal.l.b(this.auto_scroll_timer, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.ad_provider_type.hashCode() + ((this.theme_type.hashCode() + ((iB5 + (textStyle != null ? textStyle.hashCode() : 0)) * 37)) * 37)) * 37, 37, this.tag), 37, this.thumbnail), 37, this.background_image), 37, this.title), 37, this.sub_title), 37, this.title_icon), 37, this.aspect_ratio), 37);
            OverlayIcon overlayIcon = this.overlay_icon;
            int iHashCode = (iB6 + (overlayIcon != null ? overlayIcon.hashCode() : 0)) * 37;
            MediaInfoOverlay mediaInfoOverlay = this.overlay;
            int iB7 = androidx.camera.camera2.internal.l.b(this.max_count, defpackage.w.b(defpackage.w.b(defpackage.w.b((this.scale_type.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (mediaInfoOverlay != null ? mediaInfoOverlay.hashCode() : 0)) * 37, 37, this.gradient_config)) * 37, 37, this.ad_unit_id), 37, this.title_color), 37, this.sub_title_color), 37);
            FooterOverlay footerOverlay = this.footer_overlay;
            int iHashCode2 = (iB7 + (footerOverlay != null ? footerOverlay.hashCode() : 0)) * 37;
            BorderStyle borderStyle = this.border_style;
            int iHashCode3 = iHashCode2 + (borderStyle != null ? borderStyle.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        /* JADX INFO: renamed from: is_frequency_capping_enabled, reason: from getter */
        public final boolean getIs_frequency_capping_enabled() {
            return this.is_frequency_capping_enabled;
        }

        /* JADX INFO: renamed from: is_manual_ads, reason: from getter */
        public final boolean getIs_manual_ads() {
            return this.is_manual_ads;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
            com.appsflyer.internal.k.y("is_frequency_capping_enabled=", arrayList, this.is_frequency_capping_enabled);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
            Accessibility accessibility = this.accessibility;
            if (accessibility != null) {
                h.y("accessibility=", accessibility, arrayList);
            }
            com.appsflyer.internal.k.q(this.entity_count, "entity_count=", arrayList);
            com.google.android.gms.internal.ads.a.v("entity_count_description=", Internal.sanitize(this.entity_count_description), arrayList);
            SlaDetails slaDetails = this.sla_details;
            if (slaDetails != null) {
                arrayList.add("sla_details=" + slaDetails);
            }
            com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
            FrequencyCapping frequencyCapping = this.frequency_capping;
            if (frequencyCapping != null) {
                com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
            }
            com.appsflyer.internal.k.y("is_manual_ads=", arrayList, this.is_manual_ads);
            ExternalMarketing externalMarketing = this.external_marketing;
            if (externalMarketing != null) {
                arrayList.add("external_marketing=" + externalMarketing);
            }
            com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
            TextStyle textStyle = this.description_style;
            if (textStyle != null) {
                arrayList.add("description_style=" + textStyle);
            }
            arrayList.add("theme_type=" + this.theme_type);
            arrayList.add("ad_provider_type=" + this.ad_provider_type);
            com.google.android.gms.internal.ads.a.v("tag=", Internal.sanitize(this.tag), arrayList);
            com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
            com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
            com.google.android.gms.internal.ads.a.v("title_icon=", Internal.sanitize(this.title_icon), arrayList);
            com.google.android.gms.internal.ads.a.v("aspect_ratio=", Internal.sanitize(this.aspect_ratio), arrayList);
            com.appsflyer.internal.k.q(this.auto_scroll_timer, "auto_scroll_timer=", arrayList);
            OverlayIcon overlayIcon = this.overlay_icon;
            if (overlayIcon != null) {
                arrayList.add("overlay_icon=" + overlayIcon);
            }
            MediaInfoOverlay mediaInfoOverlay = this.overlay;
            if (mediaInfoOverlay != null) {
                arrayList.add("overlay=" + mediaInfoOverlay);
            }
            if (!this.gradient_config.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("gradient_config=", arrayList, this.gradient_config);
            }
            arrayList.add("scale_type=" + this.scale_type);
            com.google.android.gms.internal.ads.a.v("ad_unit_id=", Internal.sanitize(this.ad_unit_id), arrayList);
            com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_title_color=", Internal.sanitize(this.sub_title_color), arrayList);
            com.appsflyer.internal.k.q(this.max_count, "max_count=", arrayList);
            FooterOverlay footerOverlay = this.footer_overlay;
            if (footerOverlay != null) {
                arrayList.add("footer_overlay=" + footerOverlay);
            }
            BorderStyle borderStyle = this.border_style;
            if (borderStyle != null) {
                arrayList.add("border_style=" + borderStyle);
            }
            return CollectionsKt.b0(arrayList, ", ", "ImageCardInfo{", "}", null, 56);
        }

        public ImageCardInfo() {
            this(null, null, null, null, false, null, null, null, 0, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, 0, null, null, null, -1, 63, null);
        }

        public ImageCardInfo(@NotNull String str, @NotNull String str2, Cta cta, @NotNull String str3, boolean z, Analytics analytics, @NotNull String str4, Accessibility accessibility, int i2, @NotNull String str5, SlaDetails slaDetails, @NotNull String str6, FrequencyCapping frequencyCapping, boolean z2, ExternalMarketing externalMarketing, @NotNull String str7, TextStyle textStyle, @NotNull ThemeType themeType, @NotNull AdProviderType adProviderType, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, int i3, OverlayIcon overlayIcon, MediaInfoOverlay mediaInfoOverlay, @NotNull List<GradientStyle> list, @NotNull ScaleType scaleType, @NotNull String str15, @NotNull String str16, @NotNull String str17, int i4, FooterOverlay footerOverlay, BorderStyle borderStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.image_id = str2;
            this.action = cta;
            this.entity_type = str3;
            this.is_frequency_capping_enabled = z;
            this.analytics = analytics;
            this.alt_text = str4;
            this.accessibility = accessibility;
            this.entity_count = i2;
            this.entity_count_description = str5;
            this.sla_details = slaDetails;
            this.entity_id = str6;
            this.frequency_capping = frequencyCapping;
            this.is_manual_ads = z2;
            this.external_marketing = externalMarketing;
            this.description = str7;
            this.description_style = textStyle;
            this.theme_type = themeType;
            this.ad_provider_type = adProviderType;
            this.tag = str8;
            this.thumbnail = str9;
            this.background_image = str10;
            this.title = str11;
            this.sub_title = str12;
            this.title_icon = str13;
            this.aspect_ratio = str14;
            this.auto_scroll_timer = i3;
            this.overlay_icon = overlayIcon;
            this.overlay = mediaInfoOverlay;
            this.scale_type = scaleType;
            this.ad_unit_id = str15;
            this.title_color = str16;
            this.sub_title_color = str17;
            this.max_count = i4;
            this.footer_overlay = footerOverlay;
            this.border_style = borderStyle;
            this.gradient_config = Internal.immutableCopyOf("gradient_config", list);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ItemStyle> ADAPTER = new za(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.ItemStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension width;

        public /* synthetic */ ItemStyle(Dimension dimension, Dimension dimension2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemStyle)) {
                return false;
            }
            ItemStyle itemStyle = (ItemStyle) obj;
            return Intrinsics.e(unknownFields(), itemStyle.unknownFields()) && Intrinsics.e(this.width, itemStyle.width) && Intrinsics.e(this.height, itemStyle.height);
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Dimension dimension = this.width;
            int iHashCode2 = (iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37;
            Dimension dimension2 = this.height;
            int iHashCode3 = iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0);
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
            Dimension dimension = this.width;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
            }
            Dimension dimension2 = this.height;
            if (dimension2 != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ItemStyle{", "}", null, 56);
        }

        public ItemStyle() {
            this(null, null, null, 7, null);
        }

        public ItemStyle(Dimension dimension, Dimension dimension2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = dimension;
            this.height = dimension2;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/squareup/wire/Message;", "", "", "alt_text", "alt_text_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAlt_text", "()Ljava/lang/String;", "getAlt_text_cta", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Accessibility extends Message {

        @NotNull
        public static final ProtoAdapter<Accessibility> ADAPTER = new wa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Accessibility.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.Accessibility", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String alt_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altTextCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String alt_text_cta;

        public /* synthetic */ Accessibility(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Accessibility a(Accessibility accessibility, ByteString byteString) {
            String str = accessibility.alt_text;
            String str2 = accessibility.alt_text_cta;
            accessibility.getClass();
            return new Accessibility(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) obj;
            return Intrinsics.e(unknownFields(), accessibility.unknownFields()) && Intrinsics.e(this.alt_text, accessibility.alt_text) && Intrinsics.e(this.alt_text_cta, accessibility.alt_text_cta);
        }

        @NotNull
        public final String getAlt_text() {
            return this.alt_text;
        }

        @NotNull
        public final String getAlt_text_cta() {
            return this.alt_text_cta;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.alt_text_cta.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.alt_text);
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
            com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
            com.google.android.gms.internal.ads.a.v("alt_text_cta=", Internal.sanitize(this.alt_text_cta), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Accessibility{", "}", null, 56);
        }

        public Accessibility() {
            this(null, null, null, 7, null);
        }

        public Accessibility(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.alt_text = str;
            this.alt_text_cta = str2;
        }
    }

    public ImageInfoLayoutCard(@NotNull List<ImageCardInfo> list, ItemStyle itemStyle, @NotNull WidgetType widgetType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = itemStyle;
        this.widget_type = widgetType;
        this.info = Internal.immutableCopyOf("info", list);
    }

    public ImageInfoLayoutCard() {
        this(null, null, null, null, 15, null);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "Lcom/squareup/wire/Message;", "", "", "text_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font_name", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "decoration", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "getDecoration", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextDecoration;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TextStyle extends Message {

        @NotNull
        public static final ProtoAdapter<TextStyle> ADAPTER = new fb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ImageInfoLayoutCard.TextStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$TextDecoration#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 5)
        @NotNull
        private final TextDecoration decoration;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "fontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final FontName font_name;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
        private final Padding padding;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text_color;

        public /* synthetic */ TextStyle(String str, FontName fontName, Padding padding, TextDecoration textDecoration, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 4) != 0 ? null : padding, (i2 & 8) != 0 ? TextDecoration.TEXT_DECORATION_INVALID.INSTANCE : textDecoration, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static TextStyle a(TextStyle textStyle, Padding padding, ByteString byteString) {
            String str = textStyle.text_color;
            FontName fontName = textStyle.font_name;
            TextDecoration textDecoration = textStyle.decoration;
            textStyle.getClass();
            return new TextStyle(str, fontName, padding, textDecoration, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TextStyle)) {
                return false;
            }
            TextStyle textStyle = (TextStyle) obj;
            return Intrinsics.e(unknownFields(), textStyle.unknownFields()) && Intrinsics.e(this.text_color, textStyle.text_color) && Intrinsics.e(this.font_name, textStyle.font_name) && Intrinsics.e(this.padding, textStyle.padding) && Intrinsics.e(this.decoration, textStyle.decoration);
        }

        @NotNull
        public final TextDecoration getDecoration() {
            return this.decoration;
        }

        @NotNull
        public final FontName getFont_name() {
            return this.font_name;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iA = com.swiggy.assure.v1.x0.a(this.font_name, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text_color), 37);
            Padding padding = this.padding;
            int iHashCode = this.decoration.hashCode() + ((iA + (padding != null ? padding.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.s("font_name=", this.font_name, arrayList);
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            arrayList.add("decoration=" + this.decoration);
            return CollectionsKt.b0(arrayList, ", ", "TextStyle{", "}", null, 56);
        }

        public TextStyle() {
            this(null, null, null, null, null, 31, null);
        }

        public TextStyle(@NotNull String str, @NotNull FontName fontName, Padding padding, @NotNull TextDecoration textDecoration, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text_color = str;
            this.font_name = fontName;
            this.padding = padding;
            this.decoration = textDecoration;
        }
    }
}
