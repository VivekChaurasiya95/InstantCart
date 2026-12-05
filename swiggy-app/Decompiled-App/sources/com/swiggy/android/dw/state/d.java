package com.swiggy.android.dw.state;

import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.expression.o;
import com.swiggy.android.dw.expression.p;
import com.swiggy.android.dw.expression.q;
import com.swiggy.android.dw.expression.s;
import com.swiggy.android.dw.expression.t;
import com.swiggy.android.dw.expression.u;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.ThemePropertyType;
import com.swiggy.android.dw.schema.model.v2.d1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.p1;
import com.swiggy.android.dw.schema.model.v2.s1;
import com.swiggy.android.dw.schema.properties.n6;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.u0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.n;
import kotlin.text.x;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;
import org.apache.commons.io.FilenameUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.json.a f26326a = kotlinx.serialization.json.b.f88604d;
    public static final Regex b = new Regex("\\$\\{data\\.([^}]+)\\}");

    public static final String a(u uVar) {
        if (uVar instanceof o) {
            return String.valueOf(((o) uVar).f25452a);
        }
        if (uVar instanceof p) {
            return String.valueOf(((p) uVar).f25453a);
        }
        if (uVar instanceof q) {
            return String.valueOf(((q) uVar).f25454a);
        }
        if (uVar instanceof t) {
            return ((t) uVar).f25457a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final l b(l lVar, z zVar) {
        if (lVar instanceof kotlinx.serialization.json.d) {
            Iterable iterable = (Iterable) lVar;
            ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(b((l) it.next(), zVar));
            }
            return new kotlinx.serialization.json.d(arrayList);
        }
        if (lVar instanceof z) {
            Map map = (Map) lVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), b((l) entry.getValue(), zVar));
            }
            return new z(linkedHashMap);
        }
        if (!(lVar instanceof d0)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        d0 d0Var = (d0) lVar;
        if (!d0Var.b()) {
            return d0Var;
        }
        return m.c(b.g(d0Var.a(), new coil3.disk.a(zVar, 8)));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    public static final String c(com.swiggy.android.dw.schema.model.v2.state.c cVar, String str, z zVar) {
        List list;
        Object objA;
        String str2;
        boolean z;
        boolean zE;
        String str3;
        Object failure;
        if (cVar == null || (list = cVar.f26105c) == null) {
            return str;
        }
        Iterator it = list.iterator();
        while (true) {
            objA = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            com.swiggy.android.dw.schema.model.v2.state.f fVar = (com.swiggy.android.dw.schema.model.v2.state.f) next;
            String str4 = fVar.f26107a;
            String str5 = fVar.b;
            if ((str4 == null || str4.equals(str)) && (Intrinsics.e(str5, cVar.f26104a) || cVar.b.containsKey(str5))) {
                com.swiggy.android.dw.schema.model.v2.state.i iVar = fVar.f26108c;
                String str6 = iVar.f26110a;
                String str7 = iVar.b;
                n nVarE = b.e(str6);
                z = true;
                if (nVarE == null || (str3 = (String) ((u0) nVarE.a()).get(1)) == null) {
                    l lVarE = e(StringsKt.X(iVar.f26110a, "data."), zVar);
                    if (lVarE != null) {
                        objA = lVarE instanceof d0 ? ((d0) lVarE).a() : lVarE.toString();
                    }
                    zE = Intrinsics.e(objA, str7);
                } else {
                    try {
                        k kVar = Result.b;
                        failure = Boolean.valueOf(Intrinsics.e(a(in.swiggy.android.feature.egregiouscart.d.x("data.".concat(str3), f(zVar))), str7));
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (failure instanceof Result.Failure) {
                        failure = obj;
                    }
                    zE = ((Boolean) failure).booleanValue();
                }
                if (!zE) {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                objA = next;
                break;
            }
        }
        com.swiggy.android.dw.schema.model.v2.state.f fVar2 = (com.swiggy.android.dw.schema.model.v2.state.f) objA;
        return (fVar2 == null || (str2 = fVar2.b) == null) ? str : str2;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:119:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:126:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:128:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:131:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:209:0x03df A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.util.List] */
    public static final com.swiggy.android.dw.schema.model.v2.l d(j jVar, com.swiggy.android.dw.schema.model.v2.l lVar, com.swiggy.android.dw.schema.model.v2.state.c cVar, String str, SystemTheme systemTheme, r rVar) {
        m1 m1Var;
        Object failure;
        h hVarH;
        String lowerCase;
        String strName;
        String str2;
        String str3;
        Iterator it;
        Object next;
        Map.Entry entry;
        Map map;
        if (cVar == null || (map = cVar.b) == null || (m1Var = (m1) map.get(jVar.f26336a)) == null) {
            m1Var = lVar.f26066d;
        }
        com.swiggy.android.dw.schema.model.v2.l lVarA = com.swiggy.android.dw.schema.model.v2.l.a(lVar, m1Var, null, 39);
        com.swiggy.android.dw.schema.model.v2.k kVar = com.swiggy.android.dw.schema.model.v2.l.Companion;
        KSerializer kSerializerSerializer = kVar.serializer();
        kotlinx.serialization.json.a aVar = f26326a;
        com.swiggy.android.dw.schema.model.v2.l lVar2 = (com.swiggy.android.dw.schema.model.v2.l) aVar.a(kVar.serializer(), b(aVar.c(kSerializerSerializer, lVarA), jVar.b));
        lVar2.getClass();
        com.swiggy.android.dw.schema.model.v2.l lVarA2 = com.swiggy.android.dw.schema.model.v2.l.a(lVar2, in.swiggy.android.foodcartcommons.services.c.h(lVar2.f26066d, f(jVar.b)), null, 55);
        kotlinx.serialization.json.a aVar2 = i.f26335a;
        s1 s1Var = lVarA2.f26068f;
        if (s1Var == null) {
            try {
                k kVar2 = Result.b;
                failure = i.b(lVarA2);
            } catch (Throwable th) {
                k kVar3 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = EmptyList.f87280a;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            List list = (List) failure;
            ArrayList<Pair> arrayList = new ArrayList();
            for (Object obj2 : list) {
                String str4 = (String) ((Pair) obj2).b;
                Regex regex = n6.f26230a;
                str4.getClass();
                Pair pairA = n6.a(str4);
                if ((pairA != null ? (ThemePropertyType) pairA.f87263a : null) != ThemePropertyType.COLOR_REF) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            for (Pair pair : arrayList) {
                arrayList2.add(new f(ThemeIssueKind.NO_THEME_SET, (String) pair.f87263a, w.D("Theme reference '", (String) pair.b, "' cannot be resolved because the widget has no theme set.")));
            }
            if (!arrayList2.isEmpty()) {
                hVarH = new h(null, null, arrayList2);
            } else if (list.isEmpty()) {
                com.swiggy.android.dw.schema.model.v2.l lVarA3 = com.swiggy.android.dw.schema.model.v2.l.a(lVarA2, null, null, 15);
                hVarH = new h(com.swiggy.android.dw.schema.model.v2.l.a(lVarA3, i.g(lVarA3.f26066d), null, 55), null, EmptyList.f87280a);
            } else {
                hVarH = i.h(lVarA2, new b(p0.c()), rVar, null, new ArrayList());
            }
        } else {
            String str5 = s1Var.f26101a;
            Map map2 = s1Var.b;
            ?? arrayList3 = new ArrayList();
            if (map2.isEmpty()) {
                arrayList3 = kotlin.collections.z.c(new f(ThemeIssueKind.EMPTY_THEME_SET, "$.th.v", "A theme set must contain at least one named theme."));
            } else {
                Regex regex2 = n6.f26230a;
                str5.getClass();
                if (!n6.f26230a.f(str5)) {
                    arrayList3.add(new f(ThemeIssueKind.INVALID_THEME_NAME, "$.th.d", w.D("Invalid default theme name '", str5, "'.")));
                } else if (!map2.containsKey(str5)) {
                    arrayList3.add(new f(ThemeIssueKind.MISSING_DEFAULT_THEME, "$.th.d", w.D("Default theme '", str5, "' is not defined.")));
                }
                for (String str6 : map2.keySet()) {
                    Regex regex3 = n6.f26230a;
                    str6.getClass();
                    if (!n6.f26230a.f(str6)) {
                        arrayList3.add(new f(ThemeIssueKind.INVALID_THEME_NAME, "$.th.v.".concat(i.f(str6)), w.D("Invalid theme name '", str6, "'.")));
                    }
                }
                Set setEntrySet = map2.entrySet();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : setEntrySet) {
                    SystemTheme systemTheme2 = ((p1) ((Map.Entry) obj3).getValue()).b;
                    Object arrayList4 = linkedHashMap.get(systemTheme2);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap.put(systemTheme2, arrayList4);
                    }
                    ((List) arrayList4).add(obj3);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (((SystemTheme) entry2.getKey()) != null) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    SystemTheme systemTheme3 = (SystemTheme) entry3.getKey();
                    if (((List) entry3.getValue()).size() > 1) {
                        ThemeIssueKind themeIssueKind = ThemeIssueKind.DUPLICATE_SYSTEM_THEME;
                        if (systemTheme3 == null || (strName = systemTheme3.name()) == null) {
                            lowerCase = null;
                        } else {
                            lowerCase = strName.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        }
                        arrayList3.add(new f(themeIssueKind, "$.th.v", w.D("More than one theme is tagged for system ", lowerCase, CLConstants.DOT_SALT_DELIMETER)));
                    }
                }
                Iterator it2 = map2.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it2.next();
                    String str7 = (String) entry4.getKey();
                    p1 p1Var = (p1) entry4.getValue();
                    String str8 = p1Var.f26082a;
                    if (str8 != null && !map2.containsKey(str8)) {
                        arrayList3.add(new f(ThemeIssueKind.MISSING_PARENT_THEME, i.j(str7, "p"), androidx.camera.camera2.internal.l.q("Theme '", str7, "' refers to missing parent '", str8, "'.")));
                    }
                    d1 d1Var = p1Var.f26083c;
                    ArrayList arrayList5 = new ArrayList();
                    for (Iterator it3 = d1Var.f26013a.entrySet().iterator(); it3.hasNext(); it3 = it3) {
                        Map.Entry entry5 = (Map.Entry) it3.next();
                        String str9 = (String) entry5.getKey();
                        String str10 = (String) entry5.getValue();
                        Regex regex4 = n6.f26230a;
                        str9.getClass();
                        if (!n6.f26230a.f(str9)) {
                            arrayList5.add(new f(ThemeIssueKind.INVALID_PROPERTY_NAME, w.m(i.j(str7, "v"), ".c.", i.f(str9)), w.D("Invalid color property name '", str9, "'.")));
                        }
                        if (!androidx.compose.ui.unit.a.C("#[0-9a-fA-F]{6}|#[0-9a-fA-F]{8}", str10)) {
                            arrayList5.add(new f(ThemeIssueKind.INVALID_COLOR, w.m(i.j(str7, "v"), ".c.", i.f(str9)), w.D("Color '", str9, "' must be a literal #RRGGBB or #AARRGGBB value.")));
                        }
                    }
                    f0.u(arrayList5, arrayList3);
                    e eVarA = i.a(s1Var, str7);
                    if (eVarA.b) {
                        arrayList3.add(new f(ThemeIssueKind.THEME_CYCLE, i.j(str7, "p"), w.D("Theme parent chain contains a cycle: ", CollectionsKt.b0(eVarA.f26327a, " -> ", null, null, null, 62), CLConstants.DOT_SALT_DELIMETER)));
                    } else if (eVarA.f26328c) {
                        arrayList3.add(new f(ThemeIssueKind.THEME_DEPTH_EXCEEDED, i.j(str7, "p"), "Theme parent chain exceeds the maximum depth of 32."));
                    }
                    it2 = it2;
                    lVarA2 = lVarA2;
                    str5 = str5;
                }
            }
            com.swiggy.android.dw.schema.model.v2.l lVar3 = lVarA2;
            String str11 = str5;
            ArrayList arrayListG0 = CollectionsKt.G0((Collection) arrayList3);
            if (str != null) {
                str3 = str;
                if (!map2.containsKey(str3)) {
                    arrayListG0.add(new f(ThemeIssueKind.UNKNOWN_THEME_SELECTION, "$.th.selection", w.D("Explicit theme '", str3, "' is not defined; falling back to automatic selection.")));
                    if (systemTheme != null) {
                        it = map2.entrySet().iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((p1) ((Map.Entry) next).getValue()).b != systemTheme);
                        entry = (Map.Entry) next;
                        if (entry != null) {
                            str2 = (String) entry.getKey();
                        } else {
                            str2 = null;
                        }
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str3 = str11;
                        if (!map2.containsKey(str3)) {
                            str3 = null;
                        }
                    } else {
                        str3 = str2;
                    }
                }
            } else {
                if (systemTheme != null) {
                    it = map2.entrySet().iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((p1) ((Map.Entry) next).getValue()).b != systemTheme);
                    entry = (Map.Entry) next;
                    if (entry != null) {
                        str2 = (String) entry.getKey();
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str3 = str11;
                    if (!map2.containsKey(str3)) {
                        str3 = null;
                    }
                } else {
                    str3 = str2;
                }
            }
            ArrayList<Pair> arrayListB = i.b(lVar3);
            if (str3 == null) {
                if (!arrayListB.isEmpty()) {
                    if (arrayListG0.isEmpty()) {
                        arrayListG0.add(new f(ThemeIssueKind.UNRESOLVED_REFERENCE, (String) ((Pair) CollectionsKt.U(arrayListB)).f87263a, "No selectable theme is available for resolving theme references."));
                        break;
                    }
                    Iterator it4 = arrayListG0.iterator();
                    do {
                        if (!it4.hasNext()) {
                            arrayListG0.add(new f(ThemeIssueKind.UNRESOLVED_REFERENCE, (String) ((Pair) CollectionsKt.U(arrayListB)).f87263a, "No selectable theme is available for resolving theme references."));
                            break;
                        }
                    } while (((f) it4.next()).f26329a != ThemeIssueKind.EMPTY_THEME_SET);
                }
            } else {
                for (String str12 : map2.keySet()) {
                    b bVarD = i.d(s1Var, str12);
                    for (Pair pair2 : arrayListB) {
                        String str13 = (String) pair2.f87263a;
                        String str14 = (String) pair2.b;
                        Regex regex5 = n6.f26230a;
                        str14.getClass();
                        Pair pairA2 = n6.a(str14);
                        String str15 = pairA2 != null ? (String) pairA2.b : null;
                        if (str15 != null) {
                            Pair pairA3 = n6.a(str14);
                            if ((pairA3 != null ? (ThemePropertyType) pairA3.f87263a : null) != ThemePropertyType.COLOR_REF && !bVarD.f26320a.containsKey(str15)) {
                                arrayListG0.add(new f(ThemeIssueKind.UNRESOLVED_REFERENCE, str13, androidx.camera.camera2.internal.l.q("Theme color '", str15, "' is not defined in the '", str12, "' cascade.")));
                            }
                        } else if (x.x(str14, "$theme.", false)) {
                            arrayListG0.add(new f(ThemeIssueKind.INVALID_REFERENCE, str13, w.D("Invalid theme reference '", str14, "'.")));
                        }
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : arrayListG0) {
                if (((f) obj4).f26329a != ThemeIssueKind.UNKNOWN_THEME_SELECTION) {
                    arrayList6.add(obj4);
                }
            }
            hVarH = arrayList6.isEmpty() ? str3 == null ? new h(null, null, CollectionsKt.E0(CollectionsKt.H0(arrayListG0))) : i.h(lVar3, i.d(s1Var, str3), rVar, str3, arrayListG0) : new h(null, str3, CollectionsKt.E0(CollectionsKt.H0(arrayListG0)));
        }
        return hVarH.f26333a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlinx.serialization.json.z] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.serialization.json.l] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlinx.serialization.json.l] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9, types: [kotlinx.serialization.json.l] */
    public static final l e(String str, z zVar) {
        Integer intOrNull;
        for (String str2 : StringsKt.d0(str, new char[]{FilenameUtils.EXTENSION_SEPARATOR})) {
            zVar = zVar instanceof z ? (l) ((z) zVar).get(str2) : (!(zVar instanceof kotlinx.serialization.json.d) || (intOrNull = StringsKt.toIntOrNull(str2)) == null) ? 0 : (l) CollectionsKt.W(intOrNull.intValue(), (List) zVar);
        }
        return zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final u f(l lVar) {
        if (Intrinsics.e(lVar, kotlinx.serialization.json.w.INSTANCE)) {
            return com.swiggy.android.dw.expression.r.f25455a;
        }
        if (lVar instanceof kotlinx.serialization.json.d) {
            Iterable iterable = (Iterable) lVar;
            ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(f((l) it.next()));
            }
            return new com.swiggy.android.dw.expression.n(arrayList);
        }
        if (lVar instanceof z) {
            Map map = (Map) lVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), f((l) entry.getValue()));
            }
            return new s(linkedHashMap);
        }
        Long lValueOf = null;
        if (!(lVar instanceof d0)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        d0 d0Var = (d0) lVar;
        if (d0Var.b()) {
            return new t(d0Var.a());
        }
        j0 j0Var = m.f88698a;
        Boolean boolB = a0.b(d0Var.a());
        if (boolB != null) {
            return new o(boolB.booleanValue());
        }
        try {
            lValueOf = Long.valueOf(m.m(d0Var));
        } catch (JsonDecodingException unused) {
        }
        return lValueOf != null ? new q(lValueOf.longValue()) : new p(Double.parseDouble(d0Var.a()));
    }
}
