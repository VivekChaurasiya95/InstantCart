package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CalloutItemGroup;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", EntityTileTextContainer.TITLE, "subtitle", "", "Lcom/swiggy/gandalf/widgets/v2/OrderItemRow;", FirebaseAnalytics.Param.ITEMS, "", "show_divider", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Ljava/util/List;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getSubtitle", "Z", "getShow_divider", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CalloutItemGroup extends Message {

    @NotNull
    public static final ProtoAdapter<CalloutItemGroup> ADAPTER = new v2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CalloutItemGroup.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CalloutItemGroup", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_items_callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItemRow#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<OrderItemRow> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_divider;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StylizedText subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StylizedText title;

    public CalloutItemGroup(StylizedText stylizedText, StylizedText stylizedText2, List list, boolean z, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stylizedText, (i2 & 2) != 0 ? null : stylizedText2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static CalloutItemGroup a(CalloutItemGroup calloutItemGroup, StylizedText stylizedText, StylizedText stylizedText2, List list, Analytics analytics, ByteString byteString) {
        boolean z = calloutItemGroup.show_divider;
        calloutItemGroup.getClass();
        return new CalloutItemGroup(stylizedText, stylizedText2, list, z, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CalloutItemGroup)) {
            return false;
        }
        CalloutItemGroup calloutItemGroup = (CalloutItemGroup) obj;
        return Intrinsics.e(unknownFields(), calloutItemGroup.unknownFields()) && Intrinsics.e(this.title, calloutItemGroup.title) && Intrinsics.e(this.subtitle, calloutItemGroup.subtitle) && Intrinsics.e(this.items, calloutItemGroup.items) && this.show_divider == calloutItemGroup.show_divider && Intrinsics.e(this.analytics, calloutItemGroup.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<OrderItemRow> getItems() {
        return this.items;
    }

    public final boolean getShow_divider() {
        return this.show_divider;
    }

    public final StylizedText getSubtitle() {
        return this.subtitle;
    }

    public final StylizedText getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StylizedText stylizedText = this.title;
        int iHashCode2 = (iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.subtitle;
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.d((iHashCode2 + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37, 37, this.items), 37, this.show_divider);
        Analytics analytics = this.analytics;
        int iHashCode3 = iC + (analytics != null ? analytics.hashCode() : 0);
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
        StylizedText stylizedText = this.title;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("title=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.subtitle;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("subtitle=", stylizedText2, arrayList);
        }
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        com.appsflyer.internal.k.y("show_divider=", arrayList, this.show_divider);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CalloutItemGroup{", "}", null, 56);
    }

    public CalloutItemGroup() {
        this(null, null, null, false, null, null, 63, null);
    }

    public CalloutItemGroup(StylizedText stylizedText, StylizedText stylizedText2, @NotNull List<OrderItemRow> list, boolean z, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = stylizedText;
        this.subtitle = stylizedText2;
        this.show_divider = z;
        this.analytics = analytics;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
