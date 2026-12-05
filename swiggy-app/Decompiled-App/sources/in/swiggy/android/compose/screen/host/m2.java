package in.swiggy.android.compose.screen.host;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35226a;
    public final /* synthetic */ androidx.navigation3.runtime.f b;

    public /* synthetic */ m2(androidx.navigation3.runtime.f fVar, int i2) {
        this.f35226a = i2;
        this.b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f35226a;
        androidx.navigation3.runtime.f fVar = this.b;
        switch (i2) {
            case 0:
                Object objD0 = CollectionsKt.d0(fVar);
                SearchRoute searchRoute = objD0 instanceof SearchRoute ? (SearchRoute) objD0 : null;
                if (searchRoute != null) {
                    z = true;
                    if (fVar.f11132a.size() != 1 && searchRoute.f34588e) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                Object objD1 = CollectionsKt.d0(fVar);
                if (objD1 instanceof ComposeHostRoute) {
                    return (ComposeHostRoute) objD1;
                }
                return null;
        }
    }
}
