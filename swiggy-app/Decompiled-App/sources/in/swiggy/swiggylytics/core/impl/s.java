package in.swiggy.swiggylytics.core.impl;

import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import in.swiggy.swiggylytics.core.utils.RxSwiggylytics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85562a;
    public final /* synthetic */ SwiggylyticsCore b;

    public /* synthetic */ s(SwiggylyticsCore swiggylyticsCore, int i2) {
        this.f85562a = i2;
        this.b = swiggylyticsCore;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f85562a;
        SwiggylyticsCore swiggylyticsCore = this.b;
        switch (i2) {
            case 0:
                swiggylyticsCore.b.d("SwiggylyticsCore", "remove orphans called");
                swiggylyticsCore.f85505e.getClass();
                RxSwiggylytics.a(new in.juspay.airborne.ota.h(6), BoundedSchedulers.a()).subscribe();
                break;
            case 1:
                swiggylyticsCore.b.d("SwiggylyticsCore", "remove orphans called");
                swiggylyticsCore.f85505e.getClass();
                RxSwiggylytics.a(new in.juspay.airborne.ota.h(4), BoundedSchedulers.a()).subscribe();
                break;
            case 2:
                swiggylyticsCore.b.d("SwiggylyticsCore", "remove orphans called");
                swiggylyticsCore.f85506f.getClass();
                RxSwiggylytics.a(new in.juspay.airborne.ota.h(7), BoundedSchedulers.a()).subscribe();
                break;
            default:
                Throwable th = (Throwable) obj;
                ILogger iLogger = swiggylyticsCore.b;
                iLogger.e("SwiggylyticsCore", "Failed background DB snapshot subscribe: " + th.getMessage());
                iLogger.b(th);
                break;
        }
    }
}
