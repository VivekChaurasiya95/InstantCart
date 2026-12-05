package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/HighLights;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "logo_ctx", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/dinersone/deals/v1/LogoCtx;Lokio/ByteString;)V", "Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HighLights extends Message {

    @NotNull
    public static final ProtoAdapter<HighLights> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HighLights.class), "type.googleapis.com/swiggy.dinersone.deals.v1.HighLights", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LogoCtx logo_ctx;

    public /* synthetic */ HighLights(LogoCtx logoCtx, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : logoCtx, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HighLights)) {
            return false;
        }
        HighLights highLights = (HighLights) obj;
        return Intrinsics.e(unknownFields(), highLights.unknownFields()) && Intrinsics.e(this.logo_ctx, highLights.logo_ctx);
    }

    public final LogoCtx getLogo_ctx() {
        return this.logo_ctx;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LogoCtx logoCtx = this.logo_ctx;
        int iHashCode2 = iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0);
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
        LogoCtx logoCtx = this.logo_ctx;
        if (logoCtx != null) {
            arrayList.add("logo_ctx=" + logoCtx);
        }
        return CollectionsKt.b0(arrayList, ", ", "HighLights{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HighLights() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public HighLights(LogoCtx logoCtx, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.logo_ctx = logoCtx;
    }
}
