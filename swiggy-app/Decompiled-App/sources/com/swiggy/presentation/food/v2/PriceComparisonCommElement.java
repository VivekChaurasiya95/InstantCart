package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dBE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement;", "Lcom/squareup/wire/Message;", "", "", "asset_id", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "asset_type", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "textbox", "", "show_tool_tip", "identifier", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;ZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAsset_id", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "getAsset_type", "()Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "getTextbox", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "Z", "getShow_tool_tip", "()Z", "getIdentifier", "AssetType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PriceComparisonCommElement extends Message {

    @NotNull
    public static final ProtoAdapter<PriceComparisonCommElement> ADAPTER = new z8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PriceComparisonCommElement.class), "type.googleapis.com/swiggy.presentation.food.v2.PriceComparisonCommElement", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/price_comparison_coms.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String asset_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PriceComparisonCommElement$AssetType#ADAPTER", jsonName = "assetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final AssetType asset_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String identifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showToolTip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_tool_tip;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextBoxV2 textbox;

    public /* synthetic */ PriceComparisonCommElement(String str, AssetType assetType, TextBoxV2 textBoxV2, boolean z, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? AssetType.ASSET_TYPE_INVALID.INSTANCE : assetType, (i2 & 4) != 0 ? null : textBoxV2, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static PriceComparisonCommElement a(PriceComparisonCommElement priceComparisonCommElement, TextBoxV2 textBoxV2, ByteString byteString) {
        String str = priceComparisonCommElement.asset_id;
        AssetType assetType = priceComparisonCommElement.asset_type;
        boolean z = priceComparisonCommElement.show_tool_tip;
        String str2 = priceComparisonCommElement.identifier;
        priceComparisonCommElement.getClass();
        return new PriceComparisonCommElement(str, assetType, textBoxV2, z, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PriceComparisonCommElement)) {
            return false;
        }
        PriceComparisonCommElement priceComparisonCommElement = (PriceComparisonCommElement) obj;
        return Intrinsics.e(unknownFields(), priceComparisonCommElement.unknownFields()) && Intrinsics.e(this.asset_id, priceComparisonCommElement.asset_id) && Intrinsics.e(this.asset_type, priceComparisonCommElement.asset_type) && Intrinsics.e(this.textbox, priceComparisonCommElement.textbox) && this.show_tool_tip == priceComparisonCommElement.show_tool_tip && Intrinsics.e(this.identifier, priceComparisonCommElement.identifier);
    }

    @NotNull
    public final String getAsset_id() {
        return this.asset_id;
    }

    @NotNull
    public final AssetType getAsset_type() {
        return this.asset_type;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    public final boolean getShow_tool_tip() {
        return this.show_tool_tip;
    }

    public final TextBoxV2 getTextbox() {
        return this.textbox;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.asset_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.asset_id)) * 37;
        TextBoxV2 textBoxV2 = this.textbox;
        int iHashCode2 = this.identifier.hashCode() + defpackage.w.c((iHashCode + (textBoxV2 != null ? textBoxV2.hashCode() : 0)) * 37, 37, this.show_tool_tip);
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
        com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
        arrayList.add("asset_type=" + this.asset_type);
        TextBoxV2 textBoxV2 = this.textbox;
        if (textBoxV2 != null) {
            arrayList.add("textbox=" + textBoxV2);
        }
        com.appsflyer.internal.k.y("show_tool_tip=", arrayList, this.show_tool_tip);
        com.google.android.gms.internal.ads.a.v("identifier=", Internal.sanitize(this.identifier), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PriceComparisonCommElement{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ASSET_TYPE_INVALID", "ASSET_TYPE_IMAGE", "ASSET_TYPE_LOTTIE", "Unrecognized", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$ASSET_TYPE_IMAGE;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$ASSET_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$ASSET_TYPE_LOTTIE;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class AssetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<AssetType> ADAPTER = new y8(kotlin.jvm.internal.q.a(AssetType.class), Syntax.PROTO_3, ASSET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27117a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$ASSET_TYPE_IMAGE;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ASSET_TYPE_IMAGE extends AssetType {

            @NotNull
            public static final ASSET_TYPE_IMAGE INSTANCE = new ASSET_TYPE_IMAGE();

            private ASSET_TYPE_IMAGE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ASSET_TYPE_IMAGE);
            }

            public final int hashCode() {
                return 1382813936;
            }

            public final String toString() {
                return "ASSET_TYPE_IMAGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$ASSET_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ASSET_TYPE_INVALID extends AssetType {

            @NotNull
            public static final ASSET_TYPE_INVALID INSTANCE = new ASSET_TYPE_INVALID();

            private ASSET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ASSET_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1787151436;
            }

            public final String toString() {
                return "ASSET_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$ASSET_TYPE_LOTTIE;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ASSET_TYPE_LOTTIE extends AssetType {

            @NotNull
            public static final ASSET_TYPE_LOTTIE INSTANCE = new ASSET_TYPE_LOTTIE();

            private ASSET_TYPE_LOTTIE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ASSET_TYPE_LOTTIE);
            }

            public final int hashCode() {
                return 5872266;
            }

            public final String toString() {
                return "ASSET_TYPE_LOTTIE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement$AssetType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends AssetType {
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

            @Override // com.swiggy.presentation.food.v2.PriceComparisonCommElement.AssetType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27159a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private AssetType(int i2) {
            this.f27117a = i2;
        }

        @NotNull
        public static final AssetType fromValue(int i2) {
            if (i2 == 0) {
                return ASSET_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : ASSET_TYPE_LOTTIE.INSTANCE;
            }
            return ASSET_TYPE_IMAGE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27159a() {
            return this.f27117a;
        }

        public /* synthetic */ AssetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public PriceComparisonCommElement() {
        this(null, null, null, false, null, null, 63, null);
    }

    public PriceComparisonCommElement(@NotNull String str, @NotNull AssetType assetType, TextBoxV2 textBoxV2, boolean z, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.asset_id = str;
        this.asset_type = assetType;
        this.textbox = textBoxV2;
        this.show_tool_tip = z;
        this.identifier = str2;
    }
}
