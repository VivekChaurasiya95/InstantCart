package in.swiggy.android.dodigitalmenu.curation;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.ondevicellm.food.DietaryPreference;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ApplicableFacetsEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    private static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.mapper.c f45877a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f45878c;

    public f(in.swiggy.android.dodigitalmenu.mapper.c cVar, r rVar, c cVar2, IFeatureFlags iFeatureFlags) {
        cVar.getClass();
        rVar.getClass();
        iFeatureFlags.getClass();
        this.f45877a = cVar;
        this.b = rVar;
        this.f45878c = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:203:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0550, code lost:
    
        if (r1 == r3) goto L262;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r5v55, types: [in.swiggy.android.ondevicellm.core.c, in.swiggy.android.ondevicellm.food.j, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable a(DietaryPreference dietaryPreference, Map map, int i2, ContinuationImpl continuationImpl) throws Throwable {
        DigitalMenuCurationUseCase$curateWithNano$1 digitalMenuCurationUseCase$curateWithNano$1;
        in.swiggy.android.ondevicellm.food.g gVar;
        Throwable th;
        List list;
        Object obj;
        String string;
        String str;
        List list2;
        in.swiggy.android.ondevicellm.food.j jVar;
        int i3;
        in.swiggy.android.ondevicellm.core.c cVar;
        ?? r10;
        String string2;
        boolean zE;
        Object aVar;
        String str2;
        Object objA;
        if (continuationImpl instanceof DigitalMenuCurationUseCase$curateWithNano$1) {
            digitalMenuCurationUseCase$curateWithNano$1 = (DigitalMenuCurationUseCase$curateWithNano$1) continuationImpl;
            int i4 = digitalMenuCurationUseCase$curateWithNano$1.f45844g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                digitalMenuCurationUseCase$curateWithNano$1.f45844g = i4 - Integer.MIN_VALUE;
            } else {
                digitalMenuCurationUseCase$curateWithNano$1 = new DigitalMenuCurationUseCase$curateWithNano$1(this, continuationImpl);
            }
        } else {
            digitalMenuCurationUseCase$curateWithNano$1 = new DigitalMenuCurationUseCase$curateWithNano$1(this, continuationImpl);
        }
        Object obj2 = digitalMenuCurationUseCase$curateWithNano$1.f45842e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = digitalMenuCurationUseCase$curateWithNano$1.f45844g;
        Throwable th2 = null;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    i3 = digitalMenuCurationUseCase$curateWithNano$1.f45841d;
                    in.swiggy.android.ondevicellm.core.c cVar2 = digitalMenuCurationUseCase$curateWithNano$1.f45840c;
                    in.swiggy.android.ondevicellm.food.j jVar2 = digitalMenuCurationUseCase$curateWithNano$1.b;
                    List list3 = digitalMenuCurationUseCase$curateWithNano$1.f45839a;
                    kotlin.l.b(obj2);
                    cVar = cVar2;
                    th = null;
                    jVar = jVar2;
                    list2 = list3;
                } else if (i5 == 2) {
                    i3 = digitalMenuCurationUseCase$curateWithNano$1.f45841d;
                    cVar = digitalMenuCurationUseCase$curateWithNano$1.f45840c;
                    jVar = digitalMenuCurationUseCase$curateWithNano$1.b;
                    list2 = digitalMenuCurationUseCase$curateWithNano$1.f45839a;
                    kotlin.l.b(obj2);
                    th = null;
                    in.swiggy.android.ondevicellm.food.d dVar = new in.swiggy.android.ondevicellm.food.d(cVar);
                    ?? r5 = th;
                    digitalMenuCurationUseCase$curateWithNano$1.f45839a = r5;
                    digitalMenuCurationUseCase$curateWithNano$1.b = r5;
                    digitalMenuCurationUseCase$curateWithNano$1.f45840c = r5;
                    digitalMenuCurationUseCase$curateWithNano$1.f45841d = i3;
                    digitalMenuCurationUseCase$curateWithNano$1.f45844g = 3;
                    objA = dVar.a(jVar, list2, i3, digitalMenuCurationUseCase$curateWithNano$1);
                } else {
                    if (i5 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    List list4 = digitalMenuCurationUseCase$curateWithNano$1.f45839a;
                    kotlin.l.b(obj2);
                    objA = ((Result) obj2).f87264a;
                }
                Object obj3 = EmptyList.f87280a;
                kotlin.k kVar = Result.b;
                if (objA instanceof Result.Failure) {
                    objA = obj3;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : (Iterable) objA) {
                    in.swiggy.android.dodigitalmenu.mapper.c cVar3 = this.f45877a;
                    String str3 = ((in.swiggy.android.ondevicellm.food.a) obj4).f61119a.f61130a;
                    cVar3.getClass();
                    if (cVar3.f45944c.contains(str3)) {
                        arrayList.add(obj4);
                    }
                }
                return arrayList;
            }
            kotlin.l.b(obj2);
            r rVar = this.b;
            String strD = rVar.d();
            if (strD != null) {
                in.swiggy.android.ondevicellm.food.i iVar = rVar.f45888c;
                gVar = iVar.f61147a;
                if (!Intrinsics.e(iVar.b, strD)) {
                    gVar = null;
                }
            } else {
                gVar = null;
            }
            if (gVar == null || gVar.b <= 0) {
                gVar = null;
            }
            if (gVar == null) {
                return EmptyList.f87280a;
            }
            ArrayList arrayListA = this.f45877a.a();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj5 : arrayListA) {
                c0 c0Var = (c0) obj5;
                if (!map.isEmpty()) {
                    ApplicableFacetsEntity applicableFacets = c0Var.L.getApplicableFacets();
                    List<String> facetIds = applicableFacets != null ? applicableFacets.getFacetIds() : null;
                    if (facetIds == null) {
                        facetIds = EmptyList.f87280a;
                    }
                    if (!map.isEmpty()) {
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Set set = (Set) ((Map.Entry) it.next()).getValue();
                                List<String> list5 = facetIds;
                                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                    Iterator it2 = list5.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                    } while (!set.contains((String) it2.next()));
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
                arrayList2.add(obj5);
            }
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            for (Object obj6 : arrayList2) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    Throwable th3 = th2;
                    a0.p();
                    throw th3;
                }
                c0 c0Var2 = (c0) obj6;
                in.swiggy.android.dodigitalmenu.mapper.c cVar4 = this.f45877a;
                String itemId = c0Var2.getItemId();
                cVar4.getClass();
                itemId.getClass();
                String str4 = (String) cVar4.f45945d.get(itemId);
                MenuItem menuItem = c0Var2.L.getData().getMenuItem();
                Throwable th4 = th2;
                String str5 = menuItem.mId;
                if (str5 == null || (str2 = menuItem.mName) == null) {
                    aVar = th4;
                } else {
                    double dN = menuItem.n();
                    ?? ValueOf = Double.valueOf(dN);
                    if (dN <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        ValueOf = th4;
                    }
                    ?? ValueOf2 = ValueOf != 0 ? Integer.valueOf((int) ValueOf.doubleValue()) : th4;
                    String strT3 = c0Var2.T3();
                    if (strT3 == null) {
                        strT3 = menuItem.mCategory;
                    }
                    String str6 = strT3;
                    Boolean boolValueOf = Boolean.valueOf(menuItem.mIsVeg);
                    String str7 = menuItem.mImagePath;
                    aVar = new a(new in.swiggy.android.ondevicellm.food.f(str5, boolValueOf, ValueOf2, str2, str6, Integer.valueOf(i6), (str7 == null || StringsKt.T(str7)) ? th4 : str7, EmptyList.f87280a), str4);
                }
                if (aVar != null) {
                    arrayList3.add(aVar);
                }
                th2 = th4;
                i6 = i7;
            }
            th = th2;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj7 : arrayList3) {
                in.swiggy.android.ondevicellm.food.f fVar = ((a) obj7).f45874a;
                int i8 = e.f45876a[dietaryPreference.ordinal()];
                if (i8 == 1) {
                    zE = Intrinsics.e(fVar.f61132d, Boolean.TRUE);
                } else if (i8 == 2) {
                    zE = Intrinsics.e(fVar.f61132d, Boolean.FALSE);
                } else {
                    if (i8 != 3) {
                        androidx.work.impl.model.p.j();
                        return th;
                    }
                    zE = true;
                }
                if (zE) {
                    arrayList4.add(obj7);
                }
            }
            List list6 = this.f45877a.b;
            List list7 = c.f45875a;
            list6.getClass();
            HashSet hashSet = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj8 : arrayList4) {
                if (hashSet.add(((a) obj8).f45874a.f61130a)) {
                    arrayList5.add(obj8);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj9 : arrayList5) {
                String str8 = ((a) obj9).b;
                if (str8 == null || (string2 = StringsKt.u0(str8).toString()) == null) {
                    r10 = th;
                } else {
                    String lowerCase = string2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    r10 = lowerCase;
                }
                if (r10 == 0) {
                    r10 = "";
                }
                if (r10.length() != 0) {
                    List list8 = c.f45875a;
                    if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                        Iterator it3 = list8.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (StringsKt.K(r10, (String) it3.next(), false)) {
                                }
                            }
                        }
                    }
                }
                arrayList6.add(obj9);
            }
            if (!arrayList6.isEmpty()) {
                arrayList5 = arrayList6;
            }
            if (arrayList5.isEmpty()) {
                list = EmptyList.f87280a;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (a aVar2 : CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(26), arrayList5)) {
                    linkedHashMap.put(aVar2.f45874a.f61130a, aVar2);
                }
                ArrayList arrayList7 = new ArrayList();
                c.a(list6, 5, linkedHashMap, arrayList7);
                c.a(gVar.f61138c, 8, linkedHashMap, arrayList7);
                kotlin.sequences.f fVar2 = new kotlin.sequences.f(s.f(CollectionsKt.L(gVar.f61139d), DigitalMenuCandidateSelector$selectCuisineMatches$1.b));
                int i9 = 0;
                loop10: while (fVar2.hasNext()) {
                    String str9 = (String) fVar2.next();
                    if (i9 >= 6 || arrayList7.size() >= 25) {
                        break;
                    }
                    Collection collectionValues = linkedHashMap.values();
                    collectionValues.getClass();
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj10 : collectionValues) {
                        a aVar3 = (a) obj10;
                        String str10 = aVar3.f45874a.f61131c;
                        if ((str10 != null && StringsKt.K(str10, str9, true)) || StringsKt.K(aVar3.f45874a.b, str9, true)) {
                            arrayList8.add(obj10);
                        }
                    }
                    for (a aVar4 : CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(27), arrayList8)) {
                        if (i9 >= 6 || arrayList7.size() >= 25) {
                            break loop10;
                        }
                        linkedHashMap.remove(aVar4.f45874a.f61130a);
                        arrayList7.add(aVar4);
                        i9++;
                    }
                }
                Collection collectionValues2 = linkedHashMap.values();
                collectionValues2.getClass();
                List<a> listE0 = CollectionsKt.E0(collectionValues2);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (a aVar5 : listE0) {
                    String str11 = aVar5.f45874a.f61131c;
                    if (str11 == null || (string = StringsKt.u0(str11).toString()) == null) {
                        obj = "__uncategorised__";
                    } else {
                        String lowerCase2 = string.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        boolean zT = StringsKt.T(lowerCase2);
                        obj = lowerCase2;
                        if (zT) {
                            obj = th;
                        }
                        if (obj == null) {
                            obj = "__uncategorised__";
                        }
                    }
                    Object rVar2 = linkedHashMap2.get(obj);
                    if (rVar2 == null) {
                        rVar2 = new kotlin.collections.r();
                        linkedHashMap2.put(obj, rVar2);
                    }
                    ((kotlin.collections.r) rVar2).addLast(aVar5);
                }
                while (true) {
                    if (arrayList7.size() >= 25 || linkedHashMap2.isEmpty()) {
                        break;
                    }
                    Iterator it4 = linkedHashMap2.entrySet().iterator();
                    for (int i10 = 25; it4.hasNext() && arrayList7.size() < i10; i10 = 25) {
                        Map.Entry entry = (Map.Entry) it4.next();
                        arrayList7.add(((kotlin.collections.r) entry.getValue()).removeFirst());
                        if (((kotlin.collections.r) entry.getValue()).isEmpty()) {
                            it4.remove();
                        }
                    }
                }
                List listW0 = CollectionsKt.w0(arrayList7, 25);
                ArrayList arrayList9 = new ArrayList(b0.q(listW0, 10));
                int i11 = 0;
                for (Object obj11 : listW0) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        a0.p();
                        throw th;
                    }
                    in.swiggy.android.ondevicellm.food.f fVar3 = ((a) obj11).f45874a;
                    Integer numValueOf = Integer.valueOf(i11);
                    String str12 = fVar3.f61130a;
                    String str13 = fVar3.b;
                    String str14 = fVar3.f61131c;
                    Boolean bool = fVar3.f61132d;
                    Integer num = fVar3.f61133e;
                    String str15 = fVar3.f61134f;
                    List list9 = fVar3.f61135g;
                    list9.getClass();
                    arrayList9.add(new in.swiggy.android.ondevicellm.food.f(str12, bool, num, str13, str14, numValueOf, str15, list9));
                    i11 = i12;
                }
                list = arrayList9;
            }
            if (list.isEmpty()) {
                return EmptyList.f87280a;
            }
            List listW1 = CollectionsKt.w0(this.f45877a.b, 8);
            EmptyList emptyList = EmptyList.f87280a;
            int i13 = Calendar.getInstance().get(11);
            if (5 <= i13 && i13 < 11) {
                str = "breakfast";
            } else if (11 > i13 || i13 >= 16) {
                str = (16 > i13 || i13 >= 19) ? "dinner" : "evening snack";
            } else {
                str = "lunch";
            }
            String str16 = str;
            dietaryPreference.getClass();
            listW1.getClass();
            emptyList.getClass();
            in.swiggy.android.ondevicellm.food.j jVar3 = new in.swiggy.android.ondevicellm.food.j(gVar.f61138c, gVar.f61139d, listW1, emptyList, dietaryPreference, gVar.f61142g, str16, gVar.f61143h);
            in.swiggy.android.ondevicellm.core.c cVarA = in.swiggy.android.ondevicellm.core.a.f61098a.a();
            digitalMenuCurationUseCase$curateWithNano$1.f45839a = list;
            digitalMenuCurationUseCase$curateWithNano$1.b = jVar3;
            digitalMenuCurationUseCase$curateWithNano$1.f45840c = cVarA;
            digitalMenuCurationUseCase$curateWithNano$1.f45841d = i2;
            digitalMenuCurationUseCase$curateWithNano$1.f45844g = 1;
            Serializable serializableD = cVarA.d(digitalMenuCurationUseCase$curateWithNano$1);
            if (serializableD != coroutineSingletons) {
                list2 = list;
                obj2 = serializableD;
                jVar = jVar3;
                i3 = i2;
                cVar = cVarA;
            }
            return coroutineSingletons;
            if (!((Boolean) obj2).booleanValue()) {
                return EmptyList.f87280a;
            }
            in.swiggy.android.ondevicellm.core.a aVar6 = in.swiggy.android.ondevicellm.core.a.f61098a;
            digitalMenuCurationUseCase$curateWithNano$1.f45839a = list2;
            digitalMenuCurationUseCase$curateWithNano$1.b = jVar;
            digitalMenuCurationUseCase$curateWithNano$1.f45840c = cVar;
            digitalMenuCurationUseCase$curateWithNano$1.f45841d = i3;
            digitalMenuCurationUseCase$curateWithNano$1.f45844g = 2;
            if (aVar6.c(digitalMenuCurationUseCase$curateWithNano$1) != coroutineSingletons) {
                in.swiggy.android.ondevicellm.food.d dVar2 = new in.swiggy.android.ondevicellm.food.d(cVar);
                ?? r6 = th;
                digitalMenuCurationUseCase$curateWithNano$1.f45839a = r6;
                digitalMenuCurationUseCase$curateWithNano$1.b = r6;
                digitalMenuCurationUseCase$curateWithNano$1.f45840c = r6;
                digitalMenuCurationUseCase$curateWithNano$1.f45841d = i3;
                digitalMenuCurationUseCase$curateWithNano$1.f45844g = 3;
                objA = dVar2.a(jVar, list2, i3, digitalMenuCurationUseCase$curateWithNano$1);
            }
            return coroutineSingletons;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable unused) {
            return EmptyList.f87280a;
        }
    }
}
