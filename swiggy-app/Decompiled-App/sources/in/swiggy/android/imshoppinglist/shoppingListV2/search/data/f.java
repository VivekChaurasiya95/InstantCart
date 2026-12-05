package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import in.swiggy.android.searchsuggestion.w;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.home.model.m;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.viewmodelfactoryutils.l;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.k;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f53240a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f53241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f53242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f53243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f53244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f53245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f53246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.b f53247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f53248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l f53249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.listingkit.widgets.c f53250l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.b f53251m;
    public dagger.b n;
    public String o;
    public dagger.a p;
    public final Lazy q;

    public f(d dVar) {
        dVar.getClass();
        this.f53240a = dVar;
        EmptyList emptyList = EmptyList.f87280a;
        q0 q0VarA = i.a(emptyList);
        this.b = q0VarA;
        this.f53241c = i.d(q0VarA);
        q0 q0VarA2 = i.a(emptyList);
        this.f53242d = q0VarA2;
        this.f53243e = i.d(q0VarA2);
        q0 q0VarA3 = i.a(new e(null, 7));
        this.f53244f = q0VarA3;
        this.f53245g = i.d(q0VarA3);
        kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(0, 7, null);
        this.f53246h = bVarA;
        this.f53247i = i.r(bVarA);
        this.q = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 19));
    }

    public static List b(f fVar, in.swiggy.android.tejas.f fVar2, ArrayList arrayList, HashMap map, String str, Function0 function0, int i2) {
        HashMap map2 = (i2 & 4) != 0 ? null : map;
        String str2 = (i2 & 8) != 0 ? null : str;
        int i3 = 0;
        boolean z = (i2 & 16) == 0;
        Function0 jVar = (i2 & 32) != 0 ? new j(25) : function0;
        fVar.getClass();
        if (fVar2 instanceof g) {
            return z ? z.c(fVar.a(((g) fVar2).a(), str2, jVar)) : EmptyList.f87280a;
        }
        if (!(fVar2 instanceof h)) {
            p.j();
            return null;
        }
        List listI = ((in.swiggy.android.tejas.feature.listing.l) ((h) fVar2).c()).i();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listI) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            l lVar = fVar.f53249k;
            if (lVar == null) {
                Intrinsics.l("factory");
                throw null;
            }
            EmptyList emptyList = EmptyList.f87280a;
            HashMap map3 = map2;
            BusinessLine businessLine = BusinessLine.Instamart;
            in.swiggy.android.mvvm.base.a aVarC = lVar.c(i3, listingCardEntity, emptyList, map3, businessLine, new com.moengage.core.internal.data.reports.j(1, arrayList), null);
            if (aVarC == null) {
                in.swiggy.android.listingkit.widgets.c cVar = fVar.f53250l;
                if (cVar == null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                aVarC = cVar.a(i3, businessLine, listingCardEntity, null, map3, new com.moengage.core.internal.data.reports.j(1, arrayList));
                map3 = map3;
            }
            if (aVarC != null) {
                arrayList2.add(aVarC);
            }
            map2 = map3;
            i3 = i4;
        }
        return arrayList2;
    }

    public final in.swiggy.android.viewmodelfactoryutils.f a(s sVar, String str, Function0 function0) {
        in.swiggy.android.searchcommons.error.c cVar = new in.swiggy.android.searchcommons.error.c(str);
        dagger.b bVar = this.n;
        if (bVar == null) {
            Intrinsics.l("searchErrorViewModelMembersInjector");
            throw null;
        }
        bVar.injectMembers(cVar);
        String str2 = this.o;
        if (str2 == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = new in.swiggy.android.viewmodelfactoryutils.error.e(cVar, function0, str2, 2);
        dagger.b bVar2 = this.f53251m;
        if (bVar2 != null) {
            bVar2.injectMembers(eVar);
            return in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, sVar, null, null, false, 14);
        }
        Intrinsics.l("errorViewModelFactoryMembersInjector");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, ArrayList arrayList, ContinuationImpl continuationImpl) {
        ShoppingListSearchStateManager$updateAutoSuggestState$1 shoppingListSearchStateManager$updateAutoSuggestState$1;
        Object failure;
        Object value;
        String name;
        Object value2;
        f fVar;
        Object value3;
        if (continuationImpl instanceof ShoppingListSearchStateManager$updateAutoSuggestState$1) {
            shoppingListSearchStateManager$updateAutoSuggestState$1 = (ShoppingListSearchStateManager$updateAutoSuggestState$1) continuationImpl;
            int i2 = shoppingListSearchStateManager$updateAutoSuggestState$1.f53214f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                shoppingListSearchStateManager$updateAutoSuggestState$1.f53214f = i2 - Integer.MIN_VALUE;
            } else {
                shoppingListSearchStateManager$updateAutoSuggestState$1 = new ShoppingListSearchStateManager$updateAutoSuggestState$1(this, continuationImpl);
            }
        } else {
            shoppingListSearchStateManager$updateAutoSuggestState$1 = new ShoppingListSearchStateManager$updateAutoSuggestState$1(this, continuationImpl);
        }
        Object objD = shoppingListSearchStateManager$updateAutoSuggestState$1.f53212d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = shoppingListSearchStateManager$updateAutoSuggestState$1.f53214f;
        q0 q0Var = this.f53242d;
        try {
            if (i3 == 0) {
                kotlin.l.b(objD);
                k kVar = Result.b;
                IntRange intRange = new IntRange(1, 10, 1);
                ArrayList arrayList2 = new ArrayList(b0.q(intRange, 10));
                Iterator it = intRange.iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    ((k0) it).nextInt();
                    arrayList2.add(new w());
                }
                do {
                    value2 = q0Var.getValue();
                } while (!q0Var.j(value2, arrayList2));
                d dVar = this.f53240a;
                shoppingListSearchStateManager$updateAutoSuggestState$1.f53210a = arrayList;
                shoppingListSearchStateManager$updateAutoSuggestState$1.b = this;
                shoppingListSearchStateManager$updateAutoSuggestState$1.f53211c = this;
                shoppingListSearchStateManager$updateAutoSuggestState$1.f53214f = 1;
                dVar.getClass();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new ShoppingListSearchDataProvider$fetchAutoSuggest$2(str, dVar, null), shoppingListSearchStateManager$updateAutoSuggestState$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fVar = this;
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f fVar2 = shoppingListSearchStateManager$updateAutoSuggestState$1.f53211c;
                f fVar3 = shoppingListSearchStateManager$updateAutoSuggestState$1.b;
                arrayList = shoppingListSearchStateManager$updateAutoSuggestState$1.f53210a;
                kotlin.l.b(objD);
                fVar = fVar2;
                this = fVar3;
            }
            ArrayList arrayList3 = arrayList;
            kotlin.jvm.internal.f fVarA = q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class);
            WidgetVariant widgetVariant = WidgetVariant.VARIANT_INSTAMART_SEARCH;
            List<in.swiggy.android.mvvm.base.a> listB = b(fVar, (in.swiggy.android.tejas.f) objD, arrayList3, p0.e(new Pair(fVarA, widgetVariant), new Pair(q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class), widgetVariant), new Pair(q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class), widgetVariant)), null, null, 56);
            for (in.swiggy.android.mvvm.base.a aVar : listB) {
                if (aVar instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) {
                    f fVar4 = this;
                    ((in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) aVar).l2 = new ShoppingListSearchStateManager$updateAutoSuggestState$2$2(4, fVar4, f.class, "setSuggestionClick", "setSuggestionClick(Lin/swiggy/android/tejas/feature/search/suggestions/model/GlobalSearchSuggestion;Ljava/lang/String;Ljava/util/HashMap;Lin/swiggy/android/searchutils/SRPSourceScreen;)V", 0);
                    this = fVar4;
                }
            }
            q0 q0Var2 = this.f53242d;
            do {
                value3 = q0Var2.getValue();
            } while (!q0Var2.j(value3, listB));
            failure = Unit.f87273a;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            do {
                value = q0Var.getValue();
            } while (!q0Var.j(value, EmptyList.f87280a));
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, thA);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ArrayList arrayList, ContinuationImpl continuationImpl) {
        ShoppingListSearchStateManager$updateLandingState$1 shoppingListSearchStateManager$updateLandingState$1;
        Object failure;
        Object value;
        String name;
        Object value2;
        Object value3;
        if (continuationImpl instanceof ShoppingListSearchStateManager$updateLandingState$1) {
            shoppingListSearchStateManager$updateLandingState$1 = (ShoppingListSearchStateManager$updateLandingState$1) continuationImpl;
            int i2 = shoppingListSearchStateManager$updateLandingState$1.f53218e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                shoppingListSearchStateManager$updateLandingState$1.f53218e = i2 - Integer.MIN_VALUE;
            } else {
                shoppingListSearchStateManager$updateLandingState$1 = new ShoppingListSearchStateManager$updateLandingState$1(this, continuationImpl);
            }
        } else {
            shoppingListSearchStateManager$updateLandingState$1 = new ShoppingListSearchStateManager$updateLandingState$1(this, continuationImpl);
        }
        Object objD = shoppingListSearchStateManager$updateLandingState$1.f53216c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = shoppingListSearchStateManager$updateLandingState$1.f53218e;
        q0 q0Var = this.b;
        try {
            if (i3 == 0) {
                kotlin.l.b(objD);
                k kVar = Result.b;
                IntRange intRange = new IntRange(1, 5, 1);
                ArrayList arrayList2 = new ArrayList(b0.q(intRange, 10));
                Iterator it = intRange.iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    ((k0) it).nextInt();
                    arrayList2.add(new in.swiggy.android.mxn.instamart.shoppingList.shimmer.a(((Boolean) this.q.getF87262a()).booleanValue()));
                }
                do {
                    value2 = q0Var.getValue();
                } while (!q0Var.j(value2, arrayList2));
                d dVar = this.f53240a;
                shoppingListSearchStateManager$updateLandingState$1.f53215a = arrayList;
                shoppingListSearchStateManager$updateLandingState$1.b = this;
                shoppingListSearchStateManager$updateLandingState$1.f53218e = 1;
                dVar.getClass();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new ShoppingListSearchDataProvider$fetchLandingData$2(dVar, null), shoppingListSearchStateManager$updateLandingState$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = shoppingListSearchStateManager$updateLandingState$1.b;
                arrayList = shoppingListSearchStateManager$updateLandingState$1.f53215a;
                kotlin.l.b(objD);
            }
            f fVar = this;
            List listB = b(fVar, (in.swiggy.android.tejas.f) objD, arrayList, null, null, null, 60);
            q0 q0Var2 = fVar.b;
            do {
                value3 = q0Var2.getValue();
            } while (!q0Var2.j(value3, listB));
            failure = Unit.f87273a;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            do {
                value = q0Var.getValue();
            } while (!q0Var.j(value, EmptyList.f87280a));
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, thA);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(String str, String str2, ArrayList arrayList, String str3, Integer num, ContinuationImpl continuationImpl) {
        ShoppingListSearchStateManager$updatePaginatedResults$1 shoppingListSearchStateManager$updatePaginatedResults$1;
        Object failure;
        String name;
        f fVar;
        ArrayList arrayList2;
        List listI;
        Object objG;
        if (continuationImpl instanceof ShoppingListSearchStateManager$updatePaginatedResults$1) {
            shoppingListSearchStateManager$updatePaginatedResults$1 = (ShoppingListSearchStateManager$updatePaginatedResults$1) continuationImpl;
            int i2 = shoppingListSearchStateManager$updatePaginatedResults$1.f53223f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                shoppingListSearchStateManager$updatePaginatedResults$1.f53223f = i2 - Integer.MIN_VALUE;
            } else {
                shoppingListSearchStateManager$updatePaginatedResults$1 = new ShoppingListSearchStateManager$updatePaginatedResults$1(this, continuationImpl);
            }
        } else {
            shoppingListSearchStateManager$updatePaginatedResults$1 = new ShoppingListSearchStateManager$updatePaginatedResults$1(this, continuationImpl);
        }
        Object obj = shoppingListSearchStateManager$updatePaginatedResults$1.f53221d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = shoppingListSearchStateManager$updatePaginatedResults$1.f53223f;
        a aVar = a.f53230a;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                k kVar = Result.b;
                d dVar = this.f53240a;
                shoppingListSearchStateManager$updatePaginatedResults$1.f53219a = str;
                shoppingListSearchStateManager$updatePaginatedResults$1.b = arrayList;
                shoppingListSearchStateManager$updatePaginatedResults$1.f53220c = this;
                shoppingListSearchStateManager$updatePaginatedResults$1.f53223f = 1;
                dVar.getClass();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new ShoppingListSearchDataProvider$fetchResults$2(str, dVar, str2, num, str3, null), shoppingListSearchStateManager$updatePaginatedResults$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fVar = this;
                arrayList2 = arrayList;
                obj = objD;
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f fVar2 = shoppingListSearchStateManager$updatePaginatedResults$1.f53220c;
                ArrayList arrayList3 = shoppingListSearchStateManager$updatePaginatedResults$1.b;
                String str4 = shoppingListSearchStateManager$updatePaginatedResults$1.f53219a;
                kotlin.l.b(obj);
                fVar = fVar2;
                str = str4;
                arrayList2 = arrayList3;
            }
            in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
            if (fVar3 instanceof g) {
                objG = fVar.f53246h.g(aVar);
            } else {
                if (!(fVar3 instanceof h)) {
                    throw new NoWhenBranchMatchedException();
                }
                List<in.swiggy.android.mvvm.base.a> listB = b(fVar, fVar3, arrayList2, null, null, null, 60);
                for (in.swiggy.android.mvvm.base.a aVar2 : listB) {
                    in.swiggy.android.mxn.instamart.shoppingList.search.a aVar3 = aVar2 instanceof in.swiggy.android.mxn.instamart.shoppingList.search.a ? (in.swiggy.android.mxn.instamart.shoppingList.search.a) aVar2 : null;
                    if (aVar3 != null) {
                        aVar3.o = str;
                    }
                }
                List list = listB;
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar3).c();
                m mVarG = lVar != null ? lVar.g() : null;
                in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar3).c();
                if (lVar2 == null || (listI = lVar2.i()) == null) {
                    listI = EmptyList.f87280a;
                }
                objG = fVar.f53246h.g(new b(list, mVarG, listI));
            }
            failure = new kotlinx.coroutines.channels.h(objG);
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, thA);
            this.f53246h.g(aVar);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1 A[Catch: all -> 0x00ee, TryCatch #4 {all -> 0x00ee, blocks: (B:34:0x00cc, B:35:0x00db, B:37:0x00e1, B:39:0x00eb, B:44:0x00f4, B:45:0x00f7, B:46:0x00fb, B:48:0x0108, B:51:0x010f, B:53:0x0117, B:55:0x011d, B:57:0x0121, B:60:0x0128, B:62:0x0130, B:65:0x0138, B:67:0x0141, B:64:0x0136), top: B:104:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb A[Catch: all -> 0x00ee, TryCatch #4 {all -> 0x00ee, blocks: (B:34:0x00cc, B:35:0x00db, B:37:0x00e1, B:39:0x00eb, B:44:0x00f4, B:45:0x00f7, B:46:0x00fb, B:48:0x0108, B:51:0x010f, B:53:0x0117, B:55:0x011d, B:57:0x0121, B:60:0x0128, B:62:0x0130, B:65:0x0138, B:67:0x0141, B:64:0x0136), top: B:104:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108 A[Catch: all -> 0x00ee, TryCatch #4 {all -> 0x00ee, blocks: (B:34:0x00cc, B:35:0x00db, B:37:0x00e1, B:39:0x00eb, B:44:0x00f4, B:45:0x00f7, B:46:0x00fb, B:48:0x0108, B:51:0x010f, B:53:0x0117, B:55:0x011d, B:57:0x0121, B:60:0x0128, B:62:0x0130, B:65:0x0138, B:67:0x0141, B:64:0x0136), top: B:104:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0121 A[Catch: all -> 0x00ee, TryCatch #4 {all -> 0x00ee, blocks: (B:34:0x00cc, B:35:0x00db, B:37:0x00e1, B:39:0x00eb, B:44:0x00f4, B:45:0x00f7, B:46:0x00fb, B:48:0x0108, B:51:0x010f, B:53:0x0117, B:55:0x011d, B:57:0x0121, B:60:0x0128, B:62:0x0130, B:65:0x0138, B:67:0x0141, B:64:0x0136), top: B:104:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136 A[Catch: all -> 0x00ee, TryCatch #4 {all -> 0x00ee, blocks: (B:34:0x00cc, B:35:0x00db, B:37:0x00e1, B:39:0x00eb, B:44:0x00f4, B:45:0x00f7, B:46:0x00fb, B:48:0x0108, B:51:0x010f, B:53:0x0117, B:55:0x011d, B:57:0x0121, B:60:0x0128, B:62:0x0130, B:65:0x0138, B:67:0x0141, B:64:0x0136), top: B:104:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0164 A[LOOP:2: B:78:0x0164->B:114:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0173  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bc  */
    public final Object f(String str, in.swiggy.address.requestAddress.ui.g gVar, ArrayList arrayList, String str2, ContinuationImpl continuationImpl) {
        ShoppingListSearchStateManager$updateResultsState$1 shoppingListSearchStateManager$updateResultsState$1;
        in.swiggy.address.requestAddress.ui.g gVar2;
        String str3;
        in.swiggy.address.requestAddress.ui.g gVar3;
        Object value;
        ArrayList arrayList2;
        f fVar;
        Object failure;
        Throwable thA;
        Object value2;
        String localizedMessage;
        String name;
        in.swiggy.android.tejas.f fVar2;
        List list;
        q0 q0Var;
        Object value3;
        h hVar;
        m mVarG;
        h hVar2;
        List listI;
        in.swiggy.android.tejas.feature.listing.l lVar;
        in.swiggy.android.tejas.feature.listing.l lVar2;
        in.swiggy.android.mxn.instamart.shoppingList.search.a aVar;
        if (continuationImpl instanceof ShoppingListSearchStateManager$updateResultsState$1) {
            shoppingListSearchStateManager$updateResultsState$1 = (ShoppingListSearchStateManager$updateResultsState$1) continuationImpl;
            int i2 = shoppingListSearchStateManager$updateResultsState$1.f53229g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                shoppingListSearchStateManager$updateResultsState$1.f53229g = i2 - Integer.MIN_VALUE;
            } else {
                shoppingListSearchStateManager$updateResultsState$1 = new ShoppingListSearchStateManager$updateResultsState$1(this, continuationImpl);
            }
        } else {
            shoppingListSearchStateManager$updateResultsState$1 = new ShoppingListSearchStateManager$updateResultsState$1(this, continuationImpl);
        }
        Object obj = shoppingListSearchStateManager$updateResultsState$1.f53227e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = shoppingListSearchStateManager$updateResultsState$1.f53229g;
        q0 q0Var2 = this.f53244f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            try {
                k kVar = Result.b;
                IntRange intRange = new IntRange(1, 10, 1);
                ArrayList arrayList3 = new ArrayList(b0.q(intRange, 10));
                Iterator it = intRange.iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    try {
                        ((k0) it).nextInt();
                        arrayList3.add(new in.swiggy.android.mxn.instamart.shoppingList.shimmer.a(((Boolean) this.q.getF87262a()).booleanValue()));
                    } catch (Throwable th) {
                        th = th;
                        str3 = str;
                        gVar3 = gVar;
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                        thA = Result.a(failure);
                        if (thA != null) {
                            do {
                                value2 = q0Var2.getValue();
                                localizedMessage = thA.getLocalizedMessage();
                                if (localizedMessage == null) {
                                    localizedMessage = "";
                                }
                            } while (!q0Var2.j(value2, new e(z.c(a(new in.swiggy.android.tejas.commons.error.q(localizedMessage, null, null, null, null, 30), str3, gVar3)), 6)));
                            if (f.class.isAnonymousClass()) {
                                name = f.class.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            } else {
                                name = f.class.getSimpleName();
                                if (name.length() > 23) {
                                    name = name.substring(0, 23);
                                }
                            }
                            in.swiggy.android.commons.utils.w.l(name, thA);
                        }
                        return Unit.f87273a;
                    }
                }
                do {
                    value = q0Var2.getValue();
                } while (!q0Var2.j(value, new e(arrayList3, 6)));
                d dVar = this.f53240a;
                shoppingListSearchStateManager$updateResultsState$1.f53224a = str;
                gVar2 = gVar;
                try {
                    shoppingListSearchStateManager$updateResultsState$1.b = gVar2;
                    shoppingListSearchStateManager$updateResultsState$1.f53225c = arrayList;
                    shoppingListSearchStateManager$updateResultsState$1.f53226d = this;
                    shoppingListSearchStateManager$updateResultsState$1.f53229g = 1;
                    dVar.getClass();
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new ShoppingListSearchDataProvider$fetchResults$2(str, dVar, str2, null, null, null), shoppingListSearchStateManager$updateResultsState$1);
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str3 = str;
                    arrayList2 = arrayList;
                    fVar = this;
                    obj = objD;
                    gVar3 = gVar2;
                    fVar2 = (in.swiggy.android.tejas.f) obj;
                    List<in.swiggy.android.mvvm.base.a> listB = b(fVar, fVar2, arrayList2, null, str3, gVar3, 4);
                    for (in.swiggy.android.mvvm.base.a aVar2 : listB) {
                        if (aVar2 instanceof in.swiggy.android.mxn.instamart.shoppingList.search.a) {
                            aVar = (in.swiggy.android.mxn.instamart.shoppingList.search.a) aVar2;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            aVar.o = str3;
                        }
                    }
                    list = listB;
                    q0Var = fVar.f53244f;
                    do {
                        value3 = q0Var.getValue();
                        if (fVar2 instanceof h) {
                            hVar = (h) fVar2;
                        } else {
                            hVar = null;
                        }
                        if (hVar != null) {
                            mVarG = null;
                        } else {
                            mVarG = null;
                        }
                        if (fVar2 instanceof h) {
                            hVar2 = (h) fVar2;
                        } else {
                            hVar2 = null;
                        }
                        if (hVar2 != null) {
                            listI = EmptyList.f87280a;
                        } else {
                            listI = EmptyList.f87280a;
                        }
                    } while (!q0Var.j(value3, new e(list, mVarG, listI)));
                    failure = Unit.f87273a;
                    k kVar3 = Result.b;
                } catch (Throwable th2) {
                    th = th2;
                    str3 = str;
                    gVar3 = gVar2;
                    k kVar4 = Result.b;
                    failure = new Result.Failure(th);
                    thA = Result.a(failure);
                    if (thA != null) {
                        do {
                            value2 = q0Var2.getValue();
                            localizedMessage = thA.getLocalizedMessage();
                            if (localizedMessage == null) {
                                localizedMessage = "";
                            }
                        } while (!q0Var2.j(value2, new e(z.c(a(new in.swiggy.android.tejas.commons.error.q(localizedMessage, null, null, null, null, 30), str3, gVar3)), 6)));
                        if (f.class.isAnonymousClass()) {
                            name = f.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        } else {
                            name = f.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name, thA);
                    }
                    return Unit.f87273a;
                }
            } catch (Throwable th3) {
                th = th3;
                gVar2 = gVar;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f fVar3 = shoppingListSearchStateManager$updateResultsState$1.f53226d;
            ArrayList arrayList4 = shoppingListSearchStateManager$updateResultsState$1.f53225c;
            in.swiggy.address.requestAddress.ui.g gVar4 = shoppingListSearchStateManager$updateResultsState$1.b;
            String str4 = shoppingListSearchStateManager$updateResultsState$1.f53224a;
            try {
                kotlin.l.b(obj);
                str3 = str4;
                arrayList2 = arrayList4;
                gVar3 = gVar4;
                fVar = fVar3;
                try {
                    fVar2 = (in.swiggy.android.tejas.f) obj;
                    List<in.swiggy.android.mvvm.base.a> listB2 = b(fVar, fVar2, arrayList2, null, str3, gVar3, 4);
                    while (r2.hasNext()) {
                        if (aVar2 instanceof in.swiggy.android.mxn.instamart.shoppingList.search.a) {
                            aVar = (in.swiggy.android.mxn.instamart.shoppingList.search.a) aVar2;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            aVar.o = str3;
                        }
                    }
                    list = listB2;
                    q0Var = fVar.f53244f;
                    do {
                        value3 = q0Var.getValue();
                        if (fVar2 instanceof h) {
                            hVar = (h) fVar2;
                        } else {
                            hVar = null;
                        }
                        if (hVar != null || (lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar.c()) == null) {
                            mVarG = null;
                        } else {
                            mVarG = lVar2.g();
                        }
                        if (fVar2 instanceof h) {
                            hVar2 = (h) fVar2;
                        } else {
                            hVar2 = null;
                        }
                        if (hVar2 != null || (lVar = (in.swiggy.android.tejas.feature.listing.l) hVar2.c()) == null || (listI = lVar.i()) == null) {
                            listI = EmptyList.f87280a;
                        }
                    } while (!q0Var.j(value3, new e(list, mVarG, listI)));
                    failure = Unit.f87273a;
                    k kVar5 = Result.b;
                } catch (Throwable th4) {
                    th = th4;
                    k kVar6 = Result.b;
                    failure = new Result.Failure(th);
                }
            } catch (Throwable th5) {
                th = th5;
                str3 = str4;
                gVar3 = gVar4;
                k kVar7 = Result.b;
                failure = new Result.Failure(th);
                thA = Result.a(failure);
                if (thA != null) {
                    do {
                        value2 = q0Var2.getValue();
                        localizedMessage = thA.getLocalizedMessage();
                        if (localizedMessage == null) {
                            localizedMessage = "";
                        }
                    } while (!q0Var2.j(value2, new e(z.c(a(new in.swiggy.android.tejas.commons.error.q(localizedMessage, null, null, null, null, 30), str3, gVar3)), 6)));
                    if (f.class.isAnonymousClass()) {
                        name = f.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    } else {
                        name = f.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    }
                    in.swiggy.android.commons.utils.w.l(name, thA);
                }
                return Unit.f87273a;
            }
        }
        thA = Result.a(failure);
        if (thA != null) {
            do {
                value2 = q0Var2.getValue();
                localizedMessage = thA.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "";
                }
            } while (!q0Var2.j(value2, new e(z.c(a(new in.swiggy.android.tejas.commons.error.q(localizedMessage, null, null, null, null, 30), str3, gVar3)), 6)));
            if (f.class.isAnonymousClass()) {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            } else {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            }
            in.swiggy.android.commons.utils.w.l(name, thA);
        }
        return Unit.f87273a;
    }
}
