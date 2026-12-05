package com.swiggy.android.dw.state;

import androidx.work.impl.model.p;
import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.ThemePropertyType;
import com.swiggy.android.dw.schema.model.v2.d1;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.l;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.n0;
import com.swiggy.android.dw.schema.model.v2.p1;
import com.swiggy.android.dw.schema.model.v2.s1;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.properties.n6;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.json.a f26335a = kotlinx.serialization.json.b.f88604d;

    public static final e a(s1 s1Var, String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (str != null) {
            if (!linkedHashSet.add(str)) {
                return new e(CollectionsKt.k0(str, arrayList), true, false);
            }
            arrayList.add(str);
            if (arrayList.size() > 32) {
                return new e(arrayList, false, true);
            }
            p1 p1Var = (p1) s1Var.b.get(str);
            str = p1Var != null ? p1Var.f26082a : null;
        }
        return new e(arrayList, false, false);
    }

    public static final ArrayList b(l lVar) {
        kotlinx.serialization.json.l lVarC = f26335a.c(l.Companion.serializer(), l.a(lVar, null, null, 31));
        ArrayList arrayList = new ArrayList();
        c(arrayList, lVarC, "$", false);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(ArrayList arrayList, kotlinx.serialization.json.l lVar, String str, boolean z) {
        if (lVar instanceof z) {
            Object obj = ((z) lVar).get("type");
            d0 d0Var = obj instanceof d0 ? (d0) obj : null;
            String strF = d0Var != null ? m.f(d0Var) : null;
            for (Map.Entry entry : ((Map) lVar).entrySet()) {
                String str2 = (String) entry.getKey();
                c(arrayList, (kotlinx.serialization.json.l) entry.getValue(), w.m(str, CLConstants.DOT_SALT_DELIMETER, f(str2)), e(strF, str2, str));
            }
            return;
        }
        int i2 = 0;
        if (lVar instanceof kotlinx.serialization.json.d) {
            for (Object obj2 : (Iterable) lVar) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                c(arrayList, (kotlinx.serialization.json.l) obj2, str + "[" + i2 + "]", z);
                i2 = i3;
            }
            return;
        }
        if (!(lVar instanceof d0)) {
            if (Intrinsics.e(lVar, kotlinx.serialization.json.w.INSTANCE)) {
                return;
            }
            p.j();
        } else if (z) {
            d0 d0Var2 = (d0) lVar;
            if (d0Var2.b()) {
                String strA = d0Var2.a();
                Regex regex = n6.f26230a;
                strA.getClass();
                if (n6.a(strA) == null && !x.x(strA, "$theme.", false)) {
                    return;
                }
                arrayList.add(new Pair(str, strA));
            }
        }
    }

    public static final b d(s1 s1Var, String str) {
        d1 d1Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = a(s1Var, str).f26327a.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) s1Var.b.get((String) it.next());
            if (p1Var != null && (d1Var = p1Var.f26083c) != null) {
                for (Map.Entry entry : d1Var.f26013a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (!linkedHashMap.containsKey(str2)) {
                        linkedHashMap.put(str2, str3);
                    }
                }
            }
        }
        return new b(linkedHashMap);
    }

    public static final boolean e(String str, String str2, String str3) {
        return (Intrinsics.e(str, "solid") && str2.equals("c")) || (Intrinsics.e(str, "lingra") && kotlin.collections.x.U(new String[]{"sc", "ec"}).contains(str2)) || ((Intrinsics.e(str, "lingrav2") && str2.equals("cl")) || ((Intrinsics.e(str, "brs") && str2.equals("c")) || ((Intrinsics.e(str, "brg") && str2.equals("cl")) || ((Intrinsics.e(str, "s") && str2.equals("c")) || ((Intrinsics.e(str, "c") && str2.equals("src")) || ((Intrinsics.e(str, "rating") && str2.equals("ti")) || ((str != null && x.p(str, "ViewEffect.HolographicEffect", false) && str2.equals("hc")) || (str2.equals("tc") && x.p(str3, ".sty", false) && StringsKt.K(str3, ".hglt[", false)))))))));
    }

    public static final String f(String str) {
        return androidx.compose.ui.unit.a.C("[A-Za-z_][A-Za-z0-9_]*", str) ? str : w.D("['", x.t(str, "'", "\\'", false), "']");
    }

    public static final m1 g(m1 m1Var) {
        if (m1Var instanceof h0) {
            return ((h0) m1Var).d();
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.i) {
            com.swiggy.android.dw.schema.model.v2.i iVar = (com.swiggy.android.dw.schema.model.v2.i) m1Var;
            List<com.swiggy.android.dw.schema.model.v2.c> list = iVar.f26045e;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (com.swiggy.android.dw.schema.model.v2.c cVar : list) {
                arrayList.add(com.swiggy.android.dw.schema.model.v2.c.c(cVar, g(cVar.b)));
            }
            return com.swiggy.android.dw.schema.model.v2.i.d(iVar, null, null, arrayList, 3);
        }
        if (!(m1Var instanceof t0)) {
            return m1Var;
        }
        t0 t0Var = (t0) m1Var;
        List<n0> list2 = t0Var.f26114e;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (n0 n0Var : list2) {
            arrayList2.add(n0.c(n0Var, g(n0Var.b)));
        }
        return t0.d(t0Var, null, null, arrayList2, 0, 0, 27);
    }

    public static final h h(l lVar, b bVar, r rVar, String str, ArrayList arrayList) {
        KSerializer kSerializerSerializer = l.Companion.serializer();
        l lVarA = l.a(lVar, null, null, 15);
        kotlinx.serialization.json.a aVar = f26335a;
        kotlinx.serialization.json.l lVarI = i(aVar.c(kSerializerSerializer, lVarA), bVar, rVar, arrayList, "$", false);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((f) it.next()).f26329a != ThemeIssueKind.UNKNOWN_THEME_SELECTION) {
                    return new h(null, str, CollectionsKt.E0(CollectionsKt.H0(arrayList)));
                }
            }
        }
        l lVar2 = (l) aVar.a(l.Companion.serializer(), lVarI);
        return new h(l.a(lVar2, g(lVar2.f26066d), null, 55), str, CollectionsKt.E0(CollectionsKt.H0(arrayList)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kotlinx.serialization.json.l i(kotlinx.serialization.json.l lVar, b bVar, r rVar, ArrayList arrayList, String str, boolean z) {
        d0 d0VarC;
        String str2 = null;
        if (lVar instanceof z) {
            z zVar = (z) lVar;
            Set<Map.Entry> setEntrySet = zVar.f88705a.entrySet();
            int iA = o0.a(b0.q(setEntrySet, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Map.Entry entry : setEntrySet) {
                String str3 = (String) entry.getKey();
                kotlinx.serialization.json.l lVar2 = (kotlinx.serialization.json.l) entry.getValue();
                String strM = w.m(str, CLConstants.DOT_SALT_DELIMETER, f(str3));
                Object obj = zVar.get("type");
                d0 d0Var = obj instanceof d0 ? (d0) obj : null;
                b bVar2 = bVar;
                linkedHashMap.put(str3, i(lVar2, bVar2, rVar, arrayList, strM, e(d0Var != null ? m.f(d0Var) : null, str3, str)));
                bVar = bVar2;
            }
            return new z(linkedHashMap);
        }
        int i2 = 0;
        if (lVar instanceof kotlinx.serialization.json.d) {
            Iterable iterable = (Iterable) lVar;
            ArrayList arrayList2 = new ArrayList(b0.q(iterable, 10));
            for (Object obj2 : iterable) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                arrayList2.add(i((kotlinx.serialization.json.l) obj2, bVar, rVar, arrayList, str + "[" + i2 + "]", z));
                i2 = i3;
            }
            return new kotlinx.serialization.json.d(arrayList2);
        }
        if (!(lVar instanceof d0)) {
            if (Intrinsics.e(lVar, kotlinx.serialization.json.w.INSTANCE)) {
                return lVar;
            }
            p.j();
            return null;
        }
        d0 d0Var2 = (d0) lVar;
        if (d0Var2.b() && z) {
            String strA = d0Var2.a();
            Regex regex = n6.f26230a;
            strA.getClass();
            Pair pairA = n6.a(strA);
            String str4 = pairA != null ? (String) pairA.b : null;
            if (str4 != null) {
                Pair pairA2 = n6.a(strA);
                if ((pairA2 != null ? (ThemePropertyType) pairA2.f87263a : null) != ThemePropertyType.COLOR_REF) {
                    String str5 = (String) bVar.f26320a.get(str4);
                    if (str5 != null && (d0VarC = m.c(str5)) != null) {
                        return d0VarC;
                    }
                    arrayList.add(new f(ThemeIssueKind.UNRESOLVED_REFERENCE, str, w.D("Theme color '", str4, "' is not defined in the active cascade.")));
                    return d0Var2;
                }
                if (rVar != null) {
                    if (in.swiggy.android.dlsutils.e.i(str4)) {
                        try {
                            str2 = (String) ((in.swiggy.android.dynamicwidget.common.theme.a) rVar.b).invoke(Integer.valueOf(in.swiggy.android.dlsutils.e.f(str4, "button_background_primary")));
                        } catch (Exception e2) {
                            rVar.l(str4, "attribute_resolution_failed", e2);
                        }
                    } else {
                        rVar.l(str4, "unknown_token", new IllegalArgumentException("Unknown DW color token: ".concat(str4)));
                    }
                }
                if (str2 == null) {
                    arrayList.add(new f(ThemeIssueKind.UNRESOLVED_REFERENCE, str, w.D("Consumer color '", str4, "' was not provided by the host app.")));
                    return d0Var2;
                }
                if (androidx.compose.ui.unit.a.C("#[0-9a-fA-F]{6}|#[0-9a-fA-F]{8}", str2)) {
                    return m.c(str2);
                }
                arrayList.add(new f(ThemeIssueKind.INVALID_COLOR, str, androidx.camera.camera2.internal.l.q("Consumer color '", str4, "' must be a literal #RRGGBB or #AARRGGBB value, got '", str2, "'.")));
                return d0Var2;
            }
            if (x.x(strA, "$theme.", false)) {
                arrayList.add(new f(ThemeIssueKind.INVALID_REFERENCE, str, w.D("Invalid theme reference '", strA, "'.")));
            }
        }
        return d0Var2;
    }

    public static final String j(String str, String str2) {
        return w.n("$.th.v.", f(str), CLConstants.DOT_SALT_DELIMETER, str2);
    }
}
