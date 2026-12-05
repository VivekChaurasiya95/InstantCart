package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\t\u00104\u001a\u00020\u0013HÆ\u0003J\u009e\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\rHÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006<"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/Tab;", "", "type", "", EntityTileTextContainer.TITLE, "search", "Lin/swiggy/android/tejas/commons/feature/referral/model/Search;", "cta", "clickedCta", "link", "contactData", "expandData", "pageSize", "", "subtitle", "referralList", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralListModel;", "banner", "Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/Search;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;)V", "getType", "()Ljava/lang/String;", "getTitle", "getSearch", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Search;", "getCta", "getClickedCta", "getLink", "getContactData", "()Ljava/lang/Object;", "getExpandData", "getPageSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubtitle", "getReferralList", "()Ljava/util/List;", "getBanner", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/Search;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;)Lin/swiggy/android/tejas/commons/feature/referral/model/Tab;", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Tab {

    @SerializedName("banner")
    @NotNull
    private final Banner banner;

    @SerializedName("clicked_cta")
    private final String clickedCta;

    @SerializedName("contacts_data")
    private final Object contactData;

    @SerializedName("cta")
    private final String cta;

    @SerializedName("expand_cta")
    private final String expandData;

    @SerializedName("link")
    private final String link;

    @SerializedName("page_size")
    private final Integer pageSize;

    @SerializedName("referrals_list")
    private final List<ReferralListModel> referralList;

    @SerializedName("search")
    private final Search search;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public /* synthetic */ Tab(String str, String str2, Search search, String str3, String str4, String str5, Object obj, String str6, Integer num, String str7, List list, Banner banner, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : search, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : obj, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : num, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : list, banner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Tab copy$default(Tab tab, String str, String str2, Search search, String str3, String str4, String str5, Object obj, String str6, Integer num, String str7, List list, Banner banner, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = tab.type;
        }
        if ((i2 & 2) != 0) {
            str2 = tab.title;
        }
        if ((i2 & 4) != 0) {
            search = tab.search;
        }
        if ((i2 & 8) != 0) {
            str3 = tab.cta;
        }
        if ((i2 & 16) != 0) {
            str4 = tab.clickedCta;
        }
        if ((i2 & 32) != 0) {
            str5 = tab.link;
        }
        if ((i2 & 64) != 0) {
            obj = tab.contactData;
        }
        if ((i2 & 128) != 0) {
            str6 = tab.expandData;
        }
        if ((i2 & 256) != 0) {
            num = tab.pageSize;
        }
        if ((i2 & 512) != 0) {
            str7 = tab.subtitle;
        }
        if ((i2 & 1024) != 0) {
            list = tab.referralList;
        }
        if ((i2 & Barcode.FORMAT_PDF417) != 0) {
            banner = tab.banner;
        }
        List list2 = list;
        Banner banner2 = banner;
        Integer num2 = num;
        String str8 = str7;
        Object obj3 = obj;
        String str9 = str6;
        String str10 = str4;
        String str11 = str5;
        return tab.copy(str, str2, search, str3, str10, str11, obj3, str9, num2, str8, list2, banner2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<ReferralListModel> component11() {
        return this.referralList;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Search getSearch() {
        return this.search;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClickedCta() {
        return this.clickedCta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Object getContactData() {
        return this.contactData;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExpandData() {
        return this.expandData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final Tab copy(@NotNull String type, @NotNull String title, Search search, String cta, String clickedCta, String link, Object contactData, String expandData, Integer pageSize, String subtitle, List<ReferralListModel> referralList, @NotNull Banner banner) {
        type.getClass();
        title.getClass();
        banner.getClass();
        return new Tab(type, title, search, cta, clickedCta, link, contactData, expandData, pageSize, subtitle, referralList, banner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) other;
        return Intrinsics.e(this.type, tab.type) && Intrinsics.e(this.title, tab.title) && Intrinsics.e(this.search, tab.search) && Intrinsics.e(this.cta, tab.cta) && Intrinsics.e(this.clickedCta, tab.clickedCta) && Intrinsics.e(this.link, tab.link) && Intrinsics.e(this.contactData, tab.contactData) && Intrinsics.e(this.expandData, tab.expandData) && Intrinsics.e(this.pageSize, tab.pageSize) && Intrinsics.e(this.subtitle, tab.subtitle) && Intrinsics.e(this.referralList, tab.referralList) && Intrinsics.e(this.banner, tab.banner);
    }

    @NotNull
    public final Banner getBanner() {
        return this.banner;
    }

    public final String getClickedCta() {
        return this.clickedCta;
    }

    public final Object getContactData() {
        return this.contactData;
    }

    public final String getCta() {
        return this.cta;
    }

    public final String getExpandData() {
        return this.expandData;
    }

    public final String getLink() {
        return this.link;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final List<ReferralListModel> getReferralList() {
        return this.referralList;
    }

    public final Search getSearch() {
        return this.search;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iB = w.b(this.type.hashCode() * 31, 31, this.title);
        Search search = this.search;
        int iHashCode = (iB + (search == null ? 0 : search.hashCode())) * 31;
        String str = this.cta;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clickedCta;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj = this.contactData;
        int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str4 = this.expandData;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.pageSize;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.subtitle;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<ReferralListModel> list = this.referralList;
        return this.banner.hashCode() + ((iHashCode8 + (list != null ? list.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.title;
        Search search = this.search;
        String str3 = this.cta;
        String str4 = this.clickedCta;
        String str5 = this.link;
        Object obj = this.contactData;
        String str6 = this.expandData;
        Integer num = this.pageSize;
        String str7 = this.subtitle;
        List<ReferralListModel> list = this.referralList;
        Banner banner = this.banner;
        StringBuilder sbW = w.w("Tab(type=", str, ", title=", str2, ", search=");
        sbW.append(search);
        sbW.append(", cta=");
        sbW.append(str3);
        sbW.append(", clickedCta=");
        a.z(sbW, str4, ", link=", str5, ", contactData=");
        sbW.append(obj);
        sbW.append(", expandData=");
        sbW.append(str6);
        sbW.append(", pageSize=");
        a1.y(num, ", subtitle=", str7, ", referralList=", sbW);
        sbW.append(list);
        sbW.append(", banner=");
        sbW.append(banner);
        sbW.append(")");
        return sbW.toString();
    }

    public Tab(@NotNull String str, @NotNull String str2, Search search, String str3, String str4, String str5, Object obj, String str6, Integer num, String str7, List<ReferralListModel> list, @NotNull Banner banner) {
        str.getClass();
        str2.getClass();
        banner.getClass();
        this.type = str;
        this.title = str2;
        this.search = search;
        this.cta = str3;
        this.clickedCta = str4;
        this.link = str5;
        this.contactData = obj;
        this.expandData = str6;
        this.pageSize = num;
        this.subtitle = str7;
        this.referralList = list;
        this.banner = banner;
    }
}
