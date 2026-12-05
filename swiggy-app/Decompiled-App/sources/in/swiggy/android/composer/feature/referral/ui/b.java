package in.swiggy.android.composer.feature.referral.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38370a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38372d;

    public /* synthetic */ b(Function1 function1, String str, int i2, int i3) {
        this.f38370a = i3;
        this.b = function1;
        this.f38371c = str;
        this.f38372d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38370a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                e.z(this.b, this.f38371c, mVar, androidx.compose.runtime.j.t(this.f38372d | 1));
                break;
            default:
                in.swiggy.android.composer.feature.referral.ui.pop.o.c(this.b, this.f38371c, mVar, androidx.compose.runtime.j.t(this.f38372d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
