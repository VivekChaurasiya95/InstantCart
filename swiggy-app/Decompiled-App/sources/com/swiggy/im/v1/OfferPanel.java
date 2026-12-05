package com.swiggy.im.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010$R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "type", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "text_color", "sub_text_color", "offer_value", "", "icons", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/im/v1/OfferPanel$AdditionalInfo;", "additional_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/OfferPanel$OfferType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/im/v1/OfferPanel$AdditionalInfo;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "getType", "()Lcom/swiggy/im/v1/OfferPanel$OfferType;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSub_text", "getText_color", "getSub_text_color", "getOffer_value", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/im/v1/OfferPanel$AdditionalInfo;", "getAdditional_info", "()Lcom/swiggy/im/v1/OfferPanel$AdditionalInfo;", "Ljava/util/List;", "getIcons", "()Ljava/util/List;", "OfferType", "AdditionalInfo", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPanel extends Message {

    @NotNull
    public static final ProtoAdapter<OfferPanel> ADAPTER = new k3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferPanel.class), "type.googleapis.com/swiggy.im.v1.OfferPanel", Syntax.PROTO_3, null, "swiggy/im/v1/offers_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.OfferPanel$AdditionalInfo#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final AdditionalInfo additional_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<String> icons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String offer_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String sub_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.swiggy.im.v1.OfferPanel$OfferType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final OfferType type;

    public OfferPanel(OfferType offerType, String str, String str2, String str3, String str4, String str5, List list, Cta cta, AdditionalInfo additionalInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? OfferType.OFFER_TYPE_INVALID.INSTANCE : offerType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? null : additionalInfo, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferPanel a(OfferPanel offerPanel, Cta cta, AdditionalInfo additionalInfo, ByteString byteString) {
        OfferType offerType = offerPanel.type;
        String str = offerPanel.text;
        String str2 = offerPanel.sub_text;
        String str3 = offerPanel.text_color;
        String str4 = offerPanel.sub_text_color;
        String str5 = offerPanel.offer_value;
        List<String> list = offerPanel.icons;
        offerPanel.getClass();
        return new OfferPanel(offerType, str, str2, str3, str4, str5, list, cta, additionalInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferPanel)) {
            return false;
        }
        OfferPanel offerPanel = (OfferPanel) obj;
        return Intrinsics.e(unknownFields(), offerPanel.unknownFields()) && Intrinsics.e(this.type, offerPanel.type) && Intrinsics.e(this.text, offerPanel.text) && Intrinsics.e(this.sub_text, offerPanel.sub_text) && Intrinsics.e(this.text_color, offerPanel.text_color) && Intrinsics.e(this.sub_text_color, offerPanel.sub_text_color) && Intrinsics.e(this.offer_value, offerPanel.offer_value) && Intrinsics.e(this.icons, offerPanel.icons) && Intrinsics.e(this.cta, offerPanel.cta) && Intrinsics.e(this.additional_info, offerPanel.additional_info);
    }

    public final AdditionalInfo getAdditional_info() {
        return this.additional_info;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> getIcons() {
        return this.icons;
    }

    @NotNull
    public final String getOffer_value() {
        return this.offer_value;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getSub_text_color() {
        return this.sub_text_color;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final OfferType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.text), 37, this.sub_text), 37, this.text_color), 37, this.sub_text_color), 37, this.offer_value), 37, this.icons);
        Cta cta = this.cta;
        int iHashCode = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
        AdditionalInfo additionalInfo = this.additional_info;
        int iHashCode2 = iHashCode + (additionalInfo != null ? additionalInfo.hashCode() : 0);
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
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_value=", Internal.sanitize(this.offer_value), arrayList);
        if (!this.icons.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("icons=", Internal.sanitize(this.icons), arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        AdditionalInfo additionalInfo = this.additional_info;
        if (additionalInfo != null) {
            arrayList.add("additional_info=" + additionalInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferPanel{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_TYPE_INVALID", "OFFER_TYPE_EMI", "OFFER_TYPE_PAYMENT_OFFER", "OFFER_TYPE_COUPON", "OFFER_TYPE_CARD_CASHBACK", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_CARD_CASHBACK;", "Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_COUPON;", "Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_EMI;", "Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_INVALID;", "Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_PAYMENT_OFFER;", "Lcom/swiggy/im/v1/OfferPanel$OfferType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class OfferType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<OfferType> ADAPTER = new l3(kotlin.jvm.internal.q.a(OfferType.class), Syntax.PROTO_3, OFFER_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26866a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static OfferType a(int i2) {
                if (i2 == 0) {
                    return OFFER_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return OFFER_TYPE_EMI.INSTANCE;
                }
                if (i2 == 2) {
                    return OFFER_TYPE_PAYMENT_OFFER.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : OFFER_TYPE_CARD_CASHBACK.INSTANCE;
                }
                return OFFER_TYPE_COUPON.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_CARD_CASHBACK;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OFFER_TYPE_CARD_CASHBACK extends OfferType {

            @NotNull
            public static final OFFER_TYPE_CARD_CASHBACK INSTANCE = new OFFER_TYPE_CARD_CASHBACK();

            private OFFER_TYPE_CARD_CASHBACK() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OFFER_TYPE_CARD_CASHBACK);
            }

            public final int hashCode() {
                return -1773692081;
            }

            public final String toString() {
                return "OFFER_TYPE_CARD_CASHBACK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_COUPON;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OFFER_TYPE_COUPON extends OfferType {

            @NotNull
            public static final OFFER_TYPE_COUPON INSTANCE = new OFFER_TYPE_COUPON();

            private OFFER_TYPE_COUPON() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OFFER_TYPE_COUPON);
            }

            public final int hashCode() {
                return 1815905920;
            }

            public final String toString() {
                return "OFFER_TYPE_COUPON";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_EMI;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OFFER_TYPE_EMI extends OfferType {

            @NotNull
            public static final OFFER_TYPE_EMI INSTANCE = new OFFER_TYPE_EMI();

            private OFFER_TYPE_EMI() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OFFER_TYPE_EMI);
            }

            public final int hashCode() {
                return 1182400647;
            }

            public final String toString() {
                return "OFFER_TYPE_EMI";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_INVALID;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OFFER_TYPE_INVALID extends OfferType {

            @NotNull
            public static final OFFER_TYPE_INVALID INSTANCE = new OFFER_TYPE_INVALID();

            private OFFER_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OFFER_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1460407997;
            }

            public final String toString() {
                return "OFFER_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType$OFFER_TYPE_PAYMENT_OFFER;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OFFER_TYPE_PAYMENT_OFFER extends OfferType {

            @NotNull
            public static final OFFER_TYPE_PAYMENT_OFFER INSTANCE = new OFFER_TYPE_PAYMENT_OFFER();

            private OFFER_TYPE_PAYMENT_OFFER() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OFFER_TYPE_PAYMENT_OFFER);
            }

            public final int hashCode() {
                return -982283511;
            }

            public final String toString() {
                return "OFFER_TYPE_PAYMENT_OFFER";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$OfferType$Unrecognized;", "Lcom/swiggy/im/v1/OfferPanel$OfferType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends OfferType {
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

            @Override // com.swiggy.im.v1.OfferPanel.OfferType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26879a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private OfferType(int i2) {
            this.f26866a = i2;
        }

        @NotNull
        public static final OfferType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26879a() {
            return this.f26866a;
        }

        public /* synthetic */ OfferType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/OfferPanel$AdditionalInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "background_color", "offer_value", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getBackground_color", "getOffer_value", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AdditionalInfo extends Message {

        @NotNull
        public static final ProtoAdapter<AdditionalInfo> ADAPTER = new j3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdditionalInfo.class), "type.googleapis.com/swiggy.im.v1.OfferPanel.AdditionalInfo", Syntax.PROTO_3, null, "swiggy/im/v1/offers_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String offer_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text_color;

        public /* synthetic */ AdditionalInfo(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static AdditionalInfo a(AdditionalInfo additionalInfo, ByteString byteString) {
            String str = additionalInfo.text;
            String str2 = additionalInfo.text_color;
            String str3 = additionalInfo.background_color;
            String str4 = additionalInfo.offer_value;
            additionalInfo.getClass();
            return new AdditionalInfo(str, str2, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AdditionalInfo)) {
                return false;
            }
            AdditionalInfo additionalInfo = (AdditionalInfo) obj;
            return Intrinsics.e(unknownFields(), additionalInfo.unknownFields()) && Intrinsics.e(this.text, additionalInfo.text) && Intrinsics.e(this.text_color, additionalInfo.text_color) && Intrinsics.e(this.background_color, additionalInfo.background_color) && Intrinsics.e(this.offer_value, additionalInfo.offer_value);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getOffer_value() {
            return this.offer_value;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.offer_value.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37, this.background_color);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("offer_value=", Internal.sanitize(this.offer_value), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "AdditionalInfo{", "}", null, 56);
        }

        public AdditionalInfo() {
            this(null, null, null, null, null, 31, null);
        }

        public AdditionalInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.text_color = str2;
            this.background_color = str3;
            this.offer_value = str4;
        }
    }

    public OfferPanel() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public OfferPanel(@NotNull OfferType offerType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<String> list, Cta cta, AdditionalInfo additionalInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = offerType;
        this.text = str;
        this.sub_text = str2;
        this.text_color = str3;
        this.sub_text_color = str4;
        this.offer_value = str5;
        this.cta = cta;
        this.additional_info = additionalInfo;
        this.icons = Internal.immutableCopyOf("icons", list);
    }
}
