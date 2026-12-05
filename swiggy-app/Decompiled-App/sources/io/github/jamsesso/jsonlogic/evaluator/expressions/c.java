package io.github.jamsesso.jsonlogic.evaluator.expressions;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.JsonArray;
import io.github.jamsesso.jsonlogic.evaluator.JsonLogicEvaluationException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements j {
    public static final c b = new c(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f85753c = new c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f85754d = new c(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f85755e = new c(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f85756f = new c(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f85757g = new c(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85758a;

    public /* synthetic */ c(int i2) {
        this.f85758a = i2;
    }

    public static boolean d(Number number, Boolean bool) {
        if (bool.booleanValue()) {
            return number.doubleValue() == 1.0d;
        }
        return number.doubleValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static boolean e(String str, Number number) {
        try {
            if (str.trim().isEmpty()) {
                str = "0";
            }
            return Double.parseDouble(str) == number.doubleValue();
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        switch (this.f85758a) {
            case 0:
                return "cat";
            case 1:
                return "==";
            case 2:
                return "in";
            case 3:
                return "merge";
            case 4:
                return "===";
            default:
                return "substr";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r7 < 0) goto L32;
     */
    @Override // io.github.jamsesso.jsonlogic.evaluator.expressions.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, Object obj) throws JsonLogicEvaluationException {
        ArrayList arrayList;
        List list2;
        int length;
        int iIntValue;
        boolean z = false;
        switch (this.f85758a) {
            case 0:
                return list.stream().map(new com.google.common.collect.d(5)).map(new com.google.common.collect.d(6)).collect(Collectors.joining());
            case 1:
                if (list.size() != 2) {
                    throw new JsonLogicEvaluationException("equality expressions expect exactly 2 arguments");
                }
                Object obj2 = list.get(0);
                Object obj3 = list.get(1);
                if (obj2 == null && obj3 == null) {
                    return Boolean.TRUE;
                }
                if (obj2 == null || obj3 == null) {
                    return Boolean.FALSE;
                }
                boolean z2 = obj2 instanceof Number;
                if (z2 && (obj3 instanceof Number)) {
                    return Boolean.valueOf(Double.valueOf(((Number) obj2).doubleValue()).equals(Double.valueOf(((Number) obj3).doubleValue())));
                }
                if (z2 && (obj3 instanceof String)) {
                    return Boolean.valueOf(e((String) obj3, (Number) obj2));
                }
                if (z2 && (obj3 instanceof Boolean)) {
                    return Boolean.valueOf(d((Number) obj2, (Boolean) obj3));
                }
                boolean z3 = obj2 instanceof String;
                if (z3 && (obj3 instanceof String)) {
                    return Boolean.valueOf(obj2.equals(obj3));
                }
                if (z3 && (obj3 instanceof Number)) {
                    return Boolean.valueOf(e((String) obj2, (Number) obj3));
                }
                if (z3 && (obj3 instanceof Boolean)) {
                    return Boolean.valueOf(in.swiggy.android.track.views.c.f((String) obj2) == ((Boolean) obj3).booleanValue());
                }
                boolean z4 = obj2 instanceof Boolean;
                if (z4 && (obj3 instanceof Boolean)) {
                    return Boolean.valueOf(((Boolean) obj2).booleanValue() == ((Boolean) obj3).booleanValue());
                }
                if (z4 && (obj3 instanceof Number)) {
                    return Boolean.valueOf(d((Number) obj3, (Boolean) obj2));
                }
                if (z4 && (obj3 instanceof String)) {
                    return Boolean.valueOf(in.swiggy.android.track.views.c.f((String) obj3) == ((Boolean) obj2).booleanValue());
                }
                if (!in.swiggy.android.track.views.c.f(obj2) && !in.swiggy.android.track.views.c.f(obj3)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                if (list.size() < 2) {
                    return Boolean.FALSE;
                }
                if (list.get(1) instanceof String) {
                    return list.get(0) == null ? Boolean.FALSE : Boolean.valueOf(((String) list.get(1)).contains(list.get(0).toString()));
                }
                if (!io.github.jamsesso.jsonlogic.utils.a.a(list.get(1))) {
                    return Boolean.FALSE;
                }
                Object obj4 = list.get(1);
                if (obj4 instanceof List) {
                    list2 = (List) ((List) obj4).stream().map(new com.google.common.collect.d(4)).collect(Collectors.toList());
                } else {
                    if (obj4 != null && obj4.getClass().isArray()) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < Array.getLength(obj4); i2++) {
                            arrayList.add(i2, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(obj4, i2)));
                        }
                    } else if (obj4 instanceof JsonArray) {
                        list2 = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) obj4);
                    } else {
                        if (!(obj4 instanceof Iterable)) {
                            com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                            return null;
                        }
                        arrayList = new ArrayList();
                        Iterator it = ((Iterable) obj4).iterator();
                        while (it.hasNext()) {
                            arrayList.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it.next()));
                        }
                    }
                    list2 = arrayList;
                }
                return Boolean.valueOf(list2.contains(list.get(0)));
            case 3:
                return list.stream().map(new com.google.common.collect.d(7)).flatMap(new com.google.common.collect.d(8)).collect(Collectors.toList());
            case 4:
                if (list.size() != 2) {
                    throw new JsonLogicEvaluationException("equality expressions expect exactly 2 arguments");
                }
                Object obj5 = list.get(0);
                Object obj6 = list.get(1);
                if ((obj5 instanceof Number) && (obj6 instanceof Number)) {
                    return Boolean.valueOf(((Number) obj5).doubleValue() == ((Number) obj6).doubleValue());
                }
                if (obj5 == obj6) {
                    return Boolean.TRUE;
                }
                if (obj5 != null && obj5.equals(obj6)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (list.size() < 2 || list.size() > 3) {
                    throw new JsonLogicEvaluationException("substr expects 2 or 3 arguments");
                }
                if (!(list.get(1) instanceof Double)) {
                    throw new JsonLogicEvaluationException("second argument to substr must be a number");
                }
                String string = list.get(0).toString();
                if (list.size() != 2) {
                    if (!(list.get(2) instanceof Double)) {
                        throw new JsonLogicEvaluationException("third argument to substr must be an integer");
                    }
                    int iIntValue2 = ((Double) list.get(1)).intValue();
                    if (iIntValue2 < 0) {
                        iIntValue2 = string.length() + iIntValue2;
                    }
                    int iIntValue3 = ((Double) list.get(2)).intValue();
                    int length2 = iIntValue3 < 0 ? string.length() + iIntValue3 : iIntValue3 + iIntValue2;
                    if (iIntValue2 <= length2 && length2 <= string.length()) {
                        int i3 = iIntValue2;
                        length = length2;
                        iIntValue = i3;
                        return string.substring(iIntValue, length);
                    }
                    return "";
                }
                iIntValue = ((Double) list.get(1)).intValue();
                length = string.length();
                if (iIntValue < 0) {
                    iIntValue += length;
                }
                break;
                break;
        }
    }
}
