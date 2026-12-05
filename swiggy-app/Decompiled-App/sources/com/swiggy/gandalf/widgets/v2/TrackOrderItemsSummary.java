package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackOrderItemsSummary;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "Lcom/swiggy/gandalf/widgets/v2/OrderItemGroup;", "order_item_group", "left_footer_text", "right_footer_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getLeft_footer_text", "getRight_footer_text", "Ljava/util/List;", "getOrder_item_group", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackOrderItemsSummary extends Message {

    @NotNull
    public static final ProtoAdapter<TrackOrderItemsSummary> ADAPTER = new yp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackOrderItemsSummary.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackOrderItemsSummary", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_order_items_summary.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leftFooterText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String left_footer_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderItemGroup#ADAPTER", jsonName = "orderItemGroup", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<OrderItemGroup> order_item_group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rightFooterText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String right_footer_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public TrackOrderItemsSummary(String str, List list, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TrackOrderItemsSummary a(TrackOrderItemsSummary trackOrderItemsSummary, List list, ByteString byteString) {
        String str = trackOrderItemsSummary.title;
        String str2 = trackOrderItemsSummary.left_footer_text;
        String str3 = trackOrderItemsSummary.right_footer_text;
        trackOrderItemsSummary.getClass();
        return new TrackOrderItemsSummary(str, list, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrackOrderItemsSummary)) {
            return false;
        }
        TrackOrderItemsSummary trackOrderItemsSummary = (TrackOrderItemsSummary) obj;
        return Intrinsics.e(unknownFields(), trackOrderItemsSummary.unknownFields()) && Intrinsics.e(this.title, trackOrderItemsSummary.title) && Intrinsics.e(this.order_item_group, trackOrderItemsSummary.order_item_group) && Intrinsics.e(this.left_footer_text, trackOrderItemsSummary.left_footer_text) && Intrinsics.e(this.right_footer_text, trackOrderItemsSummary.right_footer_text);
    }

    @NotNull
    public final String getLeft_footer_text() {
        return this.left_footer_text;
    }

    @NotNull
    public final List<OrderItemGroup> getOrder_item_group() {
        return this.order_item_group;
    }

    @NotNull
    public final String getRight_footer_text() {
        return this.right_footer_text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.right_footer_text.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.order_item_group), 37, this.left_footer_text);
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
        if (!this.order_item_group.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("order_item_group=", arrayList, this.order_item_group);
        }
        com.google.android.gms.internal.ads.a.v("left_footer_text=", Internal.sanitize(this.left_footer_text), arrayList);
        com.google.android.gms.internal.ads.a.v("right_footer_text=", Internal.sanitize(this.right_footer_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TrackOrderItemsSummary{", "}", null, 56);
    }

    public TrackOrderItemsSummary() {
        this(null, null, null, null, null, 31, null);
    }

    public TrackOrderItemsSummary(@NotNull String str, @NotNull List<OrderItemGroup> list, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.left_footer_text = str2;
        this.right_footer_text = str3;
        this.order_item_group = Internal.immutableCopyOf("order_item_group", list);
    }
}
