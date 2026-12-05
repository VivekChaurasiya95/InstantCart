package in.swiggy.android.deeplinks.processor;

import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {
    public static String a(List list) {
        Object failure;
        String name;
        String string;
        Boolean boolValueOf;
        list.getClass();
        String str = null;
        try {
            kotlin.k kVar = Result.b;
            if (list.isEmpty()) {
                string = null;
            } else {
                string = (list.size() < 2 || StringsKt.u0((String) list.get(1)).toString().length() <= 0) ? StringsKt.u0((String) list.get(0)).toString() : StringsKt.u0((String) list.get(1)).toString();
            }
            if (string != null) {
                try {
                    boolValueOf = Boolean.valueOf(StringsKt.K(string, "track-order", true));
                } catch (Throwable th) {
                    str = string;
                    th = th;
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
            } else {
                boolValueOf = null;
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.e(boolValueOf, bool)) {
                if (!Intrinsics.e(string != null ? Boolean.valueOf(StringsKt.K(string, "order-track", true)) : null, bool)) {
                    str = string;
                }
            }
            failure = Unit.f87273a;
        } catch (Throwable th2) {
            th = th2;
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            if (TrackLinkProcessor.Companion.getClass().isAnonymousClass()) {
                name = l0.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = l0.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, thA);
        }
        return str;
    }
}
