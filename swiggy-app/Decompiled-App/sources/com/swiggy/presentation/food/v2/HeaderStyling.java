package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderStyling;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "container_padding", "", "arrow_color", "", "item_spacing", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Padding;Ljava/lang/String;ILokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getContainer_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Ljava/lang/String;", "getArrow_color", "()Ljava/lang/String;", "I", "getItem_spacing", "()I", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeaderStyling extends Message {

    @NotNull
    public static final ProtoAdapter<HeaderStyling> ADAPTER = new c5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderStyling.class), "type.googleapis.com/swiggy.presentation.food.v2.HeaderStyling", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish_group.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "arrowColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String arrow_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "containerPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Padding container_padding;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "itemSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int item_spacing;

    public /* synthetic */ HeaderStyling(Padding padding, String str, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : padding, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static HeaderStyling a(HeaderStyling headerStyling, Padding padding, ByteString byteString) {
        String str = headerStyling.arrow_color;
        int i2 = headerStyling.item_spacing;
        headerStyling.getClass();
        return new HeaderStyling(padding, str, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderStyling)) {
            return false;
        }
        HeaderStyling headerStyling = (HeaderStyling) obj;
        return Intrinsics.e(unknownFields(), headerStyling.unknownFields()) && Intrinsics.e(this.container_padding, headerStyling.container_padding) && Intrinsics.e(this.arrow_color, headerStyling.arrow_color) && this.item_spacing == headerStyling.item_spacing;
    }

    @NotNull
    public final String getArrow_color() {
        return this.arrow_color;
    }

    public final Padding getContainer_padding() {
        return this.container_padding;
    }

    public final int getItem_spacing() {
        return this.item_spacing;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Padding padding = this.container_padding;
        int iHashCode2 = Integer.hashCode(this.item_spacing) + defpackage.w.b((iHashCode + (padding != null ? padding.hashCode() : 0)) * 37, 37, this.arrow_color);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Padding padding = this.container_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("container_padding=", padding, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("arrow_color=", Internal.sanitize(this.arrow_color), arrayList);
        com.appsflyer.internal.k.q(this.item_spacing, "item_spacing=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "HeaderStyling{", "}", null, 56);
    }

    public HeaderStyling() {
        this(null, null, 0, null, 15, null);
    }

    public HeaderStyling(Padding padding, @NotNull String str, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.container_padding = padding;
        this.arrow_color = str;
        this.item_spacing = i2;
    }
}
