package in.swiggy.android.searchlanding;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$fetchRecentSearches$2", f = "SearchLandingDataProvider.kt", l = {388, 397}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$fetchRecentSearches$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.presearchquery.model.b f63627a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f63629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f63630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppType f63631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SearchEntryPoint f63632g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$fetchRecentSearches$2(u uVar, BusinessLine businessLine, AppType appType, SearchEntryPoint searchEntryPoint, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63629d = uVar;
        this.f63630e = businessLine;
        this.f63631f = appType;
        this.f63632g = searchEntryPoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$fetchRecentSearches$2(this.f63629d, this.f63630e, this.f63631f, this.f63632g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$fetchRecentSearches$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0152, code lost:
    
        if (kotlinx.coroutines.n.D(r4, r6, r24) == r3) goto L68;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String value;
        Object objC;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar;
        ArrayList arrayList;
        BusinessLine businessLine;
        u uVar = this.f63629d;
        ArrayList arrayList2 = uVar.z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63628c;
        SearchEntryPoint searchEntryPoint = this.f63632g;
        if (i2 != 0) {
            if (i2 == 1) {
                ArrayList arrayList3 = this.b;
                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2 = this.f63627a;
                kotlin.l.b(obj);
                objC = obj;
                arrayList = arrayList3;
                bVar = bVar2;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        in.swiggy.android.searchlandingkit.model.d dVarH = com.google.android.gms.ads.y.H(uVar.f());
        BusinessLine businessLine2 = BusinessLine.Dineout;
        BusinessLine businessLine3 = this.f63630e;
        if (businessLine3 == businessLine2) {
            value = uVar.f().getValue("recent_searches_dineout_title");
            if (value == null) {
                value = "RECENT SEARCHES";
            }
        } else if (businessLine3 == BusinessLine.Instamart) {
            value = uVar.f().getValue("im_recent_searches_title");
            if (value == null) {
                value = "YOUR PAST SEARCHES";
            }
        } else {
            AppType appType = this.f63631f;
            if (!Intrinsics.e(appType != null ? Boolean.valueOf(com.bumptech.glide.d.h0(appType)) : null, Boolean.TRUE) ? (value = uVar.f().getValue("recent_searches_title")) == null : (value = uVar.f().getValue("recent_searches_title_toing")) == null) {
                value = "RECENTLY SEARCHED RESTAURANTS";
            }
        }
        if (searchEntryPoint == SearchEntryPoint.GIFTING) {
            g gVar = uVar.f63764j;
            if (gVar.o) {
                in.swiggy.android.overlays.preSearchOverlay.d dVar = gVar.n;
                if (dVar == null) {
                    Intrinsics.l("preSearchSuggestions");
                    throw null;
                }
                value = dVar.f61442a;
            }
        }
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = new in.swiggy.android.tejas.feature.listing.presearchquery.model.b(new in.swiggy.android.tejas.feature.listing.presearchquery.model.a("search_recent", value, s.f63754a[searchEntryPoint.ordinal()] == 1 ? PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES : PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES, dVarH.b, 3, EmptyList.f87280a, null, null, searchEntryPoint.getIsPreSearchRemoval(), null, null, null, 0, 7872), "null");
        ArrayList arrayList4 = new ArrayList();
        this.f63627a = bVar3;
        this.b = arrayList4;
        this.f63628c = 1;
        objC = uVar.c(searchEntryPoint, this);
        if (objC != coroutineSingletons) {
            bVar = bVar3;
            arrayList = arrayList4;
        }
        return coroutineSingletons;
        arrayList2.clear();
        arrayList2.addAll((List) objC);
        searchEntryPoint.getClass();
        int i3 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
        if (i3 == 1) {
            businessLine = BusinessLine.Dineout;
        } else if (i3 == 2) {
            businessLine = BusinessLine.Events;
        } else if (i3 != 3) {
            businessLine = i3 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
        } else {
            businessLine = BusinessLine.Instamart;
        }
        BusinessLine businessLine4 = businessLine;
        in.swiggy.android.viewmodelfactoryutils.l lVar = uVar.p;
        if (lVar == null) {
            Intrinsics.l("viewModelFactory");
            throw null;
        }
        in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, 1, bVar, arrayList, u.h(), businessLine4, new r(uVar, 3), null, 64);
        if (aVarB != null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
            SearchLandingDataProvider$fetchRecentSearches$2$2$1 searchLandingDataProvider$fetchRecentSearches$2$2$1 = new SearchLandingDataProvider$fetchRecentSearches$2$2$1(uVar, aVarB, arrayList, null);
            this.f63627a = null;
            this.b = null;
            this.f63628c = 2;
        }
        return Unit.f87273a;
    }
}
