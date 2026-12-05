package in.swiggy.swiggylytics.core.utils;

import io.reactivex.j;
import io.reactivex.s;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class RxSwiggylytics {
    public static j a(Callable callable, s sVar) {
        return j.fromCallable(callable).subscribeOn(sVar);
    }
}
