package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDefaulting;", "Lcom/squareup/wire/Message;", "", "", "weighted_order_share_score", "sort_score", "Lokio/ByteString;", "unknownFields", "<init>", "(DDLokio/ByteString;)V", "D", "getWeighted_order_share_score", "()D", "getSort_score", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressDefaulting extends Message {

    @NotNull
    public static final ProtoAdapter<AddressDefaulting> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddressDefaulting.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.AddressDefaulting", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "sortScore", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final double sort_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "weightedOrderShareScore", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final double weighted_order_share_score;

    public /* synthetic */ AddressDefaulting(double d2, double d3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d2, (i2 & 2) != 0 ? 0.0d : d3, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddressDefaulting a(AddressDefaulting addressDefaulting, ByteString byteString) {
        double d2 = addressDefaulting.weighted_order_share_score;
        double d3 = addressDefaulting.sort_score;
        addressDefaulting.getClass();
        return new AddressDefaulting(d2, d3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressDefaulting)) {
            return false;
        }
        AddressDefaulting addressDefaulting = (AddressDefaulting) obj;
        return Intrinsics.e(unknownFields(), addressDefaulting.unknownFields()) && this.weighted_order_share_score == addressDefaulting.weighted_order_share_score && this.sort_score == addressDefaulting.sort_score;
    }

    public final double getSort_score() {
        return this.sort_score;
    }

    public final double getWeighted_order_share_score() {
        return this.weighted_order_share_score;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Double.hashCode(this.sort_score) + androidx.appcompat.widget.a1.b(this.weighted_order_share_score, unknownFields().hashCode() * 37, 37);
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
        com.appsflyer.internal.k.t("weighted_order_share_score=", this.weighted_order_share_score, arrayList);
        com.appsflyer.internal.k.t("sort_score=", this.sort_score, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AddressDefaulting{", "}", null, 56);
    }

    public AddressDefaulting() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 7, null);
    }

    public AddressDefaulting(double d2, double d3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.weighted_order_share_score = d2;
        this.sort_score = d3;
    }
}
