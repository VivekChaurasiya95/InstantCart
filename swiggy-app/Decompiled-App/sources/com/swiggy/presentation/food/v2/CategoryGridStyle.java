package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/presentation/food/v2/Style;", "item_style", "", "support_even_items_only", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/presentation/food/v2/Style;ZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/presentation/food/v2/Style;", "getItem_style", "()Lcom/swiggy/presentation/food/v2/Style;", "Z", "getSupport_even_items_only", "()Z", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryGridStyle extends Message {

    @NotNull
    public static final ProtoAdapter<CategoryGridStyle> ADAPTER = new w0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategoryGridStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.CategoryGridStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Style item_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Layout layout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "supportEvenItemsOnly", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean support_even_items_only;

    public /* synthetic */ CategoryGridStyle(Layout layout, Style style, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : layout, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CategoryGridStyle a(CategoryGridStyle categoryGridStyle, Layout layout, Style style, ByteString byteString) {
        boolean z = categoryGridStyle.support_even_items_only;
        categoryGridStyle.getClass();
        return new CategoryGridStyle(layout, style, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategoryGridStyle)) {
            return false;
        }
        CategoryGridStyle categoryGridStyle = (CategoryGridStyle) obj;
        return Intrinsics.e(unknownFields(), categoryGridStyle.unknownFields()) && Intrinsics.e(this.layout, categoryGridStyle.layout) && Intrinsics.e(this.item_style, categoryGridStyle.item_style) && this.support_even_items_only == categoryGridStyle.support_even_items_only;
    }

    public final Style getItem_style() {
        return this.item_style;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final boolean getSupport_even_items_only() {
        return this.support_even_items_only;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Layout layout = this.layout;
        int iHashCode2 = (iHashCode + (layout != null ? layout.hashCode() : 0)) * 37;
        Style style = this.item_style;
        int iHashCode3 = Boolean.hashCode(this.support_even_items_only) + ((iHashCode2 + (style != null ? style.hashCode() : 0)) * 37);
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
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        Style style = this.item_style;
        if (style != null) {
            arrayList.add("item_style=" + style);
        }
        com.appsflyer.internal.k.y("support_even_items_only=", arrayList, this.support_even_items_only);
        return CollectionsKt.b0(arrayList, ", ", "CategoryGridStyle{", "}", null, 56);
    }

    public CategoryGridStyle() {
        this(null, null, false, null, 15, null);
    }

    public CategoryGridStyle(Layout layout, Style style, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = layout;
        this.item_style = style;
        this.support_even_items_only = z;
    }
}
