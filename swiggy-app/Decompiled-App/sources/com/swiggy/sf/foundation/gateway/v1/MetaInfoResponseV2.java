package com.swiggy.sf.foundation.gateway.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/MetaInfoResponseV2;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/sf/foundation/gateway/v1/ModuleV2;", "modules", "Lcom/swiggy/sf/foundation/gateway/v1/OrderInfo;", "order_info", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/sf/foundation/gateway/v1/OrderInfo;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/OrderInfo;", "getOrder_info", "()Lcom/swiggy/sf/foundation/gateway/v1/OrderInfo;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "Ljava/util/List;", "getModules", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MetaInfoResponseV2 extends Message {

    @NotNull
    public static final ProtoAdapter<MetaInfoResponseV2> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MetaInfoResponseV2.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.MetaInfoResponseV2", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/ratings_context.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.ModuleV2#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<ModuleV2> modules;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.OrderInfo#ADAPTER", jsonName = "orderInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final OrderInfo order_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    public MetaInfoResponseV2(List list, OrderInfo orderInfo, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : orderInfo, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static MetaInfoResponseV2 a(MetaInfoResponseV2 metaInfoResponseV2, List list, OrderInfo orderInfo, ByteString byteString) {
        String str = metaInfoResponseV2.title;
        String str2 = metaInfoResponseV2.description;
        metaInfoResponseV2.getClass();
        return new MetaInfoResponseV2(list, orderInfo, str, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MetaInfoResponseV2)) {
            return false;
        }
        MetaInfoResponseV2 metaInfoResponseV2 = (MetaInfoResponseV2) obj;
        return Intrinsics.e(unknownFields(), metaInfoResponseV2.unknownFields()) && Intrinsics.e(this.modules, metaInfoResponseV2.modules) && Intrinsics.e(this.order_info, metaInfoResponseV2.order_info) && Intrinsics.e(this.title, metaInfoResponseV2.title) && Intrinsics.e(this.description, metaInfoResponseV2.description);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<ModuleV2> getModules() {
        return this.modules;
    }

    public final OrderInfo getOrder_info() {
        return this.order_info;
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
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.modules);
        OrderInfo orderInfo = this.order_info;
        int iHashCode = this.description.hashCode() + defpackage.w.b((iD + (orderInfo != null ? orderInfo.hashCode() : 0)) * 37, 37, this.title);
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
        if (!this.modules.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("modules=", arrayList, this.modules);
        }
        OrderInfo orderInfo = this.order_info;
        if (orderInfo != null) {
            arrayList.add("order_info=" + orderInfo);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MetaInfoResponseV2{", "}", null, 56);
    }

    public MetaInfoResponseV2(@NotNull List<ModuleV2> list, OrderInfo orderInfo, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_info = orderInfo;
        this.title = str;
        this.description = str2;
        this.modules = Internal.immutableCopyOf("modules", list);
    }

    public MetaInfoResponseV2() {
        this(null, null, null, null, null, 31, null);
    }
}
