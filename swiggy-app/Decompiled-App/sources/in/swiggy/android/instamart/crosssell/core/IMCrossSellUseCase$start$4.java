package in.swiggy.android.instamart.crosssell.core;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart.discovery.landing.compose.screen.f1;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.widget.compose.kit.g0;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.im.cross.sell.compose.factory.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$4", f = "IMCrossSellUseCase.kt", l = {93}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMCrossSellUseCase$start$4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53486a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f53487c;

    /* JADX INFO: renamed from: in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$4$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$4$1", f = "IMCrossSellUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/instamart/crosssell/core/d;", "decision", "", "<anonymous>", "(Lin/swiggy/android/instamart/crosssell/core/d;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f53488a;
        public final /* synthetic */ g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(g gVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f53488a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:125:0x0289  */
        /* JADX WARN: Code duplicated, block: B:128:0x0290  */
        /* JADX WARN: Code duplicated, block: B:130:0x0296  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            h0 h0VarE;
            Object next;
            List items;
            List arrayList;
            h0 h0Var;
            ListingCardEntity listingCardEntity;
            e eVar;
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar;
            d dVar = (d) this.f53488a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            boolean z = dVar instanceof c;
            g gVar = this.b;
            if (z) {
                c cVar2 = (c) dVar;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3 = cVar2.f53496e;
                in.swiggy.android.widget.im.cross.sell.compose.factory.g gVar2 = gVar.f53514f;
                boolean z2 = cVar2.f53495d;
                m mVar = gVar.f53515g;
                mVar.getClass();
                in.swiggy.android.tejas.feature.listing.l lVar = cVar2.f53493a;
                a aVar = cVar2.b;
                Iterator it = lVar.i().iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        h0VarE = null;
                        break;
                    }
                    int i3 = i2 + 1;
                    ListingCardEntity listingCardEntity2 = (ListingCardEntity) it.next();
                    h hVar = new h(i3, 0, mVar.f73503c, false, o0.b(new Pair(q.a(CrossSellItemsEntity.class), "VARIANT_INSTAMART_COLLECTION")), (HashMap) mVar.f73505e.invoke(), mVar.f73504d, "im_cross_sell_transient", null, null, BusinessLine.Instamart, null, null, false, false, null, null, null, mVar.f73506f, mVar.f73507g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10484490);
                    if (listingCardEntity2 instanceof CrossSellItemsEntity) {
                        h0VarE = mVar.f73502a.e((CrossSellItemsEntity) listingCardEntity2, hVar, new in.swiggy.android.widget.im.cross.sell.compose.factory.h(aVar.f53490c, aVar.f53491d, z2, cVar3));
                        if (h0VarE != null) {
                            break;
                        }
                        i2 = i3;
                    } else {
                        if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e) {
                            in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar2 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.e) listingCardEntity2;
                            eVar2.a().r();
                            h0VarE = in.swiggy.android.widget.stacked.widget.compose.factory.e.e(mVar.b, eVar2, hVar, null, null, new in.swiggy.android.widget.stacked.widget.compose.kit.b(aVar.f53490c, aVar.f53491d), 8);
                            if (h0VarE != null) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i2 = i3;
                    }
                }
                if (h0VarE == null) {
                    if (cVar3 != null) {
                        cVar3.a();
                    }
                    e eVar3 = gVar.f53519k;
                    if (eVar3 != null) {
                        eVar3.f53504i = null;
                        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar4 = eVar3.f53505j;
                        if (cVar4 != null) {
                            cVar4.a();
                        }
                        eVar3.f53505j = null;
                    }
                } else {
                    g0 g0Var = h0VarE.v;
                    String str = aVar.f53489a;
                    gVar2.getClass();
                    str.getClass();
                    List list = gVar2.b;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        g0Var.invoke();
                        g0Var.invoke();
                        if (cVar3 != null) {
                            cVar3.a();
                        }
                        eVar = gVar.f53519k;
                        if (eVar != null) {
                            eVar.f53504i = null;
                            cVar = eVar.f53505j;
                            if (cVar != null) {
                                cVar.a();
                            }
                            eVar.f53505j = null;
                        }
                    } else {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.e(((h0) it2.next()).f69891d, str)) {
                                h0 h0VarO = in.swiggy.android.widget.grid.meals.view.di.a.O(h0VarE, "im_cross_sell_transient", true);
                                in.swiggy.android.widget.im.cross.sell.compose.factory.f fVar = gVar2.f73487a;
                                if (fVar != null) {
                                    h0 h0Var2 = fVar.b;
                                    if (h0Var2 == h0VarO) {
                                        h0Var2 = null;
                                    }
                                    if (h0Var2 != null) {
                                        h0Var2.v.invoke();
                                    }
                                }
                                gVar2.f73487a = new in.swiggy.android.widget.im.cross.sell.compose.factory.f(h0VarO, str);
                                gVar2.f73491f.a(Unit.f87273a);
                                if (!z2) {
                                    gVar2.f73489d.a(new f(!(h0VarO.f69889a.getValue() instanceof in.swiggy.android.widget.im.cross.sell.compose.kit.d) ? 300L : 0L));
                                }
                                in.swiggy.android.widget.im.cross.sell.compose.factory.f fVar2 = gVar2.f73487a;
                                h0 h0Var3 = fVar2 != null ? fVar2.b : null;
                                if (h0Var3 != null) {
                                    h0VarE = h0Var3;
                                }
                                f1 f1Var = mVar.f73507g;
                                if (f1Var == null) {
                                    f1Var = null;
                                }
                                if (f1Var != null) {
                                    Iterator it3 = lVar.i().iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it3.next();
                                        listingCardEntity = (ListingCardEntity) next;
                                        if (listingCardEntity instanceof CrossSellItemsEntity) {
                                            break;
                                        }
                                    } while (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e));
                                    ListingCardEntity listingCardEntity3 = (ListingCardEntity) next;
                                    if (listingCardEntity3 != null) {
                                        if (listingCardEntity3 instanceof CrossSellItemsEntity) {
                                            items = ((CrossSellItemsEntity) listingCardEntity3).getData().getItems();
                                            if (items == null) {
                                                items = EmptyList.f87280a;
                                            }
                                        } else if (listingCardEntity3 instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e) {
                                            List listK = ((in.swiggy.android.tejas.feature.home.model.stackedwidget.e) listingCardEntity3).a().k();
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator it4 = listK.iterator();
                                            while (it4.hasNext()) {
                                                GridWidgetItem gridWidgetItemC = ((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) it4.next()).c();
                                                if (gridWidgetItemC instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a) {
                                                    arrayList = ((in.swiggy.android.tejas.commons.instamart.grid.models.a) gridWidgetItemC).getItems();
                                                } else if (gridWidgetItemC instanceof in.swiggy.android.tejas.im.dynamicItemCard.a) {
                                                    List items2 = ((in.swiggy.android.tejas.im.dynamicItemCard.a) gridWidgetItemC).getItems();
                                                    ArrayList arrayList3 = new ArrayList();
                                                    for (Object obj2 : items2) {
                                                        if (obj2 instanceof in.swiggy.android.tejas.im.dynamicItemCard.b) {
                                                            arrayList3.add(obj2);
                                                        }
                                                    }
                                                    arrayList = new ArrayList();
                                                    Iterator it5 = arrayList3.iterator();
                                                    while (it5.hasNext()) {
                                                        f0.u(((in.swiggy.android.tejas.im.dynamicItemCard.b) it5.next()).a().getItems(), arrayList);
                                                    }
                                                } else {
                                                    arrayList = EmptyList.f87280a;
                                                }
                                                f0.u(arrayList, arrayList2);
                                            }
                                            items = arrayList2;
                                        } else {
                                            items = EmptyList.f87280a;
                                        }
                                        if (!items.isEmpty()) {
                                            Object value = h0VarE.f69889a.getValue();
                                            in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar2 = value instanceof in.swiggy.android.widget.im.cross.sell.compose.kit.d ? (in.swiggy.android.widget.im.cross.sell.compose.kit.d) value : null;
                                            if (dVar2 == null || (h0Var = dVar2.f73526e) == null) {
                                                h0Var = h0VarE;
                                            }
                                            f1Var.h(h0VarE, items);
                                            Iterator it6 = items.iterator();
                                            while (it6.hasNext()) {
                                                f1Var.f53688c.put((IMProductWithAnalytics) it6.next(), h0Var);
                                            }
                                        }
                                    }
                                }
                                gVar.o = "im_cross_sell_transient";
                                gVar.p = cVar3;
                                if (z2 && cVar3 != null) {
                                    cVar3.e(new in.swiggy.android.feature.home.b(28, cVar3, gVar));
                                }
                            }
                        }
                        g0Var.invoke();
                        g0Var.invoke();
                        if (cVar3 != null) {
                            cVar3.a();
                        }
                        eVar = gVar.f53519k;
                        if (eVar != null) {
                            eVar.f53504i = null;
                            cVar = eVar.f53505j;
                            if (cVar != null) {
                                cVar.a();
                            }
                            eVar.f53505j = null;
                        }
                    }
                }
            } else {
                if (!Intrinsics.e(dVar, b.f53492a)) {
                    p.j();
                    return null;
                }
                gVar.a();
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellUseCase$start$4(e eVar, g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f53487c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMCrossSellUseCase$start$4(this.b, this.f53487c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMCrossSellUseCase$start$4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53486a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.f53503h;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f53487c, null);
            this.f53486a = 1;
            if (i.h(d0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
