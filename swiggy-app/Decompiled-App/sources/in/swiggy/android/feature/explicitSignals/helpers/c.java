package in.swiggy.android.feature.explicitSignals.helpers;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48663a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ c(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f48663a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f48663a;
        boolean z = true;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj;
        switch (i2) {
            case 0:
                aVar2.getClass();
                return Boolean.valueOf(aVar2 == aVar);
            default:
                aVar2.getClass();
                if (!(aVar2 instanceof in.swiggy.android.searchlanding.b) && aVar2 != aVar) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
