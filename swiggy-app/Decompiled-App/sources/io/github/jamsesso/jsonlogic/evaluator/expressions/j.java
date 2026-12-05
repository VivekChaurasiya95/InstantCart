package io.github.jamsesso.jsonlogic.evaluator.expressions;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface j extends io.github.jamsesso.jsonlogic.evaluator.c {
    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    default Object a(io.github.jamsesso.jsonlogic.evaluator.b bVar, io.github.jamsesso.jsonlogic.ast.a aVar, Object obj, String str) {
        ArrayList arrayListB = bVar.b(aVar, obj, str);
        int size = arrayListB.size();
        List aVar2 = arrayListB;
        if (size == 1) {
            boolean zA = io.github.jamsesso.jsonlogic.utils.a.a(arrayListB.get(0));
            aVar2 = arrayListB;
            if (zA) {
                aVar2 = new io.github.jamsesso.jsonlogic.utils.a(arrayListB.get(0));
            }
        }
        return c(aVar2, obj);
    }

    Object c(List list, Object obj);
}
