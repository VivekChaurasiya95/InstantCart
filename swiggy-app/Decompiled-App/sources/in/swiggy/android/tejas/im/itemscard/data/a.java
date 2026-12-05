package in.swiggy.android.tejas.im.itemscard.data;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;
    private final String backgroundColor;
    private final String borderColor;
    private final float borderWidthDp;
    private final CTA cta;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;

    @NotNull
    private final List<ItemWidgetEntity> items;
    private final MediaConfig mediaData;

    @NotNull
    private final List<b> tabs;

    public a(ArrayList arrayList, CTA cta, String str, String str2, float f2, MediaConfig mediaConfig, AnalyticsData analyticsData, ArrayList arrayList2, ArrayList arrayList3, int i2) {
        List<ItemWidgetEntity> list = (i2 & 1) != 0 ? EmptyList.f87280a : arrayList;
        cta = (i2 & 2) != 0 ? null : cta;
        str = (i2 & 4) != 0 ? null : str;
        str2 = (i2 & 8) != 0 ? null : str2;
        f2 = (i2 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        mediaConfig = (i2 & 32) != 0 ? null : mediaConfig;
        analyticsData = (i2 & 64) != 0 ? null : analyticsData;
        List<b> list2 = (i2 & 128) != 0 ? EmptyList.f87280a : arrayList2;
        List<DynamicInfoV2> list3 = (i2 & 256) != 0 ? EmptyList.f87280a : arrayList3;
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.items = list;
        this.cta = cta;
        this.backgroundColor = str;
        this.borderColor = str2;
        this.borderWidthDp = f2;
        this.mediaData = mediaConfig;
        this.analyticsData = analyticsData;
        this.tabs = list2;
        this.dynamicInfoV2 = list3;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final String b() {
        return this.backgroundColor;
    }

    public final String c() {
        return this.borderColor;
    }

    public final float d() {
        return this.borderWidthDp;
    }

    public final CTA e() {
        return this.cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.backgroundColor, aVar.backgroundColor) && Intrinsics.e(this.borderColor, aVar.borderColor) && Float.compare(this.borderWidthDp, aVar.borderWidthDp) == 0 && Intrinsics.e(this.mediaData, aVar.mediaData) && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.tabs, aVar.tabs) && Intrinsics.e(this.dynamicInfoV2, aVar.dynamicInfoV2);
    }

    public final List f() {
        return this.dynamicInfoV2;
    }

    public final List g() {
        return this.items;
    }

    public final MediaConfig h() {
        return this.mediaData;
    }

    public final int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.borderColor;
        int iC = a1.c(this.borderWidthDp, (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        MediaConfig mediaConfig = this.mediaData;
        int iHashCode4 = (iC + (mediaConfig == null ? 0 : mediaConfig.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return this.dynamicInfoV2.hashCode() + l.d((iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31, 31, this.tabs);
    }

    public final List i() {
        return this.tabs;
    }

    public final String toString() {
        List<ItemWidgetEntity> list = this.items;
        CTA cta = this.cta;
        String str = this.backgroundColor;
        String str2 = this.borderColor;
        float f2 = this.borderWidthDp;
        MediaConfig mediaConfig = this.mediaData;
        AnalyticsData analyticsData = this.analyticsData;
        List<b> list2 = this.tabs;
        List<DynamicInfoV2> list3 = this.dynamicInfoV2;
        StringBuilder sb = new StringBuilder("ItemsCollectionCardData(items=");
        sb.append(list);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", backgroundColor=");
        androidx.compose.ui.unit.a.z(sb, str, ", borderColor=", str2, ", borderWidthDp=");
        sb.append(f2);
        sb.append(", mediaData=");
        sb.append(mediaConfig);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(", tabs=");
        sb.append(list2);
        sb.append(", dynamicInfoV2=");
        return a1.m(sb, list3, ")");
    }

    public a() {
        this(null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, 511);
    }
}
