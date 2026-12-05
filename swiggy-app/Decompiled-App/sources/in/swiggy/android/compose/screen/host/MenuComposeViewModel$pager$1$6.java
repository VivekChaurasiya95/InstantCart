package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$pager$1$6", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$pager$1$6 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f34379a;
    public final /* synthetic */ Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xb f34380c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$pager$1$6(in.swiggy.android.tejas.f fVar, Set set, xb xbVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34379a = fVar;
        this.b = set;
        this.f34380c = xbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$pager$1$6(this.f34379a, this.b, this.f34380c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$pager$1$6) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        ImageViewState imageViewState;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.tejas.f fVar = this.f34379a;
        fVar.getClass();
        Collection collectionA = this.b;
        if (collectionA == null || (fVar instanceof in.swiggy.android.tejas.g)) {
            return fVar;
        }
        ImageViewState imageViewState2 = null;
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
        in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        xb xbVarH = this.f34380c;
        if (xbVarH == null) {
            xbVarH = w9.h(fVar);
        }
        Collection collection = collectionA;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (kotlin.text.x.q((String) it.next(), MenuItem.EGG, true)) {
                    SetBuilder setBuilder = new SetBuilder();
                    setBuilder.addAll(collectionA);
                    setBuilder.add(MenuItem.VEG);
                    collectionA = kotlin.collections.x0.a(setBuilder);
                    break;
                }
            }
        }
        Set set = xbVarH.b;
        List list = xbVarH.f35904a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (w9.d((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj2, set)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj3).getFilterType().isAlwaysEligible()) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String filterId = ((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it2.next()).getFilterId();
            if (filterId != null) {
                arrayList3.add(filterId);
            }
        }
        Set setI0 = CollectionsKt.I0(arrayList3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj4 : collectionA) {
            String str = (String) obj4;
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    if (w9.g((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it3.next(), str)) {
                        linkedHashSet.add(obj4);
                        break;
                    }
                }
            }
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj5 : linkedHashSet) {
            String str2 = (String) obj5;
            Set set2 = setI0;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it4 = set2.iterator();
                do {
                    if (it4.hasNext()) {
                    }
                } while (!kotlin.text.x.q((String) it4.next(), str2, true));
            }
            linkedHashSet2.add(obj5);
        }
        Iterator it5 = arrayList.iterator();
        do {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
        } while (!((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next).getFilterType().isImageViewEnlarged());
        in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next;
        if (cVar != null) {
            if (linkedHashSet.isEmpty()) {
                imageViewState = ImageViewState.IMAGE_VIEW_COLLAPSED;
                break;
            }
            Iterator it6 = linkedHashSet.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    imageViewState = ImageViewState.IMAGE_VIEW_COLLAPSED;
                    break;
                }
                if (kotlin.text.x.q((String) it6.next(), cVar.getFilterId(), true)) {
                    imageViewState = ImageViewState.IMAGE_VIEW_ENLARGED;
                    break;
                }
            }
            imageViewState2 = imageViewState;
        }
        List listI = lVar.i();
        ArrayList arrayList4 = new ArrayList();
        Iterator it7 = listI.iterator();
        while (it7.hasNext()) {
            ListingCardEntity listingCardEntityL = w9.l((ListingCardEntity) it7.next(), linkedHashSet, linkedHashSet2, set, imageViewState2);
            if (listingCardEntityL != null) {
                arrayList4.add(listingCardEntityL);
            }
        }
        return in.swiggy.android.tejas.h.a(hVar, new in.swiggy.android.tejas.feature.listing.l(arrayList4, lVar.g(), lVar.f(), lVar.c(), lVar.h(), lVar.j(), lVar.e(), lVar.l(), lVar.d(), lVar.k(), lVar.b(), lVar.a()));
    }
}
