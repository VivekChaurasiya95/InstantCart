package com.swiggy.dinersone.deals.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/Coupon;", "Lcom/squareup/wire/Message;", "", "", "code", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "available_coupon_count", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType;", "type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/dinersone/deals/v1/Coupon$CouponType;Lokio/ByteString;)V", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "getDescription", "I", "getAvailable_coupon_count", "()I", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType;", "getType", "()Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType;", "CouponType", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Coupon extends Message {

    @NotNull
    public static final ProtoAdapter<Coupon> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Coupon.class), "type.googleapis.com/swiggy.dinersone.deals.v1.Coupon", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "availableCouponCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int available_coupon_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.Coupon$CouponType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final CouponType type;

    public /* synthetic */ Coupon(String str, String str2, int i2, CouponType couponType, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? CouponType.COUPON_TYPE_INVALID.INSTANCE : couponType, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Coupon a(Coupon coupon, ByteString byteString) {
        String str = coupon.code;
        String str2 = coupon.description;
        int i2 = coupon.available_coupon_count;
        CouponType couponType = coupon.type;
        coupon.getClass();
        return new Coupon(str, str2, i2, couponType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Coupon)) {
            return false;
        }
        Coupon coupon = (Coupon) obj;
        return Intrinsics.e(unknownFields(), coupon.unknownFields()) && Intrinsics.e(this.code, coupon.code) && Intrinsics.e(this.description, coupon.description) && this.available_coupon_count == coupon.available_coupon_count && Intrinsics.e(this.type, coupon.type);
    }

    public final int getAvailable_coupon_count() {
        return this.available_coupon_count;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final CouponType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.type.hashCode() + androidx.camera.camera2.internal.l.b(this.available_coupon_count, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.code), 37, this.description), 37);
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
        com.google.android.gms.internal.ads.a.v("code=", Internal.sanitize(this.code), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.appsflyer.internal.k.q(this.available_coupon_count, "available_coupon_count=", arrayList);
        arrayList.add("type=" + this.type);
        return CollectionsKt.b0(arrayList, ", ", "Coupon{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "COUPON_TYPE_INVALID", "COUPON_TYPE_JUST_FOR_YOU", "Unrecognized", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType$COUPON_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType$COUPON_TYPE_JUST_FOR_YOU;", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CouponType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CouponType> ADAPTER = new c(kotlin.jvm.internal.q.a(CouponType.class), Syntax.PROTO_3, COUPON_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26657a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType$COUPON_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_TYPE_INVALID extends CouponType {

            @NotNull
            public static final COUPON_TYPE_INVALID INSTANCE = new COUPON_TYPE_INVALID();

            private COUPON_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1025401291;
            }

            public final String toString() {
                return "COUPON_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType$COUPON_TYPE_JUST_FOR_YOU;", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class COUPON_TYPE_JUST_FOR_YOU extends CouponType {

            @NotNull
            public static final COUPON_TYPE_JUST_FOR_YOU INSTANCE = new COUPON_TYPE_JUST_FOR_YOU();

            private COUPON_TYPE_JUST_FOR_YOU() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof COUPON_TYPE_JUST_FOR_YOU);
            }

            public final int hashCode() {
                return -1832814686;
            }

            public final String toString() {
                return "COUPON_TYPE_JUST_FOR_YOU";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/Coupon$CouponType;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CouponType {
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

            @Override // com.swiggy.dinersone.deals.v1.Coupon.CouponType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26640a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CouponType(int i2) {
            this.f26657a = i2;
        }

        @NotNull
        public static final CouponType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : COUPON_TYPE_JUST_FOR_YOU.INSTANCE;
            }
            return COUPON_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26640a() {
            return this.f26657a;
        }

        public /* synthetic */ CouponType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Coupon() {
        this(null, null, 0, null, null, 31, null);
    }

    public Coupon(@NotNull String str, @NotNull String str2, int i2, @NotNull CouponType couponType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.code = str;
        this.description = str2;
        this.available_coupon_count = i2;
        this.type = couponType;
    }
}
