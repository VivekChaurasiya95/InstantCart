package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/squareup/wire/AnyMessage;", "widget_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/squareup/wire/AnyMessage;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/squareup/wire/AnyMessage;", "getWidget_info", "()Lcom/squareup/wire/AnyMessage;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiTypeCreativeWidget extends Message {

    @NotNull
    public static final ProtoAdapter<MultiTypeCreativeWidget> ADAPTER = new of(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MultiTypeCreativeWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MultiTypeCreativeWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/multi_type_creative_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "widgetInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final AnyMessage widget_info;

    public /* synthetic */ MultiTypeCreativeWidget(Header header, AnyMessage anyMessage, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? null : anyMessage, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiTypeCreativeWidget)) {
            return false;
        }
        MultiTypeCreativeWidget multiTypeCreativeWidget = (MultiTypeCreativeWidget) obj;
        return Intrinsics.e(unknownFields(), multiTypeCreativeWidget.unknownFields()) && Intrinsics.e(this.header_, multiTypeCreativeWidget.header_) && Intrinsics.e(this.widget_info, multiTypeCreativeWidget.widget_info);
    }

    public final Header getHeader_() {
        return this.header_;
    }

    public final AnyMessage getWidget_info() {
        return this.widget_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iHashCode2 = (iHashCode + (header != null ? header.hashCode() : 0)) * 37;
        AnyMessage anyMessage = this.widget_info;
        int iHashCode3 = iHashCode2 + (anyMessage != null ? anyMessage.hashCode() : 0);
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
        Header header = this.header_;
        if (header != null) {
            h.x("header_=", header, arrayList);
        }
        AnyMessage anyMessage = this.widget_info;
        if (anyMessage != null) {
            arrayList.add("widget_info=" + anyMessage);
        }
        return CollectionsKt.b0(arrayList, ", ", "MultiTypeCreativeWidget{", "}", null, 56);
    }

    public MultiTypeCreativeWidget() {
        this(null, null, null, 7, null);
    }

    public MultiTypeCreativeWidget(Header header, AnyMessage anyMessage, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.widget_info = anyMessage;
    }
}
