package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/DynamicSla;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/SlaInfo;", "sla_list", "", "flip_duration_in_milli_seconds", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;ILokio/ByteString;)V", "I", "getFlip_duration_in_milli_seconds", "()I", "Ljava/util/List;", "getSla_list", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicSla extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicSla> ADAPTER = new o3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicSla.class), "type.googleapis.com/swiggy.presentation.food.v2.DynamicSla", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "flipDurationInMilliSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int flip_duration_in_milli_seconds;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SlaInfo#ADAPTER", jsonName = "slaList", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<SlaInfo> sla_list;

    public DynamicSla(List list, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? EmptyList.f87280a : list, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static DynamicSla a(DynamicSla dynamicSla, List list, ByteString byteString) {
        int i2 = dynamicSla.flip_duration_in_milli_seconds;
        dynamicSla.getClass();
        return new DynamicSla(list, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicSla)) {
            return false;
        }
        DynamicSla dynamicSla = (DynamicSla) obj;
        return Intrinsics.e(unknownFields(), dynamicSla.unknownFields()) && Intrinsics.e(this.sla_list, dynamicSla.sla_list) && this.flip_duration_in_milli_seconds == dynamicSla.flip_duration_in_milli_seconds;
    }

    public final int getFlip_duration_in_milli_seconds() {
        return this.flip_duration_in_milli_seconds;
    }

    @NotNull
    public final List<SlaInfo> getSla_list() {
        return this.sla_list;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.flip_duration_in_milli_seconds) + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.sla_list);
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
        if (!this.sla_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("sla_list=", arrayList, this.sla_list);
        }
        com.appsflyer.internal.k.q(this.flip_duration_in_milli_seconds, "flip_duration_in_milli_seconds=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DynamicSla{", "}", null, 56);
    }

    public DynamicSla(@NotNull List<SlaInfo> list, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.flip_duration_in_milli_seconds = i2;
        this.sla_list = Internal.immutableCopyOf("sla_list", list);
    }

    public DynamicSla() {
        this(null, 0, null, 7, null);
    }
}
