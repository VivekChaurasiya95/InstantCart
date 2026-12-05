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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContentBox;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "tertiary_text", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "border_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "getTertiary_text", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContentBox extends Message {

    @NotNull
    public static final ProtoAdapter<ContentBox> ADAPTER = new f4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContentBox.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContentBox", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$WidgetBorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Layout.WidgetBorderStyle border_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Layout.ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "tertiaryText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo tertiary_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo text;

    public /* synthetic */ ContentBox(TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, Layout.ContainerStyle containerStyle, Layout.WidgetBorderStyle widgetBorderStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : textInfo3, (i2 & 8) != 0 ? null : containerStyle, (i2 & 16) != 0 ? null : widgetBorderStyle, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentBox)) {
            return false;
        }
        ContentBox contentBox = (ContentBox) obj;
        return Intrinsics.e(unknownFields(), contentBox.unknownFields()) && Intrinsics.e(this.text, contentBox.text) && Intrinsics.e(this.subtext, contentBox.subtext) && Intrinsics.e(this.tertiary_text, contentBox.tertiary_text) && Intrinsics.e(this.container_style, contentBox.container_style) && Intrinsics.e(this.border_style, contentBox.border_style);
    }

    public final Layout.WidgetBorderStyle getBorder_style() {
        return this.border_style;
    }

    public final Layout.ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
    }

    public final TextInfo getTertiary_text() {
        return this.tertiary_text;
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
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtext;
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        TextInfo textInfo3 = this.tertiary_text;
        int iHashCode4 = (iHashCode3 + (textInfo3 != null ? textInfo3.hashCode() : 0)) * 37;
        Layout.ContainerStyle containerStyle = this.container_style;
        int iHashCode5 = (iHashCode4 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        Layout.WidgetBorderStyle widgetBorderStyle = this.border_style;
        int iHashCode6 = iHashCode5 + (widgetBorderStyle != null ? widgetBorderStyle.hashCode() : 0);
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
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            h.z("text=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtext;
        if (textInfo2 != null) {
            h.z("subtext=", textInfo2, arrayList);
        }
        TextInfo textInfo3 = this.tertiary_text;
        if (textInfo3 != null) {
            h.z("tertiary_text=", textInfo3, arrayList);
        }
        Layout.ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            arrayList.add("container_style=" + containerStyle);
        }
        Layout.WidgetBorderStyle widgetBorderStyle = this.border_style;
        if (widgetBorderStyle != null) {
            arrayList.add("border_style=" + widgetBorderStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "ContentBox{", "}", null, 56);
    }

    public ContentBox() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ContentBox(TextInfo textInfo, TextInfo textInfo2, TextInfo textInfo3, Layout.ContainerStyle containerStyle, Layout.WidgetBorderStyle widgetBorderStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textInfo;
        this.subtext = textInfo2;
        this.tertiary_text = textInfo3;
        this.container_style = containerStyle;
        this.border_style = widgetBorderStyle;
    }
}
