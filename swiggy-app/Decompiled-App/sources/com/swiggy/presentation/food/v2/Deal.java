package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.WelcomeWidget;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\b56789:;<B}\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010/\u001a\u0004\b0\u00101R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u00104¨\u0006="}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/presentation/food/v2/Deal$Price;", "price", "Lcom/swiggy/presentation/food/v2/Deal$Rule;", "rule", "", "Lcom/swiggy/presentation/food/v2/Deal$Badge;", "badges", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "status", "Lcom/swiggy/presentation/food/v2/Deal$Button;", "button", "Lcom/swiggy/presentation/food/v2/Deal$TnC;", "tnc", "Lcom/swiggy/presentation/food/v2/Deal$StatusComm;", "status_comm", "Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;", "dinecash_price", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Deal$Price;Lcom/swiggy/presentation/food/v2/Deal$Rule;Ljava/util/List;Lcom/swiggy/presentation/food/v2/Deal$Status;Lcom/swiggy/presentation/food/v2/Deal$Button;Lcom/swiggy/presentation/food/v2/Deal$TnC;Lcom/swiggy/presentation/food/v2/Deal$StatusComm;Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/Deal$Price;", "getPrice", "()Lcom/swiggy/presentation/food/v2/Deal$Price;", "Lcom/swiggy/presentation/food/v2/Deal$Rule;", "getRule", "()Lcom/swiggy/presentation/food/v2/Deal$Rule;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "getStatus", "()Lcom/swiggy/presentation/food/v2/Deal$Status;", "Lcom/swiggy/presentation/food/v2/Deal$Button;", "getButton", "()Lcom/swiggy/presentation/food/v2/Deal$Button;", "Lcom/swiggy/presentation/food/v2/Deal$TnC;", "getTnc", "()Lcom/swiggy/presentation/food/v2/Deal$TnC;", "Lcom/swiggy/presentation/food/v2/Deal$StatusComm;", "getStatus_comm", "()Lcom/swiggy/presentation/food/v2/Deal$StatusComm;", "Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;", "getDinecash_price", "()Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;", "Ljava/util/List;", "getBadges", "()Ljava/util/List;", "StatusComm", "Status", "Badge", "Price", "DineCashPrice", "Rule", "TnC", "Button", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Deal extends Message {

    @NotNull
    public static final ProtoAdapter<Deal> ADAPTER = new b2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Deal.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Badge#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 5)
    @NotNull
    private final List<Badge> badges;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Button#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 7)
    private final Button button;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$DineCashPrice#ADAPTER", jsonName = "dinecashPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 10)
    private final DineCashPrice dinecash_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Price#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 3)
    private final Price price;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Rule#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
    private final Rule rule;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Status#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 6)
    @NotNull
    private final Status status;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$StatusComm#ADAPTER", jsonName = "statusComm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 9)
    private final StatusComm status_comm;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$TnC#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 8)
    private final TnC tnc;

    public Deal(String str, Price price, Rule rule, List list, Status status, Button button, TnC tnC, StatusComm statusComm, DineCashPrice dineCashPrice, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : price, (i2 & 4) != 0 ? null : rule, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? Status.STATUS_INVALID.INSTANCE : status, (i2 & 32) != 0 ? null : button, (i2 & 64) != 0 ? null : tnC, (i2 & 128) != 0 ? null : statusComm, (i2 & 256) != 0 ? null : dineCashPrice, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static Deal a(Deal deal, Price price, Rule rule, List list, Button button, TnC tnC, StatusComm statusComm, DineCashPrice dineCashPrice, ByteString byteString) {
        String str = deal.id;
        Status status = deal.status;
        deal.getClass();
        return new Deal(str, price, rule, list, status, button, tnC, statusComm, dineCashPrice, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Deal)) {
            return false;
        }
        Deal deal = (Deal) obj;
        return Intrinsics.e(unknownFields(), deal.unknownFields()) && Intrinsics.e(this.id, deal.id) && Intrinsics.e(this.price, deal.price) && Intrinsics.e(this.rule, deal.rule) && Intrinsics.e(this.badges, deal.badges) && Intrinsics.e(this.status, deal.status) && Intrinsics.e(this.button, deal.button) && Intrinsics.e(this.tnc, deal.tnc) && Intrinsics.e(this.status_comm, deal.status_comm) && Intrinsics.e(this.dinecash_price, deal.dinecash_price);
    }

    @NotNull
    public final List<Badge> getBadges() {
        return this.badges;
    }

    public final Button getButton() {
        return this.button;
    }

    public final DineCashPrice getDinecash_price() {
        return this.dinecash_price;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final Rule getRule() {
        return this.rule;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public final StatusComm getStatus_comm() {
        return this.status_comm;
    }

    public final TnC getTnc() {
        return this.tnc;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        Price price = this.price;
        int iHashCode = (iB + (price != null ? price.hashCode() : 0)) * 37;
        Rule rule = this.rule;
        int iHashCode2 = (this.status.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (rule != null ? rule.hashCode() : 0)) * 37, 37, this.badges)) * 37;
        Button button = this.button;
        int iHashCode3 = (iHashCode2 + (button != null ? button.hashCode() : 0)) * 37;
        TnC tnC = this.tnc;
        int iHashCode4 = (iHashCode3 + (tnC != null ? tnC.hashCode() : 0)) * 37;
        StatusComm statusComm = this.status_comm;
        int iHashCode5 = (iHashCode4 + (statusComm != null ? statusComm.hashCode() : 0)) * 37;
        DineCashPrice dineCashPrice = this.dinecash_price;
        int iHashCode6 = iHashCode5 + (dineCashPrice != null ? dineCashPrice.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Price price = this.price;
        if (price != null) {
            arrayList.add("price=" + price);
        }
        Rule rule = this.rule;
        if (rule != null) {
            arrayList.add("rule=" + rule);
        }
        if (!this.badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("badges=", arrayList, this.badges);
        }
        arrayList.add("status=" + this.status);
        Button button = this.button;
        if (button != null) {
            arrayList.add("button=" + button);
        }
        TnC tnC = this.tnc;
        if (tnC != null) {
            arrayList.add("tnc=" + tnC);
        }
        StatusComm statusComm = this.status_comm;
        if (statusComm != null) {
            arrayList.add("status_comm=" + statusComm);
        }
        DineCashPrice dineCashPrice = this.dinecash_price;
        if (dineCashPrice != null) {
            arrayList.add("dinecash_price=" + dineCashPrice);
        }
        return CollectionsKt.b0(arrayList, ", ", "Deal{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "type", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "getType", "()Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "ButtonType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Button extends Message {

        @NotNull
        public static final ProtoAdapter<Button> ADAPTER = new a2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Button.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.Button", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Cta cta;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Button$ButtonType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final ButtonType type;

        public /* synthetic */ Button(ButtonType buttonType, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? ButtonType.BUTTON_TYPE_INVALID.INSTANCE : buttonType, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Button a(Button button, Cta cta, ByteString byteString) {
            ButtonType buttonType = button.type;
            button.getClass();
            return new Button(buttonType, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Button)) {
                return false;
            }
            Button button = (Button) obj;
            return Intrinsics.e(unknownFields(), button.unknownFields()) && Intrinsics.e(this.type, button.type) && Intrinsics.e(this.cta, button.cta);
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final ButtonType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
            Cta cta = this.cta;
            int iHashCode2 = iHashCode + (cta != null ? cta.hashCode() : 0);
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
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Button{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BUTTON_TYPE_INVALID", "BUTTON_TYPE_SUPER", "BUTTON_TYPE_ADD", "BUTTON_TYPE_ADD_SMALL", "BUTTON_TYPE_ADD_XS", "BUTTON_TYPE_GET", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_ADD;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_ADD_SMALL;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_ADD_XS;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_GET;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_SUPER;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class ButtonType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<ButtonType> ADAPTER = new z1(kotlin.jvm.internal.q.a(ButtonType.class), Syntax.PROTO_3, BUTTON_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f27086a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_ADD;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BUTTON_TYPE_ADD extends ButtonType {

                @NotNull
                public static final BUTTON_TYPE_ADD INSTANCE = new BUTTON_TYPE_ADD();

                private BUTTON_TYPE_ADD() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BUTTON_TYPE_ADD);
                }

                public final int hashCode() {
                    return -435453334;
                }

                public final String toString() {
                    return "BUTTON_TYPE_ADD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_ADD_SMALL;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BUTTON_TYPE_ADD_SMALL extends ButtonType {

                @NotNull
                public static final BUTTON_TYPE_ADD_SMALL INSTANCE = new BUTTON_TYPE_ADD_SMALL();

                private BUTTON_TYPE_ADD_SMALL() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BUTTON_TYPE_ADD_SMALL);
                }

                public final int hashCode() {
                    return 1778944722;
                }

                public final String toString() {
                    return "BUTTON_TYPE_ADD_SMALL";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_ADD_XS;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BUTTON_TYPE_ADD_XS extends ButtonType {

                @NotNull
                public static final BUTTON_TYPE_ADD_XS INSTANCE = new BUTTON_TYPE_ADD_XS();

                private BUTTON_TYPE_ADD_XS() {
                    super(4, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BUTTON_TYPE_ADD_XS);
                }

                public final int hashCode() {
                    return -1788945168;
                }

                public final String toString() {
                    return "BUTTON_TYPE_ADD_XS";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_GET;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BUTTON_TYPE_GET extends ButtonType {

                @NotNull
                public static final BUTTON_TYPE_GET INSTANCE = new BUTTON_TYPE_GET();

                private BUTTON_TYPE_GET() {
                    super(5, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BUTTON_TYPE_GET);
                }

                public final int hashCode() {
                    return -435447521;
                }

                public final String toString() {
                    return "BUTTON_TYPE_GET";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BUTTON_TYPE_INVALID extends ButtonType {

                @NotNull
                public static final BUTTON_TYPE_INVALID INSTANCE = new BUTTON_TYPE_INVALID();

                private BUTTON_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BUTTON_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -810621120;
                }

                public final String toString() {
                    return "BUTTON_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$BUTTON_TYPE_SUPER;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BUTTON_TYPE_SUPER extends ButtonType {

                @NotNull
                public static final BUTTON_TYPE_SUPER INSTANCE = new BUTTON_TYPE_SUPER();

                private BUTTON_TYPE_SUPER() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BUTTON_TYPE_SUPER);
                }

                public final int hashCode() {
                    return -1841682684;
                }

                public final String toString() {
                    return "BUTTON_TYPE_SUPER";
                }
            }

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static ButtonType a(int i2) {
                    if (i2 == 0) {
                        return BUTTON_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return BUTTON_TYPE_SUPER.INSTANCE;
                    }
                    if (i2 == 2) {
                        return BUTTON_TYPE_ADD.INSTANCE;
                    }
                    if (i2 == 3) {
                        return BUTTON_TYPE_ADD_SMALL.INSTANCE;
                    }
                    if (i2 != 4) {
                        return i2 != 5 ? new Unrecognized(i2) : BUTTON_TYPE_GET.INSTANCE;
                    }
                    return BUTTON_TYPE_ADD_XS.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/Deal$Button$ButtonType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends ButtonType {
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

                @Override // com.swiggy.presentation.food.v2.Deal.Button.ButtonType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26902a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private ButtonType(int i2) {
                this.f27086a = i2;
            }

            @NotNull
            public static final ButtonType fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26902a() {
                return this.f27086a;
            }

            public /* synthetic */ ButtonType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public Button() {
            this(null, null, null, 7, null);
        }

        public Button(@NotNull ButtonType buttonType, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = buttonType;
            this.cta = cta;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\t\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "STATUS_INVALID", "STATUS_OOS", "STATUS_UPCOMING", "STATUS_IN_STOCK", "STATUS_ACTIVE", "STATUS_REDEEMED", "STATUS_EXPIRED", "STATUS_EXPIRING_SOON", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_ACTIVE;", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_EXPIRED;", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_EXPIRING_SOON;", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_INVALID;", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_IN_STOCK;", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_OOS;", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_REDEEMED;", "Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_UPCOMING;", "Lcom/swiggy/presentation/food/v2/Deal$Status$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Status implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Status> ADAPTER = new g2(kotlin.jvm.internal.q.a(Status.class), Syntax.PROTO_3, STATUS_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27087a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Status a(int i2) {
                switch (i2) {
                    case 0:
                        return STATUS_INVALID.INSTANCE;
                    case 1:
                        return STATUS_OOS.INSTANCE;
                    case 2:
                        return STATUS_UPCOMING.INSTANCE;
                    case 3:
                        return STATUS_IN_STOCK.INSTANCE;
                    case 4:
                        return STATUS_ACTIVE.INSTANCE;
                    case 5:
                        return STATUS_REDEEMED.INSTANCE;
                    case 6:
                        return STATUS_EXPIRED.INSTANCE;
                    case 7:
                        return STATUS_EXPIRING_SOON.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_ACTIVE;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_ACTIVE extends Status {

            @NotNull
            public static final STATUS_ACTIVE INSTANCE = new STATUS_ACTIVE();

            private STATUS_ACTIVE() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_ACTIVE);
            }

            public final int hashCode() {
                return 817517968;
            }

            public final String toString() {
                return "STATUS_ACTIVE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_EXPIRED;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_EXPIRED extends Status {

            @NotNull
            public static final STATUS_EXPIRED INSTANCE = new STATUS_EXPIRED();

            private STATUS_EXPIRED() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_EXPIRED);
            }

            public final int hashCode() {
                return -574185029;
            }

            public final String toString() {
                return "STATUS_EXPIRED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_EXPIRING_SOON;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_EXPIRING_SOON extends Status {

            @NotNull
            public static final STATUS_EXPIRING_SOON INSTANCE = new STATUS_EXPIRING_SOON();

            private STATUS_EXPIRING_SOON() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_EXPIRING_SOON);
            }

            public final int hashCode() {
                return -1882986572;
            }

            public final String toString() {
                return "STATUS_EXPIRING_SOON";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_INVALID;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_INVALID extends Status {

            @NotNull
            public static final STATUS_INVALID INSTANCE = new STATUS_INVALID();

            private STATUS_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_INVALID);
            }

            public final int hashCode() {
                return -1600131955;
            }

            public final String toString() {
                return "STATUS_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_IN_STOCK;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_IN_STOCK extends Status {

            @NotNull
            public static final STATUS_IN_STOCK INSTANCE = new STATUS_IN_STOCK();

            private STATUS_IN_STOCK() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_IN_STOCK);
            }

            public final int hashCode() {
                return -2084920474;
            }

            public final String toString() {
                return "STATUS_IN_STOCK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_OOS;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_OOS extends Status {

            @NotNull
            public static final STATUS_OOS INSTANCE = new STATUS_OOS();

            private STATUS_OOS() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_OOS);
            }

            public final int hashCode() {
                return 1439001641;
            }

            public final String toString() {
                return "STATUS_OOS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_REDEEMED;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_REDEEMED extends Status {

            @NotNull
            public static final STATUS_REDEEMED INSTANCE = new STATUS_REDEEMED();

            private STATUS_REDEEMED() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_REDEEMED);
            }

            public final int hashCode() {
                return 531507013;
            }

            public final String toString() {
                return "STATUS_REDEEMED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$STATUS_UPCOMING;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class STATUS_UPCOMING extends Status {

            @NotNull
            public static final STATUS_UPCOMING INSTANCE = new STATUS_UPCOMING();

            private STATUS_UPCOMING() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof STATUS_UPCOMING);
            }

            public final int hashCode() {
                return -1676549850;
            }

            public final String toString() {
                return "STATUS_UPCOMING";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Status$Unrecognized;", "Lcom/swiggy/presentation/food/v2/Deal$Status;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Status {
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

            @Override // com.swiggy.presentation.food.v2.Deal.Status, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26902a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Status(int i2) {
            this.f27087a = i2;
        }

        @NotNull
        public static final Status fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26902a() {
            return this.f27087a;
        }

        public /* synthetic */ Status(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Badge;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "background_color", "Lcom/swiggy/presentation/food/v2/Deal$Badge$Icon;", "icon", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "timer", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Deal$Badge$Icon;Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/Deal$Badge$Icon;", "getIcon", "()Lcom/swiggy/presentation/food/v2/Deal$Badge$Icon;", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "getTimer", "()Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "Icon", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Badge extends Message {

        @NotNull
        public static final ProtoAdapter<Badge> ADAPTER = new x1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Badge.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.Badge", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Badge$Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 5)
        private final Icon icon;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 2)
        private final TextInfo text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WelcomeWidget$Timer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 6)
        private final WelcomeWidget.Timer timer;

        public /* synthetic */ Badge(TextInfo textInfo, String str, Icon icon, WelcomeWidget.Timer timer, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : icon, (i2 & 8) != 0 ? null : timer, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Badge a(Badge badge, TextInfo textInfo, Icon icon, WelcomeWidget.Timer timer, ByteString byteString) {
            String str = badge.background_color;
            badge.getClass();
            return new Badge(textInfo, str, icon, timer, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) obj;
            return Intrinsics.e(unknownFields(), badge.unknownFields()) && Intrinsics.e(this.text, badge.text) && Intrinsics.e(this.background_color, badge.background_color) && Intrinsics.e(this.icon, badge.icon) && Intrinsics.e(this.timer, badge.timer);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final WelcomeWidget.Timer getTimer() {
            return this.timer;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.text;
            int iB = defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.background_color);
            Icon icon = this.icon;
            int iHashCode2 = (iB + (icon != null ? icon.hashCode() : 0)) * 37;
            WelcomeWidget.Timer timer = this.timer;
            int iHashCode3 = iHashCode2 + (timer != null ? timer.hashCode() : 0);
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
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            Icon icon = this.icon;
            if (icon != null) {
                arrayList.add("icon=" + icon);
            }
            WelcomeWidget.Timer timer = this.timer;
            if (timer != null) {
                arrayList.add("timer=" + timer);
            }
            return CollectionsKt.b0(arrayList, ", ", "Badge{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Badge$Icon;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Icon extends Message {

            @NotNull
            public static final ProtoAdapter<Icon> ADAPTER = new y1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.Badge.Icon", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String creative_id;

            public /* synthetic */ Icon(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
            }

            public static Icon a(Icon icon, ByteString byteString) {
                String str = icon.creative_id;
                icon.getClass();
                return new Icon(str, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Icon)) {
                    return false;
                }
                Icon icon = (Icon) obj;
                return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.creative_id, icon.creative_id);
            }

            @NotNull
            public final String getCreative_id() {
                return this.creative_id;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.creative_id.hashCode() + (unknownFields().hashCode() * 37);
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
                com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Icon() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public Icon(@NotNull String str, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.creative_id = str;
            }
        }

        public Badge() {
            this(null, null, null, null, null, 31, null);
        }

        public Badge(TextInfo textInfo, @NotNull String str, Icon icon, WelcomeWidget.Timer timer, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = textInfo;
            this.background_color = str;
            this.icon = icon;
            this.timer = timer;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Rule;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Deal$Rule$Inventory;", "inventory_rule", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Deal$Rule$Inventory;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Deal$Rule$Inventory;", "getInventory_rule", "()Lcom/swiggy/presentation/food/v2/Deal$Rule$Inventory;", "Inventory", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Rule extends Message {

        @NotNull
        public static final ProtoAdapter<Rule> ADAPTER = new e2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Rule.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.Rule", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Rule$Inventory#ADAPTER", jsonName = "inventoryRule", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Inventory inventory_rule;

        public /* synthetic */ Rule(Inventory inventory, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : inventory, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Rule)) {
                return false;
            }
            Rule rule = (Rule) obj;
            return Intrinsics.e(unknownFields(), rule.unknownFields()) && Intrinsics.e(this.inventory_rule, rule.inventory_rule);
        }

        public final Inventory getInventory_rule() {
            return this.inventory_rule;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Inventory inventory = this.inventory_rule;
            int iHashCode2 = iHashCode + (inventory != null ? inventory.hashCode() : 0);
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
            Inventory inventory = this.inventory_rule;
            if (inventory != null) {
                arrayList.add("inventory_rule=" + inventory);
            }
            return CollectionsKt.b0(arrayList, ", ", "Rule{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Rule() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Rule(Inventory inventory, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.inventory_rule = inventory;
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Rule$Inventory;", "Lcom/squareup/wire/Message;", "", "", "min_allowed", "max_allowed", "", "min_warning", "max_warning", "Lokio/ByteString;", "unknownFields", "<init>", "(IILjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "I", "getMin_allowed", "()I", "getMax_allowed", "Ljava/lang/String;", "getMin_warning", "()Ljava/lang/String;", "getMax_warning", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Inventory extends Message {

            @NotNull
            public static final ProtoAdapter<Inventory> ADAPTER = new f2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Inventory.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.Rule.Inventory", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAllowed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final int max_allowed;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "maxWarning", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String max_warning;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minAllowed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final int min_allowed;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minWarning", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String min_warning;

            public /* synthetic */ Inventory(int i2, int i3, String str, String str2, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? ByteString.f88811d : byteString);
            }

            public static Inventory a(Inventory inventory, ByteString byteString) {
                int i2 = inventory.min_allowed;
                int i3 = inventory.max_allowed;
                String str = inventory.min_warning;
                String str2 = inventory.max_warning;
                inventory.getClass();
                return new Inventory(i2, i3, str, str2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Inventory)) {
                    return false;
                }
                Inventory inventory = (Inventory) obj;
                return Intrinsics.e(unknownFields(), inventory.unknownFields()) && this.min_allowed == inventory.min_allowed && this.max_allowed == inventory.max_allowed && Intrinsics.e(this.min_warning, inventory.min_warning) && Intrinsics.e(this.max_warning, inventory.max_warning);
            }

            public final int getMax_allowed() {
                return this.max_allowed;
            }

            @NotNull
            public final String getMax_warning() {
                return this.max_warning;
            }

            public final int getMin_allowed() {
                return this.min_allowed;
            }

            @NotNull
            public final String getMin_warning() {
                return this.min_warning;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.max_warning.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_allowed, androidx.camera.camera2.internal.l.b(this.min_allowed, unknownFields().hashCode() * 37, 37), 37), 37, this.min_warning);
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
                com.appsflyer.internal.k.q(this.min_allowed, "min_allowed=", arrayList);
                com.appsflyer.internal.k.q(this.max_allowed, "max_allowed=", arrayList);
                com.google.android.gms.internal.ads.a.v("min_warning=", Internal.sanitize(this.min_warning), arrayList);
                com.google.android.gms.internal.ads.a.v("max_warning=", Internal.sanitize(this.max_warning), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Inventory{", "}", null, 56);
            }

            public Inventory() {
                this(0, 0, null, null, null, 31, null);
            }

            public Inventory(int i2, int i3, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.min_allowed = i2;
                this.max_allowed = i3;
                this.min_warning = str;
                this.max_warning = str2;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$Price;", "Lcom/squareup/wire/Message;", "", "", "mrp", "offer_price", "Lokio/ByteString;", "unknownFields", "<init>", "(IILokio/ByteString;)V", "I", "getMrp", "()I", "getOffer_price", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Price extends Message {

        @NotNull
        public static final ProtoAdapter<Price> ADAPTER = new d2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Price.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.Price", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int mrp;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "offerPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int offer_price;

        public /* synthetic */ Price(int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Price a(Price price, ByteString byteString) {
            int i2 = price.mrp;
            int i3 = price.offer_price;
            price.getClass();
            return new Price(i2, i3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Price)) {
                return false;
            }
            Price price = (Price) obj;
            return Intrinsics.e(unknownFields(), price.unknownFields()) && this.mrp == price.mrp && this.offer_price == price.offer_price;
        }

        public final int getMrp() {
            return this.mrp;
        }

        public final int getOffer_price() {
            return this.offer_price;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Integer.hashCode(this.offer_price) + androidx.camera.camera2.internal.l.b(this.mrp, unknownFields().hashCode() * 37, 37);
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
            com.appsflyer.internal.k.q(this.mrp, "mrp=", arrayList);
            com.appsflyer.internal.k.q(this.offer_price, "offer_price=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Price{", "}", null, 56);
        }

        public Price() {
            this(0, 0, null, 7, null);
        }

        public Price(int i2, int i3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.mrp = i2;
            this.offer_price = i3;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Deal$Price;", "price", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Deal$Price;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Deal$Price;", "getPrice", "()Lcom/swiggy/presentation/food/v2/Deal$Price;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DineCashPrice extends Message {

        @NotNull
        public static final ProtoAdapter<DineCashPrice> ADAPTER = new c2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineCashPrice.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.DineCashPrice", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Deal$Price#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Price price;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 3)
        private final TextInfo text;

        public /* synthetic */ DineCashPrice(Price price, TextInfo textInfo, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : price, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static DineCashPrice a(DineCashPrice dineCashPrice, Price price, TextInfo textInfo, ByteString byteString) {
            String str = dineCashPrice.icon;
            dineCashPrice.getClass();
            return new DineCashPrice(price, textInfo, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DineCashPrice)) {
                return false;
            }
            DineCashPrice dineCashPrice = (DineCashPrice) obj;
            return Intrinsics.e(unknownFields(), dineCashPrice.unknownFields()) && Intrinsics.e(this.price, dineCashPrice.price) && Intrinsics.e(this.text, dineCashPrice.text) && Intrinsics.e(this.icon, dineCashPrice.icon);
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        public final Price getPrice() {
            return this.price;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Price price = this.price;
            int iHashCode2 = (iHashCode + (price != null ? price.hashCode() : 0)) * 37;
            TextInfo textInfo = this.text;
            int iHashCode3 = this.icon.hashCode() + ((iHashCode2 + (textInfo != null ? textInfo.hashCode() : 0)) * 37);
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
            Price price = this.price;
            if (price != null) {
                arrayList.add("price=" + price);
            }
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "DineCashPrice{", "}", null, 56);
        }

        public DineCashPrice() {
            this(null, null, null, null, 15, null);
        }

        public DineCashPrice(Price price, TextInfo textInfo, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.price = price;
            this.text = textInfo;
            this.icon = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$StatusComm;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getIcon", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StatusComm extends Message {

        @NotNull
        public static final ProtoAdapter<StatusComm> ADAPTER = new h2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StatusComm.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.StatusComm", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text_color;

        public /* synthetic */ StatusComm(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static StatusComm a(StatusComm statusComm, ByteString byteString) {
            String str = statusComm.text;
            String str2 = statusComm.text_color;
            String str3 = statusComm.icon;
            statusComm.getClass();
            return new StatusComm(str, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StatusComm)) {
                return false;
            }
            StatusComm statusComm = (StatusComm) obj;
            return Intrinsics.e(unknownFields(), statusComm.unknownFields()) && Intrinsics.e(this.text, statusComm.text) && Intrinsics.e(this.text_color, statusComm.text_color) && Intrinsics.e(this.icon, statusComm.icon);
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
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
            int iHashCode = this.icon.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color);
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
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "StatusComm{", "}", null, 56);
        }

        public StatusComm() {
            this(null, null, null, null, 15, null);
        }

        public StatusComm(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.text_color = str2;
            this.icon = str3;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/Deal$TnC;", "Lcom/squareup/wire/Message;", "", "", "bg_colour", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "subtitle", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getBg_colour", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtitle", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TnC extends Message {

        @NotNull
        public static final ProtoAdapter<TnC> ADAPTER = new i2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TnC.class), "type.googleapis.com/swiggy.presentation.food.v2.Deal.TnC", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String bg_colour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final TextInfo subtitle;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo title;

        public /* synthetic */ TnC(String str, TextInfo textInfo, TextInfo textInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? null : textInfo2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static TnC a(TnC tnC, TextInfo textInfo, TextInfo textInfo2, ByteString byteString) {
            String str = tnC.bg_colour;
            tnC.getClass();
            return new TnC(str, textInfo, textInfo2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TnC)) {
                return false;
            }
            TnC tnC = (TnC) obj;
            return Intrinsics.e(unknownFields(), tnC.unknownFields()) && Intrinsics.e(this.bg_colour, tnC.bg_colour) && Intrinsics.e(this.title, tnC.title) && Intrinsics.e(this.subtitle, tnC.subtitle);
        }

        @NotNull
        public final String getBg_colour() {
            return this.bg_colour;
        }

        public final TextInfo getSubtitle() {
            return this.subtitle;
        }

        public final TextInfo getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.bg_colour);
            TextInfo textInfo = this.title;
            int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.subtitle;
            int iHashCode2 = iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("bg_colour=", Internal.sanitize(this.bg_colour), arrayList);
            TextInfo textInfo = this.title;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.subtitle;
            if (textInfo2 != null) {
                com.swiggy.gandalf.widgets.v2.h.z("subtitle=", textInfo2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "TnC{", "}", null, 56);
        }

        public TnC() {
            this(null, null, null, null, 15, null);
        }

        public TnC(@NotNull String str, TextInfo textInfo, TextInfo textInfo2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.bg_colour = str;
            this.title = textInfo;
            this.subtitle = textInfo2;
        }
    }

    public Deal() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public Deal(@NotNull String str, Price price, Rule rule, @NotNull List<Badge> list, @NotNull Status status, Button button, TnC tnC, StatusComm statusComm, DineCashPrice dineCashPrice, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.price = price;
        this.rule = rule;
        this.status = status;
        this.button = button;
        this.tnc = tnC;
        this.status_comm = statusComm;
        this.dinecash_price = dineCashPrice;
        this.badges = Internal.immutableCopyOf("badges", list);
    }
}
