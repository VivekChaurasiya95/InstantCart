package com.swiggy.presentation.food.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b#\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b$\u0010\u0019R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010'R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/swiggy/presentation/food/v2/RxDishGroupDynamicCollection;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "sub_title", "", "Lcom/squareup/wire/AnyMessage;", "card", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "header_image_id", "id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", CollectionLinkProcessor.THEME, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/presentation/food/v2/ExpansionCta;", "expansion_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/ExpansionCta;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getHeader_image_id", "getId", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getTheme", "getWidget_id", "Lcom/swiggy/presentation/food/v2/ExpansionCta;", "getExpansion_cta", "()Lcom/swiggy/presentation/food/v2/ExpansionCta;", "Ljava/util/List;", "getCard", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RxDishGroupDynamicCollection extends Message {

    @NotNull
    public static final ProtoAdapter<RxDishGroupDynamicCollection> ADAPTER = new va(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RxDishGroupDynamicCollection.class), "type.googleapis.com/swiggy.presentation.food.v2.RxDishGroupDynamicCollection", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/rx_dish_group_dynamic_collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<AnyMessage> card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExpansionCta#ADAPTER", jsonName = "expansionCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 11)
    private final ExpansionCta expansion_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 6)
    @NotNull
    private final String header_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 7)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 9)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 10)
    @NotNull
    private final String widget_id;

    public RxDishGroupDynamicCollection(String str, String str2, List list, Cta cta, String str3, String str4, Analytics analytics, String str5, String str6, ExpansionCta expansionCta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? null : expansionCta, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static RxDishGroupDynamicCollection a(RxDishGroupDynamicCollection rxDishGroupDynamicCollection, List list, Cta cta, Analytics analytics, ExpansionCta expansionCta, ByteString byteString) {
        String str = rxDishGroupDynamicCollection.title;
        String str2 = rxDishGroupDynamicCollection.sub_title;
        String str3 = rxDishGroupDynamicCollection.header_image_id;
        String str4 = rxDishGroupDynamicCollection.id;
        String str5 = rxDishGroupDynamicCollection.theme;
        String str6 = rxDishGroupDynamicCollection.widget_id;
        rxDishGroupDynamicCollection.getClass();
        return new RxDishGroupDynamicCollection(str, str2, list, cta, str3, str4, analytics, str5, str6, expansionCta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RxDishGroupDynamicCollection)) {
            return false;
        }
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        return Intrinsics.e(unknownFields(), rxDishGroupDynamicCollection.unknownFields()) && Intrinsics.e(this.title, rxDishGroupDynamicCollection.title) && Intrinsics.e(this.sub_title, rxDishGroupDynamicCollection.sub_title) && Intrinsics.e(this.card, rxDishGroupDynamicCollection.card) && Intrinsics.e(this.cta, rxDishGroupDynamicCollection.cta) && Intrinsics.e(this.header_image_id, rxDishGroupDynamicCollection.header_image_id) && Intrinsics.e(this.id, rxDishGroupDynamicCollection.id) && Intrinsics.e(this.analytics, rxDishGroupDynamicCollection.analytics) && Intrinsics.e(this.theme, rxDishGroupDynamicCollection.theme) && Intrinsics.e(this.widget_id, rxDishGroupDynamicCollection.widget_id) && Intrinsics.e(this.expansion_cta, rxDishGroupDynamicCollection.expansion_cta);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<AnyMessage> getCard() {
        return this.card;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final ExpansionCta getExpansion_cta() {
        return this.expansion_cta;
    }

    @NotNull
    public final String getHeader_image_id() {
        return this.header_image_id;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.sub_title), 37, this.card);
        Cta cta = this.cta;
        int iB = defpackage.w.b(defpackage.w.b((iD + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.header_image_id), 37, this.id);
        Analytics analytics = this.analytics;
        int iB2 = defpackage.w.b(defpackage.w.b((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.theme), 37, this.widget_id);
        ExpansionCta expansionCta = this.expansion_cta;
        int iHashCode = iB2 + (expansionCta != null ? expansionCta.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        if (!this.card.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("card=", arrayList, this.card);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("header_image_id=", Internal.sanitize(this.header_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ExpansionCta expansionCta = this.expansion_cta;
        if (expansionCta != null) {
            arrayList.add("expansion_cta=" + expansionCta);
        }
        return CollectionsKt.b0(arrayList, ", ", "RxDishGroupDynamicCollection{", "}", null, 56);
    }

    public RxDishGroupDynamicCollection() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public RxDishGroupDynamicCollection(@NotNull String str, @NotNull String str2, @NotNull List<AnyMessage> list, Cta cta, @NotNull String str3, @NotNull String str4, Analytics analytics, @NotNull String str5, @NotNull String str6, ExpansionCta expansionCta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.sub_title = str2;
        this.cta = cta;
        this.header_image_id = str3;
        this.id = str4;
        this.analytics = analytics;
        this.theme = str5;
        this.widget_id = str6;
        this.expansion_cta = expansionCta;
        this.card = Internal.immutableCopyOf("card", list);
    }
}
