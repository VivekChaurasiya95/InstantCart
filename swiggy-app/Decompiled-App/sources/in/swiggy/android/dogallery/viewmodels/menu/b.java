package in.swiggy.android.dogallery.viewmodels.menu;

import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCardData f47167a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f47168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f47169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f47170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f47172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f47173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f47174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f47175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f47176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f47177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f47178m;
    public final o n;
    public final l o;
    public final boolean p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8, types: [in.swiggy.android.dogallery.viewmodels.menu.a] */
    public b(MediaCardData mediaCardData, h hVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, ContainerStyleV2 containerStyleV2, String str, Function1 function1, String str2, boolean z) {
        WidgetMargin margin;
        Padding padding;
        FavouriteItemStyle dimension;
        FavouriteItemStyle dimension2;
        hVar.getClass();
        cVar.getClass();
        this.f47167a = mediaCardData;
        this.b = hVar;
        this.f47168c = kVar;
        this.f47169d = cVar;
        this.f47170e = function1;
        this.f47171f = str2;
        this.f47172g = z;
        final int i2 = 1;
        this.f47173h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        ((MenuImagesViewModel$mediaCards$2$1$1) bVar.f47170e).invoke(bVar.f47167a);
                        return Unit.f87273a;
                    case 1:
                        return bVar.f47168c.f(bVar.f47172g ? f.dls_ck_imagecard_placeholder_medium_dark : f.dls_ck_imagecard_placeholder_medium_light);
                    default:
                        k kVar2 = bVar.f47168c;
                        int iN = kVar2.n(g.dimen_156dp);
                        int iN2 = kVar2.n(g.dimen_198dp);
                        h hVar2 = bVar.b;
                        String str3 = bVar.f47171f;
                        if (str3 == null) {
                            str3 = "";
                        }
                        return hVar2.b(iN2, iN, str3);
                }
            }
        });
        final int i3 = 2;
        this.f47174i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        ((MenuImagesViewModel$mediaCards$2$1$1) bVar.f47170e).invoke(bVar.f47167a);
                        return Unit.f87273a;
                    case 1:
                        return bVar.f47168c.f(bVar.f47172g ? f.dls_ck_imagecard_placeholder_medium_dark : f.dls_ck_imagecard_placeholder_medium_light);
                    default:
                        k kVar2 = bVar.f47168c;
                        int iN = kVar2.n(g.dimen_156dp);
                        int iN2 = kVar2.n(g.dimen_198dp);
                        h hVar2 = bVar.b;
                        String str3 = bVar.f47171f;
                        if (str3 == null) {
                            str3 = "";
                        }
                        return hVar2.b(iN2, iN, str3);
                }
            }
        });
        final Object[] objArr = 0 == true ? 1 : 0;
        this.f47175j = new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = objArr;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        ((MenuImagesViewModel$mediaCards$2$1$1) bVar.f47170e).invoke(bVar.f47167a);
                        return Unit.f87273a;
                    case 1:
                        return bVar.f47168c.f(bVar.f47172g ? f.dls_ck_imagecard_placeholder_medium_dark : f.dls_ck_imagecard_placeholder_medium_light);
                    default:
                        k kVar2 = bVar.f47168c;
                        int iN = kVar2.n(g.dimen_156dp);
                        int iN2 = kVar2.n(g.dimen_198dp);
                        h hVar2 = bVar.b;
                        String str3 = bVar.f47171f;
                        if (str3 == null) {
                            str3 = "";
                        }
                        return hVar2.b(iN2, iN, str3);
                }
            }
        };
        this.f47176k = Intrinsics.e(str, "menu") ? in.swiggy.android.dogallery.d.dineout_menu_shadow_page_background : in.swiggy.android.dogallery.d.dineout_menu_shadow_page_bg_20dp_corner;
        in.swiggy.android.listingkit.utils.c cVar2 = new in.swiggy.android.listingkit.utils.c(cVar, (containerStyleV2 == null || (dimension2 = containerStyleV2.getDimension()) == null) ? null : dimension2.getWidth(), (containerStyleV2 == null || (dimension = containerStyleV2.getDimension()) == null) ? null : dimension.getHeight(), (containerStyleV2 == null || (padding = containerStyleV2.getPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        this.f47177l = cVar2.d() != -1 ? cVar2.d() : kVar.n(g.dimen_156dp);
        this.f47178m = cVar2.c() != -1 ? cVar2.c() : kVar.n(g.dimen_198dp);
        m mVar = new m();
        CornerRadius cornerRadius = containerStyleV2 != null ? containerStyleV2.getCornerRadius() : null;
        if (cornerRadius == null) {
            mVar.c(kVar.n(g.dimen_6dp));
        } else {
            mVar.d(a(cornerRadius.getBottomLeft()));
            mVar.f(a(cornerRadius.getBottomRight()));
            mVar.h(a(cornerRadius.getTopLeft()));
            mVar.j(a(cornerRadius.getTopRight()), 0);
        }
        this.n = mVar.a();
        this.o = (containerStyleV2 == null || (margin = containerStyleV2.getMargin()) == null) ? new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a(12.0f), a(10.0f)) : new l(a(margin.getStart()), a(margin.getTop()), a(margin.getEnd()), a(margin.getBottom()));
        this.p = str != null ? str.equals("events_artist") : false;
    }

    public final float a(float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) this.f47169d).f31949a);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
