package in.swiggy.android.searchlanding;

import android.content.SharedPreferences;
import android.net.Uri;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$fetchFromLandingApiWithParams$2", f = "SearchLandingDataProvider.kt", l = {218, 220, 231, 239}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$fetchFromLandingApiWithParams$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.f f63609a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f63611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f63612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SearchEntryPoint f63613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.models.i f63614g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$fetchFromLandingApiWithParams$2(u uVar, SearchEntryPoint searchEntryPoint, in.swiggy.android.instamart.models.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63612e = uVar;
        this.f63613f = searchEntryPoint;
        this.f63614g = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchLandingDataProvider$fetchFromLandingApiWithParams$2 searchLandingDataProvider$fetchFromLandingApiWithParams$2 = new SearchLandingDataProvider$fetchFromLandingApiWithParams$2(this.f63612e, this.f63613f, this.f63614g, dVar);
        searchLandingDataProvider$fetchFromLandingApiWithParams$2.f63611d = obj;
        return searchLandingDataProvider$fetchFromLandingApiWithParams$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$fetchFromLandingApiWithParams$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:51:0x014f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0152  */
    /* JADX WARN: Code duplicated, block: B:56:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0182  */
    /* JADX WARN: Code duplicated, block: B:63:0x0188  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x017f, code lost:
    
        if (r0.i(r7, r25.f63613f, r3, r2, r25) == r6) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ad, code lost:
    
        if (r0.j(r25) == r6) goto L69;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objW;
        in.swiggy.android.tejas.f fVar;
        boolean zBooleanValue;
        Object objC;
        boolean z;
        q qVar;
        List listI;
        Iterator it;
        Object next;
        ListingCardEntity listingCardEntity;
        ArrayList arrayList;
        SharedPreferences sharedPreferences;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar;
        ArrayList arrayList2;
        boolean z2;
        ListingCardEntity listingCardEntity2;
        u uVar = this.f63612e;
        ArrayList arrayList3 = uVar.z;
        d0 d0Var = (d0) this.f63611d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63610c;
        in.swiggy.android.instamart.models.i iVar = this.f63614g;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j0 j0VarE = kotlinx.coroutines.n.e(d0Var, null, null, new SearchLandingDataProvider$fetchFromLandingApiWithParams$2$responseAsync$1(uVar, iVar, null), 3);
            this.f63611d = null;
            this.f63610c = 1;
            objW = j0VarE.w(this);
            if (objW != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            objW = obj;
        } else if (i2 == 2) {
            zBooleanValue = this.b;
            fVar = this.f63609a;
            kotlin.l.b(obj);
            objC = obj;
            arrayList3.clear();
            arrayList3.addAll((List) objC);
            if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
                listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
                it = listI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    listingCardEntity2 = (ListingCardEntity) next;
                    if (!(listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) && ((in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity2).a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_TRENDING_SEARCHES) {
                        break;
                    }
                }
                listingCardEntity = (ListingCardEntity) next;
                if (listI instanceof ArrayList) {
                    arrayList = (ArrayList) listI;
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    kotlin.jvm.internal.u.i(arrayList).remove(listingCardEntity);
                }
                sharedPreferences = uVar.r;
                if (sharedPreferences != null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                boolean z3 = sharedPreferences.getBoolean("has_pre_search_clear_clicked", false);
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                    bVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity;
                } else {
                    bVar = null;
                }
                if (bVar == null && arrayList3.isEmpty() && !z3) {
                    List<PreSearchQueryItem> listE = ((in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity).a().e();
                    arrayList2 = new ArrayList(b0.q(listE, 10));
                    for (PreSearchQueryItem preSearchQueryItem : listE) {
                        String query = preSearchQueryItem.getQuery();
                        Locale locale = Locale.ROOT;
                        String strQ = o6.q(locale, "Instamart", locale);
                        String strK = defpackage.w.k("swiggy://stores/instamart/search?query=", Uri.encode(preSearchQueryItem.getQuery()));
                        Date time = Calendar.getInstance().getTime();
                        time.getClass();
                        arrayList2.add(new in.swiggy.android.searchlandingkit.model.a(null, query, "", strQ, strK, time, preSearchQueryItem.getIconId(), null, null, 385));
                    }
                } else {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new SearchLandingDataProvider$addIMRecentSearchesToDB$1(arrayList2, uVar, null), 3);
                }
                if (iVar.f54010j == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.f63611d = null;
                this.f63609a = null;
                this.b = zBooleanValue;
                this.f63610c = 3;
            } else {
                z = zBooleanValue;
                if (fVar instanceof in.swiggy.android.tejas.g) {
                    qVar = uVar.q;
                    if (qVar != null) {
                        Intrinsics.l("eventLogger");
                        throw null;
                    }
                    in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
                    sVarA.getClass();
                    qVar.b(false, sVarA, p0.c());
                    this.f63611d = null;
                    this.f63609a = null;
                    this.b = z;
                    this.f63610c = 4;
                }
            }
        } else {
            if (i2 != 3 && i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        Pair pair = (Pair) objW;
        fVar = (in.swiggy.android.tejas.f) pair.f87263a;
        zBooleanValue = ((Boolean) pair.b).booleanValue();
        this.f63611d = null;
        this.f63609a = fVar;
        this.b = zBooleanValue;
        this.f63610c = 2;
        objC = uVar.c(this.f63613f, this);
        if (objC != coroutineSingletons) {
            arrayList3.clear();
            arrayList3.addAll((List) objC);
            if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                z = zBooleanValue;
                if (fVar instanceof in.swiggy.android.tejas.g) {
                    qVar = uVar.q;
                    if (qVar != null) {
                        Intrinsics.l("eventLogger");
                        throw null;
                    }
                    in.swiggy.android.tejas.commons.error.s sVarA2 = ((in.swiggy.android.tejas.g) fVar).a();
                    sVarA2.getClass();
                    qVar.b(false, sVarA2, p0.c());
                    this.f63611d = null;
                    this.f63609a = null;
                    this.b = z;
                    this.f63610c = 4;
                }
                return Unit.f87273a;
            }
            in.swiggy.android.tejas.h hVar2 = (in.swiggy.android.tejas.h) fVar;
            in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar2.c();
            listI = ((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i();
            it = listI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                listingCardEntity2 = (ListingCardEntity) next;
                if (!(listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b)) {
                }
            }
            listingCardEntity = (ListingCardEntity) next;
            if (listI instanceof ArrayList) {
                arrayList = (ArrayList) listI;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                kotlin.jvm.internal.u.i(arrayList).remove(listingCardEntity);
            }
            sharedPreferences = uVar.r;
            if (sharedPreferences != null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            boolean z4 = sharedPreferences.getBoolean("has_pre_search_clear_clicked", false);
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                bVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity;
            } else {
                bVar = null;
            }
            if (bVar == null) {
                arrayList2 = null;
            } else {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new SearchLandingDataProvider$addIMRecentSearchesToDB$1(arrayList2, uVar, null), 3);
            }
            if (iVar.f54010j == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f63611d = null;
            this.f63609a = null;
            this.b = zBooleanValue;
            this.f63610c = 3;
        }
        return coroutineSingletons;
    }
}
