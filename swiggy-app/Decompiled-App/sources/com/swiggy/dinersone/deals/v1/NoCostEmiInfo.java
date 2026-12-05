package com.swiggy.dinersone.deals.v1;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u0004\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/NoCostEmiInfo;", "Lcom/squareup/wire/Message;", "", "", "is_eligible", "", "provider", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "Ljava/lang/String;", "getProvider", "()Ljava/lang/String;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NoCostEmiInfo extends Message {

    @NotNull
    public static final ProtoAdapter<NoCostEmiInfo> ADAPTER = new p(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NoCostEmiInfo.class), "type.googleapis.com/swiggy.dinersone.deals.v1.NoCostEmiInfo", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEligible", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_eligible;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String provider;

    public /* synthetic */ NoCostEmiInfo(boolean z, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static NoCostEmiInfo a(NoCostEmiInfo noCostEmiInfo, ByteString byteString) {
        boolean z = noCostEmiInfo.is_eligible;
        String str = noCostEmiInfo.provider;
        noCostEmiInfo.getClass();
        return new NoCostEmiInfo(z, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NoCostEmiInfo)) {
            return false;
        }
        NoCostEmiInfo noCostEmiInfo = (NoCostEmiInfo) obj;
        return Intrinsics.e(unknownFields(), noCostEmiInfo.unknownFields()) && this.is_eligible == noCostEmiInfo.is_eligible && Intrinsics.e(this.provider, noCostEmiInfo.provider);
    }

    @NotNull
    public final String getProvider() {
        return this.provider;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.provider.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_eligible);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_eligible, reason: from getter */
    public final boolean getIs_eligible() {
        return this.is_eligible;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_eligible=", arrayList, this.is_eligible);
        com.google.android.gms.internal.ads.a.v("provider=", Internal.sanitize(this.provider), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "NoCostEmiInfo{", "}", null, 56);
    }

    public NoCostEmiInfo() {
        this(false, null, null, 7, null);
    }

    public NoCostEmiInfo(boolean z, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_eligible = z;
        this.provider = str;
    }
}
