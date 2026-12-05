package in.swiggy.android.listingkit.analytics;

import defpackage.w;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static String a(String str, String str2) {
        return (StringsKt.T(str) || str2 == null || StringsKt.K(str2, "-ad", false)) ? str2 : str2.concat("-ad");
    }

    public static String b(String str, String str2) {
        Object failure;
        boolean zBooleanValue;
        if (StringsKt.T(str) || str2 == null) {
            return str2;
        }
        if (StringsKt.T(str2)) {
            zBooleanValue = false;
        } else {
            try {
                k kVar = Result.b;
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                aVar.getClass();
                aVar.b(str2, z.Companion.serializer());
                failure = Boolean.TRUE;
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (Result.a(failure) != null) {
                failure = Boolean.FALSE;
            }
            zBooleanValue = ((Boolean) failure).booleanValue();
        }
        if (!zBooleanValue) {
            return !str2.equals("-") ? w.m(str, "~", str2) : str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.j(kotlinx.serialization.json.b.f88604d.e(str2)));
        linkedHashMap.put("adTrackingId", m.c(str));
        return new z(linkedHashMap).toString();
    }
}
