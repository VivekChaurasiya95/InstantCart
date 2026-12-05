package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Rating;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&Bi\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b \u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b!\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "name", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "type", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "rating", "logo", "display_address", "selected_outlet_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;Lcom/swiggy/gandalf/widgets/v2/Rating;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getName", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "getType", "()Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "getRating", "()Lcom/swiggy/gandalf/widgets/v2/Rating;", "getLogo", "getDisplay_address", "getSelected_outlet_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "VendorType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VendorInfo extends Message {

    @NotNull
    public static final ProtoAdapter<VendorInfo> ADAPTER = new yd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VendorInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.VendorInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "displayAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final TextInfo display_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String logo;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Rating#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Rating rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedOutletId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String selected_outlet_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VendorInfo$VendorType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final VendorType type;

    public /* synthetic */ VendorInfo(String str, TextInfo textInfo, VendorType vendorType, Rating rating, String str2, TextInfo textInfo2, String str3, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? VendorType.VENDOR_TYPE_INVALID.INSTANCE : vendorType, (i2 & 8) != 0 ? null : rating, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? null : textInfo2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static VendorInfo a(VendorInfo vendorInfo, TextInfo textInfo, Rating rating, TextInfo textInfo2, Cta cta, ByteString byteString) {
        String str = vendorInfo.id;
        VendorType vendorType = vendorInfo.type;
        String str2 = vendorInfo.logo;
        String str3 = vendorInfo.selected_outlet_id;
        vendorInfo.getClass();
        return new VendorInfo(str, textInfo, vendorType, rating, str2, textInfo2, str3, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VendorInfo)) {
            return false;
        }
        VendorInfo vendorInfo = (VendorInfo) obj;
        return Intrinsics.e(unknownFields(), vendorInfo.unknownFields()) && Intrinsics.e(this.id, vendorInfo.id) && Intrinsics.e(this.name, vendorInfo.name) && Intrinsics.e(this.type, vendorInfo.type) && Intrinsics.e(this.rating, vendorInfo.rating) && Intrinsics.e(this.logo, vendorInfo.logo) && Intrinsics.e(this.display_address, vendorInfo.display_address) && Intrinsics.e(this.selected_outlet_id, vendorInfo.selected_outlet_id) && Intrinsics.e(this.cta, vendorInfo.cta);
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final TextInfo getDisplay_address() {
        return this.display_address;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    public final TextInfo getName() {
        return this.name;
    }

    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    public final String getSelected_outlet_id() {
        return this.selected_outlet_id;
    }

    @NotNull
    public final VendorType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        TextInfo textInfo = this.name;
        int iHashCode = (this.type.hashCode() + ((iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37)) * 37;
        Rating rating = this.rating;
        int iB2 = defpackage.w.b((iHashCode + (rating != null ? rating.hashCode() : 0)) * 37, 37, this.logo);
        TextInfo textInfo2 = this.display_address;
        int iB3 = defpackage.w.b((iB2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.selected_outlet_id);
        Cta cta = this.cta;
        int iHashCode2 = iB3 + (cta != null ? cta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        TextInfo textInfo = this.name;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("name=", textInfo, arrayList);
        }
        arrayList.add("type=" + this.type);
        Rating rating = this.rating;
        if (rating != null) {
            arrayList.add("rating=" + rating);
        }
        com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
        TextInfo textInfo2 = this.display_address;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("display_address=", textInfo2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("selected_outlet_id=", Internal.sanitize(this.selected_outlet_id), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "VendorInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VENDOR_TYPE_INVALID", "VENDOR_TYPE_RX_BRAND", "VENDOR_TYPE_RX", "VENDOR_TYPE_DINEOUT_BL", "VENDOR_TYPE_FOOD_BL", "VENDOR_TYPE_THIRD_PARTY", "VENDOR_TYPE_RX_CATEGORY", "Unrecognized", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_DINEOUT_BL;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_FOOD_BL;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_RX;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_RX_BRAND;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_RX_CATEGORY;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_THIRD_PARTY;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class VendorType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<VendorType> ADAPTER = new zd(kotlin.jvm.internal.q.a(VendorType.class), Syntax.PROTO_3, VENDOR_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27132a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends VendorType {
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

            @Override // com.swiggy.presentation.food.v2.VendorInfo.VendorType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26760a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_DINEOUT_BL;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VENDOR_TYPE_DINEOUT_BL extends VendorType {

            @NotNull
            public static final VENDOR_TYPE_DINEOUT_BL INSTANCE = new VENDOR_TYPE_DINEOUT_BL();

            private VENDOR_TYPE_DINEOUT_BL() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VENDOR_TYPE_DINEOUT_BL);
            }

            public final int hashCode() {
                return -669786782;
            }

            public final String toString() {
                return "VENDOR_TYPE_DINEOUT_BL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_FOOD_BL;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VENDOR_TYPE_FOOD_BL extends VendorType {

            @NotNull
            public static final VENDOR_TYPE_FOOD_BL INSTANCE = new VENDOR_TYPE_FOOD_BL();

            private VENDOR_TYPE_FOOD_BL() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VENDOR_TYPE_FOOD_BL);
            }

            public final int hashCode() {
                return 1556246848;
            }

            public final String toString() {
                return "VENDOR_TYPE_FOOD_BL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VENDOR_TYPE_INVALID extends VendorType {

            @NotNull
            public static final VENDOR_TYPE_INVALID INSTANCE = new VENDOR_TYPE_INVALID();

            private VENDOR_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VENDOR_TYPE_INVALID);
            }

            public final int hashCode() {
                return -98481332;
            }

            public final String toString() {
                return "VENDOR_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_RX;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VENDOR_TYPE_RX extends VendorType {

            @NotNull
            public static final VENDOR_TYPE_RX INSTANCE = new VENDOR_TYPE_RX();

            private VENDOR_TYPE_RX() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VENDOR_TYPE_RX);
            }

            public final int hashCode() {
                return -1638733903;
            }

            public final String toString() {
                return "VENDOR_TYPE_RX";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_RX_BRAND;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VENDOR_TYPE_RX_BRAND extends VendorType {

            @NotNull
            public static final VENDOR_TYPE_RX_BRAND INSTANCE = new VENDOR_TYPE_RX_BRAND();

            private VENDOR_TYPE_RX_BRAND() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VENDOR_TYPE_RX_BRAND);
            }

            public final int hashCode() {
                return 291329369;
            }

            public final String toString() {
                return "VENDOR_TYPE_RX_BRAND";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_RX_CATEGORY;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VENDOR_TYPE_RX_CATEGORY extends VendorType {

            @NotNull
            public static final VENDOR_TYPE_RX_CATEGORY INSTANCE = new VENDOR_TYPE_RX_CATEGORY();

            private VENDOR_TYPE_RX_CATEGORY() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VENDOR_TYPE_RX_CATEGORY);
            }

            public final int hashCode() {
                return -1059713588;
            }

            public final String toString() {
                return "VENDOR_TYPE_RX_CATEGORY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType$VENDOR_TYPE_THIRD_PARTY;", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VENDOR_TYPE_THIRD_PARTY extends VendorType {

            @NotNull
            public static final VENDOR_TYPE_THIRD_PARTY INSTANCE = new VENDOR_TYPE_THIRD_PARTY();

            private VENDOR_TYPE_THIRD_PARTY() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VENDOR_TYPE_THIRD_PARTY);
            }

            public final int hashCode() {
                return -1335309117;
            }

            public final String toString() {
                return "VENDOR_TYPE_THIRD_PARTY";
            }
        }

        private VendorType(int i2) {
            this.f27132a = i2;
        }

        @NotNull
        public static final VendorType fromValue(int i2) {
            switch (i2) {
                case 0:
                    return VENDOR_TYPE_INVALID.INSTANCE;
                case 1:
                    return VENDOR_TYPE_RX_BRAND.INSTANCE;
                case 2:
                    return VENDOR_TYPE_RX.INSTANCE;
                case 3:
                    return VENDOR_TYPE_DINEOUT_BL.INSTANCE;
                case 4:
                    return VENDOR_TYPE_FOOD_BL.INSTANCE;
                case 5:
                    return VENDOR_TYPE_THIRD_PARTY.INSTANCE;
                case 6:
                    return VENDOR_TYPE_RX_CATEGORY.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26760a() {
            return this.f27132a;
        }

        public /* synthetic */ VendorType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public VendorInfo() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public VendorInfo(@NotNull String str, TextInfo textInfo, @NotNull VendorType vendorType, Rating rating, @NotNull String str2, TextInfo textInfo2, @NotNull String str3, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = textInfo;
        this.type = vendorType;
        this.rating = rating;
        this.logo = str2;
        this.display_address = textInfo2;
        this.selected_outlet_id = str3;
        this.cta = cta;
    }
}
