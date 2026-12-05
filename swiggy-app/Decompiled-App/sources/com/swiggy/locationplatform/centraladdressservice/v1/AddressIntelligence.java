package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.locationplatform.addresscorrectionservice.v1.AddressFieldAccuracy;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b\u0006\u0010 R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R \u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010 R \u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u0012\u0004\b)\u0010%\u001a\u0004\b(\u0010 R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b-\u0010,R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b\u0015\u0010 R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00104\u001a\u0004\b\u0017\u00105R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressIntelligence;", "Lcom/squareup/wire/Message;", "", "", "geofencing_radius_mtr", "", "is_verified", "", "accuracy_confidence_score", "customer_correction_required", "de_feedback_required", "", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressFieldAccuracy;", "address_fields_accuracy", "", "address_recency", "address_score", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Geofence;", "geofence", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;", "address_accuracy", "is_perfect", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;", "is_6m_dormant", "Lokio/ByteString;", "unknownFields", "<init>", "(JZDZZLjava/util/List;IILcom/swiggy/locationplatform/centraladdressservice/v1/Geofence;Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;ZLcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;Lokio/ByteString;)V", "J", "getGeofencing_radius_mtr", "()J", "Z", "()Z", "D", "getAccuracy_confidence_score", "()D", "getAccuracy_confidence_score$annotations", "()V", "getCustomer_correction_required", "getCustomer_correction_required$annotations", "getDe_feedback_required", "getDe_feedback_required$annotations", "I", "getAddress_recency", "()I", "getAddress_score", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Geofence;", "getGeofence", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/Geofence;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;", "getAddress_accuracy", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressAccuracy;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDormancy;", "Ljava/util/List;", "getAddress_fields_accuracy", "()Ljava/util/List;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressIntelligence extends Message {

    @NotNull
    public static final ProtoAdapter<AddressIntelligence> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddressIntelligence.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.AddressIntelligence", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "accuracyConfidenceScore", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final double accuracy_confidence_score;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressAccuracy#ADAPTER", jsonName = "addressAccuracy", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final AddressAccuracy address_accuracy;

    @WireField(adapter = "com.swiggy.locationplatform.addresscorrectionservice.v1.AddressFieldAccuracy#ADAPTER", jsonName = "addressFieldsAccuracy", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<AddressFieldAccuracy> address_fields_accuracy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "addressRecency", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int address_recency;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "addressScore", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int address_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "customerCorrectionRequired", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean customer_correction_required;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "deFeedbackRequired", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean de_feedback_required;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Geofence#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Geofence geofence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "geofencingRadiusMtr", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long geofencing_radius_mtr;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressDormancy#ADAPTER", jsonName = "is6mDormant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final AddressDormancy is_6m_dormant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPerfect", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean is_perfect;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isVerified", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_verified;

    public AddressIntelligence(long j2, boolean z, double d2, boolean z2, boolean z3, List list, int i2, int i3, Geofence geofence, AddressAccuracy addressAccuracy, boolean z4, AddressDormancy addressDormancy, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j2, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i4 & 8) != 0 ? false : z2, (i4 & 16) != 0 ? false : z3, (i4 & 32) != 0 ? EmptyList.f87280a : list, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? null : geofence, (i4 & 512) != 0 ? AddressAccuracy.ADDRESS_ACCURACY_INVALID.INSTANCE : addressAccuracy, (i4 & 1024) == 0 ? z4 : false, (i4 & Barcode.FORMAT_PDF417) != 0 ? AddressDormancy.ADDRESS_DORMANCY_INVALID.INSTANCE : addressDormancy, (i4 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddressIntelligence a(AddressIntelligence addressIntelligence, List list, Geofence geofence, ByteString byteString) {
        long j2 = addressIntelligence.geofencing_radius_mtr;
        boolean z = addressIntelligence.is_verified;
        double d2 = addressIntelligence.accuracy_confidence_score;
        boolean z2 = addressIntelligence.customer_correction_required;
        boolean z3 = addressIntelligence.de_feedback_required;
        int i2 = addressIntelligence.address_recency;
        int i3 = addressIntelligence.address_score;
        AddressAccuracy addressAccuracy = addressIntelligence.address_accuracy;
        boolean z4 = addressIntelligence.is_perfect;
        AddressDormancy addressDormancy = addressIntelligence.is_6m_dormant;
        addressIntelligence.getClass();
        return new AddressIntelligence(j2, z, d2, z2, z3, list, i2, i3, geofence, addressAccuracy, z4, addressDormancy, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAccuracy_confidence_score$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getCustomer_correction_required$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getDe_feedback_required$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressIntelligence)) {
            return false;
        }
        AddressIntelligence addressIntelligence = (AddressIntelligence) obj;
        return Intrinsics.e(unknownFields(), addressIntelligence.unknownFields()) && this.geofencing_radius_mtr == addressIntelligence.geofencing_radius_mtr && this.is_verified == addressIntelligence.is_verified && this.accuracy_confidence_score == addressIntelligence.accuracy_confidence_score && this.customer_correction_required == addressIntelligence.customer_correction_required && this.de_feedback_required == addressIntelligence.de_feedback_required && Intrinsics.e(this.address_fields_accuracy, addressIntelligence.address_fields_accuracy) && this.address_recency == addressIntelligence.address_recency && this.address_score == addressIntelligence.address_score && Intrinsics.e(this.geofence, addressIntelligence.geofence) && Intrinsics.e(this.address_accuracy, addressIntelligence.address_accuracy) && this.is_perfect == addressIntelligence.is_perfect && Intrinsics.e(this.is_6m_dormant, addressIntelligence.is_6m_dormant);
    }

    public final double getAccuracy_confidence_score() {
        return this.accuracy_confidence_score;
    }

    @NotNull
    public final AddressAccuracy getAddress_accuracy() {
        return this.address_accuracy;
    }

    @NotNull
    public final List<AddressFieldAccuracy> getAddress_fields_accuracy() {
        return this.address_fields_accuracy;
    }

    public final int getAddress_recency() {
        return this.address_recency;
    }

    public final int getAddress_score() {
        return this.address_score;
    }

    public final boolean getCustomer_correction_required() {
        return this.customer_correction_required;
    }

    public final boolean getDe_feedback_required() {
        return this.de_feedback_required;
    }

    public final Geofence getGeofence() {
        return this.geofence;
    }

    public final long getGeofencing_radius_mtr() {
        return this.geofencing_radius_mtr;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.address_score, androidx.camera.camera2.internal.l.b(this.address_recency, androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.b(this.accuracy_confidence_score, defpackage.w.c(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.geofencing_radius_mtr), 37, this.is_verified), 37), 37, this.customer_correction_required), 37, this.de_feedback_required), 37, this.address_fields_accuracy), 37), 37);
        Geofence geofence = this.geofence;
        int iHashCode = this.is_6m_dormant.hashCode() + defpackage.w.c((this.address_accuracy.hashCode() + ((iB + (geofence != null ? geofence.hashCode() : 0)) * 37)) * 37, 37, this.is_perfect);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @NotNull
    /* JADX INFO: renamed from: is_6m_dormant, reason: from getter */
    public final AddressDormancy getIs_6m_dormant() {
        return this.is_6m_dormant;
    }

    /* JADX INFO: renamed from: is_perfect, reason: from getter */
    public final boolean getIs_perfect() {
        return this.is_perfect;
    }

    /* JADX INFO: renamed from: is_verified, reason: from getter */
    public final boolean getIs_verified() {
        return this.is_verified;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.o(this.geofencing_radius_mtr, "geofencing_radius_mtr=", arrayList);
        com.appsflyer.internal.k.y("is_verified=", arrayList, this.is_verified);
        com.appsflyer.internal.k.t("accuracy_confidence_score=", this.accuracy_confidence_score, arrayList);
        com.appsflyer.internal.k.y("customer_correction_required=", arrayList, this.customer_correction_required);
        com.appsflyer.internal.k.y("de_feedback_required=", arrayList, this.de_feedback_required);
        if (!this.address_fields_accuracy.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("address_fields_accuracy=", arrayList, this.address_fields_accuracy);
        }
        com.appsflyer.internal.k.q(this.address_recency, "address_recency=", arrayList);
        com.appsflyer.internal.k.q(this.address_score, "address_score=", arrayList);
        Geofence geofence = this.geofence;
        if (geofence != null) {
            arrayList.add("geofence=" + geofence);
        }
        arrayList.add("address_accuracy=" + this.address_accuracy);
        com.appsflyer.internal.k.y("is_perfect=", arrayList, this.is_perfect);
        arrayList.add("is_6m_dormant=" + this.is_6m_dormant);
        return CollectionsKt.b0(arrayList, ", ", "AddressIntelligence{", "}", null, 56);
    }

    public AddressIntelligence() {
        this(0L, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, false, false, null, 0, 0, null, null, false, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public AddressIntelligence(long j2, boolean z, double d2, boolean z2, boolean z3, @NotNull List<AddressFieldAccuracy> list, int i2, int i3, Geofence geofence, @NotNull AddressAccuracy addressAccuracy, boolean z4, @NotNull AddressDormancy addressDormancy, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.geofencing_radius_mtr = j2;
        this.is_verified = z;
        this.accuracy_confidence_score = d2;
        this.customer_correction_required = z2;
        this.de_feedback_required = z3;
        this.address_recency = i2;
        this.address_score = i3;
        this.geofence = geofence;
        this.address_accuracy = addressAccuracy;
        this.is_perfect = z4;
        this.is_6m_dormant = addressDormancy;
        this.address_fields_accuracy = Internal.immutableCopyOf("address_fields_accuracy", list);
    }
}
