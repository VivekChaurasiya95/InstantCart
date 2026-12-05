package com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u00ad\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b%\u0010$R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001a\u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b)\u0010$R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b-\u0010\u001eR\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b2\u00103R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/Instruction;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, "instruction_summary", "instructor_text", "", "preferred", "selected", "", "incompatible_instruction_ids", "active_icon_url_id", "inactive_icon_url_id", "conditional_text", "eligible", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "type", "rider_text", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "stage", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "instructor_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;Ljava/lang/String;Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "getInstruction_summary", "getInstructor_text", "Z", "getPreferred", "()Z", "getSelected", "getActive_icon_url_id", "getInactive_icon_url_id", "getConditional_text", "getEligible", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "getType", "()Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionType;", "getRider_text", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "getStage", "()Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructionStage;", "Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "getInstructor_type", "()Lcom/swiggy/delivery/deliverycontroller/deliveryinstructor/v1/InstructorType;", "Ljava/util/List;", "getIncompatible_instruction_ids", "()Ljava/util/List;", "delivery-instructor"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Instruction extends Message {

    @NotNull
    public static final ProtoAdapter<Instruction> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(Instruction.class), "type.googleapis.com/swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction", Syntax.PROTO_3, null, "swiggy/delivery/deliverycontroller/deliveryinstructor/v1/delivery_instructor_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "activeIconUrlId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String active_icon_url_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "conditionalText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String conditional_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean eligible;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "inactiveIconUrlId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String inactive_icon_url_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "incompatibleInstructionIds", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<String> incompatible_instruction_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "instructionSummary", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String instruction_summary;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "instructorText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String instructor_text;

    @WireField(adapter = "com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructorType#ADAPTER", jsonName = "instructorType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final InstructorType instructor_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean preferred;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "riderText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String rider_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean selected;

    @WireField(adapter = "com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructionStage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final InstructionStage stage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructionType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final InstructionType type;

    public Instruction(String str, String str2, String str3, String str4, boolean z, boolean z2, List list, String str5, String str6, String str7, boolean z3, InstructionType instructionType, String str8, InstructionStage instructionStage, InstructorType instructorType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) == 0 ? z3 : false, (i2 & Barcode.FORMAT_PDF417) != 0 ? InstructionType.INSTRUCTION_TYPE_INVALID.INSTANCE : instructionType, (i2 & 4096) == 0 ? str8 : "", (i2 & 8192) != 0 ? InstructionStage.INSTRUCTION_STAGE_INVALID.INSTANCE : instructionStage, (i2 & 16384) != 0 ? InstructorType.INSTRUCTOR_TYPE_INVALID.INSTANCE : instructorType, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static Instruction a(Instruction instruction, ByteString byteString) {
        String str = instruction.id;
        String str2 = instruction.title;
        String str3 = instruction.instruction_summary;
        String str4 = instruction.instructor_text;
        boolean z = instruction.preferred;
        boolean z2 = instruction.selected;
        List<String> list = instruction.incompatible_instruction_ids;
        String str5 = instruction.active_icon_url_id;
        String str6 = instruction.inactive_icon_url_id;
        String str7 = instruction.conditional_text;
        boolean z3 = instruction.eligible;
        InstructionType instructionType = instruction.type;
        String str8 = instruction.rider_text;
        InstructionStage instructionStage = instruction.stage;
        InstructorType instructorType = instruction.instructor_type;
        instruction.getClass();
        return new Instruction(str, str2, str3, str4, z, z2, list, str5, str6, str7, z3, instructionType, str8, instructionStage, instructorType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Instruction)) {
            return false;
        }
        Instruction instruction = (Instruction) obj;
        return Intrinsics.e(unknownFields(), instruction.unknownFields()) && Intrinsics.e(this.id, instruction.id) && Intrinsics.e(this.title, instruction.title) && Intrinsics.e(this.instruction_summary, instruction.instruction_summary) && Intrinsics.e(this.instructor_text, instruction.instructor_text) && this.preferred == instruction.preferred && this.selected == instruction.selected && Intrinsics.e(this.incompatible_instruction_ids, instruction.incompatible_instruction_ids) && Intrinsics.e(this.active_icon_url_id, instruction.active_icon_url_id) && Intrinsics.e(this.inactive_icon_url_id, instruction.inactive_icon_url_id) && Intrinsics.e(this.conditional_text, instruction.conditional_text) && this.eligible == instruction.eligible && Intrinsics.e(this.type, instruction.type) && Intrinsics.e(this.rider_text, instruction.rider_text) && Intrinsics.e(this.stage, instruction.stage) && Intrinsics.e(this.instructor_type, instruction.instructor_type);
    }

    @NotNull
    public final String getActive_icon_url_id() {
        return this.active_icon_url_id;
    }

    @NotNull
    public final String getConditional_text() {
        return this.conditional_text;
    }

    public final boolean getEligible() {
        return this.eligible;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getInactive_icon_url_id() {
        return this.inactive_icon_url_id;
    }

    @NotNull
    public final List<String> getIncompatible_instruction_ids() {
        return this.incompatible_instruction_ids;
    }

    @NotNull
    public final String getInstruction_summary() {
        return this.instruction_summary;
    }

    @NotNull
    public final String getInstructor_text() {
        return this.instructor_text;
    }

    @NotNull
    public final InstructorType getInstructor_type() {
        return this.instructor_type;
    }

    public final boolean getPreferred() {
        return this.preferred;
    }

    @NotNull
    public final String getRider_text() {
        return this.rider_text;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final InstructionStage getStage() {
        return this.stage;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final InstructionType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.instructor_type.hashCode() + ((this.stage.hashCode() + w.b((this.type.hashCode() + w.c(w.b(w.b(w.b(l.d(w.c(w.c(w.b(w.b(w.b(w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title), 37, this.instruction_summary), 37, this.instructor_text), 37, this.preferred), 37, this.selected), 37, this.incompatible_instruction_ids), 37, this.active_icon_url_id), 37, this.inactive_icon_url_id), 37, this.conditional_text), 37, this.eligible)) * 37, 37, this.rider_text)) * 37);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("instruction_summary=", Internal.sanitize(this.instruction_summary), arrayList);
        com.google.android.gms.internal.ads.a.v("instructor_text=", Internal.sanitize(this.instructor_text), arrayList);
        k.y("preferred=", arrayList, this.preferred);
        k.y("selected=", arrayList, this.selected);
        if (!this.incompatible_instruction_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("incompatible_instruction_ids=", Internal.sanitize(this.incompatible_instruction_ids), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("active_icon_url_id=", Internal.sanitize(this.active_icon_url_id), arrayList);
        com.google.android.gms.internal.ads.a.v("inactive_icon_url_id=", Internal.sanitize(this.inactive_icon_url_id), arrayList);
        com.google.android.gms.internal.ads.a.v("conditional_text=", Internal.sanitize(this.conditional_text), arrayList);
        k.y("eligible=", arrayList, this.eligible);
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("rider_text=", Internal.sanitize(this.rider_text), arrayList);
        arrayList.add("stage=" + this.stage);
        arrayList.add("instructor_type=" + this.instructor_type);
        return CollectionsKt.b0(arrayList, ", ", "Instruction{", "}", null, 56);
    }

    public Instruction() {
        this(null, null, null, null, false, false, null, null, null, null, false, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public Instruction(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull List<String> list, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z3, @NotNull InstructionType instructionType, @NotNull String str8, @NotNull InstructionStage instructionStage, @NotNull InstructorType instructorType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.instruction_summary = str3;
        this.instructor_text = str4;
        this.preferred = z;
        this.selected = z2;
        this.active_icon_url_id = str5;
        this.inactive_icon_url_id = str6;
        this.conditional_text = str7;
        this.eligible = z3;
        this.type = instructionType;
        this.rider_text = str8;
        this.stage = instructionStage;
        this.instructor_type = instructorType;
        this.incompatible_instruction_ids = Internal.immutableCopyOf("incompatible_instruction_ids", list);
    }
}
