package in.swiggy.android.imshoppinglist.shoppingListV2.factories;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.composer.feature.voiceSearch.ui.f;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import in.swiggy.android.viewmodelfactoryutils.e;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f53073a;
    public final dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f53074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f53075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f53076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f53077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f53078g;

    public c(dagger.b bVar, dagger.b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        this.f53073a = bVar;
        this.b = bVar2;
        final int i2 = 0;
        this.f53077f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.factories.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        dagger.a aVar = cVar.f53074c;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        return i.c((i) obj, 0, false, null, false, 31);
                    default:
                        dagger.a aVar2 = cVar.f53075d;
                        if (aVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar2.get();
                        obj2.getClass();
                        j jVar = (j) obj2;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        dagger.a aVar3 = cVar.f53076e;
                        if (aVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        Integer numValueOf = Integer.valueOf(((k) aVar3.get()).n(g.dimen_64dp));
                        dagger.a aVar4 = cVar.f53076e;
                        if (aVar4 != null) {
                            return j.a(jVar, businessLine, numValueOf, Integer.valueOf(((k) aVar4.get()).n(g.dimen_64dp)), false, false, 992);
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.f53078g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.factories.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar = cVar.f53074c;
                        if (aVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        return i.c((i) obj, 0, false, null, false, 31);
                    default:
                        dagger.a aVar2 = cVar.f53075d;
                        if (aVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar2.get();
                        obj2.getClass();
                        j jVar = (j) obj2;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        dagger.a aVar3 = cVar.f53076e;
                        if (aVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        Integer numValueOf = Integer.valueOf(((k) aVar3.get()).n(g.dimen_64dp));
                        dagger.a aVar4 = cVar.f53076e;
                        if (aVar4 != null) {
                            return j.a(jVar, businessLine, numValueOf, Integer.valueOf(((k) aVar4.get()).n(g.dimen_64dp)), false, false, 992);
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x0.b(q.a(ItemWidgetEntity.class));
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        if (listingCardEntity instanceof ItemWidgetEntity) {
            ItemWidgetEntity itemWidgetEntity = (ItemWidgetEntity) listingCardEntity;
            int i3 = b.f53072a[itemWidgetEntity.getViewType().ordinal()];
            Lazy lazy = this.f53077f;
            Lazy lazy2 = this.f53078g;
            if (i3 == 1) {
                in.swiggy.android.mxn.instamart.shoppingList.search.a aVar = new in.swiggy.android.mxn.instamart.shoppingList.search.a(i2, itemWidgetEntity.getData(), (h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a(), new f(22, function0));
                this.f53073a.injectMembers(aVar);
                return aVar;
            }
            if (i3 == 2) {
                in.swiggy.android.mxn.instamart.shoppingList.listing.f fVar = new in.swiggy.android.mxn.instamart.shoppingList.listing.f(i2, itemWidgetEntity.getData(), (h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a(), new f(23, function0));
                this.b.injectMembers(fVar);
                return fVar;
            }
            if (i3 != 3 && i3 != 4 && i3 != 5) {
                p.j();
            }
        }
        return null;
    }
}
