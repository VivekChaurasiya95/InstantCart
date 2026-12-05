package in.swiggy.android.deeplinkactivity;

import in.swiggy.android.commons.utils.w;
import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public static h a(String str) {
        Object failure;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                g gVar = h.Companion;
                try {
                    k kVar = Result.b;
                    r rVar = h.f41425f;
                    rVar.getClass();
                    failure = (h) rVar.b(str, h.Companion.serializer());
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    w.e("MenuComposeKillSwitch", "kill switch parse failed, failing open: " + thA);
                    h.Companion.getClass();
                    failure = h.f41424e;
                }
                h hVar = (h) failure;
                if (hVar != null) {
                    return hVar;
                }
            }
        }
        return h.f41424e;
    }

    @NotNull
    public final KSerializer serializer() {
        return f.f41423a;
    }
}
