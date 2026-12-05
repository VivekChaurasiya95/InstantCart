package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1450a;

    public f1(List list) {
        this.f1450a = new ArrayList(list);
    }

    public static String c(f1 f1Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = f1Var.f1450a.iterator();
        while (it.hasNext()) {
            arrayList.add(((c1) it.next()).getClass().getSimpleName());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            while (true) {
                sb.append((CharSequence) it2.next());
                if (!it2.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " | ");
            }
        }
        return sb.toString();
    }

    public boolean a(Class cls) {
        Iterator it = this.f1450a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((c1) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public c1 b(Class cls) {
        for (c1 c1Var : this.f1450a) {
            if (c1Var.getClass() == cls) {
                return c1Var;
            }
        }
        return null;
    }
}
