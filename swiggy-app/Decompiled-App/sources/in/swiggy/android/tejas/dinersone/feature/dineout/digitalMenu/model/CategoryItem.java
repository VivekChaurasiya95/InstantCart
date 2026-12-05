package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00000\u000fJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00000\u000fHÆ\u0003Jg\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\u000fHÆ\u0001J\u0013\u0010.\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b \u0010\"R\u0011\u0010#\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b#\u0010\"¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryItem;", "", "id", "", "parentId", FirebaseAnalytics.Param.LEVEL, "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryLevel;", "name", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/NameInfo;", "imageUrl", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "subCategories", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryLevel;Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/NameInfo;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getParentId", "getLevel", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryLevel;", "getName", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/NameInfo;", "getImageUrl", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getSubCategories", "()Ljava/util/List;", "isL2", "", "()Z", "isL3", "selectableCategories", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CategoryItem {
    private final AnalyticsData analytics;
    private final CTA cta;

    @NotNull
    private final String id;
    private final String imageUrl;

    @NotNull
    private final CategoryLevel level;

    @NotNull
    private final NameInfo name;
    private final String parentId;

    @NotNull
    private final List<CategoryItem> subCategories;

    public CategoryItem(String str, String str2, CategoryLevel categoryLevel, NameInfo nameInfo, String str3, CTA cta, AnalyticsData analyticsData, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? CategoryLevel.L2 : categoryLevel, nameInfo, str3, cta, analyticsData, (i2 & 128) != 0 ? EmptyList.f87280a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoryItem copy$default(CategoryItem categoryItem, String str, String str2, CategoryLevel categoryLevel, NameInfo nameInfo, String str3, CTA cta, AnalyticsData analyticsData, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = categoryItem.id;
        }
        if ((i2 & 2) != 0) {
            str2 = categoryItem.parentId;
        }
        if ((i2 & 4) != 0) {
            categoryLevel = categoryItem.level;
        }
        if ((i2 & 8) != 0) {
            nameInfo = categoryItem.name;
        }
        if ((i2 & 16) != 0) {
            str3 = categoryItem.imageUrl;
        }
        if ((i2 & 32) != 0) {
            cta = categoryItem.cta;
        }
        if ((i2 & 64) != 0) {
            analyticsData = categoryItem.analytics;
        }
        if ((i2 & 128) != 0) {
            list = categoryItem.subCategories;
        }
        AnalyticsData analyticsData2 = analyticsData;
        List list2 = list;
        String str4 = str3;
        CTA cta2 = cta;
        return categoryItem.copy(str, str2, categoryLevel, nameInfo, str4, cta2, analyticsData2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CategoryLevel getLevel() {
        return this.level;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NameInfo getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<CategoryItem> component8() {
        return this.subCategories;
    }

    @NotNull
    public final CategoryItem copy(@NotNull String id, String parentId, @NotNull CategoryLevel level, @NotNull NameInfo name, String imageUrl, CTA cta, AnalyticsData analytics, @NotNull List<CategoryItem> subCategories) {
        id.getClass();
        level.getClass();
        name.getClass();
        subCategories.getClass();
        return new CategoryItem(id, parentId, level, name, imageUrl, cta, analytics, subCategories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryItem)) {
            return false;
        }
        CategoryItem categoryItem = (CategoryItem) other;
        return Intrinsics.e(this.id, categoryItem.id) && Intrinsics.e(this.parentId, categoryItem.parentId) && this.level == categoryItem.level && Intrinsics.e(this.name, categoryItem.name) && Intrinsics.e(this.imageUrl, categoryItem.imageUrl) && Intrinsics.e(this.cta, categoryItem.cta) && Intrinsics.e(this.analytics, categoryItem.analytics) && Intrinsics.e(this.subCategories, categoryItem.subCategories);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final CategoryLevel getLevel() {
        return this.level;
    }

    @NotNull
    public final NameInfo getName() {
        return this.name;
    }

    public final String getParentId() {
        return this.parentId;
    }

    @NotNull
    public final List<CategoryItem> getSubCategories() {
        return this.subCategories;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.parentId;
        int iHashCode2 = (this.name.hashCode() + ((this.level.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return this.subCategories.hashCode() + ((iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final boolean isL2() {
        return this.level == CategoryLevel.L2;
    }

    public final boolean isL3() {
        return this.level == CategoryLevel.L3;
    }

    @NotNull
    public final List<CategoryItem> selectableCategories() {
        return !this.subCategories.isEmpty() ? this.subCategories : z.c(this);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.parentId;
        CategoryLevel categoryLevel = this.level;
        NameInfo nameInfo = this.name;
        String str3 = this.imageUrl;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analytics;
        List<CategoryItem> list = this.subCategories;
        StringBuilder sbW = w.w("CategoryItem(id=", str, ", parentId=", str2, ", level=");
        sbW.append(categoryLevel);
        sbW.append(", name=");
        sbW.append(nameInfo);
        sbW.append(", imageUrl=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", subCategories=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }

    public CategoryItem(@NotNull String str, String str2, @NotNull CategoryLevel categoryLevel, @NotNull NameInfo nameInfo, String str3, CTA cta, AnalyticsData analyticsData, @NotNull List<CategoryItem> list) {
        str.getClass();
        categoryLevel.getClass();
        nameInfo.getClass();
        list.getClass();
        this.id = str;
        this.parentId = str2;
        this.level = categoryLevel;
        this.name = nameInfo;
        this.imageUrl = str3;
        this.cta = cta;
        this.analytics = analyticsData;
        this.subCategories = list;
    }
}
