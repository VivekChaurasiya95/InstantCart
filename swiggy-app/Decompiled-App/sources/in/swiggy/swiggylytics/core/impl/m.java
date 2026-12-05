package in.swiggy.swiggylytics.core.impl;

import android.content.Context;
import in.swiggy.swiggylytics.Swiggylytics;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwiggylyticsCore f85547a;

    public /* synthetic */ m(SwiggylyticsCore swiggylyticsCore) {
        this.f85547a = swiggylyticsCore;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SwiggylyticsCore swiggylyticsCore = this.f85547a;
        return Boolean.valueOf(swiggylyticsCore.k() && !Swiggylytics.e((Context) swiggylyticsCore.f85508h.get()));
    }
}
