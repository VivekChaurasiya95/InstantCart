package in.swiggy.android.tejas.commons.feature.reels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final AnalyticsData analytics;

    @NotNull
    private final String contentId;

    @NotNull
    private final CTA cta;

    @NotNull
    private final String deliveryTime;

    @NotNull
    private final String id;
    private final boolean isFavourite;

    @NotNull
    private final String logoID;
    private final MenuItem menuItem;

    @NotNull
    private final List<a> offers;

    @NotNull
    private final String rating;
    private final Restaurant restaurant;

    @NotNull
    private final String shareUrl;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String subtitle2;

    @NotNull
    private final String thumbnail;

    @NotNull
    private final String title;
    private final Integer videoSource;

    @NotNull
    private final String videoUrl;

    public d(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CTA cta, String str9, boolean z, AnalyticsData analyticsData, ArrayList arrayList, String str10, MenuItem menuItem, Restaurant restaurant, String str11, Integer num) {
        androidx.compose.ui.unit.a.D(str, str4, str10, str11);
        this.thumbnail = str;
        this.logoID = str2;
        this.videoUrl = str3;
        this.id = str4;
        this.shareUrl = str5;
        this.subtitle = str6;
        this.subtitle2 = str7;
        this.rating = str8;
        this.cta = cta;
        this.title = str9;
        this.isFavourite = z;
        this.analytics = analyticsData;
        this.offers = arrayList;
        this.deliveryTime = str10;
        this.menuItem = menuItem;
        this.restaurant = restaurant;
        this.contentId = str11;
        this.videoSource = num;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final String b() {
        return this.contentId;
    }

    public final CTA c() {
        return this.cta;
    }

    public final String d() {
        return this.deliveryTime;
    }

    public final String e() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.thumbnail, dVar.thumbnail) && Intrinsics.e(this.logoID, dVar.logoID) && Intrinsics.e(this.videoUrl, dVar.videoUrl) && Intrinsics.e(this.id, dVar.id) && Intrinsics.e(this.shareUrl, dVar.shareUrl) && Intrinsics.e(this.subtitle, dVar.subtitle) && Intrinsics.e(this.subtitle2, dVar.subtitle2) && Intrinsics.e(this.rating, dVar.rating) && Intrinsics.e(this.cta, dVar.cta) && Intrinsics.e(this.title, dVar.title) && this.isFavourite == dVar.isFavourite && Intrinsics.e(this.analytics, dVar.analytics) && Intrinsics.e(this.offers, dVar.offers) && Intrinsics.e(this.deliveryTime, dVar.deliveryTime) && Intrinsics.e(this.menuItem, dVar.menuItem) && Intrinsics.e(this.restaurant, dVar.restaurant) && Intrinsics.e(this.contentId, dVar.contentId) && Intrinsics.e(this.videoSource, dVar.videoSource);
    }

    public final String f() {
        return this.logoID;
    }

    public final MenuItem g() {
        return this.menuItem;
    }

    public final List h() {
        return this.offers;
    }

    public final int hashCode() {
        int iC = w.c(w.b((this.cta.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.thumbnail.hashCode() * 31, 31, this.logoID), 31, this.videoUrl), 31, this.id), 31, this.shareUrl), 31, this.subtitle), 31, this.subtitle2), 31, this.rating)) * 31, 31, this.title), 31, this.isFavourite);
        AnalyticsData analyticsData = this.analytics;
        int iB = w.b(l.d((iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.offers), 31, this.deliveryTime);
        MenuItem menuItem = this.menuItem;
        int iHashCode = (iB + (menuItem == null ? 0 : menuItem.hashCode())) * 31;
        Restaurant restaurant = this.restaurant;
        int iB2 = w.b((iHashCode + (restaurant == null ? 0 : restaurant.hashCode())) * 31, 31, this.contentId);
        Integer num = this.videoSource;
        return iB2 + (num != null ? num.hashCode() : 0);
    }

    public final String i() {
        return this.rating;
    }

    public final Restaurant j() {
        return this.restaurant;
    }

    public final String k() {
        return this.shareUrl;
    }

    public final String l() {
        return this.subtitle;
    }

    public final String m() {
        return this.subtitle2;
    }

    public final String n() {
        return this.thumbnail;
    }

    public final String o() {
        return this.title;
    }

    public final Integer p() {
        return this.videoSource;
    }

    public final String q() {
        return this.videoUrl;
    }

    public final boolean r() {
        return this.isFavourite;
    }

    public final String toString() {
        String str = this.thumbnail;
        String str2 = this.logoID;
        String str3 = this.videoUrl;
        String str4 = this.id;
        String str5 = this.shareUrl;
        String str6 = this.subtitle;
        String str7 = this.subtitle2;
        String str8 = this.rating;
        CTA cta = this.cta;
        String str9 = this.title;
        boolean z = this.isFavourite;
        AnalyticsData analyticsData = this.analytics;
        List<a> list = this.offers;
        String str10 = this.deliveryTime;
        MenuItem menuItem = this.menuItem;
        Restaurant restaurant = this.restaurant;
        String str11 = this.contentId;
        Integer num = this.videoSource;
        StringBuilder sbW = w.w("SwiggyByte(thumbnail=", str, ", logoID=", str2, ", videoUrl=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", id=", str4, ", shareUrl=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", subtitle=", str6, ", subtitle2=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", rating=", str8, ", cta=");
        sbW.append(cta);
        sbW.append(", title=");
        sbW.append(str9);
        sbW.append(", isFavourite=");
        sbW.append(z);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", offers=");
        androidx.activity.a.B(sbW, list, ", deliveryTime=", str10, ", menuItem=");
        sbW.append(menuItem);
        sbW.append(", restaurant=");
        sbW.append(restaurant);
        sbW.append(", contentId=");
        sbW.append(str11);
        sbW.append(", videoSource=");
        sbW.append(num);
        sbW.append(")");
        return sbW.toString();
    }
}
