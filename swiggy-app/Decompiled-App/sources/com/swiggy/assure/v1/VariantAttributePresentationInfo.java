package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo;", "Lcom/squareup/wire/Message;", "", "", "name", EntityTileTextContainer.TITLE, "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "display_style", "selected_option_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "Lcom/swiggy/assure/v1/VariantAttributeOption;", "options", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getTitle", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "getDisplay_style", "()Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "getSelected_option_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "DisplayStyle", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantAttributePresentationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<VariantAttributePresentationInfo> ADAPTER = new b0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantAttributePresentationInfo.class), "type.googleapis.com/swiggy.assure.v1.VariantAttributePresentationInfo", Syntax.PROTO_3, null, "swiggy/assure/v1/item_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.assure.v1.VariantAttributePresentationInfo$DisplayStyle#ADAPTER", jsonName = "displayStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final DisplayStyle display_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.assure.v1.VariantAttributeOption#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<VariantAttributeOption> options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedOptionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String selected_option_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public VariantAttributePresentationInfo(String str, String str2, DisplayStyle displayStyle, String str3, Cta cta, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? DisplayStyle.DISPLAY_STYLE_INVALID.INSTANCE : displayStyle, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static VariantAttributePresentationInfo a(VariantAttributePresentationInfo variantAttributePresentationInfo, Cta cta, List list, ByteString byteString) {
        String str = variantAttributePresentationInfo.name;
        String str2 = variantAttributePresentationInfo.title;
        DisplayStyle displayStyle = variantAttributePresentationInfo.display_style;
        String str3 = variantAttributePresentationInfo.selected_option_id;
        variantAttributePresentationInfo.getClass();
        return new VariantAttributePresentationInfo(str, str2, displayStyle, str3, cta, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantAttributePresentationInfo)) {
            return false;
        }
        VariantAttributePresentationInfo variantAttributePresentationInfo = (VariantAttributePresentationInfo) obj;
        return Intrinsics.e(unknownFields(), variantAttributePresentationInfo.unknownFields()) && Intrinsics.e(this.name, variantAttributePresentationInfo.name) && Intrinsics.e(this.title, variantAttributePresentationInfo.title) && Intrinsics.e(this.display_style, variantAttributePresentationInfo.display_style) && Intrinsics.e(this.selected_option_id, variantAttributePresentationInfo.selected_option_id) && Intrinsics.e(this.cta, variantAttributePresentationInfo.cta) && Intrinsics.e(this.options, variantAttributePresentationInfo.options);
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final DisplayStyle getDisplay_style() {
        return this.display_style;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<VariantAttributeOption> getOptions() {
        return this.options;
    }

    @NotNull
    public final String getSelected_option_id() {
        return this.selected_option_id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b((this.display_style.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.title)) * 37, 37, this.selected_option_id);
        Cta cta = this.cta;
        int iHashCode = this.options.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        arrayList.add("display_style=" + this.display_style);
        com.google.android.gms.internal.ads.a.v("selected_option_id=", Internal.sanitize(this.selected_option_id), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        if (!this.options.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("options=", arrayList, this.options);
        }
        return CollectionsKt.b0(arrayList, ", ", "VariantAttributePresentationInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISPLAY_STYLE_INVALID", "DISPLAY_STYLE_WITH_TEXT", "DISPLAY_STYLE_WITH_IMAGE_AND_TEXT", "DISPLAY_STYLE_WITH_TEXT_AND_PRICE", "DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE", "DISPLAY_STYLE_SWATCH", "Unrecognized", "Companion", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_INVALID;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_SWATCH;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_IMAGE_AND_TEXT;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_TEXT;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_TEXT_AND_PRICE;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$Unrecognized;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DisplayStyle implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DisplayStyle> ADAPTER = new c0(kotlin.jvm.internal.q.a(DisplayStyle.class), Syntax.PROTO_3, DISPLAY_STYLE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26648a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static DisplayStyle a(int i2) {
                if (i2 == 0) {
                    return DISPLAY_STYLE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return DISPLAY_STYLE_WITH_TEXT.INSTANCE;
                }
                if (i2 == 2) {
                    return DISPLAY_STYLE_WITH_IMAGE_AND_TEXT.INSTANCE;
                }
                if (i2 == 3) {
                    return DISPLAY_STYLE_WITH_TEXT_AND_PRICE.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : DISPLAY_STYLE_SWATCH.INSTANCE;
                }
                return DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_INVALID;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_STYLE_INVALID extends DisplayStyle {

            @NotNull
            public static final DISPLAY_STYLE_INVALID INSTANCE = new DISPLAY_STYLE_INVALID();

            private DISPLAY_STYLE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_STYLE_INVALID);
            }

            public final int hashCode() {
                return 2064320707;
            }

            public final String toString() {
                return "DISPLAY_STYLE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_SWATCH;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_STYLE_SWATCH extends DisplayStyle {

            @NotNull
            public static final DISPLAY_STYLE_SWATCH INSTANCE = new DISPLAY_STYLE_SWATCH();

            private DISPLAY_STYLE_SWATCH() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_STYLE_SWATCH);
            }

            public final int hashCode() {
                return 1053323216;
            }

            public final String toString() {
                return "DISPLAY_STYLE_SWATCH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_IMAGE_AND_TEXT;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_STYLE_WITH_IMAGE_AND_TEXT extends DisplayStyle {

            @NotNull
            public static final DISPLAY_STYLE_WITH_IMAGE_AND_TEXT INSTANCE = new DISPLAY_STYLE_WITH_IMAGE_AND_TEXT();

            private DISPLAY_STYLE_WITH_IMAGE_AND_TEXT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_STYLE_WITH_IMAGE_AND_TEXT);
            }

            public final int hashCode() {
                return 487165630;
            }

            public final String toString() {
                return "DISPLAY_STYLE_WITH_IMAGE_AND_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE extends DisplayStyle {

            @NotNull
            public static final DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE INSTANCE = new DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE();

            private DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE);
            }

            public final int hashCode() {
                return 1988086104;
            }

            public final String toString() {
                return "DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_TEXT;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_STYLE_WITH_TEXT extends DisplayStyle {

            @NotNull
            public static final DISPLAY_STYLE_WITH_TEXT INSTANCE = new DISPLAY_STYLE_WITH_TEXT();

            private DISPLAY_STYLE_WITH_TEXT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_STYLE_WITH_TEXT);
            }

            public final int hashCode() {
                return -1678092046;
            }

            public final String toString() {
                return "DISPLAY_STYLE_WITH_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$DISPLAY_STYLE_WITH_TEXT_AND_PRICE;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_STYLE_WITH_TEXT_AND_PRICE extends DisplayStyle {

            @NotNull
            public static final DISPLAY_STYLE_WITH_TEXT_AND_PRICE INSTANCE = new DISPLAY_STYLE_WITH_TEXT_AND_PRICE();

            private DISPLAY_STYLE_WITH_TEXT_AND_PRICE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_STYLE_WITH_TEXT_AND_PRICE);
            }

            public final int hashCode() {
                return 1881932180;
            }

            public final String toString() {
                return "DISPLAY_STYLE_WITH_TEXT_AND_PRICE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle$Unrecognized;", "Lcom/swiggy/assure/v1/VariantAttributePresentationInfo$DisplayStyle;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DisplayStyle {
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

            @Override // com.swiggy.assure.v1.VariantAttributePresentationInfo.DisplayStyle, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26648a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DisplayStyle(int i2) {
            this.f26648a = i2;
        }

        @NotNull
        public static final DisplayStyle fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26648a() {
            return this.f26648a;
        }

        public /* synthetic */ DisplayStyle(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public VariantAttributePresentationInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public VariantAttributePresentationInfo(@NotNull String str, @NotNull String str2, @NotNull DisplayStyle displayStyle, @NotNull String str3, Cta cta, @NotNull List<VariantAttributeOption> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.title = str2;
        this.display_style = displayStyle;
        this.selected_option_id = str3;
        this.cta = cta;
        this.options = Internal.immutableCopyOf("options", list);
    }
}
