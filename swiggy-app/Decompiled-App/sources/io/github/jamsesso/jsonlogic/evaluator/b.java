package io.github.jamsesso.jsonlogic.evaluator;

import androidx.collection.i;
import com.google.common.collect.d;
import com.google.gson.JsonArray;
import defpackage.w;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import io.github.jamsesso.jsonlogic.ast.e;
import io.github.jamsesso.jsonlogic.ast.f;
import io.github.jamsesso.jsonlogic.ast.h;
import io.github.jamsesso.jsonlogic.ast.j;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f85741a;

    public b(i iVar, byte[][] bArr) {
        if (iVar == null) {
            com.google.gson.internal.c.s("params == null");
            throw null;
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2 == null) {
                com.google.gson.internal.c.s("publicKey byte array == null");
                throw null;
            }
        }
        if (bArr.length != iVar.f2147d) {
            com.google.gson.internal.c.t("wrong publicKey size");
            throw null;
        }
        for (byte[] bArr3 : bArr) {
            if (bArr3.length != iVar.b) {
                com.google.gson.internal.c.t("wrong publicKey format");
                throw null;
            }
        }
        this.f85741a = o.r(bArr);
    }

    public static Object c(Object obj) {
        return obj instanceof Number ? Double.valueOf(((Number) obj).doubleValue()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v25, types: [java.util.List] */
    public Object a(io.github.jamsesso.jsonlogic.ast.c cVar, Object obj, String str) throws JsonLogicEvaluationException {
        ArrayList arrayList;
        List list;
        ?? arrayList2;
        int i2 = a.f85740a[cVar.getType().ordinal()];
        if (i2 == 1) {
            h hVar = (h) cVar;
            return a.b[hVar.a().ordinal()] != 1 ? hVar.getValue() : Double.valueOf(((e) hVar).f85735a.doubleValue());
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return b((io.github.jamsesso.jsonlogic.ast.a) cVar, obj, str);
            }
            f fVar = (f) cVar;
            Map map = (Map) this.f85741a;
            String str2 = fVar.f85736a;
            c cVar2 = (c) map.get(str2);
            if (cVar2 != null) {
                return cVar2.a(this, fVar.b, obj, w.m(str, CLConstants.DOT_SALT_DELIMETER, str2));
            }
            throw new JsonLogicEvaluationException(w.D("Undefined operation '", str2, "'"));
        }
        j jVar = (j) cVar;
        io.github.jamsesso.jsonlogic.ast.c cVar3 = jVar.b;
        String strConcat = str.concat(".var");
        Object objA = a(cVar3, null, strConcat.concat("[1]"));
        if (obj != null) {
            Object objA2 = a(jVar.f85739a, obj, strConcat.concat("[0]"));
            int i3 = 4;
            if (objA2 == null) {
                return Optional.of(obj).map(new d(i3)).orElse(a(cVar3, null, strConcat.concat("[1]")));
            }
            if (!(objA2 instanceof Number)) {
                if (!(objA2 instanceof String)) {
                    throw new JsonLogicEvaluationException("var first argument must be null, number, or string");
                }
                String str3 = (String) objA2;
                if (str3.isEmpty()) {
                    return obj;
                }
                for (String str4 : str3.split("\\.")) {
                    if (io.github.jamsesso.jsonlogic.utils.a.a(obj)) {
                        if (obj instanceof List) {
                            list = (List) ((List) obj).stream().map(new d(i3)).collect(Collectors.toList());
                        } else {
                            if (obj.getClass().isArray()) {
                                arrayList = new ArrayList();
                                for (int i4 = 0; i4 < Array.getLength(obj); i4++) {
                                    arrayList.add(i4, c(Array.get(obj, i4)));
                                }
                            } else if (obj instanceof JsonArray) {
                                list = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) obj);
                            } else {
                                if (!(obj instanceof Iterable)) {
                                    com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                                    return null;
                                }
                                arrayList = new ArrayList();
                                Iterator it = ((Iterable) obj).iterator();
                                while (it.hasNext()) {
                                    arrayList.add(c(it.next()));
                                }
                            }
                            list = arrayList;
                        }
                        try {
                            int i5 = Integer.parseInt(str4);
                            if (i5 < 0 || i5 >= list.size()) {
                                obj = null;
                            } else {
                                obj = c(list.get(i5));
                            }
                        } catch (NumberFormatException e2) {
                            throw new JsonLogicEvaluationException(e2);
                        }
                    } else if (obj instanceof Map) {
                        obj = c(((Map) obj).get(str4));
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                    }
                }
                return obj;
            }
            int iIntValue = ((Number) objA2).intValue();
            if (io.github.jamsesso.jsonlogic.utils.a.a(obj)) {
                if (obj instanceof List) {
                    arrayList2 = (List) ((List) obj).stream().map(new d(i3)).collect(Collectors.toList());
                } else if (obj.getClass().isArray()) {
                    arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < Array.getLength(obj); i6++) {
                        arrayList2.add(i6, c(Array.get(obj, i6)));
                    }
                } else if (obj instanceof JsonArray) {
                    arrayList2 = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) obj);
                } else {
                    if (!(obj instanceof Iterable)) {
                        com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                        return null;
                    }
                    arrayList2 = new ArrayList();
                    Iterator it2 = ((Iterable) obj).iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(c(it2.next()));
                    }
                }
                if (iIntValue >= 0 && iIntValue < arrayList2.size()) {
                    return c(arrayList2.get(iIntValue));
                }
            }
        }
        return objA;
    }

    public ArrayList b(io.github.jamsesso.jsonlogic.ast.a aVar, Object obj, String str) {
        ArrayList arrayList = new ArrayList(aVar.f85731a.size());
        Iterator it = aVar.f85731a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(a((io.github.jamsesso.jsonlogic.ast.c) it.next(), obj, String.format("%s[%d]", str, Integer.valueOf(i2))));
            i2++;
        }
        return arrayList;
    }

    public b(Node node) {
        node.getClass();
        this.f85741a = node;
    }

    public b(ConcurrentHashMap concurrentHashMap) {
        this.f85741a = Collections.unmodifiableMap(concurrentHashMap);
    }

    public b(org.mobilenativefoundation.store.store5.a aVar) {
        this.f85741a = aVar;
    }
}
