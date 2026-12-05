package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001c\u001d\u001eBC\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OfferList;", "offers", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "additional_info", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "", "celebratory_offer_lottie_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getAdditional_info", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Ljava/lang/String;", "getCelebratory_offer_lottie_url", "()Ljava/lang/String;", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "OfferList", "Offer", "OrientationType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayAtRestaurantOffers extends Message {

    @NotNull
    public static final ProtoAdapter<PayAtRestaurantOffers> ADAPTER = new j2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PayAtRestaurantOffers.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.PayAtRestaurantOffers", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo additional_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final AnimationConfig animation_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "celebratoryOfferLottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String celebratory_offer_lottie_url;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers$OfferList#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<OfferList> offers;

    public PayAtRestaurantOffers(List list, TextInfo textInfo, AnimationConfig animationConfig, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? null : animationConfig, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static PayAtRestaurantOffers a(PayAtRestaurantOffers payAtRestaurantOffers, List list, TextInfo textInfo, AnimationConfig animationConfig, ByteString byteString) {
        String str = payAtRestaurantOffers.celebratory_offer_lottie_url;
        payAtRestaurantOffers.getClass();
        return new PayAtRestaurantOffers(list, textInfo, animationConfig, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PayAtRestaurantOffers)) {
            return false;
        }
        PayAtRestaurantOffers payAtRestaurantOffers = (PayAtRestaurantOffers) obj;
        return Intrinsics.e(unknownFields(), payAtRestaurantOffers.unknownFields()) && Intrinsics.e(this.offers, payAtRestaurantOffers.offers) && Intrinsics.e(this.additional_info, payAtRestaurantOffers.additional_info) && Intrinsics.e(this.animation_config, payAtRestaurantOffers.animation_config) && Intrinsics.e(this.celebratory_offer_lottie_url, payAtRestaurantOffers.celebratory_offer_lottie_url);
    }

    public final TextInfo getAdditional_info() {
        return this.additional_info;
    }

    public final AnimationConfig getAnimation_config() {
        return this.animation_config;
    }

    @NotNull
    public final String getCelebratory_offer_lottie_url() {
        return this.celebratory_offer_lottie_url;
    }

    @NotNull
    public final List<OfferList> getOffers() {
        return this.offers;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.offers);
        TextInfo textInfo = this.additional_info;
        int iHashCode = (iD + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation_config;
        int iHashCode2 = this.celebratory_offer_lottie_url.hashCode() + ((iHashCode + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37);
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
        if (!this.offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
        }
        TextInfo textInfo = this.additional_info;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("additional_info=", textInfo, arrayList);
        }
        AnimationConfig animationConfig = this.animation_config;
        if (animationConfig != null) {
            arrayList.add("animation_config=" + animationConfig);
        }
        com.google.android.gms.internal.ads.a.v("celebratory_offer_lottie_url=", Internal.sanitize(this.celebratory_offer_lottie_url), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PayAtRestaurantOffers{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ORIENTATION_TYPE_INVALID", "ORIENTATION_TYPE_HORIZONTAL", "ORIENTATION_TYPE_VERTICAL", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$ORIENTATION_TYPE_HORIZONTAL;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$ORIENTATION_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$ORIENTATION_TYPE_VERTICAL;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class OrientationType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<OrientationType> ADAPTER = new o2(kotlin.jvm.internal.q.a(OrientationType.class), Syntax.PROTO_3, ORIENTATION_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27055a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$ORIENTATION_TYPE_HORIZONTAL;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ORIENTATION_TYPE_HORIZONTAL extends OrientationType {

            @NotNull
            public static final ORIENTATION_TYPE_HORIZONTAL INSTANCE = new ORIENTATION_TYPE_HORIZONTAL();

            private ORIENTATION_TYPE_HORIZONTAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ORIENTATION_TYPE_HORIZONTAL);
            }

            public final int hashCode() {
                return -838904944;
            }

            public final String toString() {
                return "ORIENTATION_TYPE_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$ORIENTATION_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ORIENTATION_TYPE_INVALID extends OrientationType {

            @NotNull
            public static final ORIENTATION_TYPE_INVALID INSTANCE = new ORIENTATION_TYPE_INVALID();

            private ORIENTATION_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ORIENTATION_TYPE_INVALID);
            }

            public final int hashCode() {
                return 710621675;
            }

            public final String toString() {
                return "ORIENTATION_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$ORIENTATION_TYPE_VERTICAL;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ORIENTATION_TYPE_VERTICAL extends OrientationType {

            @NotNull
            public static final ORIENTATION_TYPE_VERTICAL INSTANCE = new ORIENTATION_TYPE_VERTICAL();

            private ORIENTATION_TYPE_VERTICAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ORIENTATION_TYPE_VERTICAL);
            }

            public final int hashCode() {
                return -2053497374;
            }

            public final String toString() {
                return "ORIENTATION_TYPE_VERTICAL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends OrientationType {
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

            @Override // com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers.OrientationType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26863a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private OrientationType(int i2) {
            this.f27055a = i2;
        }

        @NotNull
        public static final OrientationType fromValue(int i2) {
            if (i2 == 0) {
                return ORIENTATION_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : ORIENTATION_TYPE_VERTICAL.INSTANCE;
            }
            return ORIENTATION_TYPE_HORIZONTAL.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26863a() {
            return this.f27055a;
        }

        public /* synthetic */ OrientationType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.Bu\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010)R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "logo_ctx", "Lcom/swiggy/presentation/dinersone/v1/Timer;", "timer", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "expiry_tool_tip", "", "", "offer_ids", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Header;", "header_", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Style;", "expired_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Lcom/swiggy/presentation/dinersone/v1/Timer;Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Header;Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Style;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Lcom/swiggy/presentation/dinersone/v1/Timer;", "getTimer", "()Lcom/swiggy/presentation/dinersone/v1/Timer;", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "getExpiry_tool_tip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Header;", "getHeader_", "()Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Header;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Style;", "getExpired_style", "()Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Style;", "Ljava/util/List;", "getOffer_ids", "()Ljava/util/List;", "Header", "Style", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Offer extends Message {

        @NotNull
        public static final ProtoAdapter<Offer> ADAPTER = new k2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Offer.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.PayAtRestaurantOffers.Offer", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers$Offer$Style#ADAPTER", jsonName = "expiredStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Style expired_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipInfo#ADAPTER", jsonName = "expiryToolTip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final TooltipInfo expiry_tool_tip;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers$Offer$Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Header header_;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final LogoCtx logo_ctx;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerIds", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
        @NotNull
        private final List<String> offer_ids;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo subtext;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo text;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Timer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Timer timer;

        public Offer(TextInfo textInfo, TextInfo textInfo2, LogoCtx logoCtx, Timer timer, TooltipInfo tooltipInfo, List list, Header header, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : logoCtx, (i2 & 8) != 0 ? null : timer, (i2 & 16) != 0 ? null : tooltipInfo, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : header, (i2 & 128) != 0 ? null : style, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static Offer a(Offer offer, TextInfo textInfo, TextInfo textInfo2, LogoCtx logoCtx, Timer timer, TooltipInfo tooltipInfo, Header header, Style style, ByteString byteString) {
            List<String> list = offer.offer_ids;
            offer.getClass();
            return new Offer(textInfo, textInfo2, logoCtx, timer, tooltipInfo, list, header, style, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) obj;
            return Intrinsics.e(unknownFields(), offer.unknownFields()) && Intrinsics.e(this.text, offer.text) && Intrinsics.e(this.subtext, offer.subtext) && Intrinsics.e(this.logo_ctx, offer.logo_ctx) && Intrinsics.e(this.timer, offer.timer) && Intrinsics.e(this.expiry_tool_tip, offer.expiry_tool_tip) && Intrinsics.e(this.offer_ids, offer.offer_ids) && Intrinsics.e(this.header_, offer.header_) && Intrinsics.e(this.expired_style, offer.expired_style);
        }

        public final Style getExpired_style() {
            return this.expired_style;
        }

        public final TooltipInfo getExpiry_tool_tip() {
            return this.expiry_tool_tip;
        }

        public final Header getHeader_() {
            return this.header_;
        }

        public final LogoCtx getLogo_ctx() {
            return this.logo_ctx;
        }

        @NotNull
        public final List<String> getOffer_ids() {
            return this.offer_ids;
        }

        public final TextInfo getSubtext() {
            return this.subtext;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final Timer getTimer() {
            return this.timer;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.text;
            int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.subtext;
            int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
            LogoCtx logoCtx = this.logo_ctx;
            int iHashCode4 = (iHashCode3 + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37;
            Timer timer = this.timer;
            int iHashCode5 = (iHashCode4 + (timer != null ? timer.hashCode() : 0)) * 37;
            TooltipInfo tooltipInfo = this.expiry_tool_tip;
            int iD = androidx.camera.camera2.internal.l.d((iHashCode5 + (tooltipInfo != null ? tooltipInfo.hashCode() : 0)) * 37, 37, this.offer_ids);
            Header header = this.header_;
            int iHashCode6 = (iD + (header != null ? header.hashCode() : 0)) * 37;
            Style style = this.expired_style;
            int iHashCode7 = iHashCode6 + (style != null ? style.hashCode() : 0);
            this.hashCode = iHashCode7;
            return iHashCode7;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.subtext;
            if (textInfo2 != null) {
                com.swiggy.gandalf.widgets.v2.h.z("subtext=", textInfo2, arrayList);
            }
            LogoCtx logoCtx = this.logo_ctx;
            if (logoCtx != null) {
                arrayList.add("logo_ctx=" + logoCtx);
            }
            Timer timer = this.timer;
            if (timer != null) {
                arrayList.add("timer=" + timer);
            }
            TooltipInfo tooltipInfo = this.expiry_tool_tip;
            if (tooltipInfo != null) {
                arrayList.add("expiry_tool_tip=" + tooltipInfo);
            }
            if (!this.offer_ids.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("offer_ids=", Internal.sanitize(this.offer_ids), arrayList);
            }
            Header header = this.header_;
            if (header != null) {
                arrayList.add("header_=" + header);
            }
            Style style = this.expired_style;
            if (style != null) {
                arrayList.add("expired_style=" + style);
            }
            return CollectionsKt.b0(arrayList, ", ", "Offer{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Style;", "Lcom/squareup/wire/Message;", "", "", "color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Style extends Message {

            @NotNull
            public static final ProtoAdapter<Style> ADAPTER = new m2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Style.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.PayAtRestaurantOffers.Offer.Style", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String color;

            public /* synthetic */ Style(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
            }

            public static Style a(Style style, ByteString byteString) {
                String str = style.color;
                style.getClass();
                return new Style(str, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Style)) {
                    return false;
                }
                Style style = (Style) obj;
                return Intrinsics.e(unknownFields(), style.unknownFields()) && Intrinsics.e(this.color, style.color);
            }

            @NotNull
            public final String getColor() {
                return this.color;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.color.hashCode() + (unknownFields().hashCode() * 37);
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
                com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Style{", "}", null, 56);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Style() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public Style(@NotNull String str, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.color = str;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer$Header;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "default", "expired", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getDefault", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getExpired", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Header extends Message {

            @NotNull
            public static final ProtoAdapter<Header> ADAPTER = new l2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Header.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.PayAtRestaurantOffers.Offer.Header", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final TextInfo default;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final TextInfo expired;

            public /* synthetic */ Header(TextInfo textInfo, TextInfo textInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Header)) {
                    return false;
                }
                Header header = (Header) obj;
                return Intrinsics.e(unknownFields(), header.unknownFields()) && Intrinsics.e(this.default, header.default) && Intrinsics.e(this.expired, header.expired);
            }

            public final TextInfo getDefault() {
                return this.default;
            }

            public final TextInfo getExpired() {
                return this.expired;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = unknownFields().hashCode() * 37;
                TextInfo textInfo = this.default;
                int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
                TextInfo textInfo2 = this.expired;
                int iHashCode3 = iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0);
                this.hashCode = iHashCode3;
                return iHashCode3;
            }

            @Override // com.squareup.wire.Message
            public final /* synthetic */ Message.Builder newBuilder() {
                throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
            }

            @Override // com.squareup.wire.Message
            public final String toString() {
                ArrayList arrayList = new ArrayList();
                TextInfo textInfo = this.default;
                if (textInfo != null) {
                    com.swiggy.gandalf.widgets.v2.h.z("default=", textInfo, arrayList);
                }
                TextInfo textInfo2 = this.expired;
                if (textInfo2 != null) {
                    com.swiggy.gandalf.widgets.v2.h.z("expired=", textInfo2, arrayList);
                }
                return CollectionsKt.b0(arrayList, ", ", "Header{", "}", null, 56);
            }

            public Header() {
                this(null, null, null, 7, null);
            }

            public Header(TextInfo textInfo, TextInfo textInfo2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.default = textInfo;
                this.expired = textInfo2;
            }
        }

        public Offer() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public Offer(TextInfo textInfo, TextInfo textInfo2, LogoCtx logoCtx, Timer timer, TooltipInfo tooltipInfo, @NotNull List<String> list, Header header, Style style, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = textInfo;
            this.subtext = textInfo2;
            this.logo_ctx = logoCtx;
            this.timer = timer;
            this.expiry_tool_tip = tooltipInfo;
            this.header_ = header;
            this.expired_style = style;
            this.offer_ids = Internal.immutableCopyOf("offer_ids", list);
        }
    }

    public PayAtRestaurantOffers() {
        this(null, null, null, null, null, 31, null);
    }

    public PayAtRestaurantOffers(@NotNull List<OfferList> list, TextInfo textInfo, AnimationConfig animationConfig, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.additional_info = textInfo;
        this.animation_config = animationConfig;
        this.celebratory_offer_lottie_url = str;
        this.offers = Internal.immutableCopyOf("offers", list);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OfferList;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "header_", "", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer;", "offers", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "scroll_config", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "dot_scroll_bar", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "orientation", "next_best_offers", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getScroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "getDot_scroll_bar", "()Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "getOrientation", "()Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "getNext_best_offers", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OfferList extends Message {

        @NotNull
        public static final ProtoAdapter<OfferList> ADAPTER = new n2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferList.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.PayAtRestaurantOffers.OfferList", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DotScrollBar#ADAPTER", jsonName = "dotScrollBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final DotScrollBar dot_scroll_bar;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo header_;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers$Offer#ADAPTER", jsonName = "nextBestOffers", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
        @NotNull
        private final List<Offer> next_best_offers;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers$Offer#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
        @NotNull
        private final List<Offer> offers;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers$OrientationType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final OrientationType orientation;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "scrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Layout.AutoScrollConfig scroll_config;

        public OfferList(TextInfo textInfo, List list, Layout.AutoScrollConfig autoScrollConfig, DotScrollBar dotScrollBar, OrientationType orientationType, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : autoScrollConfig, (i2 & 8) != 0 ? null : dotScrollBar, (i2 & 16) != 0 ? OrientationType.ORIENTATION_TYPE_INVALID.INSTANCE : orientationType, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static OfferList a(OfferList offerList, TextInfo textInfo, List list, Layout.AutoScrollConfig autoScrollConfig, DotScrollBar dotScrollBar, List list2, ByteString byteString) {
            OrientationType orientationType = offerList.orientation;
            offerList.getClass();
            return new OfferList(textInfo, list, autoScrollConfig, dotScrollBar, orientationType, list2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OfferList)) {
                return false;
            }
            OfferList offerList = (OfferList) obj;
            return Intrinsics.e(unknownFields(), offerList.unknownFields()) && Intrinsics.e(this.header_, offerList.header_) && Intrinsics.e(this.offers, offerList.offers) && Intrinsics.e(this.scroll_config, offerList.scroll_config) && Intrinsics.e(this.dot_scroll_bar, offerList.dot_scroll_bar) && Intrinsics.e(this.orientation, offerList.orientation) && Intrinsics.e(this.next_best_offers, offerList.next_best_offers);
        }

        public final DotScrollBar getDot_scroll_bar() {
            return this.dot_scroll_bar;
        }

        public final TextInfo getHeader_() {
            return this.header_;
        }

        @NotNull
        public final List<Offer> getNext_best_offers() {
            return this.next_best_offers;
        }

        @NotNull
        public final List<Offer> getOffers() {
            return this.offers;
        }

        @NotNull
        public final OrientationType getOrientation() {
            return this.orientation;
        }

        public final Layout.AutoScrollConfig getScroll_config() {
            return this.scroll_config;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.header_;
            int iD = androidx.camera.camera2.internal.l.d((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.offers);
            Layout.AutoScrollConfig autoScrollConfig = this.scroll_config;
            int iHashCode2 = (iD + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37;
            DotScrollBar dotScrollBar = this.dot_scroll_bar;
            int iHashCode3 = this.next_best_offers.hashCode() + ((this.orientation.hashCode() + ((iHashCode2 + (dotScrollBar != null ? dotScrollBar.hashCode() : 0)) * 37)) * 37);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            TextInfo textInfo = this.header_;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("header_=", textInfo, arrayList);
            }
            if (!this.offers.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
            }
            Layout.AutoScrollConfig autoScrollConfig = this.scroll_config;
            if (autoScrollConfig != null) {
                arrayList.add("scroll_config=" + autoScrollConfig);
            }
            DotScrollBar dotScrollBar = this.dot_scroll_bar;
            if (dotScrollBar != null) {
                arrayList.add("dot_scroll_bar=" + dotScrollBar);
            }
            arrayList.add("orientation=" + this.orientation);
            if (!this.next_best_offers.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("next_best_offers=", arrayList, this.next_best_offers);
            }
            return CollectionsKt.b0(arrayList, ", ", "OfferList{", "}", null, 56);
        }

        public OfferList() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public OfferList(TextInfo textInfo, @NotNull List<Offer> list, Layout.AutoScrollConfig autoScrollConfig, DotScrollBar dotScrollBar, @NotNull OrientationType orientationType, @NotNull List<Offer> list2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.header_ = textInfo;
            this.scroll_config = autoScrollConfig;
            this.dot_scroll_bar = dotScrollBar;
            this.orientation = orientationType;
            this.offers = Internal.immutableCopyOf("offers", list);
            this.next_best_offers = Internal.immutableCopyOf("next_best_offers", list2);
        }
    }
}
