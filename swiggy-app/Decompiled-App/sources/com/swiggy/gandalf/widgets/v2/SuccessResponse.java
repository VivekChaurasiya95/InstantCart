package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B¹\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0012\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b/\u0010.R\u001a\u0010\u0016\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b0\u0010+R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b1\u0010\"R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u001a\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010)\u001a\u0004\b\u001a\u0010+R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b5\u0010\"R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u00108R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b9\u00108R&\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuccessResponse;", "Lcom/squareup/wire/Message;", "", "", "status_message", "Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "page_offset", "", "Lcom/swiggy/gandalf/widgets/v2/CardInfo;", "cards", "Lcom/swiggy/gandalf/widgets/v2/Communication;", "communication", "", "first_offset_request", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "ribbons", "", "cache_expiry_time", "next_fetch", "", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse$PageConfigs;", "configs", "has_footer", "encoded_irctc_info", "", "search_results_offset", "is_onboarded", "poi_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PageOffset;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Communication;ZLjava/util/List;IILjava/util/Map;ZLjava/lang/String;JZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus_message", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "getPage_offset", "()Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "Lcom/swiggy/gandalf/widgets/v2/Communication;", "getCommunication", "()Lcom/swiggy/gandalf/widgets/v2/Communication;", "Z", "getFirst_offset_request", "()Z", "I", "getCache_expiry_time", "()I", "getNext_fetch", "getHas_footer", "getEncoded_irctc_info", "J", "getSearch_results_offset", "()J", "getPoi_type", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "getRibbons", "Ljava/util/Map;", "getConfigs", "()Ljava/util/Map;", "PageConfigs", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuccessResponse extends Message {

    @NotNull
    public static final ProtoAdapter<SuccessResponse> ADAPTER = new gn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SuccessResponse.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "cacheExpiryTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int cache_expiry_time;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<CardInfo> cards;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Communication#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Communication communication;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuccessResponse$PageConfigs#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 8, tag = 9)
    @NotNull
    private final Map<String, PageConfigs> configs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "encodedIrctcInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String encoded_irctc_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "firstOffsetRequest", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean first_offset_request;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasFooter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean has_footer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOnboarded", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean is_onboarded;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "nextFetch", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int next_fetch;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PageOffset#ADAPTER", jsonName = "pageOffset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final PageOffset page_offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "poiType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String poi_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Ribbon> ribbons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "searchResultsOffset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final long search_results_offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String status_message;

    public SuccessResponse(String str, PageOffset pageOffset, List list, Communication communication, boolean z, List list2, int i2, int i3, Map map, boolean z2, String str2, long j2, boolean z3, String str3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? null : pageOffset, (i4 & 4) != 0 ? EmptyList.f87280a : list, (i4 & 8) == 0 ? communication : null, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? EmptyList.f87280a : list2, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? kotlin.collections.p0.c() : map, (i4 & 512) != 0 ? false : z2, (i4 & 1024) != 0 ? "" : str2, (i4 & Barcode.FORMAT_PDF417) != 0 ? 0L : j2, (i4 & 4096) != 0 ? false : z3, (i4 & 8192) == 0 ? str3 : "", (i4 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static SuccessResponse a(SuccessResponse successResponse, PageOffset pageOffset, List list, Communication communication, List list2, Map map, ByteString byteString) {
        String str = successResponse.status_message;
        boolean z = successResponse.first_offset_request;
        int i2 = successResponse.cache_expiry_time;
        int i3 = successResponse.next_fetch;
        boolean z2 = successResponse.has_footer;
        String str2 = successResponse.encoded_irctc_info;
        long j2 = successResponse.search_results_offset;
        boolean z3 = successResponse.is_onboarded;
        String str3 = successResponse.poi_type;
        successResponse.getClass();
        return new SuccessResponse(str, pageOffset, list, communication, z, list2, i2, i3, map, z2, str2, j2, z3, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuccessResponse)) {
            return false;
        }
        SuccessResponse successResponse = (SuccessResponse) obj;
        return Intrinsics.e(unknownFields(), successResponse.unknownFields()) && Intrinsics.e(this.status_message, successResponse.status_message) && Intrinsics.e(this.page_offset, successResponse.page_offset) && Intrinsics.e(this.cards, successResponse.cards) && Intrinsics.e(this.communication, successResponse.communication) && this.first_offset_request == successResponse.first_offset_request && Intrinsics.e(this.ribbons, successResponse.ribbons) && this.cache_expiry_time == successResponse.cache_expiry_time && this.next_fetch == successResponse.next_fetch && Intrinsics.e(this.configs, successResponse.configs) && this.has_footer == successResponse.has_footer && Intrinsics.e(this.encoded_irctc_info, successResponse.encoded_irctc_info) && this.search_results_offset == successResponse.search_results_offset && this.is_onboarded == successResponse.is_onboarded && Intrinsics.e(this.poi_type, successResponse.poi_type);
    }

    public final int getCache_expiry_time() {
        return this.cache_expiry_time;
    }

    @NotNull
    public final List<CardInfo> getCards() {
        return this.cards;
    }

    public final Communication getCommunication() {
        return this.communication;
    }

    @NotNull
    public final Map<String, PageConfigs> getConfigs() {
        return this.configs;
    }

    @NotNull
    public final String getEncoded_irctc_info() {
        return this.encoded_irctc_info;
    }

    public final boolean getFirst_offset_request() {
        return this.first_offset_request;
    }

    public final boolean getHas_footer() {
        return this.has_footer;
    }

    public final int getNext_fetch() {
        return this.next_fetch;
    }

    public final PageOffset getPage_offset() {
        return this.page_offset;
    }

    @NotNull
    public final String getPoi_type() {
        return this.poi_type;
    }

    @NotNull
    public final List<Ribbon> getRibbons() {
        return this.ribbons;
    }

    public final long getSearch_results_offset() {
        return this.search_results_offset;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status_message);
        PageOffset pageOffset = this.page_offset;
        int iD = androidx.camera.camera2.internal.l.d((iB + (pageOffset != null ? pageOffset.hashCode() : 0)) * 37, 37, this.cards);
        Communication communication = this.communication;
        int iHashCode = this.poi_type.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.c(androidx.activity.a.d(this.configs, androidx.camera.camera2.internal.l.b(this.next_fetch, androidx.camera.camera2.internal.l.b(this.cache_expiry_time, androidx.camera.camera2.internal.l.d(defpackage.w.c((iD + (communication != null ? communication.hashCode() : 0)) * 37, 37, this.first_offset_request), 37, this.ribbons), 37), 37), 37), 37, this.has_footer), 37, this.encoded_irctc_info), 37, this.search_results_offset), 37, this.is_onboarded);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_onboarded, reason: from getter */
    public final boolean getIs_onboarded() {
        return this.is_onboarded;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
        PageOffset pageOffset = this.page_offset;
        if (pageOffset != null) {
            arrayList.add("page_offset=" + pageOffset);
        }
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        Communication communication = this.communication;
        if (communication != null) {
            arrayList.add("communication=" + communication);
        }
        com.appsflyer.internal.k.y("first_offset_request=", arrayList, this.first_offset_request);
        if (!this.ribbons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ribbons=", arrayList, this.ribbons);
        }
        com.appsflyer.internal.k.q(this.cache_expiry_time, "cache_expiry_time=", arrayList);
        com.appsflyer.internal.k.q(this.next_fetch, "next_fetch=", arrayList);
        if (!this.configs.isEmpty()) {
            com.swiggy.assure.v1.x0.A("configs=", this.configs, arrayList);
        }
        com.appsflyer.internal.k.y("has_footer=", arrayList, this.has_footer);
        com.google.android.gms.internal.ads.a.v("encoded_irctc_info=", Internal.sanitize(this.encoded_irctc_info), arrayList);
        com.google.android.gms.internal.ads.a.o(this.search_results_offset, "search_results_offset=", arrayList);
        com.appsflyer.internal.k.y("is_onboarded=", arrayList, this.is_onboarded);
        com.google.android.gms.internal.ads.a.v("poi_type=", Internal.sanitize(this.poi_type), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SuccessResponse{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuccessResponse$PageConfigs;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/Card;", "config_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getConfig_info", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PageConfigs extends Message {

        @NotNull
        public static final ProtoAdapter<PageConfigs> ADAPTER = new hn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PageConfigs.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SuccessResponse.PageConfigs", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/response.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", jsonName = "configInfo", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<Card> config_info;

        public PageConfigs(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PageConfigs)) {
                return false;
            }
            PageConfigs pageConfigs = (PageConfigs) obj;
            return Intrinsics.e(unknownFields(), pageConfigs.unknownFields()) && Intrinsics.e(this.config_info, pageConfigs.config_info);
        }

        @NotNull
        public final List<Card> getConfig_info() {
            return this.config_info;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.config_info.hashCode() + (unknownFields().hashCode() * 37);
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
            if (!this.config_info.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("config_info=", arrayList, this.config_info);
            }
            return CollectionsKt.b0(arrayList, ", ", "PageConfigs{", "}", null, 56);
        }

        public PageConfigs() {
            this(null, null, 3, null);
        }

        public PageConfigs(@NotNull List<Card> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.config_info = Internal.immutableCopyOf("config_info", list);
        }
    }

    public SuccessResponse() {
        this(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null);
    }

    public SuccessResponse(@NotNull String str, PageOffset pageOffset, @NotNull List<CardInfo> list, Communication communication, boolean z, @NotNull List<Ribbon> list2, int i2, int i3, @NotNull Map<String, PageConfigs> map, boolean z2, @NotNull String str2, long j2, boolean z3, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_message = str;
        this.page_offset = pageOffset;
        this.communication = communication;
        this.first_offset_request = z;
        this.cache_expiry_time = i2;
        this.next_fetch = i3;
        this.has_footer = z2;
        this.encoded_irctc_info = str2;
        this.search_results_offset = j2;
        this.is_onboarded = z3;
        this.poi_type = str3;
        this.cards = Internal.immutableCopyOf("cards", list);
        this.ribbons = Internal.immutableCopyOf("ribbons", list2);
        this.configs = Internal.immutableCopyOf("configs", map);
    }
}
