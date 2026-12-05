package com.swiggy.im.v1;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/swiggy/im/v1/PodDetails;", "Lcom/squareup/wire/Message;", "", "", "pod_id", "Lcom/swiggy/im/v1/CartConstraints;", "cart_constraints", "Lcom/swiggy/im/v1/PodDetails$Priority;", HexAttribute.HEX_ATTR_THREAD_PRI, "Lcom/swiggy/im/v1/ServiceabilityDetails;", "serviceability_details", "bucket_id", "", "item_fulfilment_priority", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/im/v1/CartConstraints;Lcom/swiggy/im/v1/PodDetails$Priority;Lcom/swiggy/im/v1/ServiceabilityDetails;Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getPod_id", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/CartConstraints;", "getCart_constraints", "()Lcom/swiggy/im/v1/CartConstraints;", "Lcom/swiggy/im/v1/PodDetails$Priority;", "getPriority", "()Lcom/swiggy/im/v1/PodDetails$Priority;", "Lcom/swiggy/im/v1/ServiceabilityDetails;", "getServiceability_details", "()Lcom/swiggy/im/v1/ServiceabilityDetails;", "getBucket_id", "I", "getItem_fulfilment_priority", "()I", "Priority", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PodDetails extends Message {

    @NotNull
    public static final ProtoAdapter<PodDetails> ADAPTER = new q3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PodDetails.class), "type.googleapis.com/swiggy.im.v1.PodDetails", Syntax.PROTO_3, null, "swiggy/im/v1/pod_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bucketId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String bucket_id;

    @WireField(adapter = "com.swiggy.im.v1.CartConstraints#ADAPTER", jsonName = "cartConstraints", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CartConstraints cart_constraints;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "itemFulfilmentPriority", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int item_fulfilment_priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "podId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String pod_id;

    @WireField(adapter = "com.swiggy.im.v1.PodDetails$Priority#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final Priority priority;

    @WireField(adapter = "com.swiggy.im.v1.ServiceabilityDetails#ADAPTER", jsonName = "serviceabilityDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ServiceabilityDetails serviceability_details;

    public /* synthetic */ PodDetails(String str, CartConstraints cartConstraints, Priority priority, ServiceabilityDetails serviceabilityDetails, String str2, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? null : cartConstraints, (i3 & 4) != 0 ? Priority.PRIORITY_INVALID.INSTANCE : priority, (i3 & 8) != 0 ? null : serviceabilityDetails, (i3 & 16) != 0 ? "" : str2, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static PodDetails a(PodDetails podDetails, CartConstraints cartConstraints, ServiceabilityDetails serviceabilityDetails, ByteString byteString) {
        String str = podDetails.pod_id;
        Priority priority = podDetails.priority;
        String str2 = podDetails.bucket_id;
        int i2 = podDetails.item_fulfilment_priority;
        podDetails.getClass();
        return new PodDetails(str, cartConstraints, priority, serviceabilityDetails, str2, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PodDetails)) {
            return false;
        }
        PodDetails podDetails = (PodDetails) obj;
        return Intrinsics.e(unknownFields(), podDetails.unknownFields()) && Intrinsics.e(this.pod_id, podDetails.pod_id) && Intrinsics.e(this.cart_constraints, podDetails.cart_constraints) && Intrinsics.e(this.priority, podDetails.priority) && Intrinsics.e(this.serviceability_details, podDetails.serviceability_details) && Intrinsics.e(this.bucket_id, podDetails.bucket_id) && this.item_fulfilment_priority == podDetails.item_fulfilment_priority;
    }

    @NotNull
    public final String getBucket_id() {
        return this.bucket_id;
    }

    public final CartConstraints getCart_constraints() {
        return this.cart_constraints;
    }

    public final int getItem_fulfilment_priority() {
        return this.item_fulfilment_priority;
    }

    @NotNull
    public final String getPod_id() {
        return this.pod_id;
    }

    @NotNull
    public final Priority getPriority() {
        return this.priority;
    }

    public final ServiceabilityDetails getServiceability_details() {
        return this.serviceability_details;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.pod_id);
        CartConstraints cartConstraints = this.cart_constraints;
        int iHashCode = (this.priority.hashCode() + ((iB + (cartConstraints != null ? cartConstraints.hashCode() : 0)) * 37)) * 37;
        ServiceabilityDetails serviceabilityDetails = this.serviceability_details;
        int iHashCode2 = Integer.hashCode(this.item_fulfilment_priority) + defpackage.w.b((iHashCode + (serviceabilityDetails != null ? serviceabilityDetails.hashCode() : 0)) * 37, 37, this.bucket_id);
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
        com.google.android.gms.internal.ads.a.v("pod_id=", Internal.sanitize(this.pod_id), arrayList);
        CartConstraints cartConstraints = this.cart_constraints;
        if (cartConstraints != null) {
            arrayList.add("cart_constraints=" + cartConstraints);
        }
        arrayList.add("priority=" + this.priority);
        ServiceabilityDetails serviceabilityDetails = this.serviceability_details;
        if (serviceabilityDetails != null) {
            arrayList.add("serviceability_details=" + serviceabilityDetails);
        }
        com.google.android.gms.internal.ads.a.v("bucket_id=", Internal.sanitize(this.bucket_id), arrayList);
        com.appsflyer.internal.k.q(this.item_fulfilment_priority, "item_fulfilment_priority=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PodDetails{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/PodDetails$Priority;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PRIORITY_INVALID", "PRIORITY_PRIMARY", "PRIORITY_SECONDARY", "PRIORITY_TERTIARY", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_INVALID;", "Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_PRIMARY;", "Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_SECONDARY;", "Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_TERTIARY;", "Lcom/swiggy/im/v1/PodDetails$Priority$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Priority implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Priority> ADAPTER = new r3(kotlin.jvm.internal.q.a(Priority.class), Syntax.PROTO_3, PRIORITY_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26867a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/PodDetails$Priority$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/PodDetails$Priority;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Priority a(int i2) {
                if (i2 == 0) {
                    return PRIORITY_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return PRIORITY_PRIMARY.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : PRIORITY_TERTIARY.INSTANCE;
                }
                return PRIORITY_SECONDARY.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_INVALID;", "Lcom/swiggy/im/v1/PodDetails$Priority;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PRIORITY_INVALID extends Priority {

            @NotNull
            public static final PRIORITY_INVALID INSTANCE = new PRIORITY_INVALID();

            private PRIORITY_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PRIORITY_INVALID);
            }

            public final int hashCode() {
                return -267812949;
            }

            public final String toString() {
                return "PRIORITY_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_PRIMARY;", "Lcom/swiggy/im/v1/PodDetails$Priority;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PRIORITY_PRIMARY extends Priority {

            @NotNull
            public static final PRIORITY_PRIMARY INSTANCE = new PRIORITY_PRIMARY();

            private PRIORITY_PRIMARY() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PRIORITY_PRIMARY);
            }

            public final int hashCode() {
                return 1752603574;
            }

            public final String toString() {
                return "PRIORITY_PRIMARY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_SECONDARY;", "Lcom/swiggy/im/v1/PodDetails$Priority;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PRIORITY_SECONDARY extends Priority {

            @NotNull
            public static final PRIORITY_SECONDARY INSTANCE = new PRIORITY_SECONDARY();

            private PRIORITY_SECONDARY() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PRIORITY_SECONDARY);
            }

            public final int hashCode() {
                return 1649499688;
            }

            public final String toString() {
                return "PRIORITY_SECONDARY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/PodDetails$Priority$PRIORITY_TERTIARY;", "Lcom/swiggy/im/v1/PodDetails$Priority;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PRIORITY_TERTIARY extends Priority {

            @NotNull
            public static final PRIORITY_TERTIARY INSTANCE = new PRIORITY_TERTIARY();

            private PRIORITY_TERTIARY() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PRIORITY_TERTIARY);
            }

            public final int hashCode() {
                return -1510854402;
            }

            public final String toString() {
                return "PRIORITY_TERTIARY";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/PodDetails$Priority$Unrecognized;", "Lcom/swiggy/im/v1/PodDetails$Priority;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Priority {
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

            @Override // com.swiggy.im.v1.PodDetails.Priority, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26867a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Priority(int i2) {
            this.f26867a = i2;
        }

        @NotNull
        public static final Priority fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26867a() {
            return this.f26867a;
        }

        public /* synthetic */ Priority(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public PodDetails() {
        this(null, null, null, null, null, 0, null, 127, null);
    }

    public PodDetails(@NotNull String str, CartConstraints cartConstraints, @NotNull Priority priority, ServiceabilityDetails serviceabilityDetails, @NotNull String str2, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.pod_id = str;
        this.cart_constraints = cartConstraints;
        this.priority = priority;
        this.serviceability_details = serviceabilityDetails;
        this.bucket_id = str2;
        this.item_fulfilment_priority = i2;
    }
}
