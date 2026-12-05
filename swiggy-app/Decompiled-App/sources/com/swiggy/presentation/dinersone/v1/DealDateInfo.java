package com.swiggy.presentation.dinersone.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0091\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b&\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b+\u0010\u001dR\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010/\u001a\u0004\b\u0016\u00100R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;", "Lcom/squareup/wire/Message;", "", "", "day", "date", "", "available_inventory_count", "inventory_sold_out", "", "time", "", "Lcom/swiggy/presentation/dinersone/v1/SlotGroup;", "slot_groups", "time_string", "subtext", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "slot_styles", EntityTileTextContainer.MONTH, "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "date_display_type", "", "is_default_selected", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/Styles;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;ZLokio/ByteString;)V", "Ljava/lang/String;", "getDay", "()Ljava/lang/String;", "getDate", "I", "getAvailable_inventory_count", "()I", "getInventory_sold_out", "J", "getTime", "()J", "getTime_string", "getSubtext", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "getSlot_styles", "()Lcom/swiggy/presentation/dinersone/v1/Styles;", "getMonth", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "getDate_display_type", "()Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "Z", "()Z", "Ljava/util/List;", "getSlot_groups", "()Ljava/util/List;", "DisplayType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealDateInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DealDateInfo> ADAPTER = new v(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DealDateInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DealDateInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "availableInventoryCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int available_inventory_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String date;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealDateInfo$DisplayType#ADAPTER", jsonName = "dateDisplayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final DisplayType date_display_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "inventorySoldOut", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String inventory_sold_out;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDefaultSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final boolean is_default_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String month;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SlotGroup#ADAPTER", jsonName = "slotGroups", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<SlotGroup> slot_groups;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Styles#ADAPTER", jsonName = "slotStyles", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Styles slot_styles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String subtext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final long time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timeString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String time_string;

    public DealDateInfo(String str, String str2, int i2, String str3, long j2, List list, String str4, String str5, Styles styles, String str6, DisplayType displayType, boolean z, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? 0L : j2, (i3 & 32) != 0 ? EmptyList.f87280a : list, (i3 & 64) != 0 ? "" : str4, (i3 & 128) != 0 ? "" : str5, (i3 & 256) != 0 ? null : styles, (i3 & 512) == 0 ? str6 : "", (i3 & 1024) != 0 ? DisplayType.DISPLAY_TYPE_INVALID.INSTANCE : displayType, (i3 & Barcode.FORMAT_PDF417) == 0 ? z : false, (i3 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static DealDateInfo a(DealDateInfo dealDateInfo, List list, Styles styles, ByteString byteString) {
        String str = dealDateInfo.day;
        String str2 = dealDateInfo.date;
        int i2 = dealDateInfo.available_inventory_count;
        String str3 = dealDateInfo.inventory_sold_out;
        long j2 = dealDateInfo.time;
        String str4 = dealDateInfo.time_string;
        String str5 = dealDateInfo.subtext;
        String str6 = dealDateInfo.month;
        DisplayType displayType = dealDateInfo.date_display_type;
        boolean z = dealDateInfo.is_default_selected;
        dealDateInfo.getClass();
        return new DealDateInfo(str, str2, i2, str3, j2, list, str4, str5, styles, str6, displayType, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DealDateInfo)) {
            return false;
        }
        DealDateInfo dealDateInfo = (DealDateInfo) obj;
        return Intrinsics.e(unknownFields(), dealDateInfo.unknownFields()) && Intrinsics.e(this.day, dealDateInfo.day) && Intrinsics.e(this.date, dealDateInfo.date) && this.available_inventory_count == dealDateInfo.available_inventory_count && Intrinsics.e(this.inventory_sold_out, dealDateInfo.inventory_sold_out) && this.time == dealDateInfo.time && Intrinsics.e(this.slot_groups, dealDateInfo.slot_groups) && Intrinsics.e(this.time_string, dealDateInfo.time_string) && Intrinsics.e(this.subtext, dealDateInfo.subtext) && Intrinsics.e(this.slot_styles, dealDateInfo.slot_styles) && Intrinsics.e(this.month, dealDateInfo.month) && Intrinsics.e(this.date_display_type, dealDateInfo.date_display_type) && this.is_default_selected == dealDateInfo.is_default_selected;
    }

    public final int getAvailable_inventory_count() {
        return this.available_inventory_count;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final DisplayType getDate_display_type() {
        return this.date_display_type;
    }

    @NotNull
    public final String getDay() {
        return this.day;
    }

    @NotNull
    public final String getInventory_sold_out() {
        return this.inventory_sold_out;
    }

    @NotNull
    public final String getMonth() {
        return this.month;
    }

    @NotNull
    public final List<SlotGroup> getSlot_groups() {
        return this.slot_groups;
    }

    public final Styles getSlot_styles() {
        return this.slot_styles;
    }

    @NotNull
    public final String getSubtext() {
        return this.subtext;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getTime_string() {
        return this.time_string;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.available_inventory_count, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.day), 37, this.date), 37), 37, this.inventory_sold_out), 37, this.time), 37, this.slot_groups), 37, this.time_string), 37, this.subtext);
        Styles styles = this.slot_styles;
        int iHashCode = Boolean.hashCode(this.is_default_selected) + ((this.date_display_type.hashCode() + defpackage.w.b((iB + (styles != null ? styles.hashCode() : 0)) * 37, 37, this.month)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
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
        com.google.android.gms.internal.ads.a.v("day=", Internal.sanitize(this.day), arrayList);
        com.google.android.gms.internal.ads.a.v("date=", Internal.sanitize(this.date), arrayList);
        com.appsflyer.internal.k.q(this.available_inventory_count, "available_inventory_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("inventory_sold_out=", Internal.sanitize(this.inventory_sold_out), arrayList);
        com.google.android.gms.internal.ads.a.o(this.time, "time=", arrayList);
        if (!this.slot_groups.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("slot_groups=", arrayList, this.slot_groups);
        }
        com.google.android.gms.internal.ads.a.v("time_string=", Internal.sanitize(this.time_string), arrayList);
        com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
        Styles styles = this.slot_styles;
        if (styles != null) {
            arrayList.add("slot_styles=" + styles);
        }
        com.google.android.gms.internal.ads.a.v("month=", Internal.sanitize(this.month), arrayList);
        arrayList.add("date_display_type=" + this.date_display_type);
        com.appsflyer.internal.k.y("is_default_selected=", arrayList, this.is_default_selected);
        return CollectionsKt.b0(arrayList, ", ", "DealDateInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISPLAY_TYPE_INVALID", "DISPLAY_TYPE_MONTH", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType$DISPLAY_TYPE_MONTH;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DisplayType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DisplayType> ADAPTER = new w(kotlin.jvm.internal.q.a(DisplayType.class), Syntax.PROTO_3, DISPLAY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27048a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_INVALID extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_INVALID INSTANCE = new DISPLAY_TYPE_INVALID();

            private DISPLAY_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1019995264;
            }

            public final String toString() {
                return "DISPLAY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType$DISPLAY_TYPE_MONTH;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_MONTH extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_MONTH INSTANCE = new DISPLAY_TYPE_MONTH();

            private DISPLAY_TYPE_MONTH() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_MONTH);
            }

            public final int hashCode() {
                return 1638407753;
            }

            public final String toString() {
                return "DISPLAY_TYPE_MONTH";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DisplayType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.dinersone.v1.DealDateInfo.DisplayType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26849a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DisplayType(int i2) {
            this.f27048a = i2;
        }

        @NotNull
        public static final DisplayType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : DISPLAY_TYPE_MONTH.INSTANCE;
            }
            return DISPLAY_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26849a() {
            return this.f27048a;
        }

        public /* synthetic */ DisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DealDateInfo() {
        this(null, null, 0, null, 0L, null, null, null, null, null, null, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public DealDateInfo(@NotNull String str, @NotNull String str2, int i2, @NotNull String str3, long j2, @NotNull List<SlotGroup> list, @NotNull String str4, @NotNull String str5, Styles styles, @NotNull String str6, @NotNull DisplayType displayType, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.day = str;
        this.date = str2;
        this.available_inventory_count = i2;
        this.inventory_sold_out = str3;
        this.time = j2;
        this.time_string = str4;
        this.subtext = str5;
        this.slot_styles = styles;
        this.month = str6;
        this.date_display_type = displayType;
        this.is_default_selected = z;
        this.slot_groups = Internal.immutableCopyOf("slot_groups", list);
    }
}
