package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b+\u0010\u001aR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/swiggy/presentation/food/v2/ComboCollection;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "", "Lcom/swiggy/presentation/food/v2/ComboEntity;", "combo_entity", "", "show_outside_panel", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "header_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "divider_style", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "category_style", "scroll_identifier", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;Lcom/swiggy/presentation/food/v2/WidgetType;Lcom/swiggy/presentation/food/v2/CategoryGridStyle;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Z", "getShow_outside_panel", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "getHeader_style", "()Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "getDivider_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "getCategory_style", "()Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "getScroll_identifier", "Ljava/util/List;", "getCombo_entity", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComboCollection extends Message {

    @NotNull
    public static final ProtoAdapter<ComboCollection> ADAPTER = new d1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ComboCollection.class), "type.googleapis.com/swiggy.presentation.food.v2.ComboCollection", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/combo.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CategoryGridStyle#ADAPTER", jsonName = "categoryStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final CategoryGridStyle category_style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ComboEntity#ADAPTER", jsonName = "comboEntity", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<ComboEntity> combo_entity;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig$SeparatorStyle#ADAPTER", jsonName = "dividerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Layout.SeparatorConfig.SeparatorStyle divider_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$HeaderStyle#ADAPTER", jsonName = "headerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Header.HeaderStyle header_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String scroll_identifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showOutsidePanel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_outside_panel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final WidgetType widget_type;

    public ComboCollection(String str, String str2, List list, boolean z, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, WidgetType widgetType, CategoryGridStyle categoryGridStyle, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : headerStyle, (i2 & 32) != 0 ? null : separatorStyle, (i2 & 64) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 128) != 0 ? null : categoryGridStyle, (i2 & 256) != 0 ? "" : str3, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static ComboCollection a(ComboCollection comboCollection, List list, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, CategoryGridStyle categoryGridStyle, ByteString byteString) {
        String str = comboCollection.title;
        String str2 = comboCollection.subtitle;
        boolean z = comboCollection.show_outside_panel;
        WidgetType widgetType = comboCollection.widget_type;
        String str3 = comboCollection.scroll_identifier;
        comboCollection.getClass();
        return new ComboCollection(str, str2, list, z, headerStyle, separatorStyle, widgetType, categoryGridStyle, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComboCollection)) {
            return false;
        }
        ComboCollection comboCollection = (ComboCollection) obj;
        return Intrinsics.e(unknownFields(), comboCollection.unknownFields()) && Intrinsics.e(this.title, comboCollection.title) && Intrinsics.e(this.subtitle, comboCollection.subtitle) && Intrinsics.e(this.combo_entity, comboCollection.combo_entity) && this.show_outside_panel == comboCollection.show_outside_panel && Intrinsics.e(this.header_style, comboCollection.header_style) && Intrinsics.e(this.divider_style, comboCollection.divider_style) && Intrinsics.e(this.widget_type, comboCollection.widget_type) && Intrinsics.e(this.category_style, comboCollection.category_style) && Intrinsics.e(this.scroll_identifier, comboCollection.scroll_identifier);
    }

    public final CategoryGridStyle getCategory_style() {
        return this.category_style;
    }

    @NotNull
    public final List<ComboEntity> getCombo_entity() {
        return this.combo_entity;
    }

    public final Layout.SeparatorConfig.SeparatorStyle getDivider_style() {
        return this.divider_style;
    }

    public final Header.HeaderStyle getHeader_style() {
        return this.header_style;
    }

    @NotNull
    public final String getScroll_identifier() {
        return this.scroll_identifier;
    }

    public final boolean getShow_outside_panel() {
        return this.show_outside_panel;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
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
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle), 37, this.combo_entity), 37, this.show_outside_panel);
        Header.HeaderStyle headerStyle = this.header_style;
        int iHashCode = (iC + (headerStyle != null ? headerStyle.hashCode() : 0)) * 37;
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = this.divider_style;
        int iHashCode2 = (this.widget_type.hashCode() + ((iHashCode + (separatorStyle != null ? separatorStyle.hashCode() : 0)) * 37)) * 37;
        CategoryGridStyle categoryGridStyle = this.category_style;
        int iHashCode3 = this.scroll_identifier.hashCode() + ((iHashCode2 + (categoryGridStyle != null ? categoryGridStyle.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        if (!this.combo_entity.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("combo_entity=", arrayList, this.combo_entity);
        }
        com.appsflyer.internal.k.y("show_outside_panel=", arrayList, this.show_outside_panel);
        Header.HeaderStyle headerStyle = this.header_style;
        if (headerStyle != null) {
            arrayList.add("header_style=" + headerStyle);
        }
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = this.divider_style;
        if (separatorStyle != null) {
            arrayList.add("divider_style=" + separatorStyle);
        }
        arrayList.add("widget_type=" + this.widget_type);
        CategoryGridStyle categoryGridStyle = this.category_style;
        if (categoryGridStyle != null) {
            arrayList.add("category_style=" + categoryGridStyle);
        }
        com.google.android.gms.internal.ads.a.v("scroll_identifier=", Internal.sanitize(this.scroll_identifier), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ComboCollection{", "}", null, 56);
    }

    public ComboCollection() {
        this(null, null, null, false, null, null, null, null, null, null, 1023, null);
    }

    public ComboCollection(@NotNull String str, @NotNull String str2, @NotNull List<ComboEntity> list, boolean z, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, @NotNull WidgetType widgetType, CategoryGridStyle categoryGridStyle, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.show_outside_panel = z;
        this.header_style = headerStyle;
        this.divider_style = separatorStyle;
        this.widget_type = widgetType;
        this.category_style = categoryGridStyle;
        this.scroll_identifier = str3;
        this.combo_entity = Internal.immutableCopyOf("combo_entity", list);
    }
}
