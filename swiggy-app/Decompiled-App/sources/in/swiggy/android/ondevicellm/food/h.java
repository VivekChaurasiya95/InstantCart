package in.swiggy.android.ondevicellm.food;

import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.r;
import kotlin.collections.t0;
import kotlin.collections.u0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f61145a = new h();
    public static final List b = a0.j("spicy", "chilli", "chili", "pepper", "hot", "schezwan", "szechuan", "mirch", "65");

    public static g b(List list) {
        String str;
        String strB0;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (list.isEmpty()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            EmptyList emptyList = EmptyList.f87280a;
            return new g(jCurrentTimeMillis2, 0, emptyList, emptyList, null, null, null, null, TasteProfileSource.HEURISTIC);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List list2 = list;
        Iterator it = list2.iterator();
        double d3 = 0.0d;
        double d4 = 0.0d;
        while (true) {
            if (!it.hasNext()) {
                double d5 = d2;
                List listW0 = CollectionsKt.w0(CollectionsKt.s0(new in.swiggy.android.feature.address.a(8), linkedHashMap.entrySet()), 12);
                ArrayList<String> arrayList = new ArrayList(b0.q(listW0, 10));
                Iterator it2 = listW0.iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it2.next()).getKey());
                }
                List listW1 = CollectionsKt.w0(CollectionsKt.s0(new in.swiggy.android.feature.address.a(9), linkedHashMap2.entrySet()), 6);
                ArrayList arrayList2 = new ArrayList(b0.q(listW1, 10));
                Iterator it3 = listW1.iterator();
                while (it3.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it3.next()).getKey());
                }
                double d6 = d4 + d3;
                Float fValueOf = d6 > d5 ? Float.valueOf((float) (d3 / d6)) : null;
                int i2 = 0;
                if (!arrayList.isEmpty()) {
                    for (String str2 : arrayList) {
                        List list3 = b;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it4 = list3.iterator();
                            while (it4.hasNext()) {
                                if (StringsKt.K(str2, (String) it4.next(), true)) {
                                    i2++;
                                    if (i2 >= 0) {
                                        break;
                                    }
                                    a0.o();
                                    throw null;
                                }
                            }
                        }
                    }
                }
                if (i2 >= 3) {
                    str = "spicy";
                } else if (i2 >= 1) {
                    str = "medium";
                } else {
                    str = !arrayList.isEmpty() ? "mild" : null;
                }
                if (arrayList.isEmpty()) {
                    strB0 = null;
                } else {
                    ListBuilder listBuilderB = z.b();
                    if (!arrayList2.isEmpty()) {
                        listBuilderB.add("prefers ".concat(CollectionsKt.b0(CollectionsKt.w0(arrayList2, 2), " & ", null, null, null, 62)));
                    }
                    listBuilderB.add("often orders ".concat(CollectionsKt.b0(CollectionsKt.w0(arrayList, 3), ", ", null, null, null, 62)));
                    if (fValueOf != null) {
                        float fFloatValue = fValueOf.floatValue();
                        if (fFloatValue >= 0.75f) {
                            listBuilderB.add("mostly vegetarian");
                        } else if (fFloatValue <= 0.25f) {
                            listBuilderB.add("mostly non-vegetarian");
                        }
                    }
                    if (str != null) {
                        listBuilderB.add(str.concat(" spice tolerance"));
                    }
                    strB0 = CollectionsKt.b0(z.a(listBuilderB), ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, null, null, null, 62);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    String str3 = ((b) it5.next()).f61125g;
                    if (str3 == null || StringsKt.T(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        arrayList3.add(str3);
                    }
                }
                int size = CollectionsKt.E0(CollectionsKt.H0(arrayList3)).size();
                if (size <= 0) {
                    ArrayList arrayList4 = new ArrayList(b0.q(list2, 10));
                    Iterator it6 = list2.iterator();
                    while (it6.hasNext()) {
                        arrayList4.add(Long.valueOf(((b) it6.next()).f61122d));
                    }
                    size = CollectionsKt.E0(CollectionsKt.H0(arrayList4)).size();
                }
                return new g(jCurrentTimeMillis3, size, arrayList, arrayList2, fValueOf, null, str, strB0, TasteProfileSource.HEURISTIC);
            }
            b bVar = (b) it.next();
            double d7 = d2;
            long j2 = bVar.f61122d;
            double d8 = 1.0d;
            if (j2 > 0) {
                long j3 = jCurrentTimeMillis - j2;
                if ((j3 >= 0 ? j3 : 0L) <= 604800) {
                    d8 = 2.0d;
                }
            }
            int i3 = bVar.f61121c;
            double d9 = d8 * ((double) (i3 >= 1 ? i3 : 1));
            String string = StringsKt.u0(bVar.f61120a).toString();
            if (string.length() > 0) {
                linkedHashMap.put(string, Double.valueOf(((Number) linkedHashMap.getOrDefault(string, dValueOf)).doubleValue() + d9));
            }
            List list4 = bVar.f61124f;
            ArrayList<String> arrayList5 = new ArrayList();
            for (Object obj : list4) {
                if (!StringsKt.T((String) obj)) {
                    arrayList5.add(obj);
                }
            }
            for (String str4 : arrayList5) {
                linkedHashMap2.put(str4, Double.valueOf(((Number) linkedHashMap2.getOrDefault(str4, dValueOf)).doubleValue() + d9));
            }
            Boolean bool = bVar.b;
            if (Intrinsics.e(bool, Boolean.TRUE)) {
                d3 += d9;
            } else if (Intrinsics.e(bool, Boolean.FALSE)) {
                d4 += d9;
            } else if (bool != null) {
                p.j();
                return null;
            }
            d2 = d7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0228  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x020d A[EDGE_INSN: B:132:0x020d->B:100:0x020d BREAK  A[LOOP:1: B:93:0x01ef->B:99:0x0209], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:60:0x0174  */
    /* JADX WARN: Code duplicated, block: B:63:0x0188  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190  */
    /* JADX WARN: Code duplicated, block: B:66:0x0194  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:97:0x0206  */
    /* JADX WARN: Code duplicated, block: B:98:0x0208  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0112, code lost:
    
        if (r2 == r4) goto L40;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00e5, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(g gVar, in.swiggy.android.ondevicellm.core.c cVar, ContinuationImpl continuationImpl) {
        TasteProfileGenerator$enrichWithLlm$1 tasteProfileGenerator$enrichWithLlm$1;
        Object obj;
        g gVar2;
        in.swiggy.android.ondevicellm.core.c cVar2;
        StringBuilder sb;
        Float f2;
        Object obj2;
        Object obj3;
        r rVar;
        List listE0;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        Object failure;
        StringBuilder sb2;
        Iterator it;
        ListIterator listIterator;
        char c2;
        char cCharAt;
        boolean z3;
        Object failure2;
        g gVar3 = gVar;
        in.swiggy.android.ondevicellm.core.c cVar3 = cVar;
        if (continuationImpl instanceof TasteProfileGenerator$enrichWithLlm$1) {
            tasteProfileGenerator$enrichWithLlm$1 = (TasteProfileGenerator$enrichWithLlm$1) continuationImpl;
            int i5 = tasteProfileGenerator$enrichWithLlm$1.f61115e;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                tasteProfileGenerator$enrichWithLlm$1.f61115e = i5 - Integer.MIN_VALUE;
            } else {
                tasteProfileGenerator$enrichWithLlm$1 = new TasteProfileGenerator$enrichWithLlm$1(this, continuationImpl);
            }
        } else {
            tasteProfileGenerator$enrichWithLlm$1 = new TasteProfileGenerator$enrichWithLlm$1(this, continuationImpl);
        }
        Object obj4 = tasteProfileGenerator$enrichWithLlm$1.f61113c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = tasteProfileGenerator$enrichWithLlm$1.f61115e;
        boolean z4 = true;
        JSONObject jSONObject = null;
        if (i6 == 0) {
            l.b(obj4);
            if (gVar3.b == 0) {
                return gVar3;
            }
            tasteProfileGenerator$enrichWithLlm$1.f61112a = gVar3;
            tasteProfileGenerator$enrichWithLlm$1.b = cVar3;
            tasteProfileGenerator$enrichWithLlm$1.f61115e = 1;
            Serializable serializableD = cVar3.d(tasteProfileGenerator$enrichWithLlm$1);
            obj = serializableD;
            if (serializableD != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i6 == 1) {
            in.swiggy.android.ondevicellm.core.c cVar4 = tasteProfileGenerator$enrichWithLlm$1.b;
            g gVar4 = tasteProfileGenerator$enrichWithLlm$1.f61112a;
            l.b(obj4);
            cVar3 = cVar4;
            gVar3 = gVar4;
            obj = obj4;
        } else if (i6 == 2) {
            cVar2 = tasteProfileGenerator$enrichWithLlm$1.b;
            gVar2 = tasteProfileGenerator$enrichWithLlm$1.f61112a;
            l.b(obj4);
            obj2 = obj4;
            if (!((Boolean) obj2).booleanValue()) {
                return gVar2;
            }
            g gVar5 = gVar2;
            cVar3 = cVar2;
            gVar3 = gVar5;
            sb = new StringBuilder("Summarize this user's food taste in one short sentence and refine spice affinity.\nReturn ONLY JSON: {\"summary\":\"...\",\"spiceAffinity\":\"mild|medium|spicy\"}\n");
            sb.append("top dishes: ".concat(CollectionsKt.b0(CollectionsKt.w0(gVar3.f61138c, 8), null, null, null, null, 63)));
            sb.append('\n');
            sb.append("top cuisines: ".concat(CollectionsKt.b0(CollectionsKt.w0(gVar3.f61139d, 4), null, null, null, null, 63)));
            sb.append('\n');
            f2 = gVar3.f61140e;
            if (f2 != null) {
                sb.append("veg ratio: " + f2.floatValue());
                sb.append('\n');
            }
            TasteProfileGenerator$enrichWithLlm$enriched$1 tasteProfileGenerator$enrichWithLlm$enriched$1 = new TasteProfileGenerator$enrichWithLlm$enriched$1(cVar3, sb.toString(), null);
            tasteProfileGenerator$enrichWithLlm$1.f61112a = gVar3;
            tasteProfileGenerator$enrichWithLlm$1.b = null;
            tasteProfileGenerator$enrichWithLlm$1.f61115e = 3;
            Object objH = f0.h(3000L, tasteProfileGenerator$enrichWithLlm$enriched$1, tasteProfileGenerator$enrichWithLlm$1);
            obj3 = objH;
        } else {
            if (i6 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gVar3 = tasteProfileGenerator$enrichWithLlm$1.f61112a;
            l.b(obj4);
            obj3 = obj4;
        }
        g gVar6 = gVar3;
        String str = (String) obj3;
        if (str != null) {
            String string = StringsKt.u0(StringsKt.Z(StringsKt.X(StringsKt.X(StringsKt.u0(str).toString(), "```json"), "```"), "```")).toString();
            int iQ = StringsKt.Q(string, '{', 0, 6);
            if (iQ >= 0) {
                String strSubstring = string.substring(iQ);
                int iV = StringsKt.V(strSubstring, '}', 0, 6);
                if (iV > 0) {
                    String strSubstring2 = strSubstring.substring(0, iV + 1);
                    try {
                        k kVar = Result.b;
                        failure2 = new JSONObject(strSubstring2);
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure2 = new Result.Failure(th);
                    }
                    boolean z5 = failure2 instanceof Result.Failure;
                    Object obj5 = failure2;
                    if (z5) {
                        obj5 = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) obj5;
                    if (jSONObject2 != null) {
                        jSONObject = jSONObject2;
                    } else {
                        rVar = new r();
                        listE0 = EmptyList.f87280a;
                        i2 = -1;
                        i3 = 0;
                        i4 = 0;
                        z = false;
                        z2 = false;
                        while (i3 < strSubstring.length()) {
                            cCharAt = strSubstring.charAt(i3);
                            int i7 = i4 + 1;
                            if (z) {
                                z = false;
                                z3 = z4;
                            } else {
                                z3 = z4;
                                if (cCharAt != '\\' && z2) {
                                    z = z3;
                                } else if (cCharAt == '\"') {
                                    z2 = !z2;
                                } else if (!z2) {
                                    if (cCharAt != '{' || cCharAt == '[') {
                                        rVar.addLast(Character.valueOf(cCharAt));
                                    } else if (cCharAt == '}' || cCharAt == ']') {
                                        if (!rVar.isEmpty()) {
                                            rVar.removeLast();
                                        }
                                        listE0 = CollectionsKt.E0(rVar);
                                        i2 = i4;
                                    }
                                }
                            }
                            i3++;
                            z4 = z3;
                            i4 = i7;
                            z2 = z2;
                        }
                        if (i2 >= 0 && !listE0.isEmpty()) {
                            sb2 = new StringBuilder();
                            sb2.append((CharSequence) strSubstring, 0, i2 + 1);
                            it = new u0(listE0).iterator();
                            while (true) {
                                listIterator = ((t0) it).f87350a;
                                if (listIterator.hasPrevious()) {
                                    break;
                                }
                                if (((Character) listIterator.previous()).charValue() == '{') {
                                    c2 = '}';
                                } else {
                                    c2 = ']';
                                }
                                sb2.append(c2);
                            }
                            strSubstring = sb2.toString();
                        }
                        try {
                            k kVar3 = Result.b;
                            failure = new JSONObject(strSubstring);
                        } catch (Throwable th2) {
                            k kVar4 = Result.b;
                            failure = new Result.Failure(th2);
                        }
                        jSONObject = (JSONObject) (failure instanceof Result.Failure ? null : failure);
                    }
                } else {
                    rVar = new r();
                    listE0 = EmptyList.f87280a;
                    i2 = -1;
                    i3 = 0;
                    i4 = 0;
                    z = false;
                    z2 = false;
                    while (i3 < strSubstring.length()) {
                        cCharAt = strSubstring.charAt(i3);
                        int i8 = i4 + 1;
                        if (z) {
                            z = false;
                            z3 = z4;
                        } else {
                            z3 = z4;
                            if (cCharAt != '\\') {
                                if (cCharAt == '\"') {
                                    z2 = !z2;
                                } else if (!z2) {
                                    if (cCharAt != '{') {
                                        rVar.addLast(Character.valueOf(cCharAt));
                                    } else {
                                        rVar.addLast(Character.valueOf(cCharAt));
                                    }
                                }
                            } else if (cCharAt == '\"') {
                                z2 = !z2;
                            } else if (!z2) {
                                if (cCharAt != '{') {
                                    rVar.addLast(Character.valueOf(cCharAt));
                                } else {
                                    rVar.addLast(Character.valueOf(cCharAt));
                                }
                            }
                        }
                        i3++;
                        z4 = z3;
                        i4 = i8;
                        z2 = z2;
                    }
                    if (i2 >= 0) {
                        sb2 = new StringBuilder();
                        sb2.append((CharSequence) strSubstring, 0, i2 + 1);
                        it = new u0(listE0).iterator();
                        while (true) {
                            listIterator = ((t0) it).f87350a;
                            if (listIterator.hasPrevious()) {
                                break;
                                break;
                            }
                            if (((Character) listIterator.previous()).charValue() == '{') {
                                c2 = '}';
                            } else {
                                c2 = ']';
                            }
                            sb2.append(c2);
                        }
                        strSubstring = sb2.toString();
                    }
                    k kVar5 = Result.b;
                    failure = new JSONObject(strSubstring);
                    jSONObject = (JSONObject) (failure instanceof Result.Failure ? null : failure);
                }
            }
            if (jSONObject != null) {
                String strOptString = jSONObject.optString(t.TYPE_SUMMARY);
                strOptString.getClass();
                String string2 = StringsKt.u0(strOptString).toString();
                if (string2.length() == 0) {
                    string2 = gVar6.f61143h;
                }
                String str2 = string2;
                String strOptString2 = jSONObject.optString("spiceAffinity");
                strOptString2.getClass();
                String string3 = StringsKt.u0(strOptString2).toString();
                if (string3.length() == 0) {
                    string3 = gVar6.f61142g;
                }
                String str3 = string3;
                TasteProfileSource tasteProfileSource = TasteProfileSource.LLM;
                long j2 = gVar6.f61137a;
                int i9 = gVar6.b;
                List list = gVar6.f61138c;
                List list2 = gVar6.f61139d;
                Float f3 = gVar6.f61140e;
                String str4 = gVar6.f61141f;
                list.getClass();
                list2.getClass();
                tasteProfileSource.getClass();
                return new g(j2, i9, list, list2, f3, str4, str3, str2, tasteProfileSource);
            }
        }
        return gVar6;
        if (((Boolean) obj).booleanValue()) {
            sb = new StringBuilder("Summarize this user's food taste in one short sentence and refine spice affinity.\nReturn ONLY JSON: {\"summary\":\"...\",\"spiceAffinity\":\"mild|medium|spicy\"}\n");
            sb.append("top dishes: ".concat(CollectionsKt.b0(CollectionsKt.w0(gVar3.f61138c, 8), null, null, null, null, 63)));
            sb.append('\n');
            sb.append("top cuisines: ".concat(CollectionsKt.b0(CollectionsKt.w0(gVar3.f61139d, 4), null, null, null, null, 63)));
            sb.append('\n');
            f2 = gVar3.f61140e;
            if (f2 != null) {
                sb.append("veg ratio: " + f2.floatValue());
                sb.append('\n');
            }
            TasteProfileGenerator$enrichWithLlm$enriched$1 tasteProfileGenerator$enrichWithLlm$enriched$2 = new TasteProfileGenerator$enrichWithLlm$enriched$1(cVar3, sb.toString(), null);
            tasteProfileGenerator$enrichWithLlm$1.f61112a = gVar3;
            tasteProfileGenerator$enrichWithLlm$1.b = null;
            tasteProfileGenerator$enrichWithLlm$1.f61115e = 3;
            Object objH2 = f0.h(3000L, tasteProfileGenerator$enrichWithLlm$enriched$2, tasteProfileGenerator$enrichWithLlm$1);
            obj3 = objH2;
        } else {
            tasteProfileGenerator$enrichWithLlm$1.f61112a = gVar3;
            tasteProfileGenerator$enrichWithLlm$1.b = cVar3;
            tasteProfileGenerator$enrichWithLlm$1.f61115e = 2;
            Serializable serializableA = cVar3.a(600000L, tasteProfileGenerator$enrichWithLlm$1);
            if (serializableA != coroutineSingletons) {
                in.swiggy.android.ondevicellm.core.c cVar5 = cVar3;
                gVar2 = gVar3;
                cVar2 = cVar5;
                obj2 = serializableA;
                if (!((Boolean) obj2).booleanValue()) {
                    return gVar2;
                }
                g gVar7 = gVar2;
                cVar3 = cVar2;
                gVar3 = gVar7;
                sb = new StringBuilder("Summarize this user's food taste in one short sentence and refine spice affinity.\nReturn ONLY JSON: {\"summary\":\"...\",\"spiceAffinity\":\"mild|medium|spicy\"}\n");
                sb.append("top dishes: ".concat(CollectionsKt.b0(CollectionsKt.w0(gVar3.f61138c, 8), null, null, null, null, 63)));
                sb.append('\n');
                sb.append("top cuisines: ".concat(CollectionsKt.b0(CollectionsKt.w0(gVar3.f61139d, 4), null, null, null, null, 63)));
                sb.append('\n');
                f2 = gVar3.f61140e;
                if (f2 != null) {
                    sb.append("veg ratio: " + f2.floatValue());
                    sb.append('\n');
                }
                TasteProfileGenerator$enrichWithLlm$enriched$1 tasteProfileGenerator$enrichWithLlm$enriched$3 = new TasteProfileGenerator$enrichWithLlm$enriched$1(cVar3, sb.toString(), null);
                tasteProfileGenerator$enrichWithLlm$1.f61112a = gVar3;
                tasteProfileGenerator$enrichWithLlm$1.b = null;
                tasteProfileGenerator$enrichWithLlm$1.f61115e = 3;
                Object objH3 = f0.h(3000L, tasteProfileGenerator$enrichWithLlm$enriched$3, tasteProfileGenerator$enrichWithLlm$1);
                obj3 = objH3;
            }
        }
        return coroutineSingletons;
    }
}
