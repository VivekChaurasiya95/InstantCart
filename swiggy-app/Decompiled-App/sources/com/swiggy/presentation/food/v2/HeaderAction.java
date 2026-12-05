package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderAction;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "title_info", "Lcom/swiggy/presentation/food/v2/HeaderStyling;", "header_styling", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/food/v2/HeaderStyling;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle_info", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/food/v2/HeaderStyling;", "getHeader_styling", "()Lcom/swiggy/presentation/food/v2/HeaderStyling;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeaderAction extends Message {

    @NotNull
    public static final ProtoAdapter<HeaderAction> ADAPTER = new a5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderAction.class), "type.googleapis.com/swiggy.presentation.food.v2.HeaderAction", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish_group.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.HeaderStyling#ADAPTER", jsonName = "headerStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final HeaderStyling header_styling;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "titleInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title_info;

    public /* synthetic */ HeaderAction(TextInfo textInfo, HeaderStyling headerStyling, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : headerStyling, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderAction)) {
            return false;
        }
        HeaderAction headerAction = (HeaderAction) obj;
        return Intrinsics.e(unknownFields(), headerAction.unknownFields()) && Intrinsics.e(this.title_info, headerAction.title_info) && Intrinsics.e(this.header_styling, headerAction.header_styling);
    }

    public final HeaderStyling getHeader_styling() {
        return this.header_styling;
    }

    public final TextInfo getTitle_info() {
        return this.title_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.title_info;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        HeaderStyling headerStyling = this.header_styling;
        int iHashCode3 = iHashCode2 + (headerStyling != null ? headerStyling.hashCode() : 0);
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
        TextInfo textInfo = this.title_info;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title_info=", textInfo, arrayList);
        }
        HeaderStyling headerStyling = this.header_styling;
        if (headerStyling != null) {
            arrayList.add("header_styling=" + headerStyling);
        }
        return CollectionsKt.b0(arrayList, ", ", "HeaderAction{", "}", null, 56);
    }

    public HeaderAction() {
        this(null, null, null, 7, null);
    }

    public HeaderAction(TextInfo textInfo, HeaderStyling headerStyling, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title_info = textInfo;
        this.header_styling = headerStyling;
    }
}
