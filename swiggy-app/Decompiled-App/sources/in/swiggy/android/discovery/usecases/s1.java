package in.swiggy.android.discovery.usecases;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class s1 implements Function1 {
    public static final s1 b = new s1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s1 f42963c = new s1(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42964a;

    public /* synthetic */ s1(int i2) {
        this.f42964a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f42964a) {
            case 0:
                return Boolean.valueOf(obj instanceof in.swiggy.android.mxn.grid.nativemxn.u);
            default:
                return Boolean.valueOf(obj instanceof in.swiggy.android.mxn.feature.dynamicwidget.e);
        }
    }
}
