package in.swiggy.android.searchlanding;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$handleLandingResponse$2", f = "SearchLandingDataProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$handleLandingResponse$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f63646a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f63647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SearchEntryPoint f63648d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$handleLandingResponse$2(u uVar, List list, ArrayList arrayList, SearchEntryPoint searchEntryPoint, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63646a = uVar;
        this.b = list;
        this.f63647c = arrayList;
        this.f63648d = searchEntryPoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$handleLandingResponse$2(this.f63646a, this.b, this.f63647c, this.f63648d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$handleLandingResponse$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BusinessLine businessLine;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        u uVar = this.f63646a;
        in.swiggy.android.searchlanding.recents.e eVar = uVar.f63756a;
        List list = this.b;
        list.getClass();
        SearchEntryPoint searchEntryPoint = this.f63648d;
        searchEntryPoint.getClass();
        int i2 = 0;
        for (Object obj2 : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
            boolean z = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.recentsearch.model.c;
            ArrayList arrayList = this.f63647c;
            if (z) {
                in.swiggy.android.tejas.feature.listing.recentsearch.model.c cVar = (in.swiggy.android.tejas.feature.listing.recentsearch.model.c) listingCardEntity;
                in.swiggy.android.tejas.feature.listing.recentsearch.model.a aVarA = cVar.a();
                aVarA.getClass();
                eVar.f63744e = aVarA;
                if (aVarA.b().isEmpty()) {
                    q qVar = eVar.f63750k;
                    if (qVar == null) {
                        Intrinsics.l("eventLogger");
                        throw null;
                    }
                    in.swiggy.android.logging.listing.a.e(qVar, false, "server", "empty response", null, 16);
                    eVar.d();
                } else {
                    eVar.n = true;
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    for (Object obj3 : aVarA.b()) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        arrayList2.add(eVar.c((in.swiggy.android.tejas.feature.listing.recentsearch.model.b) obj3, i4, eVar.o));
                        i4 = i5;
                    }
                    eVar.a(arrayList2);
                    q qVar2 = eVar.f63750k;
                    if (qVar2 == null) {
                        Intrinsics.l("eventLogger");
                        throw null;
                    }
                    int size = arrayList2.size();
                    Integer position = eVar.f63752m.getPosition();
                    Map mapC = eVar.o;
                    if (mapC == null) {
                        mapC = p0.c();
                    }
                    qVar2.f(true, size, position, mapC);
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = cVar.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = cVar.getWidgetId();
                aVar.getClass();
                eVar.o = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                eVar.f63752m = new AnalyticsData("explore", null, String.valueOf(eVar.n), "impression-recent-search-widget", null, Integer.valueOf(i3), null, eVar.o, 82, null);
                arrayList.add(eVar);
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.searchbarhint.model.c) {
                uVar.A = ((in.swiggy.android.tejas.feature.listing.searchbarhint.model.c) listingCardEntity).a();
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) {
                in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity;
                if (aVar2.a().getData() instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) {
                    ListingCardEntity listingCardEntityA = aVar2.a();
                    listingCardEntityA.getClass();
                    uVar.B = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b) listingCardEntityA;
                }
            } else {
                int i6 = searchEntryPoint == SearchEntryPoint.INSTAMART ? i2 : i3;
                int i7 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
                if (i7 == 1) {
                    businessLine = BusinessLine.Dineout;
                } else if (i7 == 2) {
                    businessLine = BusinessLine.Events;
                } else if (i7 != 3) {
                    businessLine = i7 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
                } else {
                    businessLine = BusinessLine.Instamart;
                }
                BusinessLine businessLine2 = businessLine;
                in.swiggy.android.viewmodelfactoryutils.l lVar = uVar.p;
                if (lVar == null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, i6, listingCardEntity, arrayList, u.h(), businessLine2, new r(uVar, 2), null, 64);
                if (aVarB != null) {
                    uVar.f63760f.invoke(aVarB, uVar.z);
                    arrayList.add(aVarB);
                }
            }
            i2 = i3;
        }
        return Unit.f87273a;
    }
}
