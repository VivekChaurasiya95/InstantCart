package io.github.jamsesso.jsonlogic.evaluator.expressions;

import androidx.camera.camera2.internal.l;
import com.google.gson.JsonObject;
import io.github.jamsesso.jsonlogic.evaluator.JsonLogicEvaluationException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f85772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f85773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f85774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f85775f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85776a;
    public final boolean b;

    static {
        int i2 = 0;
        f85772c = new h(false, i2);
        f85773d = new h(true, i2);
        int i3 = 1;
        f85774e = new h(false, i3);
        f85775f = new h(true, i3);
    }

    public /* synthetic */ h(boolean z, int i2) {
        this.f85776a = i2;
        this.b = z;
    }

    public static LinkedHashSet d(io.github.jamsesso.jsonlogic.utils.b bVar, String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : bVar.f85782a.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof Map) || (value instanceof JsonObject)) {
                io.github.jamsesso.jsonlogic.utils.b bVar2 = new io.github.jamsesso.jsonlogic.utils.b(entry.getValue());
                StringBuilder sbY = l.y(str);
                sbY.append(entry.getKey());
                sbY.append(CLConstants.DOT_SALT_DELIMETER);
                linkedHashSet.addAll(d(bVar2, sbY.toString()));
            } else {
                StringBuilder sbY2 = l.y(str);
                sbY2.append(entry.getKey());
                linkedHashSet.add(sbY2.toString());
            }
        }
        return linkedHashSet;
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        switch (this.f85776a) {
            case 0:
                return this.b ? "missing_some" : "missing";
            default:
                return this.b ? "!!" : "!";
        }
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.expressions.j
    public final Object c(List list, Object obj) throws JsonLogicEvaluationException {
        int i2 = this.f85776a;
        boolean z = this.b;
        switch (i2) {
            case 0:
                if (z && (list.size() < 2 || !io.github.jamsesso.jsonlogic.utils.a.a(list.get(1)) || !(list.get(0) instanceof Double))) {
                    throw new JsonLogicEvaluationException("missing_some expects first argument to be an integer and the second argument to be an array");
                }
                if (!(obj instanceof Map) && !(obj instanceof JsonObject)) {
                    if (z) {
                        return ((Double) list.get(0)).intValue() <= 0 ? Collections.EMPTY_LIST : list.get(1);
                    }
                    return list;
                }
                io.github.jamsesso.jsonlogic.utils.b bVar = new io.github.jamsesso.jsonlogic.utils.b(obj);
                List aVar = z ? new io.github.jamsesso.jsonlogic.utils.a(list.get(1)) : list;
                LinkedHashSet linkedHashSetD = d(bVar, "");
                LinkedHashSet linkedHashSet = new LinkedHashSet(aVar);
                linkedHashSet.removeAll(linkedHashSetD);
                return (!z || aVar.size() - linkedHashSet.size() < ((Double) list.get(0)).intValue()) ? new ArrayList(linkedHashSet) : Collections.EMPTY_LIST;
            default:
                boolean zF = list.isEmpty() ? false : in.swiggy.android.track.views.c.f(list.get(0));
                return z ? Boolean.valueOf(zF) : Boolean.valueOf(!zF);
        }
    }
}
