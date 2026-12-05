package in.swiggy.android.dish.pdp.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dish.dishviewmodels.n;
import in.swiggy.android.dish.dishviewmodels.q;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ListingMenuItem f43749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f43751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f43752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f43753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFeatureFlags f43754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f43755j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f43756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.srp.d f43757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AppType f43758m;
    public final boolean n;
    public n o;
    public q p;
    public in.swiggy.android.menucommons.viewmodel.b q;
    public final ObservableField r;
    public final String s;
    public final ObservableInt t;
    public final ObservableField u;
    public final boolean v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    public c(ListingMenuItem listingMenuItem, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, i iVar, j jVar, in.swiggy.dls.componentkit.srp.d dVar, AppType appType, boolean z) {
        sharedPreferences.getClass();
        bVar.getClass();
        iVar.getClass();
        jVar.getClass();
        appType.getClass();
        this.f43749d = listingMenuItem;
        this.f43750e = cVar;
        this.f43751f = kVar;
        this.f43752g = sharedPreferences;
        this.f43753h = bVar;
        this.f43754i = iFeatureFlags;
        this.f43755j = iVar;
        this.f43756k = jVar;
        this.f43757l = dVar;
        this.f43758m = appType;
        this.n = z;
        this.r = new ObservableField();
        this.s = listingMenuItem.getMenuItem().mDescription;
        this.t = new ObservableInt();
        this.u = new ObservableField("");
        final int i2 = 1;
        this.v = !listingMenuItem.getMenuItem().mIsMealItem;
        final int i3 = 0;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.pdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        ListingMenuItem listingMenuItem2 = cVar2.f43749d;
                        String strA = listingMenuItem2.getMenuItem().a();
                        return (strA == null || strA.length() == 0) ? "" : cVar2.f43751f.d(in.swiggy.android.dish.j.allergen_info, listingMenuItem2.getMenuItem().a());
                    case 1:
                        SharedPreferences sharedPreferences2 = cVar2.f43752g;
                        sharedPreferences2.getClass();
                        return Boolean.valueOf(!com.facebook.appevents.j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar2.f43750e).b.d();
                        if (980 <= iD && iD < 1001) {
                            iD = 1000;
                        }
                        int i5 = iD;
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar2.f43750e, (int) (((double) i5) / 1.519d), i5, cVar2.f43749d.getMenuItem().mImagePath, null, 56);
                }
            }
        });
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.pdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        ListingMenuItem listingMenuItem2 = cVar2.f43749d;
                        String strA = listingMenuItem2.getMenuItem().a();
                        return (strA == null || strA.length() == 0) ? "" : cVar2.f43751f.d(in.swiggy.android.dish.j.allergen_info, listingMenuItem2.getMenuItem().a());
                    case 1:
                        SharedPreferences sharedPreferences2 = cVar2.f43752g;
                        sharedPreferences2.getClass();
                        return Boolean.valueOf(!com.facebook.appevents.j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar2.f43750e).b.d();
                        if (980 <= iD && iD < 1001) {
                            iD = 1000;
                        }
                        int i5 = iD;
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar2.f43750e, (int) (((double) i5) / 1.519d), i5, cVar2.f43749d.getMenuItem().mImagePath, null, 56);
                }
            }
        });
        final int i4 = 2;
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.pdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                c cVar2 = this.b;
                switch (i5) {
                    case 0:
                        ListingMenuItem listingMenuItem2 = cVar2.f43749d;
                        String strA = listingMenuItem2.getMenuItem().a();
                        return (strA == null || strA.length() == 0) ? "" : cVar2.f43751f.d(in.swiggy.android.dish.j.allergen_info, listingMenuItem2.getMenuItem().a());
                    case 1:
                        SharedPreferences sharedPreferences2 = cVar2.f43752g;
                        sharedPreferences2.getClass();
                        return Boolean.valueOf(!com.facebook.appevents.j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar2.f43750e).b.d();
                        if (980 <= iD && iD < 1001) {
                            iD = 1000;
                        }
                        int i6 = iD;
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar2.f43750e, (int) (((double) i6) / 1.519d), i6, cVar2.f43749d.getMenuItem().mImagePath, null, 56);
                }
            }
        });
    }

    public final q R3() {
        q qVar = this.p;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.l("dishNamePriceViewModel");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z;
        boolean z2;
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) this.f43750e).b.d();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f43750e;
        cVar.getClass();
        if (com.facebook.appevents.c.f15950a) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z2 = false;
            } else {
                in.swiggy.android.commons.utils.j jVar = bVar.b;
                z2 = l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            Integer numV = b0.V(iD);
            int iN = this.f43751f.n(in.swiggy.android.dls.h.spacing_medium) * 2;
            if (numV != null) {
                int iIntValue = numV.intValue() - iN;
                Integer numValueOf = Integer.valueOf(iIntValue);
                if (iIntValue <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iD = numValueOf.intValue();
                }
            }
        }
        this.t.f((int) (((double) iD) / 1.5d));
        this.o = new n(this.f43749d.getRestaurant(), this.f43749d.getMenuItem(), this.f43750e, this.f43751f, "layout_size_large", false, false, null, null, 960);
        this.p = new q(this.f43749d.getMenuItem(), this.f43751f, "layout_size_large", this.f43753h, this.f43754i, this.f43755j, this.f43756k, this.f43758m, this.f43757l, null, 2560);
        this.q = new in.swiggy.android.menucommons.viewmodel.b(this.f43749d.getMenuItem(), this.f43751f, this.f43754i, this.f43753h);
        if (this.n) {
            R3().r = false;
            R3().t = false;
            R3().s = false;
            R3().D = false;
        }
        ObservableField observableField = this.r;
        ListingMenuItem listingMenuItem = this.f43749d;
        listingMenuItem.getRestaurant();
        MenuItem menuItem = listingMenuItem.getMenuItem();
        List<MenuSpecialItemCategoryTags> list = listingMenuItem.getMenuItem().newSpecialCategoryTags;
        list.getClass();
        observableField.f(new in.swiggy.android.dish.dishviewmodels.l(menuItem, !list.isEmpty()));
    }
}
