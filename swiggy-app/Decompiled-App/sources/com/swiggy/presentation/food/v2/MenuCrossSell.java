package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuCrossSell;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/CrossSellTable;", "cross_sell", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "title_v2", "description_v2", "image_url", "", "frequency_capping", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/CrossSellTable;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;ILcom/swiggy/presentation/food/v2/WidgetType;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/CrossSellTable;", "getCross_sell", "()Lcom/swiggy/presentation/food/v2/CrossSellTable;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle_v2", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getDescription_v2", "getImage_url", "I", "getFrequency_capping", "()I", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuCrossSell extends Message {

    @NotNull
    public static final ProtoAdapter<MenuCrossSell> ADAPTER = new a7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuCrossSell.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuCrossSell", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_cross_sell.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CrossSellTable#ADAPTER", jsonName = "crossSell", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final CrossSellTable cross_sell;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "descriptionV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextInfo description_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String image_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "titleV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo title_v2;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final WidgetType widget_type;

    public /* synthetic */ MenuCrossSell(CrossSellTable crossSellTable, String str, TextInfo textInfo, TextInfo textInfo2, String str2, int i2, WidgetType widgetType, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : crossSellTable, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : textInfo, (i3 & 8) != 0 ? null : textInfo2, (i3 & 16) != 0 ? "" : str2, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i3 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuCrossSell a(MenuCrossSell menuCrossSell, CrossSellTable crossSellTable, TextInfo textInfo, TextInfo textInfo2, ByteString byteString) {
        String str = menuCrossSell.title;
        String str2 = menuCrossSell.image_url;
        int i2 = menuCrossSell.frequency_capping;
        WidgetType widgetType = menuCrossSell.widget_type;
        menuCrossSell.getClass();
        return new MenuCrossSell(crossSellTable, str, textInfo, textInfo2, str2, i2, widgetType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuCrossSell)) {
            return false;
        }
        MenuCrossSell menuCrossSell = (MenuCrossSell) obj;
        return Intrinsics.e(unknownFields(), menuCrossSell.unknownFields()) && Intrinsics.e(this.cross_sell, menuCrossSell.cross_sell) && Intrinsics.e(this.title, menuCrossSell.title) && Intrinsics.e(this.title_v2, menuCrossSell.title_v2) && Intrinsics.e(this.description_v2, menuCrossSell.description_v2) && Intrinsics.e(this.image_url, menuCrossSell.image_url) && this.frequency_capping == menuCrossSell.frequency_capping && Intrinsics.e(this.widget_type, menuCrossSell.widget_type);
    }

    public final CrossSellTable getCross_sell() {
        return this.cross_sell;
    }

    public final TextInfo getDescription_v2() {
        return this.description_v2;
    }

    public final int getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getImage_url() {
        return this.image_url;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final TextInfo getTitle_v2() {
        return this.title_v2;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        CrossSellTable crossSellTable = this.cross_sell;
        int iB = defpackage.w.b((iHashCode + (crossSellTable != null ? crossSellTable.hashCode() : 0)) * 37, 37, this.title);
        TextInfo textInfo = this.title_v2;
        int iHashCode2 = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.description_v2;
        int iHashCode3 = this.widget_type.hashCode() + androidx.camera.camera2.internal.l.b(this.frequency_capping, defpackage.w.b((iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.image_url), 37);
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
        CrossSellTable crossSellTable = this.cross_sell;
        if (crossSellTable != null) {
            arrayList.add("cross_sell=" + crossSellTable);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        TextInfo textInfo = this.title_v2;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title_v2=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.description_v2;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("description_v2=", textInfo2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
        com.appsflyer.internal.k.q(this.frequency_capping, "frequency_capping=", arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        return CollectionsKt.b0(arrayList, ", ", "MenuCrossSell{", "}", null, 56);
    }

    public MenuCrossSell() {
        this(null, null, null, null, null, 0, null, null, 255, null);
    }

    public MenuCrossSell(CrossSellTable crossSellTable, @NotNull String str, TextInfo textInfo, TextInfo textInfo2, @NotNull String str2, int i2, @NotNull WidgetType widgetType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cross_sell = crossSellTable;
        this.title = str;
        this.title_v2 = textInfo;
        this.description_v2 = textInfo2;
        this.image_url = str2;
        this.frequency_capping = i2;
        this.widget_type = widgetType;
    }
}
