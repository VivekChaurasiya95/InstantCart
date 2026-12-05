package androidx.datastore.preferences;

import androidx.concurrent.futures.q;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static b a(String str, androidx.datastore.core.handlers.a aVar, int i2) {
        if ((i2 & 2) != 0) {
            aVar = null;
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        q qVarA = n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(n.d()));
        str.getClass();
        return new b(str, aVar, PreferenceDataStoreDelegateKt$preferencesDataStore$1.b, qVarA);
    }
}
