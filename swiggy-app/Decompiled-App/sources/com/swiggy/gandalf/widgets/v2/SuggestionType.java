package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0013\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0012\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*¨\u0006+"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SUGGESTION_TYPE_INVALID", "SUGGESTION_TYPE_RESTAURANT", "SUGGESTION_TYPE_DISH", "SUGGESTION_TYPE_DINEOUT_RESTAURANT", "SUGGESTION_TYPE_DINEOUT_OTHER", "SUGGESTION_TYPE_INSTAMART", "SUGGESTION_TYPE_CUISINE", "SUGGESTION_TYPE_OTHERS", "SUGGESTION_TYPE_INSTAMART_PRODUCT", "SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME", "SUGGESTION_TYPE_INSTAMART_CATEGORY", "SUGGESTION_TYPE_INSTAMART_HYBRID", "SUGGESTION_TYPE_INSTAMART_BRAND", "SUGGESTION_TYPE_EVENT", "SUGGESTION_TYPE_EVENT_CATEGORY", "SUGGESTION_TYPE_GIFTING", "SUGGESTION_TYPE_DINEOUT_OUTLETS", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_CUISINE;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DINEOUT_OTHER;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DINEOUT_OUTLETS;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DINEOUT_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DISH;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_EVENT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_EVENT_CATEGORY;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_GIFTING;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_BRAND;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_CATEGORY;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_HYBRID;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_PRODUCT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_OTHERS;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SuggestionType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<SuggestionType> ADAPTER = new jn(kotlin.jvm.internal.q.a(SuggestionType.class), Syntax.PROTO_3, SUGGESTION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26800a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static SuggestionType a(int i2) {
            switch (i2) {
                case 0:
                    return SUGGESTION_TYPE_INVALID.INSTANCE;
                case 1:
                    return SUGGESTION_TYPE_RESTAURANT.INSTANCE;
                case 2:
                    return SUGGESTION_TYPE_DISH.INSTANCE;
                case 3:
                    return SUGGESTION_TYPE_DINEOUT_RESTAURANT.INSTANCE;
                case 4:
                    return SUGGESTION_TYPE_DINEOUT_OTHER.INSTANCE;
                case 5:
                    return SUGGESTION_TYPE_INSTAMART.INSTANCE;
                case 6:
                    return SUGGESTION_TYPE_CUISINE.INSTANCE;
                case 7:
                    return SUGGESTION_TYPE_OTHERS.INSTANCE;
                case 8:
                    return SUGGESTION_TYPE_INSTAMART_PRODUCT.INSTANCE;
                case 9:
                    return SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME.INSTANCE;
                case 10:
                    return SUGGESTION_TYPE_INSTAMART_CATEGORY.INSTANCE;
                case 11:
                    return SUGGESTION_TYPE_INSTAMART_HYBRID.INSTANCE;
                case 12:
                    return SUGGESTION_TYPE_INSTAMART_BRAND.INSTANCE;
                case 13:
                    return SUGGESTION_TYPE_EVENT.INSTANCE;
                case 14:
                    return SUGGESTION_TYPE_EVENT_CATEGORY.INSTANCE;
                case 15:
                    return SUGGESTION_TYPE_GIFTING.INSTANCE;
                case 16:
                    return SUGGESTION_TYPE_DINEOUT_OUTLETS.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_CUISINE;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_CUISINE extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_CUISINE INSTANCE = new SUGGESTION_TYPE_CUISINE();

        private SUGGESTION_TYPE_CUISINE() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_CUISINE);
        }

        public final int hashCode() {
            return -892748563;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_CUISINE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DINEOUT_OTHER;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_DINEOUT_OTHER extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_DINEOUT_OTHER INSTANCE = new SUGGESTION_TYPE_DINEOUT_OTHER();

        private SUGGESTION_TYPE_DINEOUT_OTHER() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_DINEOUT_OTHER);
        }

        public final int hashCode() {
            return 204562988;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_DINEOUT_OTHER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DINEOUT_OUTLETS;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_DINEOUT_OUTLETS extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_DINEOUT_OUTLETS INSTANCE = new SUGGESTION_TYPE_DINEOUT_OUTLETS();

        private SUGGESTION_TYPE_DINEOUT_OUTLETS() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_DINEOUT_OUTLETS);
        }

        public final int hashCode() {
            return -943554014;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_DINEOUT_OUTLETS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DINEOUT_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_DINEOUT_RESTAURANT extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_DINEOUT_RESTAURANT INSTANCE = new SUGGESTION_TYPE_DINEOUT_RESTAURANT();

        private SUGGESTION_TYPE_DINEOUT_RESTAURANT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_DINEOUT_RESTAURANT);
        }

        public final int hashCode() {
            return 356974977;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_DINEOUT_RESTAURANT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_DISH;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_DISH extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_DISH INSTANCE = new SUGGESTION_TYPE_DISH();

        private SUGGESTION_TYPE_DISH() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_DISH);
        }

        public final int hashCode() {
            return -1194459535;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_DISH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_EVENT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_EVENT extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_EVENT INSTANCE = new SUGGESTION_TYPE_EVENT();

        private SUGGESTION_TYPE_EVENT() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_EVENT);
        }

        public final int hashCode() {
            return 1627757699;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_EVENT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_EVENT_CATEGORY;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_EVENT_CATEGORY extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_EVENT_CATEGORY INSTANCE = new SUGGESTION_TYPE_EVENT_CATEGORY();

        private SUGGESTION_TYPE_EVENT_CATEGORY() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_EVENT_CATEGORY);
        }

        public final int hashCode() {
            return -299064006;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_EVENT_CATEGORY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_GIFTING;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_GIFTING extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_GIFTING INSTANCE = new SUGGESTION_TYPE_GIFTING();

        private SUGGESTION_TYPE_GIFTING() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_GIFTING);
        }

        public final int hashCode() {
            return -1983991717;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_GIFTING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_INSTAMART extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_INSTAMART INSTANCE = new SUGGESTION_TYPE_INSTAMART();

        private SUGGESTION_TYPE_INSTAMART() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_INSTAMART);
        }

        public final int hashCode() {
            return -201160294;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_INSTAMART";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_BRAND;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_INSTAMART_BRAND extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_INSTAMART_BRAND INSTANCE = new SUGGESTION_TYPE_INSTAMART_BRAND();

        private SUGGESTION_TYPE_INSTAMART_BRAND() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_INSTAMART_BRAND);
        }

        public final int hashCode() {
            return 412886146;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_INSTAMART_BRAND";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_CATEGORY;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_INSTAMART_CATEGORY extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_INSTAMART_CATEGORY INSTANCE = new SUGGESTION_TYPE_INSTAMART_CATEGORY();

        private SUGGESTION_TYPE_INSTAMART_CATEGORY() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_INSTAMART_CATEGORY);
        }

        public final int hashCode() {
            return -419200509;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_INSTAMART_CATEGORY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME INSTANCE = new SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME();

        private SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME);
        }

        public final int hashCode() {
            return -480711269;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_HYBRID;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_INSTAMART_HYBRID extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_INSTAMART_HYBRID INSTANCE = new SUGGESTION_TYPE_INSTAMART_HYBRID();

        private SUGGESTION_TYPE_INSTAMART_HYBRID() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_INSTAMART_HYBRID);
        }

        public final int hashCode() {
            return 92842049;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_INSTAMART_HYBRID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INSTAMART_PRODUCT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_INSTAMART_PRODUCT extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_INSTAMART_PRODUCT INSTANCE = new SUGGESTION_TYPE_INSTAMART_PRODUCT();

        private SUGGESTION_TYPE_INSTAMART_PRODUCT() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_INSTAMART_PRODUCT);
        }

        public final int hashCode() {
            return 1199394602;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_INSTAMART_PRODUCT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_INVALID extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_INVALID INSTANCE = new SUGGESTION_TYPE_INVALID();

        private SUGGESTION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_INVALID);
        }

        public final int hashCode() {
            return -51625568;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_OTHERS;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_OTHERS extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_OTHERS INSTANCE = new SUGGESTION_TYPE_OTHERS();

        private SUGGESTION_TYPE_OTHERS() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_OTHERS);
        }

        public final int hashCode() {
            return -794593670;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_OTHERS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$SUGGESTION_TYPE_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUGGESTION_TYPE_RESTAURANT extends SuggestionType {

        @NotNull
        public static final SUGGESTION_TYPE_RESTAURANT INSTANCE = new SUGGESTION_TYPE_RESTAURANT();

        private SUGGESTION_TYPE_RESTAURANT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUGGESTION_TYPE_RESTAURANT);
        }

        public final int hashCode() {
            return -319556908;
        }

        public final String toString() {
            return "SUGGESTION_TYPE_RESTAURANT";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuggestionType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends SuggestionType {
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

        @Override // com.swiggy.gandalf.widgets.v2.SuggestionType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26752a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private SuggestionType(int i2) {
        this.f26800a = i2;
    }

    @NotNull
    public static final SuggestionType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26752a() {
        return this.f26800a;
    }

    public /* synthetic */ SuggestionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
