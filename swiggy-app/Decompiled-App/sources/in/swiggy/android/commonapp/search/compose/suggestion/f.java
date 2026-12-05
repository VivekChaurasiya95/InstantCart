package in.swiggy.android.commonapp.search.compose.suggestion;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.lottieloader.k f31771a;
    public final in.swiggy.android.widget.searchsuggestion.loading.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f31772c;

    public f(in.swiggy.android.lottieloader.k kVar, in.swiggy.android.widget.searchsuggestion.loading.compose.factory.a aVar) {
        kVar.getClass();
        this.f31771a = kVar;
        this.b = aVar;
        this.f31772c = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new e(this, 0));
    }

    public static void a(in.swiggy.android.mvvm.base.a aVar) {
        if (aVar instanceof in.swiggy.android.lottieloader.l) {
            in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) aVar;
            try {
                kotlin.k kVar = Result.b;
                lVar.onDestroy();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        try {
            kotlin.k kVar3 = Result.b;
            aVar.onRelease();
        } catch (Throwable th2) {
            kotlin.k kVar4 = Result.b;
            new Result.Failure(th2);
        }
    }

    public static in.swiggy.android.widget.searchsuggestion.loading.compose.i b(in.swiggy.android.lottieloader.l lVar) {
        lVar.init();
        if (!lVar.f55622l.b) {
            Integer num = (Integer) lVar.f55619i.b;
            int iIntValue = num != null ? num.intValue() : -1;
            String str = (String) lVar.f55617g.b;
            if (str == null) {
                str = "";
            }
            Integer num2 = (Integer) lVar.f55618h.b;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            if (lVar.f55620j.b && !StringsKt.T(str)) {
                return new in.swiggy.android.widget.searchsuggestion.loading.compose.g(str, 0, iIntValue);
            }
            if (lVar.f55621k.b && iIntValue2 != 0) {
                return new in.swiggy.android.widget.searchsuggestion.loading.compose.g("", iIntValue2, iIntValue);
            }
        }
        return in.swiggy.android.widget.searchsuggestion.loading.compose.h.f78247a;
    }
}
