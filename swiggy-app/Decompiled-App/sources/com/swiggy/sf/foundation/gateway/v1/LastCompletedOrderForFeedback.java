package com.swiggy.sf.foundation.gateway.v1;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/LastCompletedOrderForFeedback;", "Lcom/squareup/wire/Message;", "", "", "order_id", EntityTileTextContainer.TITLE, "", "show_crouton", "", "Lcom/swiggy/sf/foundation/gateway/v1/RnROrderItem;", "order_items", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "getTitle", "Z", "getShow_crouton", "()Z", "getIcon", "Ljava/util/List;", "getOrder_items", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LastCompletedOrderForFeedback extends Message {

    @NotNull
    public static final ProtoAdapter<LastCompletedOrderForFeedback> ADAPTER = new p(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LastCompletedOrderForFeedback.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.LastCompletedOrderForFeedback", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.RnROrderItem#ADAPTER", jsonName = "orderItems", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<RnROrderItem> order_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showCrouton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean show_crouton;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public LastCompletedOrderForFeedback(String str, String str2, boolean z, List list, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static LastCompletedOrderForFeedback a(LastCompletedOrderForFeedback lastCompletedOrderForFeedback, List list, ByteString byteString) {
        String str = lastCompletedOrderForFeedback.order_id;
        String str2 = lastCompletedOrderForFeedback.title;
        boolean z = lastCompletedOrderForFeedback.show_crouton;
        String str3 = lastCompletedOrderForFeedback.icon;
        lastCompletedOrderForFeedback.getClass();
        return new LastCompletedOrderForFeedback(str, str2, z, list, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LastCompletedOrderForFeedback)) {
            return false;
        }
        LastCompletedOrderForFeedback lastCompletedOrderForFeedback = (LastCompletedOrderForFeedback) obj;
        return Intrinsics.e(unknownFields(), lastCompletedOrderForFeedback.unknownFields()) && Intrinsics.e(this.order_id, lastCompletedOrderForFeedback.order_id) && Intrinsics.e(this.title, lastCompletedOrderForFeedback.title) && this.show_crouton == lastCompletedOrderForFeedback.show_crouton && Intrinsics.e(this.order_items, lastCompletedOrderForFeedback.order_items) && Intrinsics.e(this.icon, lastCompletedOrderForFeedback.icon);
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final List<RnROrderItem> getOrder_items() {
        return this.order_items;
    }

    public final boolean getShow_crouton() {
        return this.show_crouton;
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
        int iHashCode = this.icon.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37, this.title), 37, this.show_crouton), 37, this.order_items);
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
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.appsflyer.internal.k.y("show_crouton=", arrayList, this.show_crouton);
        if (!this.order_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("order_items=", arrayList, this.order_items);
        }
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "LastCompletedOrderForFeedback{", "}", null, 56);
    }

    public LastCompletedOrderForFeedback() {
        this(null, null, false, null, null, null, 63, null);
    }

    public LastCompletedOrderForFeedback(@NotNull String str, @NotNull String str2, boolean z, @NotNull List<RnROrderItem> list, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.title = str2;
        this.show_crouton = z;
        this.icon = str3;
        this.order_items = Internal.immutableCopyOf("order_items", list);
    }
}
