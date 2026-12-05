package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Limiter;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B}\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\u000f\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b&\u0010\u001cR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/SlotGroup;", "Lcom/squareup/wire/Message;", "", "", "id", "", EntityTileTextContainer.TITLE, "subtitle", "available_inventory_count", "available_inventory_text", "", "Lcom/swiggy/presentation/dinersone/v1/TimeSlot;", "slots", "icon_url", "", "is_slot_group_expanded", "Lcom/swiggy/gandalf/widgets/v2/Limiter;", "limiter_info", "slot_id", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Limiter;Ljava/lang/String;Lokio/ByteString;)V", "I", "getId", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getAvailable_inventory_count", "getAvailable_inventory_text", "getIcon_url", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Limiter;", "getLimiter_info", "()Lcom/swiggy/gandalf/widgets/v2/Limiter;", "getSlot_id", "Ljava/util/List;", "getSlots", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SlotGroup extends Message {

    @NotNull
    public static final ProtoAdapter<SlotGroup> ADAPTER = new j3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlotGroup.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.SlotGroup", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "availableInventoryCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int available_inventory_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availableInventoryText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String available_inventory_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSlotGroupExpanded", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean is_slot_group_expanded;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Limiter#ADAPTER", jsonName = "limiterInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Limiter limiter_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slotId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String slot_id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TimeSlot#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<TimeSlot> slots;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public SlotGroup(int i2, String str, String str2, int i3, String str3, List list, String str4, boolean z, Limiter limiter, String str5, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? EmptyList.f87280a : list, (i4 & 64) != 0 ? "" : str4, (i4 & 128) != 0 ? false : z, (i4 & 256) != 0 ? null : limiter, (i4 & 512) != 0 ? "" : str5, (i4 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static SlotGroup a(SlotGroup slotGroup, List list, Limiter limiter, ByteString byteString) {
        int i2 = slotGroup.id;
        String str = slotGroup.title;
        String str2 = slotGroup.subtitle;
        int i3 = slotGroup.available_inventory_count;
        String str3 = slotGroup.available_inventory_text;
        String str4 = slotGroup.icon_url;
        boolean z = slotGroup.is_slot_group_expanded;
        String str5 = slotGroup.slot_id;
        slotGroup.getClass();
        return new SlotGroup(i2, str, str2, i3, str3, list, str4, z, limiter, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SlotGroup)) {
            return false;
        }
        SlotGroup slotGroup = (SlotGroup) obj;
        return Intrinsics.e(unknownFields(), slotGroup.unknownFields()) && this.id == slotGroup.id && Intrinsics.e(this.title, slotGroup.title) && Intrinsics.e(this.subtitle, slotGroup.subtitle) && this.available_inventory_count == slotGroup.available_inventory_count && Intrinsics.e(this.available_inventory_text, slotGroup.available_inventory_text) && Intrinsics.e(this.slots, slotGroup.slots) && Intrinsics.e(this.icon_url, slotGroup.icon_url) && this.is_slot_group_expanded == slotGroup.is_slot_group_expanded && Intrinsics.e(this.limiter_info, slotGroup.limiter_info) && Intrinsics.e(this.slot_id, slotGroup.slot_id);
    }

    public final int getAvailable_inventory_count() {
        return this.available_inventory_count;
    }

    @NotNull
    public final String getAvailable_inventory_text() {
        return this.available_inventory_text;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    public final int getId() {
        return this.id;
    }

    public final Limiter getLimiter_info() {
        return this.limiter_info;
    }

    @NotNull
    public final String getSlot_id() {
        return this.slot_id;
    }

    @NotNull
    public final List<TimeSlot> getSlots() {
        return this.slots;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.available_inventory_count, defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.id, unknownFields().hashCode() * 37, 37), 37, this.title), 37, this.subtitle), 37), 37, this.available_inventory_text), 37, this.slots), 37, this.icon_url), 37, this.is_slot_group_expanded);
        Limiter limiter = this.limiter_info;
        int iHashCode = this.slot_id.hashCode() + ((iC + (limiter != null ? limiter.hashCode() : 0)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_slot_group_expanded, reason: from getter */
    public final boolean getIs_slot_group_expanded() {
        return this.is_slot_group_expanded;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.id, "id=", arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.appsflyer.internal.k.q(this.available_inventory_count, "available_inventory_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("available_inventory_text=", Internal.sanitize(this.available_inventory_text), arrayList);
        if (!this.slots.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("slots=", arrayList, this.slots);
        }
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        com.appsflyer.internal.k.y("is_slot_group_expanded=", arrayList, this.is_slot_group_expanded);
        Limiter limiter = this.limiter_info;
        if (limiter != null) {
            arrayList.add("limiter_info=" + limiter);
        }
        com.google.android.gms.internal.ads.a.v("slot_id=", Internal.sanitize(this.slot_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SlotGroup{", "}", null, 56);
    }

    public SlotGroup() {
        this(0, null, null, 0, null, null, null, false, null, null, null, 2047, null);
    }

    public SlotGroup(int i2, @NotNull String str, @NotNull String str2, int i3, @NotNull String str3, @NotNull List<TimeSlot> list, @NotNull String str4, boolean z, Limiter limiter, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = i2;
        this.title = str;
        this.subtitle = str2;
        this.available_inventory_count = i3;
        this.available_inventory_text = str3;
        this.icon_url = str4;
        this.is_slot_group_expanded = z;
        this.limiter_info = limiter;
        this.slot_id = str5;
        this.slots = Internal.immutableCopyOf("slots", list);
    }
}
