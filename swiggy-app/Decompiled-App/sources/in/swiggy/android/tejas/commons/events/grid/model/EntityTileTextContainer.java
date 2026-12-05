package in.swiggy.android.tejas.commons.events.grid.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;", "", EntityTileTextContainer.EVENT_NAME, "Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;", EntityTileTextContainer.RX_NAME, EntityTileTextContainer.AREA, "price", "date", EntityTileTextContainer.DESCRIPTION1, EntityTileTextContainer.DESCRIPTION2, EntityTileTextContainer.TITLE, EntityTileTextContainer.DATE_OF_THE_MONTH, EntityTileTextContainer.MONTH, "<init>", "(Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;)V", "getEventName", "()Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;", "getRestaurantName", "getArea", "getPrice", "getDate", "getDescription1", "getDescription2", "getTitle", "getDateOfTheMonth", "getMonth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EntityTileTextContainer {

    @NotNull
    public static final String AREA = "area";

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String DATE_OF_THE_MONTH = "dateOfTheMonth";

    @NotNull
    public static final String DESCRIPTION1 = "description1";

    @NotNull
    public static final String DESCRIPTION2 = "description2";

    @NotNull
    public static final String EVENT_NAME = "eventName";

    @NotNull
    public static final String MONTH = "month";

    @NotNull
    public static final String PRICE = "price";

    @NotNull
    public static final String RX_NAME = "restaurantName";

    @NotNull
    public static final String TITLE = "title";
    private final TextContainerV2 area;
    private final TextContainerV2 date;
    private final TextContainerV2 dateOfTheMonth;
    private final TextContainerV2 description1;
    private final TextContainerV2 description2;
    private final TextContainerV2 eventName;
    private final TextContainerV2 month;
    private final TextContainerV2 price;
    private final TextContainerV2 restaurantName;
    private final TextContainerV2 title;

    public EntityTileTextContainer(TextContainerV2 textContainerV2, TextContainerV2 textContainerV3, TextContainerV2 textContainerV4, TextContainerV2 textContainerV5, TextContainerV2 textContainerV6, TextContainerV2 textContainerV7, TextContainerV2 textContainerV8, TextContainerV2 textContainerV9, TextContainerV2 textContainerV10, TextContainerV2 textContainerV11) {
        this.eventName = textContainerV2;
        this.restaurantName = textContainerV3;
        this.area = textContainerV4;
        this.price = textContainerV5;
        this.date = textContainerV6;
        this.description1 = textContainerV7;
        this.description2 = textContainerV8;
        this.title = textContainerV9;
        this.dateOfTheMonth = textContainerV10;
        this.month = textContainerV11;
    }

    public static /* synthetic */ EntityTileTextContainer copy$default(EntityTileTextContainer entityTileTextContainer, TextContainerV2 textContainerV2, TextContainerV2 textContainerV3, TextContainerV2 textContainerV4, TextContainerV2 textContainerV5, TextContainerV2 textContainerV6, TextContainerV2 textContainerV7, TextContainerV2 textContainerV8, TextContainerV2 textContainerV9, TextContainerV2 textContainerV10, TextContainerV2 textContainerV11, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textContainerV2 = entityTileTextContainer.eventName;
        }
        if ((i2 & 2) != 0) {
            textContainerV3 = entityTileTextContainer.restaurantName;
        }
        if ((i2 & 4) != 0) {
            textContainerV4 = entityTileTextContainer.area;
        }
        if ((i2 & 8) != 0) {
            textContainerV5 = entityTileTextContainer.price;
        }
        if ((i2 & 16) != 0) {
            textContainerV6 = entityTileTextContainer.date;
        }
        if ((i2 & 32) != 0) {
            textContainerV7 = entityTileTextContainer.description1;
        }
        if ((i2 & 64) != 0) {
            textContainerV8 = entityTileTextContainer.description2;
        }
        if ((i2 & 128) != 0) {
            textContainerV9 = entityTileTextContainer.title;
        }
        if ((i2 & 256) != 0) {
            textContainerV10 = entityTileTextContainer.dateOfTheMonth;
        }
        if ((i2 & 512) != 0) {
            textContainerV11 = entityTileTextContainer.month;
        }
        TextContainerV2 textContainerV12 = textContainerV10;
        TextContainerV2 textContainerV13 = textContainerV11;
        TextContainerV2 textContainerV14 = textContainerV8;
        TextContainerV2 textContainerV15 = textContainerV9;
        TextContainerV2 textContainerV16 = textContainerV6;
        TextContainerV2 textContainerV17 = textContainerV7;
        return entityTileTextContainer.copy(textContainerV2, textContainerV3, textContainerV4, textContainerV5, textContainerV16, textContainerV17, textContainerV14, textContainerV15, textContainerV12, textContainerV13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextContainerV2 getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextContainerV2 getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextContainerV2 getRestaurantName() {
        return this.restaurantName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextContainerV2 getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextContainerV2 getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextContainerV2 getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextContainerV2 getDescription1() {
        return this.description1;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextContainerV2 getDescription2() {
        return this.description2;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextContainerV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextContainerV2 getDateOfTheMonth() {
        return this.dateOfTheMonth;
    }

    @NotNull
    public final EntityTileTextContainer copy(TextContainerV2 eventName, TextContainerV2 restaurantName, TextContainerV2 area, TextContainerV2 price, TextContainerV2 date, TextContainerV2 description1, TextContainerV2 description2, TextContainerV2 title, TextContainerV2 dateOfTheMonth, TextContainerV2 month) {
        return new EntityTileTextContainer(eventName, restaurantName, area, price, date, description1, description2, title, dateOfTheMonth, month);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityTileTextContainer)) {
            return false;
        }
        EntityTileTextContainer entityTileTextContainer = (EntityTileTextContainer) other;
        return Intrinsics.e(this.eventName, entityTileTextContainer.eventName) && Intrinsics.e(this.restaurantName, entityTileTextContainer.restaurantName) && Intrinsics.e(this.area, entityTileTextContainer.area) && Intrinsics.e(this.price, entityTileTextContainer.price) && Intrinsics.e(this.date, entityTileTextContainer.date) && Intrinsics.e(this.description1, entityTileTextContainer.description1) && Intrinsics.e(this.description2, entityTileTextContainer.description2) && Intrinsics.e(this.title, entityTileTextContainer.title) && Intrinsics.e(this.dateOfTheMonth, entityTileTextContainer.dateOfTheMonth) && Intrinsics.e(this.month, entityTileTextContainer.month);
    }

    public final TextContainerV2 getArea() {
        return this.area;
    }

    public final TextContainerV2 getDate() {
        return this.date;
    }

    public final TextContainerV2 getDateOfTheMonth() {
        return this.dateOfTheMonth;
    }

    public final TextContainerV2 getDescription1() {
        return this.description1;
    }

    public final TextContainerV2 getDescription2() {
        return this.description2;
    }

    public final TextContainerV2 getEventName() {
        return this.eventName;
    }

    public final TextContainerV2 getMonth() {
        return this.month;
    }

    public final TextContainerV2 getPrice() {
        return this.price;
    }

    public final TextContainerV2 getRestaurantName() {
        return this.restaurantName;
    }

    public final TextContainerV2 getTitle() {
        return this.title;
    }

    public int hashCode() {
        TextContainerV2 textContainerV2 = this.eventName;
        int iHashCode = (textContainerV2 == null ? 0 : textContainerV2.hashCode()) * 31;
        TextContainerV2 textContainerV3 = this.restaurantName;
        int iHashCode2 = (iHashCode + (textContainerV3 == null ? 0 : textContainerV3.hashCode())) * 31;
        TextContainerV2 textContainerV4 = this.area;
        int iHashCode3 = (iHashCode2 + (textContainerV4 == null ? 0 : textContainerV4.hashCode())) * 31;
        TextContainerV2 textContainerV5 = this.price;
        int iHashCode4 = (iHashCode3 + (textContainerV5 == null ? 0 : textContainerV5.hashCode())) * 31;
        TextContainerV2 textContainerV6 = this.date;
        int iHashCode5 = (iHashCode4 + (textContainerV6 == null ? 0 : textContainerV6.hashCode())) * 31;
        TextContainerV2 textContainerV7 = this.description1;
        int iHashCode6 = (iHashCode5 + (textContainerV7 == null ? 0 : textContainerV7.hashCode())) * 31;
        TextContainerV2 textContainerV8 = this.description2;
        int iHashCode7 = (iHashCode6 + (textContainerV8 == null ? 0 : textContainerV8.hashCode())) * 31;
        TextContainerV2 textContainerV9 = this.title;
        int iHashCode8 = (iHashCode7 + (textContainerV9 == null ? 0 : textContainerV9.hashCode())) * 31;
        TextContainerV2 textContainerV10 = this.dateOfTheMonth;
        int iHashCode9 = (iHashCode8 + (textContainerV10 == null ? 0 : textContainerV10.hashCode())) * 31;
        TextContainerV2 textContainerV11 = this.month;
        return iHashCode9 + (textContainerV11 != null ? textContainerV11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EntityTileTextContainer(eventName=" + this.eventName + ", restaurantName=" + this.restaurantName + ", area=" + this.area + ", price=" + this.price + ", date=" + this.date + ", description1=" + this.description1 + ", description2=" + this.description2 + ", title=" + this.title + ", dateOfTheMonth=" + this.dateOfTheMonth + ", month=" + this.month + ")";
    }
}
