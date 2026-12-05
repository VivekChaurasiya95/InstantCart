package in.swiggy.android.apps.swiggy;

import in.swiggy.android.perfkit.recyclerview.f;
import io.reactivex.functions.c;
import java.util.Locale;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.deeplinks.services.a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30203a;

    public /* synthetic */ a(int i2) {
        this.f30203a = i2;
    }

    public static final String a(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return StringsKt.u0(x.t(lowerCase, "-", " ", false)).toString();
    }

    public f b() {
        f fVar;
        f fVar2 = f.p;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (this) {
            fVar = f.p;
            if (fVar == null) {
                fVar = new f();
                f.p = fVar;
            }
        }
        return fVar;
    }

    public String toString() {
        switch (this.f30203a) {
            case 14:
                return "IdentityFunction";
            default:
                return super.toString();
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        return obj;
    }
}
