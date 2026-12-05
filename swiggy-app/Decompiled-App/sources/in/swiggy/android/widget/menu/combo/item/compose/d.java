package in.swiggy.android.widget.menu.combo.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.widget.menu.combo.item.compose.kit.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74923a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f74924c;

    public /* synthetic */ d(k kVar, int i2, int i3) {
        this.f74923a = i3;
        this.b = kVar;
        this.f74924c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f74923a;
        m mVar = (m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                in.swiggy.android.feature.fingerprint.e.q(this.b, mVar, j.t(this.f74924c | 1));
                break;
            case 1:
                in.swiggy.android.feature.fingerprint.e.t(this.b, mVar, j.t(this.f74924c | 1));
                break;
            default:
                in.swiggy.android.feature.fingerprint.e.a(this.b, mVar, j.t(this.f74924c | 1));
                break;
        }
        return Unit.f87273a;
    }
}
