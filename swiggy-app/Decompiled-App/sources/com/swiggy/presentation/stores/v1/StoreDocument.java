package com.swiggy.presentation.stores.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreDocument;", "Lcom/squareup/wire/Message;", "", "", "fssai_license_number", "drug_license_number", "gstin", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getFssai_license_number", "()Ljava/lang/String;", "getDrug_license_number", "getGstin", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoreDocument extends Message {

    @NotNull
    public static final ProtoAdapter<StoreDocument> ADAPTER = new d(FieldEncoding.LENGTH_DELIMITED, q.a(StoreDocument.class), "type.googleapis.com/swiggy.presentation.stores.v1.StoreDocument", Syntax.PROTO_3, null, "swiggy/presentation/stores/v1/store.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "drugLicenseNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String drug_license_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fssaiLicenseNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String fssai_license_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String gstin;

    public /* synthetic */ StoreDocument(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static StoreDocument a(StoreDocument storeDocument, ByteString byteString) {
        String str = storeDocument.fssai_license_number;
        String str2 = storeDocument.drug_license_number;
        String str3 = storeDocument.gstin;
        storeDocument.getClass();
        return new StoreDocument(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoreDocument)) {
            return false;
        }
        StoreDocument storeDocument = (StoreDocument) obj;
        return Intrinsics.e(unknownFields(), storeDocument.unknownFields()) && Intrinsics.e(this.fssai_license_number, storeDocument.fssai_license_number) && Intrinsics.e(this.drug_license_number, storeDocument.drug_license_number) && Intrinsics.e(this.gstin, storeDocument.gstin);
    }

    @NotNull
    public final String getDrug_license_number() {
        return this.drug_license_number;
    }

    @NotNull
    public final String getFssai_license_number() {
        return this.fssai_license_number;
    }

    @NotNull
    public final String getGstin() {
        return this.gstin;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.gstin.hashCode() + w.b(w.b(unknownFields().hashCode() * 37, 37, this.fssai_license_number), 37, this.drug_license_number);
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
        com.google.android.gms.internal.ads.a.v("fssai_license_number=", Internal.sanitize(this.fssai_license_number), arrayList);
        com.google.android.gms.internal.ads.a.v("drug_license_number=", Internal.sanitize(this.drug_license_number), arrayList);
        com.google.android.gms.internal.ads.a.v("gstin=", Internal.sanitize(this.gstin), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StoreDocument{", "}", null, 56);
    }

    public StoreDocument() {
        this(null, null, null, null, 15, null);
    }

    public StoreDocument(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.fssai_license_number = str;
        this.drug_license_number = str2;
        this.gstin = str3;
    }
}
