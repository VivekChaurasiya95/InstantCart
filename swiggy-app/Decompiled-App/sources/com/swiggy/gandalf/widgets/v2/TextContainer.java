package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "text_with_limiter", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "getText_with_limiter", "()Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextContainer extends Message {

    @NotNull
    public static final ProtoAdapter<TextContainer> ADAPTER = new yo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextContainer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextContainer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_container.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", oneofName = "text_option", schemaIndex = 0, tag = 1)
    private final TextInfo text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextWithLimiter#ADAPTER", jsonName = "textWithLimiter", oneofName = "text_option", schemaIndex = 1, tag = 2)
    private final TextWithLimiter text_with_limiter;

    public /* synthetic */ TextContainer(TextInfo textInfo, TextWithLimiter textWithLimiter, ContainerStyle containerStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textWithLimiter, (i2 & 4) != 0 ? null : containerStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextContainer)) {
            return false;
        }
        TextContainer textContainer = (TextContainer) obj;
        return Intrinsics.e(unknownFields(), textContainer.unknownFields()) && Intrinsics.e(this.text, textContainer.text) && Intrinsics.e(this.text_with_limiter, textContainer.text_with_limiter) && Intrinsics.e(this.container_style, textContainer.container_style);
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final TextInfo getText() {
        return this.text;
    }

    public final TextWithLimiter getText_with_limiter() {
        return this.text_with_limiter;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.text;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextWithLimiter textWithLimiter = this.text_with_limiter;
        int iHashCode3 = (iHashCode2 + (textWithLimiter != null ? textWithLimiter.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode4 = iHashCode3 + (containerStyle != null ? containerStyle.hashCode() : 0);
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
        TextWithLimiter textWithLimiter = this.text_with_limiter;
        if (textWithLimiter != null) {
            arrayList.add("text_with_limiter=" + textWithLimiter);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "TextContainer{", "}", null, 56);
    }

    public TextContainer() {
        this(null, null, null, null, 15, null);
    }

    public TextContainer(TextInfo textInfo, TextWithLimiter textWithLimiter, ContainerStyle containerStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textInfo;
        this.text_with_limiter = textWithLimiter;
        this.container_style = containerStyle;
        if (Internal.countNonNull(textInfo, textWithLimiter) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of text, text_with_limiter may be non-null");
        throw null;
    }
}
