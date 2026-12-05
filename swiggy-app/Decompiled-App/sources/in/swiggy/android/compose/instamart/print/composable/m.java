package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33574a;
    public final /* synthetic */ y b;

    public /* synthetic */ m(y yVar, int i2) {
        this.f33574a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f33574a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                yVar.d4();
                return Unit.f87273a;
            case 1:
                yVar.d4();
                return Unit.f87273a;
            case 2:
                return in.swiggy.android.accounts.utils.b.r(yVar.f33718e);
            default:
                z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
                Integer intOrNull = StringsKt.toIntOrNull(yVar.a4().getParallelismCount());
                return z.limitedParallelism$default(zVarR0, intOrNull != null ? intOrNull.intValue() : Integer.parseInt(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), null, 2, null);
        }
    }
}
