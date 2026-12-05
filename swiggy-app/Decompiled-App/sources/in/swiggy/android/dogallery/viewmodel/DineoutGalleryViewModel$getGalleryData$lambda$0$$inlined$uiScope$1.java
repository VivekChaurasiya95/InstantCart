package in.swiggy.android.dogallery.viewmodel;

import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.error.m;
import in.swiggy.android.tejas.commons.feature.dineout.gallery.model.Gallery;
import in.swiggy.android.tejas.commons.feature.dineout.gallery.model.GalleryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.menu.model.MenuImagesEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dogallery.viewmodel.DineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1", f = "DineoutGalleryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47134a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f47135c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, c cVar, f fVar) {
        super(2, dVar);
        this.b = cVar;
        this.f47135c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1 dineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1 = new DineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f47135c);
        dineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1.f47134a = obj;
        return dineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        c cVar = this.b;
        cVar.q.f(false);
        f fVar = this.f47135c;
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            if (lVar.i().isEmpty()) {
                Integer numB = hVar.b();
                LinkedHashMap linkedHashMapS3 = cVar.S3();
                linkedHashMapS3.put("httpStatusCode", String.valueOf(numB));
                linkedHashMapS3.put("dataCount", String.valueOf(lVar.i().size()));
                cVar.U3(new m(), cVar.R3() == BusinessLine.Events ? "do_events_gallery_page_load_error" : "dineout_gallery_page_load_error", cVar.S3());
            } else {
                cVar.o.f(false);
                int i2 = 0;
                for (Object obj2 : lVar.i()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                    if (listingCardEntity instanceof GalleryEntity) {
                        Gallery data = ((GalleryEntity) listingCardEntity).getData();
                        cVar.f47155m.f(data.getTitle());
                        cVar.n.f(data.getDescription());
                        cVar.x.postValue(data.getMediaFiles());
                    }
                    if (listingCardEntity instanceof MenuImagesEntity) {
                        cVar.y.postValue(((MenuImagesEntity) listingCardEntity).getData().getMediaCards());
                    }
                    i2 = i3;
                }
                cVar.r.f(true);
            }
            str = "success";
        } else {
            if (fVar instanceof g) {
                g gVar = (g) fVar;
                Integer numC = gVar.c();
                LinkedHashMap linkedHashMapS4 = cVar.S3();
                linkedHashMapS4.put("httpStatusCode", String.valueOf(numC));
                cVar.U3(gVar.a(), cVar.R3() == BusinessLine.Events ? "do_events_gallery_page_load_error" : "dineout_gallery_page_load_error", linkedHashMapS4);
            }
            str = LoggingConstants.FAILURE;
        }
        if (!cVar.w) {
            HashMap mapE = p0.e(new Pair("status", str));
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("DO-Gallery", (Map) mapE, false));
            cVar.w = true;
        }
        return Unit.f87273a;
    }
}
