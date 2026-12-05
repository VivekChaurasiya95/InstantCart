package io.github.jamsesso.jsonlogic.evaluator.expressions;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.JsonArray;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f85763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f85764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f85765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f85766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f85767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f85768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f85769j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85770a;
    public final BiFunction b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85771c;

    static {
        final int i2 = 0;
        f85763d = new g("+", new BiFunction() { // from class: io.github.jamsesso.jsonlogic.evaluator.expressions.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                Double d2 = (Double) obj;
                switch (i2) {
                    case 0:
                        return Double.valueOf(Double.sum(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    case 1:
                        return Double.valueOf(d2.doubleValue() - ((Double) obj2).doubleValue());
                    case 2:
                        return Double.valueOf(((Double) obj2).doubleValue() * d2.doubleValue());
                    case 3:
                        return Double.valueOf(d2.doubleValue() / ((Double) obj2).doubleValue());
                    case 4:
                        return Double.valueOf(d2.doubleValue() % ((Double) obj2).doubleValue());
                    case 5:
                        return Double.valueOf(Math.min(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    default:
                        return Double.valueOf(Math.max(d2.doubleValue(), ((Double) obj2).doubleValue()));
                }
            }
        }, 0);
        final int i3 = 1;
        f85764e = new g("-", new BiFunction() { // from class: io.github.jamsesso.jsonlogic.evaluator.expressions.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                Double d2 = (Double) obj;
                switch (i3) {
                    case 0:
                        return Double.valueOf(Double.sum(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    case 1:
                        return Double.valueOf(d2.doubleValue() - ((Double) obj2).doubleValue());
                    case 2:
                        return Double.valueOf(((Double) obj2).doubleValue() * d2.doubleValue());
                    case 3:
                        return Double.valueOf(d2.doubleValue() / ((Double) obj2).doubleValue());
                    case 4:
                        return Double.valueOf(d2.doubleValue() % ((Double) obj2).doubleValue());
                    case 5:
                        return Double.valueOf(Math.min(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    default:
                        return Double.valueOf(Math.max(d2.doubleValue(), ((Double) obj2).doubleValue()));
                }
            }
        }, 2);
        final int i4 = 2;
        f85765f = new g(ComposeSessionReplayConstants.Masking.MASK_CHARACTER, new BiFunction() { // from class: io.github.jamsesso.jsonlogic.evaluator.expressions.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                Double d2 = (Double) obj;
                switch (i4) {
                    case 0:
                        return Double.valueOf(Double.sum(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    case 1:
                        return Double.valueOf(d2.doubleValue() - ((Double) obj2).doubleValue());
                    case 2:
                        return Double.valueOf(((Double) obj2).doubleValue() * d2.doubleValue());
                    case 3:
                        return Double.valueOf(d2.doubleValue() / ((Double) obj2).doubleValue());
                    case 4:
                        return Double.valueOf(d2.doubleValue() % ((Double) obj2).doubleValue());
                    case 5:
                        return Double.valueOf(Math.min(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    default:
                        return Double.valueOf(Math.max(d2.doubleValue(), ((Double) obj2).doubleValue()));
                }
            }
        }, 0);
        final int i5 = 3;
        f85766g = new g(RemoteSettings.FORWARD_SLASH_STRING, new BiFunction() { // from class: io.github.jamsesso.jsonlogic.evaluator.expressions.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                Double d2 = (Double) obj;
                switch (i5) {
                    case 0:
                        return Double.valueOf(Double.sum(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    case 1:
                        return Double.valueOf(d2.doubleValue() - ((Double) obj2).doubleValue());
                    case 2:
                        return Double.valueOf(((Double) obj2).doubleValue() * d2.doubleValue());
                    case 3:
                        return Double.valueOf(d2.doubleValue() / ((Double) obj2).doubleValue());
                    case 4:
                        return Double.valueOf(d2.doubleValue() % ((Double) obj2).doubleValue());
                    case 5:
                        return Double.valueOf(Math.min(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    default:
                        return Double.valueOf(Math.max(d2.doubleValue(), ((Double) obj2).doubleValue()));
                }
            }
        }, 2);
        final int i6 = 4;
        f85767h = new g("%", new BiFunction() { // from class: io.github.jamsesso.jsonlogic.evaluator.expressions.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                Double d2 = (Double) obj;
                switch (i6) {
                    case 0:
                        return Double.valueOf(Double.sum(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    case 1:
                        return Double.valueOf(d2.doubleValue() - ((Double) obj2).doubleValue());
                    case 2:
                        return Double.valueOf(((Double) obj2).doubleValue() * d2.doubleValue());
                    case 3:
                        return Double.valueOf(d2.doubleValue() / ((Double) obj2).doubleValue());
                    case 4:
                        return Double.valueOf(d2.doubleValue() % ((Double) obj2).doubleValue());
                    case 5:
                        return Double.valueOf(Math.min(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    default:
                        return Double.valueOf(Math.max(d2.doubleValue(), ((Double) obj2).doubleValue()));
                }
            }
        }, 2);
        final int i7 = 5;
        f85768i = new g("min", new BiFunction() { // from class: io.github.jamsesso.jsonlogic.evaluator.expressions.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                Double d2 = (Double) obj;
                switch (i7) {
                    case 0:
                        return Double.valueOf(Double.sum(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    case 1:
                        return Double.valueOf(d2.doubleValue() - ((Double) obj2).doubleValue());
                    case 2:
                        return Double.valueOf(((Double) obj2).doubleValue() * d2.doubleValue());
                    case 3:
                        return Double.valueOf(d2.doubleValue() / ((Double) obj2).doubleValue());
                    case 4:
                        return Double.valueOf(d2.doubleValue() % ((Double) obj2).doubleValue());
                    case 5:
                        return Double.valueOf(Math.min(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    default:
                        return Double.valueOf(Math.max(d2.doubleValue(), ((Double) obj2).doubleValue()));
                }
            }
        }, 0);
        final int i8 = 6;
        f85769j = new g("max", new BiFunction() { // from class: io.github.jamsesso.jsonlogic.evaluator.expressions.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                Double d2 = (Double) obj;
                switch (i8) {
                    case 0:
                        return Double.valueOf(Double.sum(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    case 1:
                        return Double.valueOf(d2.doubleValue() - ((Double) obj2).doubleValue());
                    case 2:
                        return Double.valueOf(((Double) obj2).doubleValue() * d2.doubleValue());
                    case 3:
                        return Double.valueOf(d2.doubleValue() / ((Double) obj2).doubleValue());
                    case 4:
                        return Double.valueOf(d2.doubleValue() % ((Double) obj2).doubleValue());
                    case 5:
                        return Double.valueOf(Math.min(d2.doubleValue(), ((Double) obj2).doubleValue()));
                    default:
                        return Double.valueOf(Math.max(d2.doubleValue(), ((Double) obj2).doubleValue()));
                }
            }
        }, 0);
    }

    public g(String str, BiFunction biFunction, int i2) {
        this.f85770a = str;
        this.b = biFunction;
        this.f85771c = i2;
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        return this.f85770a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ea, code lost:
    
        if (r5.equals(com.google.firebase.sessions.settings.RemoteSettings.FORWARD_SLASH_STRING) != false) goto L54;
     */
    @Override // io.github.jamsesso.jsonlogic.evaluator.expressions.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, Object obj) {
        ArrayList arrayList;
        List list2;
        if (!list.isEmpty()) {
            int size = list.size();
            double[] dArr = new double[size];
            int i2 = 0;
            while (true) {
                int size2 = list.size();
                String str = this.f85770a;
                if (i2 >= size2) {
                    if (size == 1) {
                        if (str.equals("-")) {
                            return Double.valueOf(-dArr[0]);
                        }
                    }
                    double dDoubleValue = dArr[0];
                    for (int i3 = 1; i3 < size; i3++) {
                        int i4 = this.f85771c;
                        if (i3 >= i4 && i4 != 0) {
                            break;
                        }
                        dDoubleValue = ((Double) this.b.apply(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i3]))).doubleValue();
                    }
                    return Double.valueOf(dDoubleValue);
                }
                Object obj2 = list.get(i2);
                if (str.equals(ComposeSessionReplayConstants.Masking.MASK_CHARACTER) || str.equals("+")) {
                    while (io.github.jamsesso.jsonlogic.utils.a.a(obj2)) {
                        if (obj2 instanceof List) {
                            list2 = (List) ((List) obj2).stream().map(new com.google.common.collect.d(4)).collect(Collectors.toList());
                        } else {
                            if (obj2 != null && obj2.getClass().isArray()) {
                                arrayList = new ArrayList();
                                for (int i5 = 0; i5 < Array.getLength(obj2); i5++) {
                                    arrayList.add(i5, io.github.jamsesso.jsonlogic.evaluator.b.c(Array.get(obj2, i5)));
                                }
                            } else if (obj2 instanceof JsonArray) {
                                list2 = (List) in.swiggy.android.feature.egregiouscart.d.y((JsonArray) obj2);
                            } else {
                                if (!(obj2 instanceof Iterable)) {
                                    com.google.gson.internal.c.t("ArrayLike only works with lists, iterables, arrays, or JsonArray");
                                    return null;
                                }
                                arrayList = new ArrayList();
                                Iterator it = ((Iterable) obj2).iterator();
                                while (it.hasNext()) {
                                    arrayList.add(io.github.jamsesso.jsonlogic.evaluator.b.c(it.next()));
                                }
                            }
                            list2 = arrayList;
                        }
                        obj2 = list2.get(0);
                    }
                }
                if (obj2 instanceof String) {
                    try {
                        dArr[i2] = Double.parseDouble((String) obj2);
                    } catch (NumberFormatException unused) {
                    }
                } else {
                    if (!(obj2 instanceof Number)) {
                        break;
                    }
                    dArr[i2] = ((Number) obj2).doubleValue();
                }
                i2++;
            }
        }
        return null;
    }
}
