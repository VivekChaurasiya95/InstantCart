package in.swiggy.android.tejas.feature.menu.virtualcombos.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {
    private final boolean allItemInStock;
    private final int childCount;

    @NotNull
    private final List<ListingCardEntity<?>> comboItems;

    @NotNull
    private final b data;
    private final boolean outSidePanel;
    private RestaurantEntity restaurantEntity;
    private final SeparatorStyle separatorStyle;
    private boolean showTopBackGround;
    private final Integer visibleItemCount;

    @NotNull
    private final String widgetId;

    public a(b bVar, List list, boolean z, int i2, boolean z2, Integer num, SeparatorStyle separatorStyle, String str, RestaurantEntity restaurantEntity) {
        super(null, null, false, null, 15, null);
        this.data = bVar;
        this.comboItems = list;
        this.outSidePanel = z;
        this.childCount = i2;
        this.allItemInStock = z2;
        this.visibleItemCount = num;
        this.separatorStyle = separatorStyle;
        this.widgetId = str;
        this.restaurantEntity = restaurantEntity;
    }

    public static a a(a aVar, ArrayList arrayList, int i2) {
        b bVar = aVar.data;
        boolean z = aVar.outSidePanel;
        boolean z2 = aVar.allItemInStock;
        Integer num = aVar.visibleItemCount;
        SeparatorStyle separatorStyle = aVar.separatorStyle;
        String str = aVar.widgetId;
        RestaurantEntity restaurantEntity = aVar.restaurantEntity;
        aVar.getClass();
        bVar.getClass();
        str.getClass();
        return new a(bVar, arrayList, z, i2, z2, num, separatorStyle, str, restaurantEntity);
    }

    public final boolean b() {
        return this.allItemInStock;
    }

    public final int c() {
        return this.childCount;
    }

    public final List d() {
        return this.comboItems;
    }

    public final b e() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.data, aVar.data) && Intrinsics.e(this.comboItems, aVar.comboItems) && this.outSidePanel == aVar.outSidePanel && this.childCount == aVar.childCount && this.allItemInStock == aVar.allItemInStock && Intrinsics.e(this.visibleItemCount, aVar.visibleItemCount) && Intrinsics.e(this.separatorStyle, aVar.separatorStyle) && Intrinsics.e(this.widgetId, aVar.widgetId) && Intrinsics.e(this.restaurantEntity, aVar.restaurantEntity);
    }

    public final SeparatorStyle f() {
        return this.separatorStyle;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final int hashCode() {
        int iC = w.c(l.b(this.childCount, w.c(l.d(this.data.hashCode() * 31, 31, this.comboItems), 31, this.outSidePanel), 31), 31, this.allItemInStock);
        Integer num = this.visibleItemCount;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        SeparatorStyle separatorStyle = this.separatorStyle;
        int iB = w.b((iHashCode + (separatorStyle == null ? 0 : separatorStyle.hashCode())) * 31, 31, this.widgetId);
        RestaurantEntity restaurantEntity = this.restaurantEntity;
        return iB + (restaurantEntity != null ? restaurantEntity.hashCode() : 0);
    }

    public final String toString() {
        b bVar = this.data;
        List<ListingCardEntity<?>> list = this.comboItems;
        boolean z = this.outSidePanel;
        int i2 = this.childCount;
        boolean z2 = this.allItemInStock;
        Integer num = this.visibleItemCount;
        SeparatorStyle separatorStyle = this.separatorStyle;
        String str = this.widgetId;
        RestaurantEntity restaurantEntity = this.restaurantEntity;
        StringBuilder sb = new StringBuilder("MenuCombosHeaderEntity(data=");
        sb.append(bVar);
        sb.append(", comboItems=");
        sb.append(list);
        sb.append(", outSidePanel=");
        h.C(sb, z, ", childCount=", i2, ", allItemInStock=");
        sb.append(z2);
        sb.append(", visibleItemCount=");
        sb.append(num);
        sb.append(", separatorStyle=");
        sb.append(separatorStyle);
        sb.append(", widgetId=");
        sb.append(str);
        sb.append(", restaurantEntity=");
        sb.append(restaurantEntity);
        sb.append(")");
        return sb.toString();
    }
}
