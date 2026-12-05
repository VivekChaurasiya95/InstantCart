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
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"com/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock", "Lcom/squareup/wire/Message;", "Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Icon;", "icon", "subtext", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Icon;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/Icon;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/Icon;", "getSubtext", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextContentWidget$ContentBlock extends Message {

    @NotNull
    public static final ProtoAdapter<TextContentWidget$ContentBlock> ADAPTER = new zo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextContentWidget$ContentBlock.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextContentWidget.ContentBlock", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_chart.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Icon icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo text;

    public /* synthetic */ TextContentWidget$ContentBlock(TextInfo textInfo, Icon icon, TextInfo textInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : icon, (i2 & 4) != 0 ? null : textInfo2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextContentWidget$ContentBlock)) {
            return false;
        }
        TextContentWidget$ContentBlock textContentWidget$ContentBlock = (TextContentWidget$ContentBlock) obj;
        return Intrinsics.e(unknownFields(), textContentWidget$ContentBlock.unknownFields()) && Intrinsics.e(this.text, textContentWidget$ContentBlock.text) && Intrinsics.e(this.icon, textContentWidget$ContentBlock.icon) && Intrinsics.e(this.subtext, textContentWidget$ContentBlock.subtext);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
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
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon != null ? icon.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtext;
        int iHashCode4 = iHashCode3 + (textInfo2 != null ? textInfo2.hashCode() : 0);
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
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            h.z("text=", textInfo, arrayList);
        }
        Icon icon = this.icon;
        if (icon != null) {
            arrayList.add("icon=" + icon);
        }
        TextInfo textInfo2 = this.subtext;
        if (textInfo2 != null) {
            h.z("subtext=", textInfo2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ContentBlock{", "}", null, 56);
    }

    public TextContentWidget$ContentBlock() {
        this(null, null, null, null, 15, null);
    }

    public TextContentWidget$ContentBlock(TextInfo textInfo, Icon icon, TextInfo textInfo2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textInfo;
        this.icon = icon;
        this.subtext = textInfo2;
    }
}
