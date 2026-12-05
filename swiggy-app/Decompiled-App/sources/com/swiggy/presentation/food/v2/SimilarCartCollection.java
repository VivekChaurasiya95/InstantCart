package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b!\u0010\u001fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/presentation/food/v2/SimilarCartCollection;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Cart;", "similar_cart", "Lcom/swiggy/presentation/food/v2/TextMessage;", "cart_comms", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "", CollectionLinkProcessor.THEME, "collection_id", EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/TextMessage;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/WidgetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/TextMessage;", "getCart_comms", "()Lcom/swiggy/presentation/food/v2/TextMessage;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "getCollection_id", "getTitle", "Ljava/util/List;", "getSimilar_cart", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SimilarCartCollection extends Message {

    @NotNull
    public static final ProtoAdapter<SimilarCartCollection> ADAPTER = new fb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SimilarCartCollection.class), "type.googleapis.com/swiggy.presentation.food.v2.SimilarCartCollection", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/similar_cart_collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TextMessage#ADAPTER", jsonName = "cartComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextMessage cart_comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Cart#ADAPTER", jsonName = "similarCart", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Cart> similar_cart;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final WidgetType widget_type;

    public SimilarCartCollection(List list, TextMessage textMessage, Cta cta, WidgetType widgetType, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : textMessage, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static SimilarCartCollection a(SimilarCartCollection similarCartCollection, List list, TextMessage textMessage, Cta cta, ByteString byteString) {
        WidgetType widgetType = similarCartCollection.widget_type;
        String str = similarCartCollection.theme;
        String str2 = similarCartCollection.collection_id;
        String str3 = similarCartCollection.title;
        similarCartCollection.getClass();
        return new SimilarCartCollection(list, textMessage, cta, widgetType, str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SimilarCartCollection)) {
            return false;
        }
        SimilarCartCollection similarCartCollection = (SimilarCartCollection) obj;
        return Intrinsics.e(unknownFields(), similarCartCollection.unknownFields()) && Intrinsics.e(this.similar_cart, similarCartCollection.similar_cart) && Intrinsics.e(this.cart_comms, similarCartCollection.cart_comms) && Intrinsics.e(this.cta, similarCartCollection.cta) && Intrinsics.e(this.widget_type, similarCartCollection.widget_type) && Intrinsics.e(this.theme, similarCartCollection.theme) && Intrinsics.e(this.collection_id, similarCartCollection.collection_id) && Intrinsics.e(this.title, similarCartCollection.title);
    }

    public final TextMessage getCart_comms() {
        return this.cart_comms;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<Cart> getSimilar_cart() {
        return this.similar_cart;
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
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.similar_cart);
        TextMessage textMessage = this.cart_comms;
        int iHashCode = (iD + (textMessage != null ? textMessage.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = this.title.hashCode() + defpackage.w.b(defpackage.w.b((this.widget_type.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37)) * 37, 37, this.theme), 37, this.collection_id);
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
        if (!this.similar_cart.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("similar_cart=", arrayList, this.similar_cart);
        }
        TextMessage textMessage = this.cart_comms;
        if (textMessage != null) {
            arrayList.add("cart_comms=" + textMessage);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        arrayList.add("widget_type=" + this.widget_type);
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SimilarCartCollection{", "}", null, 56);
    }

    public SimilarCartCollection() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public SimilarCartCollection(@NotNull List<Cart> list, TextMessage textMessage, Cta cta, @NotNull WidgetType widgetType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cart_comms = textMessage;
        this.cta = cta;
        this.widget_type = widgetType;
        this.theme = str;
        this.collection_id = str2;
        this.title = str3;
        this.similar_cart = Internal.immutableCopyOf("similar_cart", list);
    }
}
