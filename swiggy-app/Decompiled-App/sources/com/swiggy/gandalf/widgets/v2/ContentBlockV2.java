package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "Lcom/swiggy/gandalf/widgets/v2/Media;", "icon", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "text_container", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/Position;", "position", "subtext_icon", "", "text_icon_separator", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "tooltip", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Media;Lcom/swiggy/gandalf/widgets/v2/TextContainer;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/Position;Lcom/swiggy/gandalf/widgets/v2/Media;ZLcom/swiggy/gandalf/widgets/v2/TooltipV2;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "Lcom/swiggy/gandalf/widgets/v2/Media;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/Media;", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "getText_container", "()Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "getSubtext_icon", "Z", "getText_icon_separator", "()Z", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "getTooltip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContentBlockV2 extends Message {

    @NotNull
    public static final ProtoAdapter<ContentBlockV2> ADAPTER = new e4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContentBlockV2.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContentBlockV2", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/content_block_v2.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Media icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final Position position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", jsonName = "subtextIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Media subtext_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextContainer#ADAPTER", jsonName = "textContainer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextContainer text_container;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "textIconSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean text_icon_separator;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipV2#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final TooltipV2 tooltip;

    public /* synthetic */ ContentBlockV2(TextInfo textInfo, TextInfo textInfo2, Media media, TextContainer textContainer, ContainerStyle containerStyle, Position position, Media media2, boolean z, TooltipV2 tooltipV2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : media, (i2 & 8) != 0 ? null : textContainer, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 64) != 0 ? null : media2, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? null : tooltipV2, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static ContentBlockV2 a(ContentBlockV2 contentBlockV2, TextInfo textInfo, TextInfo textInfo2, Media media, TextContainer textContainer, ContainerStyle containerStyle, Media media2, TooltipV2 tooltipV2, ByteString byteString) {
        Position position = contentBlockV2.position;
        boolean z = contentBlockV2.text_icon_separator;
        contentBlockV2.getClass();
        return new ContentBlockV2(textInfo, textInfo2, media, textContainer, containerStyle, position, media2, z, tooltipV2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentBlockV2)) {
            return false;
        }
        ContentBlockV2 contentBlockV2 = (ContentBlockV2) obj;
        return Intrinsics.e(unknownFields(), contentBlockV2.unknownFields()) && Intrinsics.e(this.text, contentBlockV2.text) && Intrinsics.e(this.subtext, contentBlockV2.subtext) && Intrinsics.e(this.icon, contentBlockV2.icon) && Intrinsics.e(this.text_container, contentBlockV2.text_container) && Intrinsics.e(this.container_style, contentBlockV2.container_style) && Intrinsics.e(this.position, contentBlockV2.position) && Intrinsics.e(this.subtext_icon, contentBlockV2.subtext_icon) && this.text_icon_separator == contentBlockV2.text_icon_separator && Intrinsics.e(this.tooltip, contentBlockV2.tooltip);
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final Media getIcon() {
        return this.icon;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
    }

    public final Media getSubtext_icon() {
        return this.subtext_icon;
    }

    public final TextInfo getText() {
        return this.text;
    }

    public final TextContainer getText_container() {
        return this.text_container;
    }

    public final boolean getText_icon_separator() {
        return this.text_icon_separator;
    }

    public final TooltipV2 getTooltip() {
        return this.tooltip;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.text;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtext;
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Media media = this.icon;
        int iHashCode4 = (iHashCode3 + (media != null ? media.hashCode() : 0)) * 37;
        TextContainer textContainer = this.text_container;
        int iHashCode5 = (iHashCode4 + (textContainer != null ? textContainer.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode6 = (this.position.hashCode() + ((iHashCode5 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37)) * 37;
        Media media2 = this.subtext_icon;
        int iC = defpackage.w.c((iHashCode6 + (media2 != null ? media2.hashCode() : 0)) * 37, 37, this.text_icon_separator);
        TooltipV2 tooltipV2 = this.tooltip;
        int iHashCode7 = iC + (tooltipV2 != null ? tooltipV2.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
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
            h.z("text=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtext;
        if (textInfo2 != null) {
            h.z("subtext=", textInfo2, arrayList);
        }
        Media media = this.icon;
        if (media != null) {
            arrayList.add("icon=" + media);
        }
        TextContainer textContainer = this.text_container;
        if (textContainer != null) {
            arrayList.add("text_container=" + textContainer);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        arrayList.add("position=" + this.position);
        Media media2 = this.subtext_icon;
        if (media2 != null) {
            arrayList.add("subtext_icon=" + media2);
        }
        com.appsflyer.internal.k.y("text_icon_separator=", arrayList, this.text_icon_separator);
        TooltipV2 tooltipV2 = this.tooltip;
        if (tooltipV2 != null) {
            arrayList.add("tooltip=" + tooltipV2);
        }
        return CollectionsKt.b0(arrayList, ", ", "ContentBlockV2{", "}", null, 56);
    }

    public ContentBlockV2() {
        this(null, null, null, null, null, null, null, false, null, null, 1023, null);
    }

    public ContentBlockV2(TextInfo textInfo, TextInfo textInfo2, Media media, TextContainer textContainer, ContainerStyle containerStyle, @NotNull Position position, Media media2, boolean z, TooltipV2 tooltipV2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textInfo;
        this.subtext = textInfo2;
        this.icon = media;
        this.text_container = textContainer;
        this.container_style = containerStyle;
        this.position = position;
        this.subtext_icon = media2;
        this.text_icon_separator = z;
        this.tooltip = tooltipV2;
    }
}
