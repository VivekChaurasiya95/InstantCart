package io.github.jamsesso.jsonlogic.evaluator.expressions;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements io.github.jamsesso.jsonlogic.evaluator.c {
    public static final d b = new d("if");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f85759c = new d("?:");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85760a;

    public d(String str) {
        this.f85760a = str;
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final Object a(io.github.jamsesso.jsonlogic.evaluator.b bVar, io.github.jamsesso.jsonlogic.ast.a aVar, Object obj, String str) {
        List list = aVar.f85731a;
        if (list.size() < 1) {
            return null;
        }
        if (list.size() == 1) {
            return bVar.a(aVar.get(0), obj, str.concat("[0]"));
        }
        if (list.size() == 2) {
            if (in.swiggy.android.track.views.c.f(bVar.a(aVar.get(0), obj, str.concat("[0]")))) {
                return bVar.a(aVar.get(1), obj, str.concat("[1]"));
            }
            return null;
        }
        for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
            io.github.jamsesso.jsonlogic.ast.c cVar = aVar.get(i2);
            int i3 = i2 + 1;
            io.github.jamsesso.jsonlogic.ast.c cVar2 = aVar.get(i3);
            if (in.swiggy.android.track.views.c.f(bVar.a(cVar, obj, String.format("%s[%d]", str, Integer.valueOf(i2))))) {
                return bVar.a(cVar2, obj, String.format("%s[%d]", str, Integer.valueOf(i3)));
            }
        }
        if ((list.size() & 1) == 0) {
            return null;
        }
        return bVar.a(aVar.get(list.size() - 1), obj, String.format("%s[%d]", str, Integer.valueOf(list.size() - 1)));
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        return this.f85760a;
    }
}
