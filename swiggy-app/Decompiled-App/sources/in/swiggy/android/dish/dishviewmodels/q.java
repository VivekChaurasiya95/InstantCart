package in.swiggy.android.dish.dishviewmodels;

import android.text.Spanned;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class q {
    public final ObservableBoolean A;
    public final ObservableField B;
    public final ObservableBoolean C;
    public boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43651a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f43652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppType f43654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1 f43655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f43656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Spanned f43657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f43658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f43659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f43660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f43661l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f43662m;
    public final Lazy n;
    public final Lazy o;
    public final String p;
    public final String q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final String u;
    public final boolean v;
    public final ObservableField w;
    public final ObservableInt x;
    public final String y;
    public final ObservableField z;

    public q(MenuItem menuItem, in.swiggy.android.mvvm.services.k kVar, String str, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, AppType appType, in.swiggy.dls.componentkit.srp.d dVar, l1 l1Var, int i2) {
        int i3;
        String subTitle;
        String string;
        l1Var = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : l1Var;
        menuItem.getClass();
        kVar.getClass();
        str.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        this.f43651a = menuItem;
        this.b = kVar;
        this.f43652c = iFeatureFlags;
        boolean z = false;
        z = false;
        this.f43653d = false;
        this.f43654e = appType;
        this.f43655f = l1Var;
        String str2 = menuItem.mName;
        str2.getClass();
        this.f43656g = str2;
        String str3 = "";
        Spanned spannedQ = kotlin.jvm.internal.m.Q("");
        this.f43657h = spannedQ;
        this.f43658i = spannedQ != null ? spannedQ.toString() : null;
        this.f43659j = "";
        this.f43660k = "";
        this.f43661l = Intrinsics.e(appType != null ? Boolean.valueOf(com.bumptech.glide.d.h0(appType)) : null, Boolean.TRUE);
        final int i4 = z ? 1 : 0;
        this.f43662m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.o
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                q qVar = this.b;
                switch (i5) {
                    case 0:
                        AppType appType2 = qVar.f43654e;
                        return (appType2 != null ? in.swiggy.android.dish.utils.a.f43847a[appType2.ordinal()] : -1) == 1 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    case 1:
                        AppType appType3 = qVar.f43654e;
                        return (appType3 != null ? in.swiggy.android.dish.utils.a.f43847a[appType3.ordinal()] : -1) == 1 ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                    default:
                        in.swiggy.android.mvvm.services.k kVar2 = qVar.b;
                        AppType appType4 = qVar.f43654e;
                        return Integer.valueOf(kVar2.n((appType4 != null ? in.swiggy.android.dish.utils.a.f43847a[appType4.ordinal()] : -1) == 1 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp));
                }
            }
        });
        final int i5 = 1;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.o
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                q qVar = this.b;
                switch (i6) {
                    case 0:
                        AppType appType2 = qVar.f43654e;
                        return (appType2 != null ? in.swiggy.android.dish.utils.a.f43847a[appType2.ordinal()] : -1) == 1 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    case 1:
                        AppType appType3 = qVar.f43654e;
                        return (appType3 != null ? in.swiggy.android.dish.utils.a.f43847a[appType3.ordinal()] : -1) == 1 ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                    default:
                        in.swiggy.android.mvvm.services.k kVar2 = qVar.b;
                        AppType appType4 = qVar.f43654e;
                        return Integer.valueOf(kVar2.n((appType4 != null ? in.swiggy.android.dish.utils.a.f43847a[appType4.ordinal()] : -1) == 1 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp));
                }
            }
        });
        final int i6 = 2;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.o
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                q qVar = this.b;
                switch (i7) {
                    case 0:
                        AppType appType2 = qVar.f43654e;
                        return (appType2 != null ? in.swiggy.android.dish.utils.a.f43847a[appType2.ordinal()] : -1) == 1 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    case 1:
                        AppType appType3 = qVar.f43654e;
                        return (appType3 != null ? in.swiggy.android.dish.utils.a.f43847a[appType3.ordinal()] : -1) == 1 ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                    default:
                        in.swiggy.android.mvvm.services.k kVar2 = qVar.b;
                        AppType appType4 = qVar.f43654e;
                        return Integer.valueOf(kVar2.n((appType4 != null ? in.swiggy.android.dish.utils.a.f43847a[appType4.ordinal()] : -1) == 1 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp));
                }
            }
        });
        this.p = "";
        this.q = "";
        this.r = true;
        this.u = "";
        this.v = str.equals("layout_size_small");
        this.w = new ObservableField();
        this.x = new ObservableInt();
        menuItem.r().getClass();
        this.y = menuItem.mDescription;
        ObservableField observableField = new ObservableField();
        this.z = observableField;
        this.A = new ObservableBoolean(false);
        this.B = new ObservableField();
        this.C = new ObservableBoolean(true);
        this.D = true;
        b(dVar);
        if (menuItem.u()) {
            this.f43660k = menuItem.h();
            this.p = kVar.d(in.swiggy.android.dish.j.menu_original_price_content_description, menuItem.h());
            this.f43657h = com.payu.otpparser.d.d0(iFeatureFlags) ? kotlin.jvm.internal.m.Q(menuItem.g()) : kotlin.jvm.internal.m.Q(menuItem.f());
            this.f43659j = kVar.d(in.swiggy.android.dish.j.menu_discounted_price_content_description, menuItem.f());
        } else {
            this.f43657h = com.payu.otpparser.d.d0(iFeatureFlags) ? kotlin.jvm.internal.m.Q(menuItem.i()) : kotlin.jvm.internal.m.Q(menuItem.h());
            this.f43659j = kVar.d(in.swiggy.android.dish.j.menu_price_content_description, menuItem.h());
        }
        Spanned spanned = this.f43657h;
        this.f43658i = (spanned == null || (string = spanned.toString()) == null) ? "" : string;
        if (menuItem.v() && (i3 = menuItem.itemLevelDiscount) != 1 && i3 != 3) {
            List<ItemLevelOfferTags> list = menuItem.itemLevelOfferTag;
            list.getClass();
            ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list);
            String title = (itemLevelOfferTags == null || (title = itemLevelOfferTags.getTitle()) == null) ? "" : title;
            List<ItemLevelOfferTags> list2 = menuItem.itemLevelOfferTag;
            list2.getClass();
            ItemLevelOfferTags itemLevelOfferTags2 = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list2);
            if (itemLevelOfferTags2 != null && (subTitle = itemLevelOfferTags2.getSubTitle()) != null) {
                str3 = subTitle;
            }
            if (!StringsKt.T(title) || !StringsKt.T(str3)) {
                this.q = StringsKt.u0(title + " " + str3).toString();
            }
        }
        Regex regex = new Regex("[0-9]+pc");
        String str4 = menuItem.mName;
        str4.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str4.toLowerCase(locale);
        lowerCase.getClass();
        if (StringsKt.K(lowerCase, " pc", true) || regex.a(lowerCase)) {
            String str5 = menuItem.mName;
            str5.getClass();
            this.u = kotlin.text.x.v(str5, "pc", "piece");
        }
        a();
        boolean z2 = this.f43660k.length() > 0 && observableField.b == null;
        this.s = z2;
        this.r = !z2;
        if (!z2 && this.f43660k.length() > 0) {
            z = true;
        }
        this.t = z;
    }

    public final void a() {
        MenuItem menuItem = this.f43651a;
        MenuItemOfferCategory menuItemOfferCategory = menuItem.offerCategory;
        int i2 = menuItemOfferCategory == null ? -1 : p.f43640a[menuItemOfferCategory.ordinal()];
        ObservableBoolean observableBoolean = this.C;
        ObservableField observableField = this.B;
        if (i2 != 1) {
            observableField.f(null);
            observableBoolean.f(true);
            return;
        }
        if (!menuItem.u()) {
            observableField.f(null);
            observableBoolean.f(true);
            return;
        }
        String strF = menuItem.f();
        String str = menuItem.offerHeader;
        str.getClass();
        String str2 = menuItem.offerSubHeader;
        str2.getClass();
        observableField.f(new DealRushOfferDataModel("", strF, str, this.A.b, str2));
        observableBoolean.f(false);
    }

    public final void b(in.swiggy.dls.componentkit.srp.d dVar) {
        this.z.f(dVar != null ? new r0(dVar, this.b, this.f43655f) : null);
        this.A.f(dVar != null ? dVar.f82105h : false);
        a();
    }
}
