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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "REWARD_CAMPAIGN_TYPE_INVALID", "REWARD_CAMPAIGN_TYPE_NONE", "REWARD_CAMPAIGN_TYPE_THIRD_PARTY", "REWARD_CAMPAIGN_TYPE_FIRST_PARTY", "Unrecognized", "Companion", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_FIRST_PARTY;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_NONE;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_THIRD_PARTY;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$Unrecognized;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RewardCampaignType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RewardCampaignType> ADAPTER = new k(q.a(RewardCampaignType.class), Syntax.PROTO_3, REWARD_CAMPAIGN_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26671a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static RewardCampaignType a(int i2) {
            if (i2 == 0) {
                return REWARD_CAMPAIGN_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return REWARD_CAMPAIGN_TYPE_NONE.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : REWARD_CAMPAIGN_TYPE_FIRST_PARTY.INSTANCE;
            }
            return REWARD_CAMPAIGN_TYPE_THIRD_PARTY.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_FIRST_PARTY;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_CAMPAIGN_TYPE_FIRST_PARTY extends RewardCampaignType {

        @NotNull
        public static final REWARD_CAMPAIGN_TYPE_FIRST_PARTY INSTANCE = new REWARD_CAMPAIGN_TYPE_FIRST_PARTY();

        private REWARD_CAMPAIGN_TYPE_FIRST_PARTY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_CAMPAIGN_TYPE_FIRST_PARTY);
        }

        public final int hashCode() {
            return 778568483;
        }

        public final String toString() {
            return "REWARD_CAMPAIGN_TYPE_FIRST_PARTY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_CAMPAIGN_TYPE_INVALID extends RewardCampaignType {

        @NotNull
        public static final REWARD_CAMPAIGN_TYPE_INVALID INSTANCE = new REWARD_CAMPAIGN_TYPE_INVALID();

        private REWARD_CAMPAIGN_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_CAMPAIGN_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1281200803;
        }

        public final String toString() {
            return "REWARD_CAMPAIGN_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_NONE;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_CAMPAIGN_TYPE_NONE extends RewardCampaignType {

        @NotNull
        public static final REWARD_CAMPAIGN_TYPE_NONE INSTANCE = new REWARD_CAMPAIGN_TYPE_NONE();

        private REWARD_CAMPAIGN_TYPE_NONE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_CAMPAIGN_TYPE_NONE);
        }

        public final int hashCode() {
            return -110385684;
        }

        public final String toString() {
            return "REWARD_CAMPAIGN_TYPE_NONE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$REWARD_CAMPAIGN_TYPE_THIRD_PARTY;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REWARD_CAMPAIGN_TYPE_THIRD_PARTY extends RewardCampaignType {

        @NotNull
        public static final REWARD_CAMPAIGN_TYPE_THIRD_PARTY INSTANCE = new REWARD_CAMPAIGN_TYPE_THIRD_PARTY();

        private REWARD_CAMPAIGN_TYPE_THIRD_PARTY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REWARD_CAMPAIGN_TYPE_THIRD_PARTY);
        }

        public final int hashCode() {
            return 1911787674;
        }

        public final String toString() {
            return "REWARD_CAMPAIGN_TYPE_THIRD_PARTY";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType$Unrecognized;", "Lcom/swiggy/discountgateway/discountshared/v1/RewardCampaignType;", "", "value", "<init>", "(I)V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RewardCampaignType {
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

        @Override // com.swiggy.discountgateway.discountshared.v1.RewardCampaignType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26659a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RewardCampaignType(int i2) {
        this.f26671a = i2;
    }

    @NotNull
    public static final RewardCampaignType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26659a() {
        return this.f26671a;
    }

    public /* synthetic */ RewardCampaignType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
