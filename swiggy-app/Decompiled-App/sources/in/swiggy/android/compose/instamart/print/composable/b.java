package in.swiggy.android.compose.instamart.print.composable;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33517a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f33518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f33519d;

    public /* synthetic */ b(boolean z, Function0 function0, Function0 function1, int i2, int i3) {
        this.f33517a = i3;
        this.b = z;
        this.f33518c = function0;
        this.f33519d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33517a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                q.k(this.b, this.f33518c, this.f33519d, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                in.swiggy.android.composer.feature.settings.ui.f.a(this.b, this.f33518c, this.f33519d, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
