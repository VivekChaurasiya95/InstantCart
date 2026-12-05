package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\bA\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:>\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001>DEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f\u0080\u0001¨\u0006\u0081\u0001"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "WIDGET_TYPE_INVALID", "WIDGET_TYPE_POPULAR_BRANDS", "WIDGET_TYPE_FAVOURITES", "WIDGET_TYPE_RYL", "WIDGET_TYPE_ALL_GOURMET", "WIDGET_TYPE_SWIGGY_ONE_BRANDS", "WIDGET_TYPE_SWIGGY_ONE_SHREDDED", "WIDGET_TYPE_BYO", "WIDGET_TYPE_SRW", "WIDGET_TYPE_BYO_FAVOURITES", "WIDGET_TYPE_TRENDING", "WIDGET_TYPE_AFFORDABLE_MEALS", "WIDGET_TYPE_CART_COMPARISON", "WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD", "WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD", "WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO", "WIDGET_TYPE_DISCOVERY_CART", "WIDGET_TYPE_NEW_RX_DISCOVERY", "WIDGET_TYPE_QUICKS_ITEM_COLLECTION", "WIDGET_TYPE_EATLIST_ITEM_COLLECTION", "WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION", "WIDGET_TYPE_DISH_FIRST", "WIDGET_TYPE_DISH_FIRST_IMMERSIVE", "WIDGET_TYPE_DISH_FIRST_COMPACT", "WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT", "WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION", "WIDGET_TYPE_DISH_FIRST_REVAMPED", "WIDGET_TYPE_VIRTUAL_COMBOS", "WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED", "WIDGET_TYPE_DISH_FIRST_TOING", "WIDGET_TYPE_POPULAR_BRANDS_TOING", "WIDGET_TYPE_DISH_FIRST_TOING_BOLD", "WIDGET_TYPE_DISH_FIRST_ENLARGED", "WIDGET_TYPE_MENU_REORDER_REVAMP", "WIDGET_TYPE_DISH_FIRST_COMPACT_V2", "WIDGET_TYPE_DISH_FIRST_REVAMPED_V2", "WIDGET_TYPE_DISH_FIRST_MASTHEAD", "WIDGET_TYPE_DIGITAL_MENU", "WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT", "WIDGET_TYPE_DISH_FIRST_TOING_V2", "WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2", "WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3", "WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH", "WIDGET_TYPE_BIG_RX_CARD_GRID", "WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4", "WIDGET_TYPE_DISH_FIRST_TOING_V4", "WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD", "WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD", "WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD", "WIDGET_TYPE_GEN_AI_RIG_CARD", "WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD", "WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT", "WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP", "WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT", "WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH", "WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH", "WIDGET_TYPE_GEN_AI_COMBO", "WIDGET_TYPE_GEN_AI_FREEBIE", "WIDGET_TYPE_GEN_AI_CROSS_SELL", "WIDGET_TYPE_GEN_AI_MENU_FILTERS", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/WidgetType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_AFFORDABLE_MEALS;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_ALL_GOURMET;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_BIG_RX_CARD_GRID;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_BYO;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_BYO_FAVOURITES;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_CART_COMPARISON;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DIGITAL_MENU;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISCOVERY_CART;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_COMPACT_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_ENLARGED;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_IMMERSIVE;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_MASTHEAD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_REVAMPED;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_REVAMPED_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_V4;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_EATLIST_ITEM_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_FAVOURITES;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_COMBO;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_CROSS_SELL;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_FREEBIE;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_MENU_FILTERS;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_RIG_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_MENU_REORDER_REVAMP;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_NEW_RX_DISCOVERY;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_POPULAR_BRANDS;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_POPULAR_BRANDS_TOING;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_QUICKS_ITEM_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_RYL;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SRW;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SWIGGY_ONE_BRANDS;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SWIGGY_ONE_SHREDDED;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_TRENDING;", "Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_VIRTUAL_COMBOS;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class WidgetType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<WidgetType> ADAPTER = new de(kotlin.jvm.internal.q.a(WidgetType.class), Syntax.PROTO_3, WIDGET_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27134a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static WidgetType a(int i2) {
            switch (i2) {
                case 0:
                    return WIDGET_TYPE_INVALID.INSTANCE;
                case 1:
                    return WIDGET_TYPE_POPULAR_BRANDS.INSTANCE;
                case 2:
                    return WIDGET_TYPE_FAVOURITES.INSTANCE;
                case 3:
                    return WIDGET_TYPE_RYL.INSTANCE;
                case 4:
                    return WIDGET_TYPE_ALL_GOURMET.INSTANCE;
                case 5:
                    return WIDGET_TYPE_SWIGGY_ONE_BRANDS.INSTANCE;
                case 6:
                    return WIDGET_TYPE_SWIGGY_ONE_SHREDDED.INSTANCE;
                case 7:
                    return WIDGET_TYPE_BYO.INSTANCE;
                case 8:
                    return WIDGET_TYPE_SRW.INSTANCE;
                case 9:
                    return WIDGET_TYPE_BYO_FAVOURITES.INSTANCE;
                case 10:
                    return WIDGET_TYPE_TRENDING.INSTANCE;
                case 11:
                    return WIDGET_TYPE_AFFORDABLE_MEALS.INSTANCE;
                case 12:
                    return WIDGET_TYPE_CART_COMPARISON.INSTANCE;
                case 13:
                    return WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD.INSTANCE;
                case 14:
                    return WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD.INSTANCE;
                case 15:
                    return WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO.INSTANCE;
                case 16:
                    return WIDGET_TYPE_DISCOVERY_CART.INSTANCE;
                case 17:
                    return WIDGET_TYPE_NEW_RX_DISCOVERY.INSTANCE;
                case 18:
                    return WIDGET_TYPE_QUICKS_ITEM_COLLECTION.INSTANCE;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return WIDGET_TYPE_EATLIST_ITEM_COLLECTION.INSTANCE;
                case 20:
                    return WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION.INSTANCE;
                case 21:
                    return WIDGET_TYPE_DISH_FIRST.INSTANCE;
                case 22:
                    return WIDGET_TYPE_DISH_FIRST_IMMERSIVE.INSTANCE;
                case 23:
                    return WIDGET_TYPE_DISH_FIRST_COMPACT.INSTANCE;
                case 24:
                    return WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT.INSTANCE;
                case 25:
                    return WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION.INSTANCE;
                case 26:
                    return WIDGET_TYPE_DISH_FIRST_REVAMPED.INSTANCE;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return WIDGET_TYPE_VIRTUAL_COMBOS.INSTANCE;
                case 28:
                    return WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED.INSTANCE;
                case 29:
                    return WIDGET_TYPE_DISH_FIRST_TOING.INSTANCE;
                case 30:
                    return WIDGET_TYPE_POPULAR_BRANDS_TOING.INSTANCE;
                case 31:
                    return WIDGET_TYPE_DISH_FIRST_TOING_BOLD.INSTANCE;
                case 32:
                    return WIDGET_TYPE_DISH_FIRST_ENLARGED.INSTANCE;
                case 33:
                    return WIDGET_TYPE_MENU_REORDER_REVAMP.INSTANCE;
                case 34:
                    return WIDGET_TYPE_DISH_FIRST_COMPACT_V2.INSTANCE;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    return WIDGET_TYPE_DISH_FIRST_REVAMPED_V2.INSTANCE;
                case 36:
                    return WIDGET_TYPE_DISH_FIRST_MASTHEAD.INSTANCE;
                case 37:
                    return WIDGET_TYPE_DIGITAL_MENU.INSTANCE;
                case 38:
                    return WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT.INSTANCE;
                case 39:
                    return WIDGET_TYPE_DISH_FIRST_TOING_V2.INSTANCE;
                case 40:
                    return WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2.INSTANCE;
                case RequestError.NO_DEV_KEY /* 41 */:
                    return WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3.INSTANCE;
                case 42:
                    return WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH.INSTANCE;
                case 43:
                    return WIDGET_TYPE_BIG_RX_CARD_GRID.INSTANCE;
                case 44:
                    return WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4.INSTANCE;
                case 45:
                    return WIDGET_TYPE_DISH_FIRST_TOING_V4.INSTANCE;
                case 46:
                    return WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD.INSTANCE;
                case 47:
                    return WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD.INSTANCE;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    return WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD.INSTANCE;
                case 49:
                    return WIDGET_TYPE_GEN_AI_RIG_CARD.INSTANCE;
                case 50:
                    return WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD.INSTANCE;
                case 51:
                    return WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT.INSTANCE;
                case 52:
                    return WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP.INSTANCE;
                case 53:
                    return WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT.INSTANCE;
                case 54:
                    return WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH.INSTANCE;
                case 55:
                    return WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH.INSTANCE;
                case 56:
                    return WIDGET_TYPE_GEN_AI_COMBO.INSTANCE;
                case 57:
                    return WIDGET_TYPE_GEN_AI_FREEBIE.INSTANCE;
                case 58:
                    return WIDGET_TYPE_GEN_AI_CROSS_SELL.INSTANCE;
                case 59:
                    return WIDGET_TYPE_GEN_AI_MENU_FILTERS.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends WidgetType {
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

        @Override // com.swiggy.presentation.food.v2.WidgetType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27118a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_AFFORDABLE_MEALS;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_AFFORDABLE_MEALS extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_AFFORDABLE_MEALS INSTANCE = new WIDGET_TYPE_AFFORDABLE_MEALS();

        private WIDGET_TYPE_AFFORDABLE_MEALS() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_AFFORDABLE_MEALS);
        }

        public final int hashCode() {
            return -2101965540;
        }

        public final String toString() {
            return "WIDGET_TYPE_AFFORDABLE_MEALS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_ALL_GOURMET;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_ALL_GOURMET extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_ALL_GOURMET INSTANCE = new WIDGET_TYPE_ALL_GOURMET();

        private WIDGET_TYPE_ALL_GOURMET() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_ALL_GOURMET);
        }

        public final int hashCode() {
            return 1649305032;
        }

        public final String toString() {
            return "WIDGET_TYPE_ALL_GOURMET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_BIG_RX_CARD_GRID;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_BIG_RX_CARD_GRID extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_BIG_RX_CARD_GRID INSTANCE = new WIDGET_TYPE_BIG_RX_CARD_GRID();

        private WIDGET_TYPE_BIG_RX_CARD_GRID() {
            super(43, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_BIG_RX_CARD_GRID);
        }

        public final int hashCode() {
            return 513183308;
        }

        public final String toString() {
            return "WIDGET_TYPE_BIG_RX_CARD_GRID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_BYO;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_BYO extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_BYO INSTANCE = new WIDGET_TYPE_BYO();

        private WIDGET_TYPE_BYO() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_BYO);
        }

        public final int hashCode() {
            return 1036070471;
        }

        public final String toString() {
            return "WIDGET_TYPE_BYO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_BYO_FAVOURITES;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_BYO_FAVOURITES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_BYO_FAVOURITES INSTANCE = new WIDGET_TYPE_BYO_FAVOURITES();

        private WIDGET_TYPE_BYO_FAVOURITES() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_BYO_FAVOURITES);
        }

        public final int hashCode() {
            return -565074462;
        }

        public final String toString() {
            return "WIDGET_TYPE_BYO_FAVOURITES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_CART_COMPARISON;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_CART_COMPARISON extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_CART_COMPARISON INSTANCE = new WIDGET_TYPE_CART_COMPARISON();

        private WIDGET_TYPE_CART_COMPARISON() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_CART_COMPARISON);
        }

        public final int hashCode() {
            return 1704823;
        }

        public final String toString() {
            return "WIDGET_TYPE_CART_COMPARISON";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DIGITAL_MENU;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DIGITAL_MENU extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DIGITAL_MENU INSTANCE = new WIDGET_TYPE_DIGITAL_MENU();

        private WIDGET_TYPE_DIGITAL_MENU() {
            super(37, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DIGITAL_MENU);
        }

        public final int hashCode() {
            return 264767671;
        }

        public final String toString() {
            return "WIDGET_TYPE_DIGITAL_MENU";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT INSTANCE = new WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT();

        private WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT() {
            super(38, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT);
        }

        public final int hashCode() {
            return -1587714132;
        }

        public final String toString() {
            return "WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISCOVERY_CART;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISCOVERY_CART extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISCOVERY_CART INSTANCE = new WIDGET_TYPE_DISCOVERY_CART();

        private WIDGET_TYPE_DISCOVERY_CART() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISCOVERY_CART);
        }

        public final int hashCode() {
            return 270023072;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISCOVERY_CART";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST INSTANCE = new WIDGET_TYPE_DISH_FIRST();

        private WIDGET_TYPE_DISH_FIRST() {
            super(21, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST);
        }

        public final int hashCode() {
            return 122491228;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_COMPACT extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_COMPACT INSTANCE = new WIDGET_TYPE_DISH_FIRST_COMPACT();

        private WIDGET_TYPE_DISH_FIRST_COMPACT() {
            super(23, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_COMPACT);
        }

        public final int hashCode() {
            return 776364832;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_COMPACT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED INSTANCE = new WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED();

        private WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED() {
            super(28, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
        }

        public final int hashCode() {
            return 420354225;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_COMPACT_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_COMPACT_V2 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_COMPACT_V2 INSTANCE = new WIDGET_TYPE_DISH_FIRST_COMPACT_V2();

        private WIDGET_TYPE_DISH_FIRST_COMPACT_V2() {
            super(34, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_COMPACT_V2);
        }

        public final int hashCode() {
            return 285915163;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_COMPACT_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_ENLARGED;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_ENLARGED extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_ENLARGED INSTANCE = new WIDGET_TYPE_DISH_FIRST_ENLARGED();

        private WIDGET_TYPE_DISH_FIRST_ENLARGED() {
            super(32, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_ENLARGED);
        }

        public final int hashCode() {
            return 853650933;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_ENLARGED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT INSTANCE = new WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT();

        private WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT() {
            super(51, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT);
        }

        public final int hashCode() {
            return 117177402;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_GEN_AI_IMMERSIVE_COMPACT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_IMMERSIVE;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_IMMERSIVE extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_IMMERSIVE INSTANCE = new WIDGET_TYPE_DISH_FIRST_IMMERSIVE();

        private WIDGET_TYPE_DISH_FIRST_IMMERSIVE() {
            super(22, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
        }

        public final int hashCode() {
            return 1313063800;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_IMMERSIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT INSTANCE = new WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT();

        private WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT() {
            super(24, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
        }

        public final int hashCode() {
            return -337168068;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_MASTHEAD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_MASTHEAD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_MASTHEAD INSTANCE = new WIDGET_TYPE_DISH_FIRST_MASTHEAD();

        private WIDGET_TYPE_DISH_FIRST_MASTHEAD() {
            super(36, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_MASTHEAD);
        }

        public final int hashCode() {
            return -818730536;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_MASTHEAD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_REVAMPED;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_REVAMPED extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_REVAMPED INSTANCE = new WIDGET_TYPE_DISH_FIRST_REVAMPED();

        private WIDGET_TYPE_DISH_FIRST_REVAMPED() {
            super(26, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_REVAMPED);
        }

        public final int hashCode() {
            return -1371065821;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_REVAMPED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_REVAMPED_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_REVAMPED_V2 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_REVAMPED_V2 INSTANCE = new WIDGET_TYPE_DISH_FIRST_REVAMPED_V2();

        private WIDGET_TYPE_DISH_FIRST_REVAMPED_V2() {
            super(35, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_REVAMPED_V2);
        }

        public final int hashCode() {
            return -282794440;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_REVAMPED_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING();

        private WIDGET_TYPE_DISH_FIRST_TOING() {
            super(29, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING);
        }

        public final int hashCode() {
            return -1927628092;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING_BOLD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING_BOLD INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING_BOLD();

        private WIDGET_TYPE_DISH_FIRST_TOING_BOLD() {
            super(31, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
        }

        public final int hashCode() {
            return 1280920352;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2 INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2();

        private WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2() {
            super(40, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
        }

        public final int hashCode() {
            return -886124517;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3 INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3();

        private WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3() {
            super(41, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3);
        }

        public final int hashCode() {
            return -886124516;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V3";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4 INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4();

        private WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4() {
            super(44, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4);
        }

        public final int hashCode() {
            return -886124515;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH();

        private WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH() {
            super(42, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH);
        }

        public final int hashCode() {
            return -1900592047;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING_FULL_WIDTH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_V2;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING_V2 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING_V2 INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING_V2();

        private WIDGET_TYPE_DISH_FIRST_TOING_V2() {
            super(39, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING_V2);
        }

        public final int hashCode() {
            return 2039320055;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_DISH_FIRST_TOING_V4;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_DISH_FIRST_TOING_V4 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_DISH_FIRST_TOING_V4 INSTANCE = new WIDGET_TYPE_DISH_FIRST_TOING_V4();

        private WIDGET_TYPE_DISH_FIRST_TOING_V4() {
            super(45, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_DISH_FIRST_TOING_V4);
        }

        public final int hashCode() {
            return 2039320057;
        }

        public final String toString() {
            return "WIDGET_TYPE_DISH_FIRST_TOING_V4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_EATLIST_ITEM_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_EATLIST_ITEM_COLLECTION extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_EATLIST_ITEM_COLLECTION INSTANCE = new WIDGET_TYPE_EATLIST_ITEM_COLLECTION();

        private WIDGET_TYPE_EATLIST_ITEM_COLLECTION() {
            super(19, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_EATLIST_ITEM_COLLECTION);
        }

        public final int hashCode() {
            return -323796272;
        }

        public final String toString() {
            return "WIDGET_TYPE_EATLIST_ITEM_COLLECTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_FAVOURITES;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_FAVOURITES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_FAVOURITES INSTANCE = new WIDGET_TYPE_FAVOURITES();

        private WIDGET_TYPE_FAVOURITES() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_FAVOURITES);
        }

        public final int hashCode() {
            return -414954853;
        }

        public final String toString() {
            return "WIDGET_TYPE_FAVOURITES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD INSTANCE = new WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD();

        private WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD() {
            super(46, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD);
        }

        public final int hashCode() {
            return 582359164;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_BIG_RESTAURANT_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_COMBO;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_COMBO extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_COMBO INSTANCE = new WIDGET_TYPE_GEN_AI_COMBO();

        private WIDGET_TYPE_GEN_AI_COMBO() {
            super(56, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_COMBO);
        }

        public final int hashCode() {
            return 1334565943;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_COMBO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_CROSS_SELL;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_CROSS_SELL extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_CROSS_SELL INSTANCE = new WIDGET_TYPE_GEN_AI_CROSS_SELL();

        private WIDGET_TYPE_GEN_AI_CROSS_SELL() {
            super(58, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_CROSS_SELL);
        }

        public final int hashCode() {
            return -1821989144;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_CROSS_SELL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD INSTANCE = new WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD();

        private WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD() {
            super(50, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD);
        }

        public final int hashCode() {
            return 1540002477;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_DISH_FIRST_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT INSTANCE = new WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT();

        private WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT() {
            super(53, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT);
        }

        public final int hashCode() {
            return -230250938;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_DISH_FIRST_COMPACT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_FREEBIE;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_FREEBIE extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_FREEBIE INSTANCE = new WIDGET_TYPE_GEN_AI_FREEBIE();

        private WIDGET_TYPE_GEN_AI_FREEBIE() {
            super(57, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_FREEBIE);
        }

        public final int hashCode() {
            return 1063739259;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_FREEBIE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH INSTANCE = new WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH();

        private WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH() {
            super(54, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH);
        }

        public final int hashCode() {
            return -367724596;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_FULL_WIDTH_DISH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD INSTANCE = new WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD();

        private WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD() {
            super(48, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD);
        }

        public final int hashCode() {
            return 81675301;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_HORIZONTAL_RX_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH INSTANCE = new WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH();

        private WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH() {
            super(55, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH);
        }

        public final int hashCode() {
            return -1855923179;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_IMMERSIVE_DISH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_MENU_FILTERS;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_MENU_FILTERS extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_MENU_FILTERS INSTANCE = new WIDGET_TYPE_GEN_AI_MENU_FILTERS();

        private WIDGET_TYPE_GEN_AI_MENU_FILTERS() {
            super(59, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_MENU_FILTERS);
        }

        public final int hashCode() {
            return -380408302;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_MENU_FILTERS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP INSTANCE = new WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP();

        private WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP() {
            super(52, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP);
        }

        public final int hashCode() {
            return -1447270386;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_MENU_REORDER_REVAMP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_RIG_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_RIG_CARD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_RIG_CARD INSTANCE = new WIDGET_TYPE_GEN_AI_RIG_CARD();

        private WIDGET_TYPE_GEN_AI_RIG_CARD() {
            super(49, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_RIG_CARD);
        }

        public final int hashCode() {
            return -1261239914;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_RIG_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD INSTANCE = new WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD();

        private WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD() {
            super(47, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD);
        }

        public final int hashCode() {
            return -282056637;
        }

        public final String toString() {
            return "WIDGET_TYPE_GEN_AI_SMALL_RESTAURANT_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO INSTANCE = new WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO();

        private WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO);
        }

        public final int hashCode() {
            return 2025329943;
        }

        public final String toString() {
            return "WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD INSTANCE = new WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD();

        private WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD);
        }

        public final int hashCode() {
            return -867852274;
        }

        public final String toString() {
            return "WIDGET_TYPE_IMAGE_RESTAURANT_WITH_DO_AND_FOOD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD INSTANCE = new WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD();

        private WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD);
        }

        public final int hashCode() {
            return 721952234;
        }

        public final String toString() {
            return "WIDGET_TYPE_IMAGE_RESTAURANT_WITH_FOOD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_INVALID extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_INVALID INSTANCE = new WIDGET_TYPE_INVALID();

        private WIDGET_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1634359750;
        }

        public final String toString() {
            return "WIDGET_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_MENU_REORDER_REVAMP;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_MENU_REORDER_REVAMP extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_MENU_REORDER_REVAMP INSTANCE = new WIDGET_TYPE_MENU_REORDER_REVAMP();

        private WIDGET_TYPE_MENU_REORDER_REVAMP() {
            super(33, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_MENU_REORDER_REVAMP);
        }

        public final int hashCode() {
            return -306952588;
        }

        public final String toString() {
            return "WIDGET_TYPE_MENU_REORDER_REVAMP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_NEW_RX_DISCOVERY;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_NEW_RX_DISCOVERY extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_NEW_RX_DISCOVERY INSTANCE = new WIDGET_TYPE_NEW_RX_DISCOVERY();

        private WIDGET_TYPE_NEW_RX_DISCOVERY() {
            super(17, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_NEW_RX_DISCOVERY);
        }

        public final int hashCode() {
            return 1837123623;
        }

        public final String toString() {
            return "WIDGET_TYPE_NEW_RX_DISCOVERY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_POPULAR_BRANDS;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_POPULAR_BRANDS extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_POPULAR_BRANDS INSTANCE = new WIDGET_TYPE_POPULAR_BRANDS();

        private WIDGET_TYPE_POPULAR_BRANDS() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_POPULAR_BRANDS);
        }

        public final int hashCode() {
            return 1715400515;
        }

        public final String toString() {
            return "WIDGET_TYPE_POPULAR_BRANDS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_POPULAR_BRANDS_TOING;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_POPULAR_BRANDS_TOING extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_POPULAR_BRANDS_TOING INSTANCE = new WIDGET_TYPE_POPULAR_BRANDS_TOING();

        private WIDGET_TYPE_POPULAR_BRANDS_TOING() {
            super(30, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_POPULAR_BRANDS_TOING);
        }

        public final int hashCode() {
            return -1338880149;
        }

        public final String toString() {
            return "WIDGET_TYPE_POPULAR_BRANDS_TOING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION INSTANCE = new WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION();

        private WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION() {
            super(25, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION);
        }

        public final int hashCode() {
            return -216415710;
        }

        public final String toString() {
            return "WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_QUICKS_ITEM_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_QUICKS_ITEM_COLLECTION extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_QUICKS_ITEM_COLLECTION INSTANCE = new WIDGET_TYPE_QUICKS_ITEM_COLLECTION();

        private WIDGET_TYPE_QUICKS_ITEM_COLLECTION() {
            super(18, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_QUICKS_ITEM_COLLECTION);
        }

        public final int hashCode() {
            return 1733009762;
        }

        public final String toString() {
            return "WIDGET_TYPE_QUICKS_ITEM_COLLECTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_RYL;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_RYL extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_RYL INSTANCE = new WIDGET_TYPE_RYL();

        private WIDGET_TYPE_RYL() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_RYL);
        }

        public final int hashCode() {
            return 1036085844;
        }

        public final String toString() {
            return "WIDGET_TYPE_RYL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION INSTANCE = new WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION();

        private WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION() {
            super(20, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION);
        }

        public final int hashCode() {
            return 1239686528;
        }

        public final String toString() {
            return "WIDGET_TYPE_SEARCH_REORDER_ITEM_COLLECTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SRW;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_SRW extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_SRW INSTANCE = new WIDGET_TYPE_SRW();

        private WIDGET_TYPE_SRW() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_SRW);
        }

        public final int hashCode() {
            return 1036086599;
        }

        public final String toString() {
            return "WIDGET_TYPE_SRW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SWIGGY_ONE_BRANDS;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_SWIGGY_ONE_BRANDS extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_SWIGGY_ONE_BRANDS INSTANCE = new WIDGET_TYPE_SWIGGY_ONE_BRANDS();

        private WIDGET_TYPE_SWIGGY_ONE_BRANDS() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_SWIGGY_ONE_BRANDS);
        }

        public final int hashCode() {
            return -866901697;
        }

        public final String toString() {
            return "WIDGET_TYPE_SWIGGY_ONE_BRANDS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_SWIGGY_ONE_SHREDDED;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_SWIGGY_ONE_SHREDDED extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_SWIGGY_ONE_SHREDDED INSTANCE = new WIDGET_TYPE_SWIGGY_ONE_SHREDDED();

        private WIDGET_TYPE_SWIGGY_ONE_SHREDDED() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_SWIGGY_ONE_SHREDDED);
        }

        public final int hashCode() {
            return -112601318;
        }

        public final String toString() {
            return "WIDGET_TYPE_SWIGGY_ONE_SHREDDED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_TRENDING;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_TRENDING extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_TRENDING INSTANCE = new WIDGET_TYPE_TRENDING();

        private WIDGET_TYPE_TRENDING() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_TRENDING);
        }

        public final int hashCode() {
            return -103291114;
        }

        public final String toString() {
            return "WIDGET_TYPE_TRENDING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/WidgetType$WIDGET_TYPE_VIRTUAL_COMBOS;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_VIRTUAL_COMBOS extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_VIRTUAL_COMBOS INSTANCE = new WIDGET_TYPE_VIRTUAL_COMBOS();

        private WIDGET_TYPE_VIRTUAL_COMBOS() {
            super(27, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_VIRTUAL_COMBOS);
        }

        public final int hashCode() {
            return -1111760470;
        }

        public final String toString() {
            return "WIDGET_TYPE_VIRTUAL_COMBOS";
        }
    }

    private WidgetType(int i2) {
        this.f27134a = i2;
    }

    @NotNull
    public static final WidgetType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27118a() {
        return this.f27134a;
    }

    public /* synthetic */ WidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
