package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TablePin;", "Lcom/squareup/wire/Message;", "", "", "status", "pin", "table_no", "host_name", "restaurant_flow", "message", "parent_order_id", "Lcom/swiggy/presentation/dinersone/v1/ErrorInfo;", "error_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/ErrorInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "getPin", "getTable_no", "getHost_name", "getRestaurant_flow", "getMessage", "getParent_order_id", "Lcom/swiggy/presentation/dinersone/v1/ErrorInfo;", "getError_info", "()Lcom/swiggy/presentation/dinersone/v1/ErrorInfo;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TablePin extends Message {

    @NotNull
    public static final ProtoAdapter<TablePin> ADAPTER = new o3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TablePin.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.TablePin", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/table_pin.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ErrorInfo#ADAPTER", jsonName = "errorInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ErrorInfo error_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "hostName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String host_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentOrderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String parent_order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String pin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restaurantFlow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String restaurant_flow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tableNo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String table_no;

    public /* synthetic */ TablePin(String str, String str2, String str3, String str4, String str5, String str6, String str7, ErrorInfo errorInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? null : errorInfo, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static TablePin a(TablePin tablePin, ErrorInfo errorInfo, ByteString byteString) {
        String str = tablePin.status;
        String str2 = tablePin.pin;
        String str3 = tablePin.table_no;
        String str4 = tablePin.host_name;
        String str5 = tablePin.restaurant_flow;
        String str6 = tablePin.message;
        String str7 = tablePin.parent_order_id;
        tablePin.getClass();
        return new TablePin(str, str2, str3, str4, str5, str6, str7, errorInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TablePin)) {
            return false;
        }
        TablePin tablePin = (TablePin) obj;
        return Intrinsics.e(unknownFields(), tablePin.unknownFields()) && Intrinsics.e(this.status, tablePin.status) && Intrinsics.e(this.pin, tablePin.pin) && Intrinsics.e(this.table_no, tablePin.table_no) && Intrinsics.e(this.host_name, tablePin.host_name) && Intrinsics.e(this.restaurant_flow, tablePin.restaurant_flow) && Intrinsics.e(this.message, tablePin.message) && Intrinsics.e(this.parent_order_id, tablePin.parent_order_id) && Intrinsics.e(this.error_info, tablePin.error_info);
    }

    public final ErrorInfo getError_info() {
        return this.error_info;
    }

    @NotNull
    public final String getHost_name() {
        return this.host_name;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getParent_order_id() {
        return this.parent_order_id;
    }

    @NotNull
    public final String getPin() {
        return this.pin;
    }

    @NotNull
    public final String getRestaurant_flow() {
        return this.restaurant_flow;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTable_no() {
        return this.table_no;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status), 37, this.pin), 37, this.table_no), 37, this.host_name), 37, this.restaurant_flow), 37, this.message), 37, this.parent_order_id);
        ErrorInfo errorInfo = this.error_info;
        int iHashCode = iB + (errorInfo != null ? errorInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("status=", Internal.sanitize(this.status), arrayList);
        com.google.android.gms.internal.ads.a.v("pin=", Internal.sanitize(this.pin), arrayList);
        com.google.android.gms.internal.ads.a.v("table_no=", Internal.sanitize(this.table_no), arrayList);
        com.google.android.gms.internal.ads.a.v("host_name=", Internal.sanitize(this.host_name), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_flow=", Internal.sanitize(this.restaurant_flow), arrayList);
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        com.google.android.gms.internal.ads.a.v("parent_order_id=", Internal.sanitize(this.parent_order_id), arrayList);
        ErrorInfo errorInfo = this.error_info;
        if (errorInfo != null) {
            arrayList.add("error_info=" + errorInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "TablePin{", "}", null, 56);
    }

    public TablePin() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public TablePin(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, ErrorInfo errorInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = str;
        this.pin = str2;
        this.table_no = str3;
        this.host_name = str4;
        this.restaurant_flow = str5;
        this.message = str6;
        this.parent_order_id = str7;
        this.error_info = errorInfo;
    }
}
