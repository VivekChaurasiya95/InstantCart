package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LISTING_VARIANT_DISPLAY_STYLE_INVALID", "LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT", "LISTING_VARIANT_DISPLAY_STYLE_SWATCH", "Unrecognized", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle$LISTING_VARIANT_DISPLAY_STYLE_INVALID;", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle$LISTING_VARIANT_DISPLAY_STYLE_SWATCH;", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle$LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT;", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle$Unrecognized;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ListingVariantDisplayStyle implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ListingVariantDisplayStyle> ADAPTER = new p(kotlin.jvm.internal.q.a(ListingVariantDisplayStyle.class), Syntax.PROTO_3, LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26903a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/ListingVariantDisplayStyle$LISTING_VARIANT_DISPLAY_STYLE_INVALID;", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LISTING_VARIANT_DISPLAY_STYLE_INVALID extends ListingVariantDisplayStyle {

        @NotNull
        public static final LISTING_VARIANT_DISPLAY_STYLE_INVALID INSTANCE = new LISTING_VARIANT_DISPLAY_STYLE_INVALID();

        private LISTING_VARIANT_DISPLAY_STYLE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LISTING_VARIANT_DISPLAY_STYLE_INVALID);
        }

        public final int hashCode() {
            return -294425993;
        }

        public final String toString() {
            return "LISTING_VARIANT_DISPLAY_STYLE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/ListingVariantDisplayStyle$LISTING_VARIANT_DISPLAY_STYLE_SWATCH;", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LISTING_VARIANT_DISPLAY_STYLE_SWATCH extends ListingVariantDisplayStyle {

        @NotNull
        public static final LISTING_VARIANT_DISPLAY_STYLE_SWATCH INSTANCE = new LISTING_VARIANT_DISPLAY_STYLE_SWATCH();

        private LISTING_VARIANT_DISPLAY_STYLE_SWATCH() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LISTING_VARIANT_DISPLAY_STYLE_SWATCH);
        }

        public final int hashCode() {
            return 145950620;
        }

        public final String toString() {
            return "LISTING_VARIANT_DISPLAY_STYLE_SWATCH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/ListingVariantDisplayStyle$LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT;", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT extends ListingVariantDisplayStyle {

        @NotNull
        public static final LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT INSTANCE = new LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT();

        private LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT);
        }

        public final int hashCode() {
            return -690938458;
        }

        public final String toString() {
            return "LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/just/v1/ListingVariantDisplayStyle$Unrecognized;", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "", "value", "<init>", "(I)V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ListingVariantDisplayStyle {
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

        @Override // com.swiggy.just.v1.ListingVariantDisplayStyle, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26913a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ListingVariantDisplayStyle(int i2) {
        this.f26903a = i2;
    }

    @NotNull
    public static final ListingVariantDisplayStyle fromValue(int i2) {
        if (i2 == 0) {
            return LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : LISTING_VARIANT_DISPLAY_STYLE_SWATCH.INSTANCE;
        }
        return LISTING_VARIANT_DISPLAY_STYLE_WITH_TEXT.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26913a() {
        return this.f26903a;
    }

    public /* synthetic */ ListingVariantDisplayStyle(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
