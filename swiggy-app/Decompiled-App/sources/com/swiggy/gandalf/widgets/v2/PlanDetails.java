package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PlanDetails;", "Lcom/squareup/wire/Message;", "", "", "plan_id", "Lokio/ByteString;", "unknownFields", "<init>", "(ILokio/ByteString;)V", "I", "getPlan_id", "()I", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PlanDetails extends Message {

    @NotNull
    public static final ProtoAdapter<PlanDetails> ADAPTER = new uh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PlanDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PlanDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int plan_id;

    public /* synthetic */ PlanDetails(int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static PlanDetails a(PlanDetails planDetails, ByteString byteString) {
        int i2 = planDetails.plan_id;
        planDetails.getClass();
        return new PlanDetails(i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlanDetails)) {
            return false;
        }
        PlanDetails planDetails = (PlanDetails) obj;
        return Intrinsics.e(unknownFields(), planDetails.unknownFields()) && this.plan_id == planDetails.plan_id;
    }

    public final int getPlan_id() {
        return this.plan_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.plan_id) + (unknownFields().hashCode() * 37);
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
        com.appsflyer.internal.k.q(this.plan_id, "plan_id=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PlanDetails{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlanDetails() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public PlanDetails(int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.plan_id = i2;
    }
}
