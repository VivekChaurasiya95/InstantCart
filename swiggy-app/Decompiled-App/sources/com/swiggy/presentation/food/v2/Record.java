package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/Record;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/RecordInfo;", "name", "designation", "reading", "", "", "record_info_map", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/RecordInfo;Lcom/swiggy/presentation/food/v2/RecordInfo;Lcom/swiggy/presentation/food/v2/RecordInfo;Ljava/util/Map;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/RecordInfo;", "getName", "()Lcom/swiggy/presentation/food/v2/RecordInfo;", "getName$annotations", "()V", "getDesignation", "getDesignation$annotations", "getReading", "getReading$annotations", "Ljava/util/Map;", "getRecord_info_map", "()Ljava/util/Map;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Record extends Message {

    @NotNull
    public static final ProtoAdapter<Record> ADAPTER = new l9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Record.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RecordInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final RecordInfo designation;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RecordInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RecordInfo name;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RecordInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final RecordInfo reading;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RecordInfo#ADAPTER", jsonName = "recordInfoMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 3, tag = 4)
    @NotNull
    private final Map<String, RecordInfo> record_info_map;

    public /* synthetic */ Record(RecordInfo recordInfo, RecordInfo recordInfo2, RecordInfo recordInfo3, Map map, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : recordInfo, (i2 & 2) != 0 ? null : recordInfo2, (i2 & 4) != 0 ? null : recordInfo3, (i2 & 8) != 0 ? kotlin.collections.p0.c() : map, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getDesignation$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getName$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getReading$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Record)) {
            return false;
        }
        Record record = (Record) obj;
        return Intrinsics.e(unknownFields(), record.unknownFields()) && Intrinsics.e(this.name, record.name) && Intrinsics.e(this.designation, record.designation) && Intrinsics.e(this.reading, record.reading) && Intrinsics.e(this.record_info_map, record.record_info_map);
    }

    public final RecordInfo getDesignation() {
        return this.designation;
    }

    public final RecordInfo getName() {
        return this.name;
    }

    public final RecordInfo getReading() {
        return this.reading;
    }

    @NotNull
    public final Map<String, RecordInfo> getRecord_info_map() {
        return this.record_info_map;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        RecordInfo recordInfo = this.name;
        int iHashCode2 = (iHashCode + (recordInfo != null ? recordInfo.hashCode() : 0)) * 37;
        RecordInfo recordInfo2 = this.designation;
        int iHashCode3 = (iHashCode2 + (recordInfo2 != null ? recordInfo2.hashCode() : 0)) * 37;
        RecordInfo recordInfo3 = this.reading;
        int iHashCode4 = this.record_info_map.hashCode() + ((iHashCode3 + (recordInfo3 != null ? recordInfo3.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        RecordInfo recordInfo = this.name;
        if (recordInfo != null) {
            arrayList.add("name=" + recordInfo);
        }
        RecordInfo recordInfo2 = this.designation;
        if (recordInfo2 != null) {
            arrayList.add("designation=" + recordInfo2);
        }
        RecordInfo recordInfo3 = this.reading;
        if (recordInfo3 != null) {
            arrayList.add("reading=" + recordInfo3);
        }
        if (!this.record_info_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("record_info_map=", this.record_info_map, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Record{", "}", null, 56);
    }

    public Record() {
        this(null, null, null, null, null, 31, null);
    }

    public Record(RecordInfo recordInfo, RecordInfo recordInfo2, RecordInfo recordInfo3, @NotNull Map<String, RecordInfo> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = recordInfo;
        this.designation = recordInfo2;
        this.reading = recordInfo3;
        this.record_info_map = Internal.immutableCopyOf("record_info_map", map);
    }
}
