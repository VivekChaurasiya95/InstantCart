package in.swiggy.android.menucommons.viewmodel;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.dls.componentkit.menuitem.z;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f56159a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f56161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f56162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f56164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f56165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f56166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.menuitem.rating.e f56167j;

    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    public b(MenuItem menuItem, k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar) {
        boolean z;
        menuItem.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        this.f56159a = iFeatureFlags;
        String str = menuItem.rating;
        float fR = str != null ? j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.b = fR;
        String str2 = menuItem.rating;
        str2.getClass();
        this.f56160c = str2;
        String str3 = menuItem.ratingCountV2;
        str3 = str3 == null ? "" : str3;
        this.f56162e = "";
        String value = iFeatureFlags.getValue("item_ratings");
        if (j.O(value == null ? "true" : value, j.O("true", false))) {
            String str4 = menuItem.rating;
            str4.getClass();
            if (str4.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.f56161d = z;
        if (str3.length() > 0) {
            this.f56162e = kVar.d(d0.dish_rating_cont_with_bracket_separator, str3);
        }
        h hVar = (h) bVar;
        String strB = hVar.b("item_dish_rating", "unfilled");
        boolean z2 = strB.equals("filled") || strB.equals("unfilled");
        this.f56163f = z2;
        boolean zEquals = hVar.b("item_dish_rating", "unfilled").equals("filled");
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem, kVar, d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
        this.f56167j = eVarA;
        this.f56165h = z2 && z && eVarA == null;
        this.f56166i = eVarA != null;
        this.f56164g = new z(fR, this.f56162e, z2, zEquals, null, null, 0, null, null, null, 0, 4080);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
