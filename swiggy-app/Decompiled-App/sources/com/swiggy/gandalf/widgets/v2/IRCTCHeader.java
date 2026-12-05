package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b!\u0010\u0016R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IRCTCHeader;", "Lcom/squareup/wire/Message;", "", "", "id", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Address;", "address", "Lcom/swiggy/gandalf/widgets/v2/IrctcHeaderAction;", "action", "Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo;", "irctc_order_metainfo", "view_type", "", "Lcom/swiggy/gandalf/widgets/v2/Station;", "station_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Address;Lcom/swiggy/gandalf/widgets/v2/IrctcHeaderAction;Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/Address;", "getAddress", "()Lcom/swiggy/gandalf/widgets/v2/Address;", "Lcom/swiggy/gandalf/widgets/v2/IrctcHeaderAction;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/IrctcHeaderAction;", "Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo;", "getIrctc_order_metainfo", "()Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo;", "getView_type", "Ljava/util/List;", "getStation_list", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IRCTCHeader extends Message {

    @NotNull
    public static final ProtoAdapter<IRCTCHeader> ADAPTER = new ma(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IRCTCHeader.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IRCTCHeader", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/irctc_header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IrctcHeaderAction#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final IrctcHeaderAction action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Address#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Address address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo#ADAPTER", jsonName = "irctcOrderMetainfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final IrctcOrderMetaInfo irctc_order_metainfo;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Station#ADAPTER", jsonName = "stationList", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<Station> station_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String view_type;

    public IRCTCHeader(String str, String str2, Address address, IrctcHeaderAction irctcHeaderAction, IrctcOrderMetaInfo irctcOrderMetaInfo, String str3, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : address, (i2 & 8) != 0 ? null : irctcHeaderAction, (i2 & 16) != 0 ? null : irctcOrderMetaInfo, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static IRCTCHeader a(IRCTCHeader iRCTCHeader, Address address, IrctcHeaderAction irctcHeaderAction, IrctcOrderMetaInfo irctcOrderMetaInfo, List list, ByteString byteString) {
        String str = iRCTCHeader.id;
        String str2 = iRCTCHeader.background_color;
        String str3 = iRCTCHeader.view_type;
        iRCTCHeader.getClass();
        return new IRCTCHeader(str, str2, address, irctcHeaderAction, irctcOrderMetaInfo, str3, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IRCTCHeader)) {
            return false;
        }
        IRCTCHeader iRCTCHeader = (IRCTCHeader) obj;
        return Intrinsics.e(unknownFields(), iRCTCHeader.unknownFields()) && Intrinsics.e(this.id, iRCTCHeader.id) && Intrinsics.e(this.background_color, iRCTCHeader.background_color) && Intrinsics.e(this.address, iRCTCHeader.address) && Intrinsics.e(this.action, iRCTCHeader.action) && Intrinsics.e(this.irctc_order_metainfo, iRCTCHeader.irctc_order_metainfo) && Intrinsics.e(this.view_type, iRCTCHeader.view_type) && Intrinsics.e(this.station_list, iRCTCHeader.station_list);
    }

    public final IrctcHeaderAction getAction() {
        return this.action;
    }

    public final Address getAddress() {
        return this.address;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final IrctcOrderMetaInfo getIrctc_order_metainfo() {
        return this.irctc_order_metainfo;
    }

    @NotNull
    public final List<Station> getStation_list() {
        return this.station_list;
    }

    @NotNull
    public final String getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.background_color);
        Address address = this.address;
        int iHashCode = (iB + (address != null ? address.hashCode() : 0)) * 37;
        IrctcHeaderAction irctcHeaderAction = this.action;
        int iHashCode2 = (iHashCode + (irctcHeaderAction != null ? irctcHeaderAction.hashCode() : 0)) * 37;
        IrctcOrderMetaInfo irctcOrderMetaInfo = this.irctc_order_metainfo;
        int iHashCode3 = this.station_list.hashCode() + defpackage.w.b((iHashCode2 + (irctcOrderMetaInfo != null ? irctcOrderMetaInfo.hashCode() : 0)) * 37, 37, this.view_type);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        Address address = this.address;
        if (address != null) {
            arrayList.add("address=" + address);
        }
        IrctcHeaderAction irctcHeaderAction = this.action;
        if (irctcHeaderAction != null) {
            arrayList.add("action=" + irctcHeaderAction);
        }
        IrctcOrderMetaInfo irctcOrderMetaInfo = this.irctc_order_metainfo;
        if (irctcOrderMetaInfo != null) {
            arrayList.add("irctc_order_metainfo=" + irctcOrderMetaInfo);
        }
        com.google.android.gms.internal.ads.a.v("view_type=", Internal.sanitize(this.view_type), arrayList);
        if (!this.station_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("station_list=", arrayList, this.station_list);
        }
        return CollectionsKt.b0(arrayList, ", ", "IRCTCHeader{", "}", null, 56);
    }

    public IRCTCHeader() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public IRCTCHeader(@NotNull String str, @NotNull String str2, Address address, IrctcHeaderAction irctcHeaderAction, IrctcOrderMetaInfo irctcOrderMetaInfo, @NotNull String str3, @NotNull List<Station> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.background_color = str2;
        this.address = address;
        this.action = irctcHeaderAction;
        this.irctc_order_metainfo = irctcOrderMetaInfo;
        this.view_type = str3;
        this.station_list = Internal.immutableCopyOf("station_list", list);
    }
}
