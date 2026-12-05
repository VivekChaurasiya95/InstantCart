package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.CreativeType;
import in.juspay.hypersdk.core.PaymentConstants;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/ShimmerCommsWidget;", "Lcom/squareup/wire/Message;", "", "", "id", "", "Lcom/swiggy/presentation/food/v2/ShimmerCommsWidget$ShimmerComm;", "shimmer_comms", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Ljava/util/List;", "getShimmer_comms", "()Ljava/util/List;", "ShimmerComm", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShimmerCommsWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ShimmerCommsWidget> ADAPTER = new ab(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ShimmerCommsWidget.class), "type.googleapis.com/swiggy.presentation.food.v2.ShimmerCommsWidget", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/shimmer_comms.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ShimmerCommsWidget$ShimmerComm#ADAPTER", jsonName = "shimmerComms", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<ShimmerComm> shimmer_comms;

    public ShimmerCommsWidget(String str, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static ShimmerCommsWidget a(ShimmerCommsWidget shimmerCommsWidget, List list, ByteString byteString) {
        String str = shimmerCommsWidget.id;
        shimmerCommsWidget.getClass();
        return new ShimmerCommsWidget(str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShimmerCommsWidget)) {
            return false;
        }
        ShimmerCommsWidget shimmerCommsWidget = (ShimmerCommsWidget) obj;
        return Intrinsics.e(unknownFields(), shimmerCommsWidget.unknownFields()) && Intrinsics.e(this.id, shimmerCommsWidget.id) && Intrinsics.e(this.shimmer_comms, shimmerCommsWidget.shimmer_comms);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ShimmerComm> getShimmer_comms() {
        return this.shimmer_comms;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.shimmer_comms.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.shimmer_comms.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("shimmer_comms=", arrayList, this.shimmer_comms);
        }
        return CollectionsKt.b0(arrayList, ", ", "ShimmerCommsWidget{", "}", null, 56);
    }

    public ShimmerCommsWidget() {
        this(null, null, null, 7, null);
    }

    public ShimmerCommsWidget(@NotNull String str, @NotNull List<ShimmerComm> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.shimmer_comms = Internal.immutableCopyOf("shimmer_comms", list);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/ShimmerCommsWidget$ShimmerComm;", "Lcom/squareup/wire/Message;", "", "", PaymentConstants.URL, "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "url_type", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/presentation/food/v2/PageType;", "page_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/PageType;Lokio/ByteString;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getUrl_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getDescription", "Lcom/swiggy/presentation/food/v2/PageType;", "getPage_type", "()Lcom/swiggy/presentation/food/v2/PageType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ShimmerComm extends Message {

        @NotNull
        public static final ProtoAdapter<ShimmerComm> ADAPTER = new bb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ShimmerComm.class), "type.googleapis.com/swiggy.presentation.food.v2.ShimmerCommsWidget.ShimmerComm", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/shimmer_comms.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String description;

        @WireField(adapter = "com.swiggy.presentation.food.v2.PageType#ADAPTER", jsonName = "pageType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final PageType page_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String url;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "urlType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final CreativeType url_type;

        public /* synthetic */ ShimmerComm(String str, CreativeType creativeType, String str2, PageType pageType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? PageType.PAGE_TYPE_INVALID.INSTANCE : pageType, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static ShimmerComm a(ShimmerComm shimmerComm, ByteString byteString) {
            String str = shimmerComm.url;
            CreativeType creativeType = shimmerComm.url_type;
            String str2 = shimmerComm.description;
            PageType pageType = shimmerComm.page_type;
            shimmerComm.getClass();
            return new ShimmerComm(str, creativeType, str2, pageType, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShimmerComm)) {
                return false;
            }
            ShimmerComm shimmerComm = (ShimmerComm) obj;
            return Intrinsics.e(unknownFields(), shimmerComm.unknownFields()) && Intrinsics.e(this.url, shimmerComm.url) && Intrinsics.e(this.url_type, shimmerComm.url_type) && Intrinsics.e(this.description, shimmerComm.description) && Intrinsics.e(this.page_type, shimmerComm.page_type);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final PageType getPage_type() {
            return this.page_type;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final CreativeType getUrl_type() {
            return this.url_type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.page_type.hashCode() + defpackage.w.b((this.url_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.url)) * 37, 37, this.description);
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
            com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
            arrayList.add("url_type=" + this.url_type);
            com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
            arrayList.add("page_type=" + this.page_type);
            return CollectionsKt.b0(arrayList, ", ", "ShimmerComm{", "}", null, 56);
        }

        public ShimmerComm() {
            this(null, null, null, null, null, 31, null);
        }

        public ShimmerComm(@NotNull String str, @NotNull CreativeType creativeType, @NotNull String str2, @NotNull PageType pageType, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.url = str;
            this.url_type = creativeType;
            this.description = str2;
            this.page_type = pageType;
        }
    }
}
