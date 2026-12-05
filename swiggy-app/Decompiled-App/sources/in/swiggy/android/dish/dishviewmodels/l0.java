package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageSize;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f43612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dish.impl.a f43613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MenuComboEntity f43614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f43615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f43616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f43617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MenuComboItem f43618k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f43619l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f43620m;
    public final ObservableField n;
    public final ObservableInt o;
    public final ObservableInt p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final float s;
    public final float t;
    public final Lazy u;
    public final Lazy v;

    public l0(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.dish.impl.a aVar, MenuComboEntity menuComboEntity, boolean z) {
        MenuItem menuItem;
        ImageSize imageSize;
        MenuItem menuItem2;
        ImageSize imageSize2;
        menuComboEntity.getClass();
        this.f43611d = cVar;
        this.f43612e = kVar;
        this.f43613f = aVar;
        this.f43614g = menuComboEntity;
        this.f43615h = z;
        MenuComboItem data = menuComboEntity.getData();
        this.f43618k = data;
        this.f43619l = new ObservableField("");
        this.f43620m = new ObservableField("");
        this.n = new ObservableField("");
        this.o = new ObservableInt();
        this.p = new ObservableInt();
        this.q = new ObservableInt();
        this.r = new ObservableInt();
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(data.getItems());
        float height = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = (listingMenuItem == null || (menuItem2 = listingMenuItem.getMenuItem()) == null || (imageSize2 = menuItem2.dishImageSize) == null) ? 0.0f : imageSize2.getWidth();
        ListingMenuItem listingMenuItem2 = (ListingMenuItem) CollectionsKt.firstOrNull(data.getItems());
        if (listingMenuItem2 != null && (menuItem = listingMenuItem2.getMenuItem()) != null && (imageSize = menuItem.dishImageSize) != null) {
            height = imageSize.getHeight();
        }
        this.t = height;
        final int i2 = 0;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.k0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i3 = i2;
                l0 l0Var = this.b;
                switch (i3) {
                    case 0:
                        iN = l0Var.f43612e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        break;
                    default:
                        iN = l0Var.f43612e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        break;
                }
                return Integer.valueOf(iN);
            }
        });
        final int i3 = 1;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.k0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i4 = i3;
                l0 l0Var = this.b;
                switch (i4) {
                    case 0:
                        iN = l0Var.f43612e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        break;
                    default:
                        iN = l0Var.f43612e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        break;
                }
                return Integer.valueOf(iN);
            }
        });
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
