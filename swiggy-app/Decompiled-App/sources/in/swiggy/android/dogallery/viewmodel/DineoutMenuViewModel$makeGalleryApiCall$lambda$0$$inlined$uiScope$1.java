package in.swiggy.android.dogallery.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.feature.dineout.gallery.model.GalleryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dogallery.viewmodel.DineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1", f = "DineoutMenuViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47140a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f47141c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, f fVar, d dVar2) {
        super(2, dVar);
        this.b = fVar;
        this.f47141c = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1 dineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1 = new DineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f47141c);
        dineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1.f47140a = obj;
        return dineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.b;
        boolean z = fVar instanceof h;
        d dVar = this.f47141c;
        if (z) {
            dVar.s.f(Boolean.FALSE);
            h hVar = (h) fVar;
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            if (lVar.i().isEmpty()) {
                Integer numB = hVar.b();
                LinkedHashMap linkedHashMapI = p0.i(new Pair("screen_name", "DO-Menu"), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, dVar.t));
                linkedHashMapI.put("httpStatusCode", String.valueOf(numB));
                linkedHashMapI.put("dataCount", String.valueOf(lVar.i().size()));
                dagger.a aVar = dVar.q;
                if (aVar == null) {
                    Intrinsics.l("newrelicUtils");
                    throw null;
                }
                ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("dineout_menu_page_load_error", linkedHashMapI);
            } else {
                int i2 = 0;
                int i3 = 0;
                for (Object obj2 : lVar.i()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        a0.p();
                        throw null;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                    if (listingCardEntity instanceof GalleryEntity) {
                        for (MediaCardData mediaCardData : ((GalleryEntity) listingCardEntity).getData().getMediaFiles()) {
                            ArrayList arrayList = dVar.f47159g;
                            if (arrayList != null) {
                                arrayList.addAll(mediaCardData.getMediaFiles());
                            }
                        }
                    }
                    i3 = i4;
                }
                String str = dVar.u;
                ArrayList arrayList2 = dVar.f47159g;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        if (Intrinsics.e(((Media) it.next()).getUrl(), str)) {
                            break;
                        }
                        i2++;
                    }
                }
                dVar.f47160h = i2;
                dVar.v.postValue(Boolean.TRUE);
            }
        } else if (fVar instanceof g) {
            n.w(ViewModelKt.getViewModelScope(dVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DineoutMenuViewModel$handleFailureResponse$$inlined$uiScope$1(null, (g) fVar, dVar), 2);
        }
        return Unit.f87273a;
    }
}
