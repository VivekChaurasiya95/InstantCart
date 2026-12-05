package in.swiggy.android.splashcommon.models;

import in.swiggy.android.commons.utils.w;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f64531a = s.a(new in.swiggy.android.referral.c(24));

    public static final d a(String str) {
        String name;
        try {
            r rVar = f64531a;
            rVar.getClass();
            return (d) rVar.b(str, d.Companion.serializer());
        } catch (Exception e2) {
            if (str.getClass().isAnonymousClass()) {
                name = str.getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = str.getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return new d();
        }
    }
}
