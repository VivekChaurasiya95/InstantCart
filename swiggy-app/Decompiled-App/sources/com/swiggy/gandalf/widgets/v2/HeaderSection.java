package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HeaderSection;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "left_title", "right_title", "", "", "left_image_ids", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getLeft_title", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getRight_title", "Ljava/util/List;", "getLeft_image_ids", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeaderSection extends Message {

    @NotNull
    public static final ProtoAdapter<HeaderSection> ADAPTER = new da(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderSection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HeaderSection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leftImageIds", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<String> left_image_ids;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", jsonName = "leftTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StylizedText left_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", jsonName = "rightTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StylizedText right_title;

    public HeaderSection(StylizedText stylizedText, StylizedText stylizedText2, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stylizedText, (i2 & 2) != 0 ? null : stylizedText2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static HeaderSection a(HeaderSection headerSection, StylizedText stylizedText, StylizedText stylizedText2, ByteString byteString) {
        List<String> list = headerSection.left_image_ids;
        headerSection.getClass();
        return new HeaderSection(stylizedText, stylizedText2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderSection)) {
            return false;
        }
        HeaderSection headerSection = (HeaderSection) obj;
        return Intrinsics.e(unknownFields(), headerSection.unknownFields()) && Intrinsics.e(this.left_title, headerSection.left_title) && Intrinsics.e(this.right_title, headerSection.right_title) && Intrinsics.e(this.left_image_ids, headerSection.left_image_ids);
    }

    @NotNull
    public final List<String> getLeft_image_ids() {
        return this.left_image_ids;
    }

    public final StylizedText getLeft_title() {
        return this.left_title;
    }

    public final StylizedText getRight_title() {
        return this.right_title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StylizedText stylizedText = this.left_title;
        int iHashCode2 = (iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.right_title;
        int iHashCode3 = this.left_image_ids.hashCode() + ((iHashCode2 + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37);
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
        StylizedText stylizedText = this.left_title;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("left_title=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.right_title;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("right_title=", stylizedText2, arrayList);
        }
        if (!this.left_image_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("left_image_ids=", Internal.sanitize(this.left_image_ids), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "HeaderSection{", "}", null, 56);
    }

    public HeaderSection(StylizedText stylizedText, StylizedText stylizedText2, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.left_title = stylizedText;
        this.right_title = stylizedText2;
        this.left_image_ids = Internal.immutableCopyOf("left_image_ids", list);
    }

    public HeaderSection() {
        this(null, null, null, null, 15, null);
    }
}
