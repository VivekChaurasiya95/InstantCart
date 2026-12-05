package androidx.datastore.core;

import java.util.List;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static k a(v vVar, androidx.datastore.core.handlers.a aVar, List list, d0 d0Var) {
        list.getClass();
        d0Var.getClass();
        c aVar2 = aVar;
        if (aVar == null) {
            aVar2 = new in.swiggy.android.discovery.sheets.a(9);
        }
        return new k(vVar, kotlin.collections.z.c(new DataMigrationInitializer$Companion$getInitializer$1(list, null)), aVar2, d0Var);
    }
}
