package in.swiggy.android.dodigitalmenu.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dodigitalmenu.viewmodel.h0;
import in.swiggy.android.dodigitalmenu.viewmodel.k0;
import in.swiggy.android.dodigitalmenu.viewmodel.m0;
import in.swiggy.android.dodigitalmenu.viewmodel.p0;
import in.swiggy.android.dodigitalmenu.viewmodel.z0;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.d;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.FABWidgetAlignment;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.FABWidgetModeV2;
import in.swiggy.android.viewmodelfactoryutils.e;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f45899a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f45900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.tooltip.b f45902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f45903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f45904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f45905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f45906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f45907j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f45908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f45909l;

    public c(in.swiggy.android.commons.utils.contextservice.c cVar, p pVar, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.dodigitalmenu.tooltip.b bVar, dagger.b bVar2, dagger.b bVar3) {
        cVar.getClass();
        pVar.getClass();
        aVar.getClass();
        str.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        this.f45899a = cVar;
        this.b = pVar;
        this.f45900c = aVar;
        this.f45901d = str;
        this.f45902e = bVar;
        this.f45903f = bVar2;
        this.f45904g = bVar3;
        this.f45907j = new ArrayList();
        this.f45908k = LazyKt.lazy(new a(this, 1));
        this.f45909l = LazyKt.lazy(new a(this, 2));
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(BottomBarEntity.class), q.a(in.swiggy.android.tejas.feature.scenefloatingwidget.model.b.class), q.a(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class), q.a(CategoryParentTypeMapperEntity.class), q.a(ParentCategoryWithTransitionEntity.class), q.a(DealAndOfferInfoEntity.class), q.a(TextBannerEntity.class)});
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        in.swiggy.android.mvvm.base.a h0Var;
        z0 z0Var;
        in.swiggy.android.mvvm.base.a k0Var;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        boolean z = listingCardEntity instanceof ParentCategoryWithTransitionEntity;
        Lazy lazy = this.f45909l;
        Lazy lazy2 = this.f45908k;
        if (z) {
            k0Var = new m0((ParentCategoryWithTransitionEntity) listingCardEntity, this.b, this.f45899a, (h) lazy2.getF87262a(), (g) lazy.getF87262a(), this.f45900c, this.f45901d);
        } else if (listingCardEntity instanceof BottomBarEntity) {
            ArrayList arrayList = this.f45907j;
            arrayList.add(listingCardEntity);
            k0Var = new in.swiggy.android.dodigitalmenu.viewmodel.c(arrayList, this.b, this.f45900c, this.f45901d, this.f45899a, this.f45902e);
        } else {
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.floatingprogressbutton.model.c)) {
                if (listingCardEntity instanceof DealAndOfferInfoEntity) {
                    d dVar = new d((DealAndOfferInfoEntity) listingCardEntity, this.f45901d, businessLine, (map != null ? (WidgetVariant) map.get(q.a(DealAndOfferInfoEntity.class)) : null) == WidgetVariant.VARIANT_DO_DIGITAL_MENU);
                    this.f45903f.injectMembers(dVar);
                    dVar.q = new a(this, 0);
                    return dVar;
                }
                if (listingCardEntity instanceof TextBannerEntity) {
                    in.swiggy.android.widget_item_textbanner.d dVar2 = new in.swiggy.android.widget_item_textbanner.d((TextBannerEntity) listingCardEntity, i2, this.f45901d, businessLine, true);
                    this.f45904g.injectMembers(dVar2);
                    return dVar2;
                }
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.scenefloatingwidget.model.b) {
                    in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.b) listingCardEntity;
                    if (bVar.a().a() == FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_LEFT) {
                        h0Var = new in.swiggy.android.dodigitalmenu.viewmodel.i(bVar, this.f45899a, this.f45900c, this.f45901d, (h) lazy2.getF87262a(), (g) lazy.getF87262a(), this.b);
                    } else {
                        FABWidgetModeV2 fABWidgetModeV2I = bVar.a().i();
                        int i3 = fABWidgetModeV2I == null ? -1 : b.f45898a[fABWidgetModeV2I.ordinal()];
                        if (i3 != 1) {
                            if (i3 == 2) {
                                z0Var = new z0(bVar, businessLine, this.f45899a, (h) lazy2.getF87262a(), (g) lazy.getF87262a(), this.b, this.f45900c);
                            } else if (i3 != 3) {
                                h0Var = null;
                            } else {
                                z0Var = new z0(bVar, businessLine, this.f45899a, (h) lazy2.getF87262a(), (g) lazy.getF87262a(), this.b, this.f45900c);
                            }
                            h0Var = z0Var;
                        } else {
                            h0Var = new h0(bVar, this.f45899a, this.f45901d, this.f45900c, new yf(26));
                        }
                    }
                    if (h0Var != null) {
                        return h0Var;
                    }
                } else if (listingCardEntity instanceof CategoryParentTypeMapperEntity) {
                    CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = (CategoryParentTypeMapperEntity) listingCardEntity;
                    j jVar = this.f45905h;
                    if (jVar == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    i iVar = this.f45906i;
                    if (iVar != null) {
                        return new p0(categoryParentTypeMapperEntity, this.f45901d, businessLine, this.f45899a, jVar, iVar, this.b, this.f45900c);
                    }
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                return null;
            }
            k0Var = new k0((in.swiggy.android.tejas.feature.floatingprogressbutton.model.c) listingCardEntity, this.f45899a, (h) lazy2.getF87262a(), (g) lazy.getF87262a(), this.b, this.f45900c);
        }
        return k0Var;
    }
}
