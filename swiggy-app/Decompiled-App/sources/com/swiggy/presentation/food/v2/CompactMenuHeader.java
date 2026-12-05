package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b!\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\"\u0010 R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/swiggy/presentation/food/v2/CompactMenuHeader;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/presentation/food/v2/Restaurant;", "info", "Lcom/swiggy/presentation/food/v2/OfferInfoWithStyle;", "offers", "Lcom/swiggy/presentation/food/v2/ChinHeader;", "chin_header", "background_color", "chin_header_secondary", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "view_type", "Lcom/swiggy/presentation/food/v2/Comms;", "comms", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Restaurant;Lcom/swiggy/presentation/food/v2/OfferInfoWithStyle;Lcom/swiggy/presentation/food/v2/ChinHeader;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/ChinHeader;Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;Lcom/swiggy/presentation/food/v2/Comms;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/Restaurant;", "getInfo", "()Lcom/swiggy/presentation/food/v2/Restaurant;", "Lcom/swiggy/presentation/food/v2/OfferInfoWithStyle;", "getOffers", "()Lcom/swiggy/presentation/food/v2/OfferInfoWithStyle;", "Lcom/swiggy/presentation/food/v2/ChinHeader;", "getChin_header", "()Lcom/swiggy/presentation/food/v2/ChinHeader;", "getBackground_color", "getChin_header_secondary", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "getView_type", "()Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "Lcom/swiggy/presentation/food/v2/Comms;", "getComms", "()Lcom/swiggy/presentation/food/v2/Comms;", "ViewType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CompactMenuHeader extends Message {

    @NotNull
    public static final ProtoAdapter<CompactMenuHeader> ADAPTER = new h1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CompactMenuHeader.class), "type.googleapis.com/swiggy.presentation.food.v2.CompactMenuHeader", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ChinHeader#ADAPTER", jsonName = "chinHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ChinHeader chin_header;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ChinHeader#ADAPTER", jsonName = "chinHeaderSecondary", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ChinHeader chin_header_secondary;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Comms#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Comms comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Restaurant info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferInfoWithStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final OfferInfoWithStyle offers;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CompactMenuHeader$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final ViewType view_type;

    public /* synthetic */ CompactMenuHeader(String str, Restaurant restaurant, OfferInfoWithStyle offerInfoWithStyle, ChinHeader chinHeader, String str2, ChinHeader chinHeader2, ViewType viewType, Comms comms, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : restaurant, (i2 & 4) != 0 ? null : offerInfoWithStyle, (i2 & 8) != 0 ? null : chinHeader, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? null : chinHeader2, (i2 & 64) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 128) != 0 ? null : comms, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static CompactMenuHeader a(CompactMenuHeader compactMenuHeader, Restaurant restaurant, OfferInfoWithStyle offerInfoWithStyle, ChinHeader chinHeader, ChinHeader chinHeader2, Comms comms, ByteString byteString) {
        String str = compactMenuHeader.id;
        String str2 = compactMenuHeader.background_color;
        ViewType viewType = compactMenuHeader.view_type;
        compactMenuHeader.getClass();
        return new CompactMenuHeader(str, restaurant, offerInfoWithStyle, chinHeader, str2, chinHeader2, viewType, comms, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CompactMenuHeader)) {
            return false;
        }
        CompactMenuHeader compactMenuHeader = (CompactMenuHeader) obj;
        return Intrinsics.e(unknownFields(), compactMenuHeader.unknownFields()) && Intrinsics.e(this.id, compactMenuHeader.id) && Intrinsics.e(this.info, compactMenuHeader.info) && Intrinsics.e(this.offers, compactMenuHeader.offers) && Intrinsics.e(this.chin_header, compactMenuHeader.chin_header) && Intrinsics.e(this.background_color, compactMenuHeader.background_color) && Intrinsics.e(this.chin_header_secondary, compactMenuHeader.chin_header_secondary) && Intrinsics.e(this.view_type, compactMenuHeader.view_type) && Intrinsics.e(this.comms, compactMenuHeader.comms);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final ChinHeader getChin_header() {
        return this.chin_header;
    }

    public final ChinHeader getChin_header_secondary() {
        return this.chin_header_secondary;
    }

    public final Comms getComms() {
        return this.comms;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Restaurant getInfo() {
        return this.info;
    }

    public final OfferInfoWithStyle getOffers() {
        return this.offers;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        Restaurant restaurant = this.info;
        int iHashCode = (iB + (restaurant != null ? restaurant.hashCode() : 0)) * 37;
        OfferInfoWithStyle offerInfoWithStyle = this.offers;
        int iHashCode2 = (iHashCode + (offerInfoWithStyle != null ? offerInfoWithStyle.hashCode() : 0)) * 37;
        ChinHeader chinHeader = this.chin_header;
        int iB2 = defpackage.w.b((iHashCode2 + (chinHeader != null ? chinHeader.hashCode() : 0)) * 37, 37, this.background_color);
        ChinHeader chinHeader2 = this.chin_header_secondary;
        int iHashCode3 = (this.view_type.hashCode() + ((iB2 + (chinHeader2 != null ? chinHeader2.hashCode() : 0)) * 37)) * 37;
        Comms comms = this.comms;
        int iHashCode4 = iHashCode3 + (comms != null ? comms.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Restaurant restaurant = this.info;
        if (restaurant != null) {
            arrayList.add("info=" + restaurant);
        }
        OfferInfoWithStyle offerInfoWithStyle = this.offers;
        if (offerInfoWithStyle != null) {
            arrayList.add("offers=" + offerInfoWithStyle);
        }
        ChinHeader chinHeader = this.chin_header;
        if (chinHeader != null) {
            arrayList.add("chin_header=" + chinHeader);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        ChinHeader chinHeader2 = this.chin_header_secondary;
        if (chinHeader2 != null) {
            arrayList.add("chin_header_secondary=" + chinHeader2);
        }
        arrayList.add("view_type=" + this.view_type);
        Comms comms = this.comms;
        if (comms != null) {
            arrayList.add("comms=" + comms);
        }
        return CollectionsKt.b0(arrayList, ", ", "CompactMenuHeader{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_TOING", "VIEW_TYPE_GEN_AI", "Unrecognized", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$VIEW_TYPE_GEN_AI;", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$VIEW_TYPE_TOING;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new i1(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27085a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ViewType {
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

            @Override // com.swiggy.presentation.food.v2.CompactMenuHeader.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27085a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$VIEW_TYPE_GEN_AI;", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_GEN_AI extends ViewType {

            @NotNull
            public static final VIEW_TYPE_GEN_AI INSTANCE = new VIEW_TYPE_GEN_AI();

            private VIEW_TYPE_GEN_AI() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_GEN_AI);
            }

            public final int hashCode() {
                return -1926983255;
            }

            public final String toString() {
                return "VIEW_TYPE_GEN_AI";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

            private VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1862731259;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType$VIEW_TYPE_TOING;", "Lcom/swiggy/presentation/food/v2/CompactMenuHeader$ViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_TOING extends ViewType {

            @NotNull
            public static final VIEW_TYPE_TOING INSTANCE = new VIEW_TYPE_TOING();

            private VIEW_TYPE_TOING() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_TOING);
            }

            public final int hashCode() {
                return 504326933;
            }

            public final String toString() {
                return "VIEW_TYPE_TOING";
            }
        }

        private ViewType(int i2) {
            this.f27085a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            if (i2 == 0) {
                return VIEW_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : VIEW_TYPE_GEN_AI.INSTANCE;
            }
            return VIEW_TYPE_TOING.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27085a() {
            return this.f27085a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public CompactMenuHeader() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public CompactMenuHeader(@NotNull String str, Restaurant restaurant, OfferInfoWithStyle offerInfoWithStyle, ChinHeader chinHeader, @NotNull String str2, ChinHeader chinHeader2, @NotNull ViewType viewType, Comms comms, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.info = restaurant;
        this.offers = offerInfoWithStyle;
        this.chin_header = chinHeader;
        this.background_color = str2;
        this.chin_header_secondary = chinHeader2;
        this.view_type = viewType;
        this.comms = comms;
    }
}
