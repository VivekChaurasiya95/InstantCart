package in.swiggy.address.v5.ui.map;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29190a = 1;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29192d;

    public /* synthetic */ o(String str, boolean z, int i2) {
        this.b = str;
        this.f29191c = z;
        this.f29192d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29190a;
        int i3 = this.f29192d;
        boolean z = this.f29191c;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                n.e(androidx.compose.runtime.j.t(i3 | 1), mVar, str, z);
                break;
            default:
                in.swiggy.android.feature.fingerprint.e.s(androidx.compose.runtime.j.t(i3 | 1), mVar, str, z);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ o(boolean z, String str, int i2) {
        this.f29191c = z;
        this.b = str;
        this.f29192d = i2;
    }
}
