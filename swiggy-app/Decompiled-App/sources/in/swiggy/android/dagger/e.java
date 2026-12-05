package in.swiggy.android.dagger;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39497a;
    public final /* synthetic */ dagger.a b;

    public /* synthetic */ e(dagger.a aVar, int i2) {
        this.f39497a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f39497a;
        dagger.a aVar = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.differentialapps.b) aVar.get()).getClass();
                return BusinessLine.Food;
            default:
                return (in.swiggy.android.swiggylytics.config.c) aVar.get();
        }
    }
}
