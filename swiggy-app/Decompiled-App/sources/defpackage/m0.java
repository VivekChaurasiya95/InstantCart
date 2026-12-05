package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.bureau.base.b;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.u;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f88778a;

    public m0(Context context) {
        context.getClass();
        this.f88778a = context;
    }

    public final List a() {
        EmptyList emptyList = EmptyList.f87280a;
        try {
            PackageManager packageManager = this.f88778a.getPackageManager();
            ArrayList arrayList = new ArrayList();
            for (String str : (String[]) u.p(u0.f91103f, u.p(u0.f91102e, u.p(u0.f91101d, u.q(u.q(u0.f91099a, u0.b), u0.f91100c))))) {
                packageManager.getClass();
                if (b.a(packageManager, str)) {
                    arrayList.add(str);
                }
            }
            return CollectionsKt.E0(arrayList);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }
}
