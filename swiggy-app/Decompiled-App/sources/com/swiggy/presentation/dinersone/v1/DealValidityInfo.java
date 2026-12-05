package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealValidityInfo;", "Lcom/squareup/wire/Message;", "", "", "availability_day", "availability_time", "validity_date", "", "guest_count", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getAvailability_day", "()Ljava/lang/String;", "getAvailability_time", "getValidity_date", "I", "getGuest_count", "()I", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealValidityInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DealValidityInfo> ADAPTER = new a0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DealValidityInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DealValidityInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availabilityDay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String availability_day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availabilityTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String availability_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "guestCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int guest_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "validityDate", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String validity_date;

    public /* synthetic */ DealValidityInfo(String str, String str2, String str3, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static DealValidityInfo a(DealValidityInfo dealValidityInfo, ByteString byteString) {
        String str = dealValidityInfo.availability_day;
        String str2 = dealValidityInfo.availability_time;
        String str3 = dealValidityInfo.validity_date;
        int i2 = dealValidityInfo.guest_count;
        dealValidityInfo.getClass();
        return new DealValidityInfo(str, str2, str3, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DealValidityInfo)) {
            return false;
        }
        DealValidityInfo dealValidityInfo = (DealValidityInfo) obj;
        return Intrinsics.e(unknownFields(), dealValidityInfo.unknownFields()) && Intrinsics.e(this.availability_day, dealValidityInfo.availability_day) && Intrinsics.e(this.availability_time, dealValidityInfo.availability_time) && Intrinsics.e(this.validity_date, dealValidityInfo.validity_date) && this.guest_count == dealValidityInfo.guest_count;
    }

    @NotNull
    public final String getAvailability_day() {
        return this.availability_day;
    }

    @NotNull
    public final String getAvailability_time() {
        return this.availability_time;
    }

    public final int getGuest_count() {
        return this.guest_count;
    }

    @NotNull
    public final String getValidity_date() {
        return this.validity_date;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.guest_count) + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.availability_day), 37, this.availability_time), 37, this.validity_date);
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
        com.google.android.gms.internal.ads.a.v("availability_day=", Internal.sanitize(this.availability_day), arrayList);
        com.google.android.gms.internal.ads.a.v("availability_time=", Internal.sanitize(this.availability_time), arrayList);
        com.google.android.gms.internal.ads.a.v("validity_date=", Internal.sanitize(this.validity_date), arrayList);
        com.appsflyer.internal.k.q(this.guest_count, "guest_count=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DealValidityInfo{", "}", null, 56);
    }

    public DealValidityInfo() {
        this(null, null, null, 0, null, 31, null);
    }

    public DealValidityInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.availability_day = str;
        this.availability_time = str2;
        this.validity_date = str3;
        this.guest_count = i2;
    }
}
