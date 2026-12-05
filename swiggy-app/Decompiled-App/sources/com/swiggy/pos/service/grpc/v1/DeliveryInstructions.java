package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/DeliveryInstructions;", "Lcom/squareup/wire/Message;", "", "", "del_instructions_enabled", "", "directions_to_reach", "", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/Instruction;", "instructions", "", EditReceiverDetailsProcessor.KEY_ADDRESS_ID, "address_animation_id", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Ljava/util/List;JLjava/lang/String;Lokio/ByteString;)V", "Z", "getDel_instructions_enabled", "()Z", "Ljava/lang/String;", "getDirections_to_reach", "()Ljava/lang/String;", "J", "getAddress_id", "()J", "getAddress_id$annotations", "()V", "getAddress_animation_id", "Ljava/util/List;", "getInstructions", "()Ljava/util/List;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeliveryInstructions extends Message {

    @NotNull
    public static final ProtoAdapter<DeliveryInstructions> ADAPTER = new q(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DeliveryInstructions.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.DeliveryInstructions", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "addressAnimationId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String address_animation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "addressId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long address_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "delInstructionsEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean del_instructions_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "directionsToReach", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String directions_to_reach;

    @WireField(adapter = "com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Instruction> instructions;

    public DeliveryInstructions(boolean z, String str, List list, long j2, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? 0L : j2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DeliveryInstructions a(DeliveryInstructions deliveryInstructions, String str, List list, ByteString byteString, int i2) {
        boolean z = deliveryInstructions.del_instructions_enabled;
        if ((i2 & 2) != 0) {
            str = deliveryInstructions.directions_to_reach;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            list = deliveryInstructions.instructions;
        }
        List list2 = list;
        long j2 = deliveryInstructions.address_id;
        String str3 = deliveryInstructions.address_animation_id;
        if ((i2 & 32) != 0) {
            byteString = deliveryInstructions.unknownFields();
        }
        deliveryInstructions.getClass();
        return new DeliveryInstructions(z, str2, list2, j2, str3, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAddress_id$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeliveryInstructions)) {
            return false;
        }
        DeliveryInstructions deliveryInstructions = (DeliveryInstructions) obj;
        return Intrinsics.e(unknownFields(), deliveryInstructions.unknownFields()) && this.del_instructions_enabled == deliveryInstructions.del_instructions_enabled && Intrinsics.e(this.directions_to_reach, deliveryInstructions.directions_to_reach) && Intrinsics.e(this.instructions, deliveryInstructions.instructions) && this.address_id == deliveryInstructions.address_id && Intrinsics.e(this.address_animation_id, deliveryInstructions.address_animation_id);
    }

    @NotNull
    public final String getAddress_animation_id() {
        return this.address_animation_id;
    }

    public final long getAddress_id() {
        return this.address_id;
    }

    public final boolean getDel_instructions_enabled() {
        return this.del_instructions_enabled;
    }

    @NotNull
    public final String getDirections_to_reach() {
        return this.directions_to_reach;
    }

    @NotNull
    public final List<Instruction> getInstructions() {
        return this.instructions;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.address_animation_id.hashCode() + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.del_instructions_enabled), 37, this.directions_to_reach), 37, this.instructions), 37, this.address_id);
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
        com.appsflyer.internal.k.y("del_instructions_enabled=", arrayList, this.del_instructions_enabled);
        com.google.android.gms.internal.ads.a.v("directions_to_reach=", Internal.sanitize(this.directions_to_reach), arrayList);
        if (!this.instructions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("instructions=", arrayList, this.instructions);
        }
        com.google.android.gms.internal.ads.a.o(this.address_id, "address_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("address_animation_id=", Internal.sanitize(this.address_animation_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DeliveryInstructions{", "}", null, 56);
    }

    public DeliveryInstructions() {
        this(false, null, null, 0L, null, null, 63, null);
    }

    public DeliveryInstructions(boolean z, @NotNull String str, @NotNull List<Instruction> list, long j2, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.del_instructions_enabled = z;
        this.directions_to_reach = str;
        this.address_id = j2;
        this.address_animation_id = str2;
        this.instructions = Internal.immutableCopyOf("instructions", list);
    }
}
