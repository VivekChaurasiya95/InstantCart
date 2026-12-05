package io.github.jamsesso.jsonlogic.evaluator.expressions;

import com.google.gson.JsonArray;
import io.github.jamsesso.jsonlogic.evaluator.JsonLogicEvaluationException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements io.github.jamsesso.jsonlogic.evaluator.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f85748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f85749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f85750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f85751f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85752a;
    public final boolean b;

    static {
        int i2 = 0;
        f85748c = new b(true, i2);
        f85749d = new b(false, i2);
        int i3 = 1;
        f85750e = new b(true, i3);
        f85751f = new b(false, i3);
    }

    public /* synthetic */ b(boolean z, int i2) {
        this.f85752a = i2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.util.List] */
    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final Object a(io.github.jamsesso.jsonlogic.evaluator.b bVar, io.github.jamsesso.jsonlogic.ast.a aVar, Object obj, String str) throws JsonLogicEvaluationException {
        ?? arrayList;
        int i2 = this.f85752a;
        int i3 = 0;
        Object objA = null;
        boolean z = this.b;
        switch (i2) {
            case 0:
                if (aVar.f85731a.size() != 2) {
                    throw new JsonLogicEvaluationException(b().concat(" expects exactly 2 arguments"));
                }
                Object objA2 = bVar.a(aVar.get(0), obj, str.concat("[0]"));
                if (objA2 == null) {
                    return z ? Boolean.FALSE : Boolean.TRUE;
                }
                if (!io.github.jamsesso.jsonlogic.utils.a.a(objA2)) {
                    throw new JsonLogicEvaluationException("first argument to " + b() + " must be a valid array");
                }
                if (objA2 instanceof List) {
                    arrayList = (List) ((List) objA2).stream().map(new com.google.common.collect.d(4)).collect(Collectors.toList());
                } else if (objA2.getClass().isArray()) {
                    arrayList = new ArrayList();
                    while (i3 < Array.getLength(objA2)) {
                        arrayList.add(i3, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(objA2, i3)));
                        i3++;
                    }
                } else if (objA2 instanceof JsonArray) {
                    arrayList = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) objA2);
                } else {
                    if (!(objA2 instanceof Iterable)) {
                        com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                        return null;
                    }
                    arrayList = new ArrayList();
                    Iterator it = ((Iterable) objA2).iterator();
                    while (it.hasNext()) {
                        arrayList.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it.next()));
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (in.swiggy.android.track.views.c.f(bVar.a(aVar.get(1), it2.next(), str.concat("[1]")))) {
                        return Boolean.valueOf(z);
                    }
                }
                return Boolean.valueOf(!z);
            default:
                List list = aVar.f85731a;
                if (list.size() < 1) {
                    throw new JsonLogicEvaluationException(b().concat(" operator expects at least 1 argument"));
                }
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    int i4 = i3 + 1;
                    objA = bVar.a((io.github.jamsesso.jsonlogic.ast.c) it3.next(), obj, String.format("%s[%d]", str, Integer.valueOf(i3)));
                    if ((z && !in.swiggy.android.track.views.c.f(objA)) || (!z && in.swiggy.android.track.views.c.f(objA))) {
                        return objA;
                    }
                    i3 = i4;
                }
                return objA;
        }
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        switch (this.f85752a) {
            case 0:
                return this.b ? "some" : "none";
            default:
                return this.b ? "and" : "or";
        }
    }
}
