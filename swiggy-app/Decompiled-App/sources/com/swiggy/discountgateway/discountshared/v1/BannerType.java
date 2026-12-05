package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BANNER_TYPE_UNSPECIFIED_INVALID", "BANNER_TYPE_FLOATIE", "BANNER_TYPE_IMMERSIVE", "BANNER_TYPE_MULTI_IMMERSIVE", "Unrecognized", "Companion", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_FLOATIE;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_IMMERSIVE;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_MULTI_IMMERSIVE;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_UNSPECIFIED_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType$Unrecognized;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BannerType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<BannerType> ADAPTER = new a(q.a(BannerType.class), Syntax.PROTO_3, BANNER_TYPE_UNSPECIFIED_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26666a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_FLOATIE;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BANNER_TYPE_FLOATIE extends BannerType {

        @NotNull
        public static final BANNER_TYPE_FLOATIE INSTANCE = new BANNER_TYPE_FLOATIE();

        private BANNER_TYPE_FLOATIE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BANNER_TYPE_FLOATIE);
        }

        public final int hashCode() {
            return -1549874943;
        }

        public final String toString() {
            return "BANNER_TYPE_FLOATIE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_IMMERSIVE;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BANNER_TYPE_IMMERSIVE extends BannerType {

        @NotNull
        public static final BANNER_TYPE_IMMERSIVE INSTANCE = new BANNER_TYPE_IMMERSIVE();

        private BANNER_TYPE_IMMERSIVE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BANNER_TYPE_IMMERSIVE);
        }

        public final int hashCode() {
            return -122787580;
        }

        public final String toString() {
            return "BANNER_TYPE_IMMERSIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_MULTI_IMMERSIVE;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BANNER_TYPE_MULTI_IMMERSIVE extends BannerType {

        @NotNull
        public static final BANNER_TYPE_MULTI_IMMERSIVE INSTANCE = new BANNER_TYPE_MULTI_IMMERSIVE();

        private BANNER_TYPE_MULTI_IMMERSIVE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BANNER_TYPE_MULTI_IMMERSIVE);
        }

        public final int hashCode() {
            return 762135198;
        }

        public final String toString() {
            return "BANNER_TYPE_MULTI_IMMERSIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/BannerType$BANNER_TYPE_UNSPECIFIED_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BANNER_TYPE_UNSPECIFIED_INVALID extends BannerType {

        @NotNull
        public static final BANNER_TYPE_UNSPECIFIED_INVALID INSTANCE = new BANNER_TYPE_UNSPECIFIED_INVALID();

        private BANNER_TYPE_UNSPECIFIED_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BANNER_TYPE_UNSPECIFIED_INVALID);
        }

        public final int hashCode() {
            return 645643224;
        }

        public final String toString() {
            return "BANNER_TYPE_UNSPECIFIED_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/BannerType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static BannerType a(int i2) {
            if (i2 == 0) {
                return BANNER_TYPE_UNSPECIFIED_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return BANNER_TYPE_FLOATIE.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : BANNER_TYPE_MULTI_IMMERSIVE.INSTANCE;
            }
            return BANNER_TYPE_IMMERSIVE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/BannerType$Unrecognized;", "Lcom/swiggy/discountgateway/discountshared/v1/BannerType;", "", "value", "<init>", "(I)V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends BannerType {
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

        @Override // com.swiggy.discountgateway.discountshared.v1.BannerType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26663a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private BannerType(int i2) {
        this.f26666a = i2;
    }

    @NotNull
    public static final BannerType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26663a() {
        return this.f26666a;
    }

    public /* synthetic */ BannerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
