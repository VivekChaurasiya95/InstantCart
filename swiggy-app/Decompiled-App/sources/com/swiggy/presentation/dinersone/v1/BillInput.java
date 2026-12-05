package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,-Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/BillInput;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "Lcom/swiggy/presentation/dinersone/v1/BillInput$Validation;", "validation", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "callout", "Lcom/swiggy/presentation/dinersone/v1/BillInput$Bill;", "bill", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/presentation/dinersone/v1/BillInputType;", "type", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/BillInput$Validation;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/BillInput$Bill;Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/presentation/dinersone/v1/BillInputType;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getPlaceholder", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/BillInput$Validation;", "getValidation", "()Lcom/swiggy/presentation/dinersone/v1/BillInput$Validation;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getDescription", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getCallout", "Lcom/swiggy/presentation/dinersone/v1/BillInput$Bill;", "getBill", "()Lcom/swiggy/presentation/dinersone/v1/BillInput$Bill;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/presentation/dinersone/v1/BillInputType;", "getType", "()Lcom/swiggy/presentation/dinersone/v1/BillInputType;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Validation", "Bill", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BillInput extends Message {

    @NotNull
    public static final ProtoAdapter<BillInput> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BillInput.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.BillInput", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.BillInput$Bill#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Bill bill;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextInfo callout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String placeholder;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.BillInputType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final BillInputType type;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.BillInput$Validation#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Validation validation;

    public /* synthetic */ BillInput(String str, Validation validation, TextInfo textInfo, TextInfo textInfo2, Bill bill, Header header, BillInputType billInputType, ContainerStyle containerStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : validation, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? null : textInfo2, (i2 & 16) != 0 ? null : bill, (i2 & 32) != 0 ? null : header, (i2 & 64) != 0 ? BillInputType.BILL_INPUT_TYPE_INVALID.INSTANCE : billInputType, (i2 & 128) != 0 ? null : containerStyle, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static BillInput a(BillInput billInput, Validation validation, TextInfo textInfo, TextInfo textInfo2, Bill bill, Header header, ContainerStyle containerStyle, ByteString byteString) {
        String str = billInput.placeholder;
        BillInputType billInputType = billInput.type;
        billInput.getClass();
        return new BillInput(str, validation, textInfo, textInfo2, bill, header, billInputType, containerStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BillInput)) {
            return false;
        }
        BillInput billInput = (BillInput) obj;
        return Intrinsics.e(unknownFields(), billInput.unknownFields()) && Intrinsics.e(this.placeholder, billInput.placeholder) && Intrinsics.e(this.validation, billInput.validation) && Intrinsics.e(this.description, billInput.description) && Intrinsics.e(this.callout, billInput.callout) && Intrinsics.e(this.bill, billInput.bill) && Intrinsics.e(this.header_, billInput.header_) && Intrinsics.e(this.type, billInput.type) && Intrinsics.e(this.container_style, billInput.container_style);
    }

    public final Bill getBill() {
        return this.bill;
    }

    public final TextInfo getCallout() {
        return this.callout;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final TextInfo getDescription() {
        return this.description;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final BillInputType getType() {
        return this.type;
    }

    public final Validation getValidation() {
        return this.validation;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.placeholder);
        Validation validation = this.validation;
        int iHashCode = (iB + (validation != null ? validation.hashCode() : 0)) * 37;
        TextInfo textInfo = this.description;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.callout;
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Bill bill = this.bill;
        int iHashCode4 = (iHashCode3 + (bill != null ? bill.hashCode() : 0)) * 37;
        Header header = this.header_;
        int iHashCode5 = (this.type.hashCode() + ((iHashCode4 + (header != null ? header.hashCode() : 0)) * 37)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode6 = iHashCode5 + (containerStyle != null ? containerStyle.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("placeholder=", Internal.sanitize(this.placeholder), arrayList);
        Validation validation = this.validation;
        if (validation != null) {
            arrayList.add("validation=" + validation);
        }
        TextInfo textInfo = this.description;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("description=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.callout;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("callout=", textInfo2, arrayList);
        }
        Bill bill = this.bill;
        if (bill != null) {
            arrayList.add("bill=" + bill);
        }
        Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        arrayList.add("type=" + this.type);
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BillInput{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/BillInput$Bill;", "Lcom/squareup/wire/Message;", "", "", "amount", "", "edit_disabled", "Lokio/ByteString;", "unknownFields", "<init>", "(IZLokio/ByteString;)V", "I", "getAmount", "()I", "Z", "getEdit_disabled", "()Z", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Bill extends Message {

        @NotNull
        public static final ProtoAdapter<Bill> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Bill.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.BillInput.Bill", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int amount;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "editDisabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean edit_disabled;

        public /* synthetic */ Bill(int i2, boolean z, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Bill a(Bill bill, ByteString byteString) {
            int i2 = bill.amount;
            boolean z = bill.edit_disabled;
            bill.getClass();
            return new Bill(i2, z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Bill)) {
                return false;
            }
            Bill bill = (Bill) obj;
            return Intrinsics.e(unknownFields(), bill.unknownFields()) && this.amount == bill.amount && this.edit_disabled == bill.edit_disabled;
        }

        public final int getAmount() {
            return this.amount;
        }

        public final boolean getEdit_disabled() {
            return this.edit_disabled;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Boolean.hashCode(this.edit_disabled) + androidx.camera.camera2.internal.l.b(this.amount, unknownFields().hashCode() * 37, 37);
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
            com.appsflyer.internal.k.q(this.amount, "amount=", arrayList);
            com.appsflyer.internal.k.y("edit_disabled=", arrayList, this.edit_disabled);
            return CollectionsKt.b0(arrayList, ", ", "Bill{", "}", null, 56);
        }

        public Bill() {
            this(0, false, null, 7, null);
        }

        public Bill(int i2, boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.amount = i2;
            this.edit_disabled = z;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/BillInput$Validation;", "Lcom/squareup/wire/Message;", "", "", "min_allowed", "max_allowed", "", "min_validation_info", "max_validation_info", "Lokio/ByteString;", "unknownFields", "<init>", "(IILjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "I", "getMin_allowed", "()I", "getMax_allowed", "Ljava/lang/String;", "getMin_validation_info", "()Ljava/lang/String;", "getMax_validation_info", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Validation extends Message {

        @NotNull
        public static final ProtoAdapter<Validation> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Validation.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.BillInput.Validation", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAllowed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int max_allowed;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "maxValidationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String max_validation_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minAllowed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int min_allowed;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minValidationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String min_validation_info;

        public /* synthetic */ Validation(int i2, int i3, String str, String str2, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Validation a(Validation validation, ByteString byteString) {
            int i2 = validation.min_allowed;
            int i3 = validation.max_allowed;
            String str = validation.min_validation_info;
            String str2 = validation.max_validation_info;
            validation.getClass();
            return new Validation(i2, i3, str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) obj;
            return Intrinsics.e(unknownFields(), validation.unknownFields()) && this.min_allowed == validation.min_allowed && this.max_allowed == validation.max_allowed && Intrinsics.e(this.min_validation_info, validation.min_validation_info) && Intrinsics.e(this.max_validation_info, validation.max_validation_info);
        }

        public final int getMax_allowed() {
            return this.max_allowed;
        }

        @NotNull
        public final String getMax_validation_info() {
            return this.max_validation_info;
        }

        public final int getMin_allowed() {
            return this.min_allowed;
        }

        @NotNull
        public final String getMin_validation_info() {
            return this.min_validation_info;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.max_validation_info.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_allowed, androidx.camera.camera2.internal.l.b(this.min_allowed, unknownFields().hashCode() * 37, 37), 37), 37, this.min_validation_info);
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
            com.google.android.gms.internal.ads.a.v("min_validation_info=", Internal.sanitize(this.min_validation_info), arrayList);
            com.google.android.gms.internal.ads.a.v("max_validation_info=", Internal.sanitize(this.max_validation_info), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Validation{", "}", null, 56);
        }

        public Validation() {
            this(0, 0, null, null, null, 31, null);
        }

        public Validation(int i2, int i3, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.min_allowed = i2;
            this.max_allowed = i3;
            this.min_validation_info = str;
            this.max_validation_info = str2;
        }
    }

    public BillInput() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public BillInput(@NotNull String str, Validation validation, TextInfo textInfo, TextInfo textInfo2, Bill bill, Header header, @NotNull BillInputType billInputType, ContainerStyle containerStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.placeholder = str;
        this.validation = validation;
        this.description = textInfo;
        this.callout = textInfo2;
        this.bill = bill;
        this.header_ = header;
        this.type = billInputType;
        this.container_style = containerStyle;
    }
}
