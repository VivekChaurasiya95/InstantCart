package in.swiggy.android.deeplinkactivity;

import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static c a(String str) {
        Object failure;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                b bVar = c.Companion;
                try {
                    k kVar = Result.b;
                    r rVar = c.f41418f;
                    rVar.getClass();
                    failure = (c) rVar.b(str, c.Companion.serializer());
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                c.Companion.getClass();
                Object obj = c.f41417e;
                if (failure instanceof Result.Failure) {
                    failure = obj;
                }
                c cVar = (c) failure;
                if (cVar != null) {
                    return cVar;
                }
            }
        }
        return c.f41417e;
    }

    @NotNull
    public final KSerializer serializer() {
        return a.f41416a;
    }
}
