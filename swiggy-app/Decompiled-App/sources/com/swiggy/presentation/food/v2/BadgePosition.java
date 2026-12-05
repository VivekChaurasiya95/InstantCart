package com.swiggy.presentation.food.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u001f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u001e%&'()*+,-./0123456789:;<=>?@AB¨\u0006C"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BADGE_POSITION_INVALID", "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME", "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT", "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT", "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME", "BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME", "BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME", "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT", "BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT", "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT", "BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT", "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE", "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING", "BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING", "BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE", "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION", "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION", "BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION", "BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION", "BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING", "BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING", "BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING", "BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING", "BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING", "BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING", "BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING", "BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING", "BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING", "BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_INVALID;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BadgePosition implements WireEnum {

    @NotNull
    public static final ProtoAdapter<BadgePosition> ADAPTER = new w(kotlin.jvm.internal.q.a(BadgePosition.class), Syntax.PROTO_3, BADGE_POSITION_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27079a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING INSTANCE = new BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING();

        private BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING() {
            super(22, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING);
        }

        public final int hashCode() {
            return -629555159;
        }

        public final String toString() {
            return "BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING INSTANCE = new BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING();

        private BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING() {
            super(23, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING);
        }

        public final int hashCode() {
            return 1465025579;
        }

        public final String toString() {
            return "BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION INSTANCE = new BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION();

        private BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION() {
            super(18, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION);
        }

        public final int hashCode() {
            return -1254633451;
        }

        public final String toString() {
            return "BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME INSTANCE = new BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME();

        private BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME);
        }

        public final int hashCode() {
            return -645818254;
        }

        public final String toString() {
            return "BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE INSTANCE = new BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE();

        private BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE);
        }

        public final int hashCode() {
            return -1518537699;
        }

        public final String toString() {
            return "BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING INSTANCE = new BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING();

        private BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING() {
            super(27, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING);
        }

        public final int hashCode() {
            return -963583575;
        }

        public final String toString() {
            return "BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING INSTANCE = new BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING();

        private BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING() {
            super(26, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING);
        }

        public final int hashCode() {
            return 1440742995;
        }

        public final String toString() {
            return "BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_INVALID;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_INVALID extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_INVALID INSTANCE = new BADGE_POSITION_INVALID();

        private BADGE_POSITION_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_INVALID);
        }

        public final int hashCode() {
            return -2059200088;
        }

        public final String toString() {
            return "BADGE_POSITION_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION);
        }

        public final int hashCode() {
            return 2115181623;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME);
        }

        public final int hashCode() {
            return -341782896;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING);
        }

        public final int hashCode() {
            return 225525494;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT);
        }

        public final int hashCode() {
            return 1564367431;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT);
        }

        public final int hashCode() {
            return 1547553875;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION);
        }

        public final int hashCode() {
            return 1567344785;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME);
        }

        public final int hashCode() {
            return -1757023370;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE);
        }

        public final int hashCode() {
            return -1606157927;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT);
        }

        public final int hashCode() {
            return 665474337;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT INSTANCE = new BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT();

        private BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT);
        }

        public final int hashCode() {
            return 2056090285;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT INSTANCE = new BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT();

        private BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT() {
            super(28, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT);
        }

        public final int hashCode() {
            return 561185440;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION INSTANCE = new BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION();

        private BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION() {
            super(17, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION);
        }

        public final int hashCode() {
            return 2022625431;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME INSTANCE = new BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME();

        private BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME);
        }

        public final int hashCode() {
            return 574441008;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING INSTANCE = new BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING();

        private BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING);
        }

        public final int hashCode() {
            return 248401558;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT INSTANCE = new BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT();

        private BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT);
        }

        public final int hashCode() {
            return 165389991;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT INSTANCE = new BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT();

        private BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT);
        }

        public final int hashCode() {
            return -362553165;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING INSTANCE = new BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING();

        private BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING() {
            super(25, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING);
        }

        public final int hashCode() {
            return 1950319264;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING INSTANCE = new BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING();

        private BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING() {
            super(24, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING);
        }

        public final int hashCode() {
            return 64199252;
        }

        public final String toString() {
            return "BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING INSTANCE = new BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING();

        private BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING() {
            super(20, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING);
        }

        public final int hashCode() {
            return 476487859;
        }

        public final String toString() {
            return "BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING INSTANCE = new BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING();

        private BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING() {
            super(21, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING);
        }

        public final int hashCode() {
            return 603479905;
        }

        public final String toString() {
            return "BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING extends BadgePosition {

        @NotNull
        public static final BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING INSTANCE = new BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING();

        private BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING() {
            super(19, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING);
        }

        public final int hashCode() {
            return -534477244;
        }

        public final String toString() {
            return "BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static BadgePosition a(int i2) {
            switch (i2) {
                case 0:
                    return BADGE_POSITION_INVALID.INSTANCE;
                case 1:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME.INSTANCE;
                case 2:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT.INSTANCE;
                case 3:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT.INSTANCE;
                case 4:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME.INSTANCE;
                case 5:
                    return BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME.INSTANCE;
                case 6:
                    return BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME.INSTANCE;
                case 7:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT.INSTANCE;
                case 8:
                    return BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT.INSTANCE;
                case 9:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT.INSTANCE;
                case 10:
                    return BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT.INSTANCE;
                case 11:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE.INSTANCE;
                case 12:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING.INSTANCE;
                case 13:
                    return BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING.INSTANCE;
                case 14:
                    return BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE.INSTANCE;
                case 15:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION.INSTANCE;
                case 16:
                    return BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION.INSTANCE;
                case 17:
                    return BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION.INSTANCE;
                case 18:
                    return BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION.INSTANCE;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING.INSTANCE;
                case 20:
                    return BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING.INSTANCE;
                case 21:
                    return BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING.INSTANCE;
                case 22:
                    return BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING.INSTANCE;
                case 23:
                    return BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING.INSTANCE;
                case 24:
                    return BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING.INSTANCE;
                case 25:
                    return BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING.INSTANCE;
                case 26:
                    return BADGE_POSITION_DISH_ITEM_IMAGE_TOP_LEFT_TOING.INSTANCE;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return BADGE_POSITION_DISH_ITEM_IMAGE_BOTTOM_LEFT_TOING.INSTANCE;
                case 28:
                    return BADGE_POSITION_MENU_ITEM_CROSS_SELL_ONE_COL_IMAGE_TOP_LEFT.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/BadgePosition$Unrecognized;", "Lcom/swiggy/presentation/food/v2/BadgePosition;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends BadgePosition {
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

        @Override // com.swiggy.presentation.food.v2.BadgePosition, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27096a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private BadgePosition(int i2) {
        this.f27079a = i2;
    }

    @NotNull
    public static final BadgePosition fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getB() {
        return this.f27079a;
    }

    public /* synthetic */ BadgePosition(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
