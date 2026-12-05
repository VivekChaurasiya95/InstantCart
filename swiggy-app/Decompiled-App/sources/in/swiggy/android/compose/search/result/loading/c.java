package in.swiggy.android.compose.search.result.loading;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.menu.header.compose.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36911a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f36912c;

    public /* synthetic */ c(boolean z, q qVar, int i2, int i3) {
        this.f36911a = i3;
        this.b = z;
        this.f36912c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f36911a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                coil3.svg.internal.a.d(this.b, this.f36912c, mVar, j.t(1));
                break;
            case 1:
                in.swiggy.android.widget.grid.dinersone.restaurant.compose.a.a(this.b, this.f36912c, mVar, j.t(49));
                break;
            default:
                h0.r(this.b, this.f36912c, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
