package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/swiggy/im/v1/ItemPassDetails;", "Lcom/squareup/wire/Message;", "", "", "pass_id", "", "validity_in_days", "max_usage", "max_selectable_items", "Lcom/swiggy/im/v1/ItemPassDetails$ToastComms;", "maximum_items_selected_comms", "disabled_item_selected_comms", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IIILcom/swiggy/im/v1/ItemPassDetails$ToastComms;Lcom/swiggy/im/v1/ItemPassDetails$ToastComms;Lokio/ByteString;)V", "Ljava/lang/String;", "getPass_id", "()Ljava/lang/String;", "I", "getValidity_in_days", "()I", "getMax_usage", "getMax_selectable_items", "Lcom/swiggy/im/v1/ItemPassDetails$ToastComms;", "getMaximum_items_selected_comms", "()Lcom/swiggy/im/v1/ItemPassDetails$ToastComms;", "getDisabled_item_selected_comms", "ToastComms", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemPassDetails extends Message {

    @NotNull
    public static final ProtoAdapter<ItemPassDetails> ADAPTER = new b2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemPassDetails.class), "type.googleapis.com/swiggy.im.v1.ItemPassDetails", Syntax.PROTO_3, null, "swiggy/im/v1/item_pass.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.ItemPassDetails$ToastComms#ADAPTER", jsonName = "disabledItemSelectedComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ToastComms disabled_item_selected_comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxSelectableItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int max_selectable_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxUsage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int max_usage;

    @WireField(adapter = "com.swiggy.im.v1.ItemPassDetails$ToastComms#ADAPTER", jsonName = "maximumItemsSelectedComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ToastComms maximum_items_selected_comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "passId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String pass_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "validityInDays", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int validity_in_days;

    public /* synthetic */ ItemPassDetails(String str, int i2, int i3, int i4, ToastComms toastComms, ToastComms toastComms2, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? null : toastComms, (i5 & 32) != 0 ? null : toastComms2, (i5 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemPassDetails a(ItemPassDetails itemPassDetails, ToastComms toastComms, ToastComms toastComms2, ByteString byteString) {
        String str = itemPassDetails.pass_id;
        int i2 = itemPassDetails.validity_in_days;
        int i3 = itemPassDetails.max_usage;
        int i4 = itemPassDetails.max_selectable_items;
        itemPassDetails.getClass();
        return new ItemPassDetails(str, i2, i3, i4, toastComms, toastComms2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemPassDetails)) {
            return false;
        }
        ItemPassDetails itemPassDetails = (ItemPassDetails) obj;
        return Intrinsics.e(unknownFields(), itemPassDetails.unknownFields()) && Intrinsics.e(this.pass_id, itemPassDetails.pass_id) && this.validity_in_days == itemPassDetails.validity_in_days && this.max_usage == itemPassDetails.max_usage && this.max_selectable_items == itemPassDetails.max_selectable_items && Intrinsics.e(this.maximum_items_selected_comms, itemPassDetails.maximum_items_selected_comms) && Intrinsics.e(this.disabled_item_selected_comms, itemPassDetails.disabled_item_selected_comms);
    }

    public final ToastComms getDisabled_item_selected_comms() {
        return this.disabled_item_selected_comms;
    }

    public final int getMax_selectable_items() {
        return this.max_selectable_items;
    }

    public final int getMax_usage() {
        return this.max_usage;
    }

    public final ToastComms getMaximum_items_selected_comms() {
        return this.maximum_items_selected_comms;
    }

    @NotNull
    public final String getPass_id() {
        return this.pass_id;
    }

    public final int getValidity_in_days() {
        return this.validity_in_days;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.max_selectable_items, androidx.camera.camera2.internal.l.b(this.max_usage, androidx.camera.camera2.internal.l.b(this.validity_in_days, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.pass_id), 37), 37), 37);
        ToastComms toastComms = this.maximum_items_selected_comms;
        int iHashCode = (iB + (toastComms != null ? toastComms.hashCode() : 0)) * 37;
        ToastComms toastComms2 = this.disabled_item_selected_comms;
        int iHashCode2 = iHashCode + (toastComms2 != null ? toastComms2.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("pass_id=", Internal.sanitize(this.pass_id), arrayList);
        com.appsflyer.internal.k.q(this.validity_in_days, "validity_in_days=", arrayList);
        com.appsflyer.internal.k.q(this.max_usage, "max_usage=", arrayList);
        com.appsflyer.internal.k.q(this.max_selectable_items, "max_selectable_items=", arrayList);
        ToastComms toastComms = this.maximum_items_selected_comms;
        if (toastComms != null) {
            arrayList.add("maximum_items_selected_comms=" + toastComms);
        }
        ToastComms toastComms2 = this.disabled_item_selected_comms;
        if (toastComms2 != null) {
            arrayList.add("disabled_item_selected_comms=" + toastComms2);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemPassDetails{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/ItemPassDetails$ToastComms;", "Lcom/squareup/wire/Message;", "", "", "message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ToastComms extends Message {

        @NotNull
        public static final ProtoAdapter<ToastComms> ADAPTER = new c2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ToastComms.class), "type.googleapis.com/swiggy.im.v1.ItemPassDetails.ToastComms", Syntax.PROTO_3, null, "swiggy/im/v1/item_pass.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String message;

        public /* synthetic */ ToastComms(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static ToastComms a(ToastComms toastComms, ByteString byteString) {
            String str = toastComms.message;
            toastComms.getClass();
            return new ToastComms(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ToastComms)) {
                return false;
            }
            ToastComms toastComms = (ToastComms) obj;
            return Intrinsics.e(unknownFields(), toastComms.unknownFields()) && Intrinsics.e(this.message, toastComms.message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.message.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ToastComms{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ToastComms() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public ToastComms(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.message = str;
        }
    }

    public ItemPassDetails() {
        this(null, 0, 0, 0, null, null, null, 127, null);
    }

    public ItemPassDetails(@NotNull String str, int i2, int i3, int i4, ToastComms toastComms, ToastComms toastComms2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.pass_id = str;
        this.validity_in_days = i2;
        this.max_usage = i3;
        this.max_selectable_items = i4;
        this.maximum_items_selected_comms = toastComms;
        this.disabled_item_selected_comms = toastComms2;
    }
}
