package com.swiggy.android.dw.parser;

import com.swiggy.android.dw.schema.model.v1.o;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.k;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f25462a = s.a(new com.mixpanel.android.sessionreplay.models.a(this));

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(l lVar) {
        if (!(lVar instanceof z)) {
            return false;
        }
        if (((Map) lVar).containsKey("vd")) {
            return true;
        }
        Collection collectionValues = ((z) lVar).f88705a.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (a((l) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final com.swiggy.android.dw.schema.model.v2.l b(String str) {
        Object failure;
        str.getClass();
        r rVar = this.f25462a;
        l lVarE = rVar.e(str);
        if (a(lVarE)) {
            return (com.swiggy.android.dw.schema.model.v2.l) rVar.a(com.swiggy.android.dw.schema.model.v2.l.Companion.serializer(), lVarE);
        }
        try {
            k kVar = Result.b;
            o oVar = (o) rVar.a(o.Companion.serializer(), lVarE);
            oVar.getClass();
            failure = new com.swiggy.android.dw.schema.model.v2.l(oVar.f25935a, "0.0.2", 2, in.swiggy.android.widget.list.label.di.a.L(oVar.f25936c), null, null);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = (com.swiggy.android.dw.schema.model.v2.l) rVar.a(com.swiggy.android.dw.schema.model.v2.l.Companion.serializer(), lVarE);
        }
        return (com.swiggy.android.dw.schema.model.v2.l) failure;
    }
}
