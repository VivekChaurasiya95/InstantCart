package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Limiter;
import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b&\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b\u0015\u0010/R&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TimeSlot;", "Lcom/squareup/wire/Message;", "", "", "time", "", "available_inventory_count", "", "slot_time", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "gender_ratio_detail", "id", "", "Lcom/swiggy/presentation/dinersone/v1/SlotInfo;", "ticket_id_ctx", "sub_text", "Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/Limiter;", "limiter", "", "is_default_selected", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IJLcom/swiggy/gandalf/widgets/v2/RichText;ILjava/util/Map;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/ContentBlock;Lcom/swiggy/gandalf/widgets/v2/Limiter;ZLokio/ByteString;)V", "Ljava/lang/String;", "getTime", "()Ljava/lang/String;", "I", "getAvailable_inventory_count", "()I", "J", "getSlot_time", "()J", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getGender_ratio_detail", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "getId", "getSub_text", "Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "getTitle", "()Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "Lcom/swiggy/gandalf/widgets/v2/Limiter;", "getLimiter", "()Lcom/swiggy/gandalf/widgets/v2/Limiter;", "Z", "()Z", "Ljava/util/Map;", "getTicket_id_ctx", "()Ljava/util/Map;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimeSlot extends Message {

    @NotNull
    public static final ProtoAdapter<TimeSlot> ADAPTER = new a4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TimeSlot.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "availableInventoryCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int available_inventory_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "genderRatioDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final RichText gender_ratio_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDefaultSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean is_default_selected;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Limiter#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Limiter limiter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "slotTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final long slot_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SlotInfo#ADAPTER", jsonName = "ticketIdCtx", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 5, tag = 6)
    @NotNull
    private final Map<String, SlotInfo> ticket_id_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String time;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ContentBlock#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ContentBlock title;

    public /* synthetic */ TimeSlot(String str, int i2, long j2, RichText richText, int i3, Map map, String str2, ContentBlock contentBlock, Limiter limiter, boolean z, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0L : j2, (i4 & 8) != 0 ? null : richText, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? kotlin.collections.p0.c() : map, (i4 & 64) == 0 ? str2 : "", (i4 & 128) != 0 ? null : contentBlock, (i4 & 256) == 0 ? limiter : null, (i4 & 512) == 0 ? z : false, (i4 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimeSlot a(TimeSlot timeSlot, RichText richText, Map map, ContentBlock contentBlock, Limiter limiter, ByteString byteString) {
        String str = timeSlot.time;
        int i2 = timeSlot.available_inventory_count;
        long j2 = timeSlot.slot_time;
        int i3 = timeSlot.id;
        String str2 = timeSlot.sub_text;
        boolean z = timeSlot.is_default_selected;
        timeSlot.getClass();
        return new TimeSlot(str, i2, j2, richText, i3, map, str2, contentBlock, limiter, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeSlot)) {
            return false;
        }
        TimeSlot timeSlot = (TimeSlot) obj;
        return Intrinsics.e(unknownFields(), timeSlot.unknownFields()) && Intrinsics.e(this.time, timeSlot.time) && this.available_inventory_count == timeSlot.available_inventory_count && this.slot_time == timeSlot.slot_time && Intrinsics.e(this.gender_ratio_detail, timeSlot.gender_ratio_detail) && this.id == timeSlot.id && Intrinsics.e(this.ticket_id_ctx, timeSlot.ticket_id_ctx) && Intrinsics.e(this.sub_text, timeSlot.sub_text) && Intrinsics.e(this.title, timeSlot.title) && Intrinsics.e(this.limiter, timeSlot.limiter) && this.is_default_selected == timeSlot.is_default_selected;
    }

    public final int getAvailable_inventory_count() {
        return this.available_inventory_count;
    }

    public final RichText getGender_ratio_detail() {
        return this.gender_ratio_detail;
    }

    public final int getId() {
        return this.id;
    }

    public final Limiter getLimiter() {
        return this.limiter;
    }

    public final long getSlot_time() {
        return this.slot_time;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final Map<String, SlotInfo> getTicket_id_ctx() {
        return this.ticket_id_ctx;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public final ContentBlock getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.available_inventory_count, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.time), 37), 37, this.slot_time);
        RichText richText = this.gender_ratio_detail;
        int iB = defpackage.w.b(androidx.activity.a.d(this.ticket_id_ctx, androidx.camera.camera2.internal.l.b(this.id, (iC + (richText != null ? richText.hashCode() : 0)) * 37, 37), 37), 37, this.sub_text);
        ContentBlock contentBlock = this.title;
        int iHashCode = (iB + (contentBlock != null ? contentBlock.hashCode() : 0)) * 37;
        Limiter limiter = this.limiter;
        int iHashCode2 = Boolean.hashCode(this.is_default_selected) + ((iHashCode + (limiter != null ? limiter.hashCode() : 0)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_default_selected, reason: from getter */
    public final boolean getIs_default_selected() {
        return this.is_default_selected;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("time=", Internal.sanitize(this.time), arrayList);
        com.appsflyer.internal.k.q(this.available_inventory_count, "available_inventory_count=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.slot_time, "slot_time=", arrayList);
        RichText richText = this.gender_ratio_detail;
        if (richText != null) {
            arrayList.add("gender_ratio_detail=" + richText);
        }
        com.appsflyer.internal.k.q(this.id, "id=", arrayList);
        if (!this.ticket_id_ctx.isEmpty()) {
            com.swiggy.assure.v1.x0.A("ticket_id_ctx=", this.ticket_id_ctx, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        ContentBlock contentBlock = this.title;
        if (contentBlock != null) {
            arrayList.add("title=" + contentBlock);
        }
        Limiter limiter = this.limiter;
        if (limiter != null) {
            arrayList.add("limiter=" + limiter);
        }
        com.appsflyer.internal.k.y("is_default_selected=", arrayList, this.is_default_selected);
        return CollectionsKt.b0(arrayList, ", ", "TimeSlot{", "}", null, 56);
    }

    public TimeSlot() {
        this(null, 0, 0L, null, 0, null, null, null, null, false, null, 2047, null);
    }

    public TimeSlot(@NotNull String str, int i2, long j2, RichText richText, int i3, @NotNull Map<String, SlotInfo> map, @NotNull String str2, ContentBlock contentBlock, Limiter limiter, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.time = str;
        this.available_inventory_count = i2;
        this.slot_time = j2;
        this.gender_ratio_detail = richText;
        this.id = i3;
        this.sub_text = str2;
        this.title = contentBlock;
        this.limiter = limiter;
        this.is_default_selected = z;
        this.ticket_id_ctx = Internal.immutableCopyOf("ticket_id_ctx", map);
    }
}
