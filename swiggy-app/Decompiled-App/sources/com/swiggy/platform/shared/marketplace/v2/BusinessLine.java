package com.swiggy.platform.shared.marketplace.v2;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u000f\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v2/BusinessLine;", "Lcom/squareup/wire/Message;", "", "", "id", "", "active_market_place_ids", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getDescription", "Ljava/util/List;", "getActive_market_place_ids", "()Ljava/util/List;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BusinessLine extends Message {

    @NotNull
    public static final ProtoAdapter<BusinessLine> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(BusinessLine.class), "type.googleapis.com/swiggy.platform.shared.marketplace.v2.BusinessLine", Syntax.PROTO_3, null, "swiggy/platform/shared/marketplace/v2/business_line.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "activeMarketPlaceIds", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> active_market_place_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    public BusinessLine(String str, List list, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static BusinessLine a(BusinessLine businessLine, ByteString byteString) {
        String str = businessLine.id;
        List<String> list = businessLine.active_market_place_ids;
        String str2 = businessLine.description;
        businessLine.getClass();
        return new BusinessLine(str, list, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BusinessLine)) {
            return false;
        }
        BusinessLine businessLine = (BusinessLine) obj;
        return Intrinsics.e(unknownFields(), businessLine.unknownFields()) && Intrinsics.e(this.id, businessLine.id) && Intrinsics.e(this.active_market_place_ids, businessLine.active_market_place_ids) && Intrinsics.e(this.description, businessLine.description);
    }

    @NotNull
    public final List<String> getActive_market_place_ids() {
        return this.active_market_place_ids;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.description.hashCode() + l.d(w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.active_market_place_ids);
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
        if (!this.active_market_place_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("active_market_place_ids=", Internal.sanitize(this.active_market_place_ids), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "BusinessLine{", "}", null, 56);
    }

    public BusinessLine() {
        this(null, null, null, null, 15, null);
    }

    public BusinessLine(@NotNull String str, @NotNull List<String> list, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.description = str2;
        this.active_market_place_ids = Internal.immutableCopyOf("active_market_place_ids", list);
    }
}
