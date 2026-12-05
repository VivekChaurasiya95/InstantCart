package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextLimiter;", "Lcom/squareup/wire/Message;", "", "", "max_concise_lines", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "trailing_text", "Lcom/swiggy/gandalf/widgets/v2/ToggleTextOption;", "expand_option", "collapse_option", "Lokio/ByteString;", "unknownFields", "<init>", "(ILcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/ToggleTextOption;Lcom/swiggy/gandalf/widgets/v2/ToggleTextOption;Lokio/ByteString;)V", "I", "getMax_concise_lines", "()I", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTrailing_text", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/ToggleTextOption;", "getExpand_option", "()Lcom/swiggy/gandalf/widgets/v2/ToggleTextOption;", "getCollapse_option", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextLimiter extends Message {

    @NotNull
    public static final ProtoAdapter<TextLimiter> ADAPTER = new fp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextLimiter.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextLimiter", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_with_limiter.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ToggleTextOption#ADAPTER", jsonName = "collapseOption", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ToggleTextOption collapse_option;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ToggleTextOption#ADAPTER", jsonName = "expandOption", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ToggleTextOption expand_option;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxConciseLines", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int max_concise_lines;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "trailingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo trailing_text;

    public /* synthetic */ TextLimiter(int i2, TextInfo textInfo, ToggleTextOption toggleTextOption, ToggleTextOption toggleTextOption2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : textInfo, (i3 & 4) != 0 ? null : toggleTextOption, (i3 & 8) != 0 ? null : toggleTextOption2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextLimiter a(TextLimiter textLimiter, TextInfo textInfo, ToggleTextOption toggleTextOption, ToggleTextOption toggleTextOption2, ByteString byteString) {
        int i2 = textLimiter.max_concise_lines;
        textLimiter.getClass();
        return new TextLimiter(i2, textInfo, toggleTextOption, toggleTextOption2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextLimiter)) {
            return false;
        }
        TextLimiter textLimiter = (TextLimiter) obj;
        return Intrinsics.e(unknownFields(), textLimiter.unknownFields()) && this.max_concise_lines == textLimiter.max_concise_lines && Intrinsics.e(this.trailing_text, textLimiter.trailing_text) && Intrinsics.e(this.expand_option, textLimiter.expand_option) && Intrinsics.e(this.collapse_option, textLimiter.collapse_option);
    }

    public final ToggleTextOption getCollapse_option() {
        return this.collapse_option;
    }

    public final ToggleTextOption getExpand_option() {
        return this.expand_option;
    }

    public final int getMax_concise_lines() {
        return this.max_concise_lines;
    }

    public final TextInfo getTrailing_text() {
        return this.trailing_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.max_concise_lines, unknownFields().hashCode() * 37, 37);
        TextInfo textInfo = this.trailing_text;
        int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        ToggleTextOption toggleTextOption = this.expand_option;
        int iHashCode2 = (iHashCode + (toggleTextOption != null ? toggleTextOption.hashCode() : 0)) * 37;
        ToggleTextOption toggleTextOption2 = this.collapse_option;
        int iHashCode3 = iHashCode2 + (toggleTextOption2 != null ? toggleTextOption2.hashCode() : 0);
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
        com.appsflyer.internal.k.q(this.max_concise_lines, "max_concise_lines=", arrayList);
        TextInfo textInfo = this.trailing_text;
        if (textInfo != null) {
            h.z("trailing_text=", textInfo, arrayList);
        }
        ToggleTextOption toggleTextOption = this.expand_option;
        if (toggleTextOption != null) {
            arrayList.add("expand_option=" + toggleTextOption);
        }
        ToggleTextOption toggleTextOption2 = this.collapse_option;
        if (toggleTextOption2 != null) {
            arrayList.add("collapse_option=" + toggleTextOption2);
        }
        return CollectionsKt.b0(arrayList, ", ", "TextLimiter{", "}", null, 56);
    }

    public TextLimiter() {
        this(0, null, null, null, null, 31, null);
    }

    public TextLimiter(int i2, TextInfo textInfo, ToggleTextOption toggleTextOption, ToggleTextOption toggleTextOption2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.max_concise_lines = i2;
        this.trailing_text = textInfo;
        this.expand_option = toggleTextOption;
        this.collapse_option = toggleTextOption2;
    }
}
