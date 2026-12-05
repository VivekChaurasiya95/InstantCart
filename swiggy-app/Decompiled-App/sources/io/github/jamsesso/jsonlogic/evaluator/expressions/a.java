package io.github.jamsesso.jsonlogic.evaluator.expressions;

import com.google.gson.JsonArray;
import io.github.jamsesso.jsonlogic.evaluator.JsonLogicEvaluationException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements io.github.jamsesso.jsonlogic.evaluator.c {
    public static final a b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f85742c = new a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f85743d = new a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f85744e = new a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f85745f = new a(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f85746g = new a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85747a;

    public /* synthetic */ a(int i2) {
        this.f85747a = i2;
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final Object a(io.github.jamsesso.jsonlogic.evaluator.b bVar, io.github.jamsesso.jsonlogic.ast.a aVar, Object obj, String str) throws JsonLogicEvaluationException {
        ArrayList arrayList;
        List list;
        ArrayList arrayList2;
        List list2;
        ArrayList arrayList3;
        List list3;
        ArrayList arrayList4;
        List list4;
        int i2 = 0;
        switch (this.f85747a) {
            case 0:
                if (aVar.f85731a.size() != 2) {
                    throw new JsonLogicEvaluationException("all expects exactly 2 arguments");
                }
                Object objA = bVar.a(aVar.get(0), obj, str.concat("[0]"));
                if (objA == null) {
                    return Boolean.FALSE;
                }
                if (!io.github.jamsesso.jsonlogic.utils.a.a(objA)) {
                    throw new JsonLogicEvaluationException("first argument to all must be a valid array");
                }
                if (objA instanceof List) {
                    list = (List) ((List) objA).stream().map(new com.google.common.collect.d(4)).collect(Collectors.toList());
                } else {
                    if (objA.getClass().isArray()) {
                        arrayList = new ArrayList();
                        while (i2 < Array.getLength(objA)) {
                            arrayList.add(i2, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(objA, i2)));
                            i2++;
                        }
                    } else if (objA instanceof JsonArray) {
                        list = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) objA);
                    } else {
                        if (!(objA instanceof Iterable)) {
                            com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                            return null;
                        }
                        arrayList = new ArrayList();
                        Iterator it = ((Iterable) objA).iterator();
                        while (it.hasNext()) {
                            arrayList.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it.next()));
                        }
                    }
                    list = arrayList;
                }
                if (list.size() < 1) {
                    return Boolean.FALSE;
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (!in.swiggy.android.track.views.c.f(bVar.a(aVar.get(1), it2.next(), String.format("%s[%d]", str, 1)))) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            case 1:
                if (aVar.f85731a.size() != 2) {
                    throw new JsonLogicEvaluationException("filter expects exactly 2 arguments");
                }
                Object objA2 = bVar.a(aVar.get(0), obj, str.concat("[0]"));
                if (!io.github.jamsesso.jsonlogic.utils.a.a(objA2)) {
                    throw new JsonLogicEvaluationException("first argument to filter must be a valid array");
                }
                ArrayList arrayList5 = new ArrayList();
                if (objA2 instanceof List) {
                    list2 = (List) ((List) objA2).stream().map(new com.google.common.collect.d(4)).collect(Collectors.toList());
                } else {
                    if (objA2 != null && objA2.getClass().isArray()) {
                        arrayList2 = new ArrayList();
                        while (i2 < Array.getLength(objA2)) {
                            arrayList2.add(i2, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(objA2, i2)));
                            i2++;
                        }
                    } else if (objA2 instanceof JsonArray) {
                        list2 = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) objA2);
                    } else {
                        if (!(objA2 instanceof Iterable)) {
                            com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                            return null;
                        }
                        arrayList2 = new ArrayList();
                        Iterator it3 = ((Iterable) objA2).iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it3.next()));
                        }
                    }
                    list2 = arrayList2;
                }
                for (Object obj2 : list2) {
                    if (in.swiggy.android.track.views.c.f(bVar.a(aVar.get(1), obj2, str.concat("[1]")))) {
                        arrayList5.add(obj2);
                    }
                }
                return arrayList5;
            case 2:
                return Boolean.valueOf(!((Boolean) c.f85753c.a(bVar, aVar, obj, str)).booleanValue());
            case 3:
                if (aVar.f85731a.size() != 2) {
                    throw new JsonLogicEvaluationException("map expects exactly 2 arguments");
                }
                Object objA3 = bVar.a(aVar.get(0), obj, str.concat("[0]"));
                if (!io.github.jamsesso.jsonlogic.utils.a.a(objA3)) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList6 = new ArrayList();
                if (objA3 instanceof List) {
                    list3 = (List) ((List) objA3).stream().map(new com.google.common.collect.d(4)).collect(Collectors.toList());
                } else {
                    if (objA3 != null && objA3.getClass().isArray()) {
                        arrayList3 = new ArrayList();
                        while (i2 < Array.getLength(objA3)) {
                            arrayList3.add(i2, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(objA3, i2)));
                            i2++;
                        }
                    } else if (objA3 instanceof JsonArray) {
                        list3 = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) objA3);
                    } else {
                        if (!(objA3 instanceof Iterable)) {
                            com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                            return null;
                        }
                        arrayList3 = new ArrayList();
                        Iterator it4 = ((Iterable) objA3).iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it4.next()));
                        }
                    }
                    list3 = arrayList3;
                }
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    arrayList6.add(bVar.a(aVar.get(1), it5.next(), str.concat("[1]")));
                }
                return arrayList6;
            case 4:
                if (aVar.f85731a.size() != 3) {
                    throw new JsonLogicEvaluationException("reduce expects exactly 3 arguments");
                }
                Object objA4 = bVar.a(aVar.get(0), obj, str.concat("[0]"));
                Object objA5 = bVar.a(aVar.get(2), obj, str.concat("[2]"));
                if (!io.github.jamsesso.jsonlogic.utils.a.a(objA4)) {
                    return objA5;
                }
                HashMap map = new HashMap();
                map.put("accumulator", objA5);
                if (objA4 instanceof List) {
                    list4 = (List) ((List) objA4).stream().map(new com.google.common.collect.d(4)).collect(Collectors.toList());
                } else {
                    if (objA4 != null && objA4.getClass().isArray()) {
                        arrayList4 = new ArrayList();
                        while (i2 < Array.getLength(objA4)) {
                            arrayList4.add(i2, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(objA4, i2)));
                            i2++;
                        }
                    } else if (objA4 instanceof JsonArray) {
                        list4 = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) objA4);
                    } else {
                        if (!(objA4 instanceof Iterable)) {
                            com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                            return null;
                        }
                        arrayList4 = new ArrayList();
                        Iterator it6 = ((Iterable) objA4).iterator();
                        while (it6.hasNext()) {
                            arrayList4.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it6.next()));
                        }
                    }
                    list4 = arrayList4;
                }
                Iterator it7 = list4.iterator();
                while (it7.hasNext()) {
                    map.put("current", it7.next());
                    map.put("accumulator", bVar.a(aVar.get(1), map, str.concat("[1]")));
                }
                return map.get("accumulator");
            default:
                return Boolean.valueOf(!((Boolean) c.f85756f.a(bVar, aVar, obj, str)).booleanValue());
        }
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        switch (this.f85747a) {
            case 0:
                return "all";
            case 1:
                return "filter";
            case 2:
                return "!=";
            case 3:
                return "map";
            case 4:
                return "reduce";
            default:
                return "!==";
        }
    }
}
