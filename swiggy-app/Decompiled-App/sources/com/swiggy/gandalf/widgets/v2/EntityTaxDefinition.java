package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;", "Lcom/squareup/wire/Message;", "", "", "service_charges", "sbc", "kkc", "sgst", "igst", "cgst", "gst_inclusive", "vat", "service_tax", "gst_liability", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getService_charges", "()Ljava/lang/String;", "getSbc", "getKkc", "getSgst", "getIgst", "getCgst", "getGst_inclusive", "getVat", "getService_tax", "getGst_liability", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityTaxDefinition extends Message {

    @NotNull
    public static final ProtoAdapter<EntityTaxDefinition> ADAPTER = new i6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityTaxDefinition.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.EntityTaxDefinition", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cart_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String cgst;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "gstInclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String gst_inclusive;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "gstLiability", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String gst_liability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String igst;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String kkc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sbc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "serviceCharges", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String service_charges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "serviceTax", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String service_tax;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sgst;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String vat;

    public /* synthetic */ EntityTaxDefinition(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? "" : str9, (i2 & 512) != 0 ? "" : str10, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static EntityTaxDefinition a(EntityTaxDefinition entityTaxDefinition, ByteString byteString) {
        String str = entityTaxDefinition.service_charges;
        String str2 = entityTaxDefinition.sbc;
        String str3 = entityTaxDefinition.kkc;
        String str4 = entityTaxDefinition.sgst;
        String str5 = entityTaxDefinition.igst;
        String str6 = entityTaxDefinition.cgst;
        String str7 = entityTaxDefinition.gst_inclusive;
        String str8 = entityTaxDefinition.vat;
        String str9 = entityTaxDefinition.service_tax;
        String str10 = entityTaxDefinition.gst_liability;
        entityTaxDefinition.getClass();
        return new EntityTaxDefinition(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntityTaxDefinition)) {
            return false;
        }
        EntityTaxDefinition entityTaxDefinition = (EntityTaxDefinition) obj;
        return Intrinsics.e(unknownFields(), entityTaxDefinition.unknownFields()) && Intrinsics.e(this.service_charges, entityTaxDefinition.service_charges) && Intrinsics.e(this.sbc, entityTaxDefinition.sbc) && Intrinsics.e(this.kkc, entityTaxDefinition.kkc) && Intrinsics.e(this.sgst, entityTaxDefinition.sgst) && Intrinsics.e(this.igst, entityTaxDefinition.igst) && Intrinsics.e(this.cgst, entityTaxDefinition.cgst) && Intrinsics.e(this.gst_inclusive, entityTaxDefinition.gst_inclusive) && Intrinsics.e(this.vat, entityTaxDefinition.vat) && Intrinsics.e(this.service_tax, entityTaxDefinition.service_tax) && Intrinsics.e(this.gst_liability, entityTaxDefinition.gst_liability);
    }

    @NotNull
    public final String getCgst() {
        return this.cgst;
    }

    @NotNull
    public final String getGst_inclusive() {
        return this.gst_inclusive;
    }

    @NotNull
    public final String getGst_liability() {
        return this.gst_liability;
    }

    @NotNull
    public final String getIgst() {
        return this.igst;
    }

    @NotNull
    public final String getKkc() {
        return this.kkc;
    }

    @NotNull
    public final String getSbc() {
        return this.sbc;
    }

    @NotNull
    public final String getService_charges() {
        return this.service_charges;
    }

    @NotNull
    public final String getService_tax() {
        return this.service_tax;
    }

    @NotNull
    public final String getSgst() {
        return this.sgst;
    }

    @NotNull
    public final String getVat() {
        return this.vat;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.gst_liability.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.service_charges), 37, this.sbc), 37, this.kkc), 37, this.sgst), 37, this.igst), 37, this.cgst), 37, this.gst_inclusive), 37, this.vat), 37, this.service_tax);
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
        com.google.android.gms.internal.ads.a.v("service_charges=", Internal.sanitize(this.service_charges), arrayList);
        com.google.android.gms.internal.ads.a.v("sbc=", Internal.sanitize(this.sbc), arrayList);
        com.google.android.gms.internal.ads.a.v("kkc=", Internal.sanitize(this.kkc), arrayList);
        com.google.android.gms.internal.ads.a.v("sgst=", Internal.sanitize(this.sgst), arrayList);
        com.google.android.gms.internal.ads.a.v("igst=", Internal.sanitize(this.igst), arrayList);
        com.google.android.gms.internal.ads.a.v("cgst=", Internal.sanitize(this.cgst), arrayList);
        com.google.android.gms.internal.ads.a.v("gst_inclusive=", Internal.sanitize(this.gst_inclusive), arrayList);
        com.google.android.gms.internal.ads.a.v("vat=", Internal.sanitize(this.vat), arrayList);
        com.google.android.gms.internal.ads.a.v("service_tax=", Internal.sanitize(this.service_tax), arrayList);
        com.google.android.gms.internal.ads.a.v("gst_liability=", Internal.sanitize(this.gst_liability), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "EntityTaxDefinition{", "}", null, 56);
    }

    public EntityTaxDefinition() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public EntityTaxDefinition(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.service_charges = str;
        this.sbc = str2;
        this.kkc = str3;
        this.sgst = str4;
        this.igst = str5;
        this.cgst = str6;
        this.gst_inclusive = str7;
        this.vat = str8;
        this.service_tax = str9;
        this.gst_liability = str10;
    }
}
