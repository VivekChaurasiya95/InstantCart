package com.swiggy.sf.foundation.gateway.v1;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ConsentPageDetails;", "Lcom/squareup/wire/Message;", "", "", "consent_provided", "", "asset_id", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lokio/ByteString;)V", "Z", "getConsent_provided", "()Z", "Ljava/lang/String;", "getAsset_id", "()Ljava/lang/String;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ConsentPageDetails extends Message {

    @NotNull
    public static final ProtoAdapter<ConsentPageDetails> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ConsentPageDetails.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.ConsentPageDetails", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/user_consent.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "consentProvided", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean consent_provided;

    public /* synthetic */ ConsentPageDetails(boolean z, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static ConsentPageDetails a(ConsentPageDetails consentPageDetails, ByteString byteString) {
        boolean z = consentPageDetails.consent_provided;
        String str = consentPageDetails.asset_id;
        consentPageDetails.getClass();
        return new ConsentPageDetails(z, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConsentPageDetails)) {
            return false;
        }
        ConsentPageDetails consentPageDetails = (ConsentPageDetails) obj;
        return Intrinsics.e(unknownFields(), consentPageDetails.unknownFields()) && this.consent_provided == consentPageDetails.consent_provided && Intrinsics.e(this.asset_id, consentPageDetails.asset_id);
    }

    @NotNull
    public final String getAsset_id() {
        return this.asset_id;
    }

    public final boolean getConsent_provided() {
        return this.consent_provided;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.asset_id.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.consent_provided);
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
        com.appsflyer.internal.k.y("consent_provided=", arrayList, this.consent_provided);
        com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ConsentPageDetails{", "}", null, 56);
    }

    public ConsentPageDetails() {
        this(false, null, null, 7, null);
    }

    public ConsentPageDetails(boolean z, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.consent_provided = z;
        this.asset_id = str;
    }
}
