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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HeaderText;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "alignment", "Lcom/swiggy/gandalf/widgets/v2/HeadingText;", "heading", "sub_heading", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Alignment;Lcom/swiggy/gandalf/widgets/v2/HeadingText;Lcom/swiggy/gandalf/widgets/v2/HeadingText;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/Alignment;", "Lcom/swiggy/gandalf/widgets/v2/HeadingText;", "getHeading", "()Lcom/swiggy/gandalf/widgets/v2/HeadingText;", "getSub_heading", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeaderText extends Message {

    @NotNull
    public static final ProtoAdapter<HeaderText> ADAPTER = new ea(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderText.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HeaderText", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Alignment alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeadingText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final HeadingText heading;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeadingText#ADAPTER", jsonName = "subHeading", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final HeadingText sub_heading;

    public /* synthetic */ HeaderText(Alignment alignment, HeadingText headingText, HeadingText headingText2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i2 & 2) != 0 ? null : headingText, (i2 & 4) != 0 ? null : headingText2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static HeaderText a(HeaderText headerText, HeadingText headingText, HeadingText headingText2, ByteString byteString) {
        Alignment alignment = headerText.alignment;
        headerText.getClass();
        return new HeaderText(alignment, headingText, headingText2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderText)) {
            return false;
        }
        HeaderText headerText = (HeaderText) obj;
        return Intrinsics.e(unknownFields(), headerText.unknownFields()) && Intrinsics.e(this.alignment, headerText.alignment) && Intrinsics.e(this.heading, headerText.heading) && Intrinsics.e(this.sub_heading, headerText.sub_heading);
    }

    @NotNull
    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final HeadingText getHeading() {
        return this.heading;
    }

    public final HeadingText getSub_heading() {
        return this.sub_heading;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.alignment.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        HeadingText headingText = this.heading;
        int iHashCode2 = (iHashCode + (headingText != null ? headingText.hashCode() : 0)) * 37;
        HeadingText headingText2 = this.sub_heading;
        int iHashCode3 = iHashCode2 + (headingText2 != null ? headingText2.hashCode() : 0);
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
        arrayList.add("alignment=" + this.alignment);
        HeadingText headingText = this.heading;
        if (headingText != null) {
            arrayList.add("heading=" + headingText);
        }
        HeadingText headingText2 = this.sub_heading;
        if (headingText2 != null) {
            arrayList.add("sub_heading=" + headingText2);
        }
        return CollectionsKt.b0(arrayList, ", ", "HeaderText{", "}", null, 56);
    }

    public HeaderText() {
        this(null, null, null, null, 15, null);
    }

    public HeaderText(@NotNull Alignment alignment, HeadingText headingText, HeadingText headingText2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.alignment = alignment;
        this.heading = headingText;
        this.sub_heading = headingText2;
    }
}
