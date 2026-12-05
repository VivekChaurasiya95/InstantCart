package in.swiggy.android.widget.im.cross.sell.compose;

import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73439a;
    public final /* synthetic */ in.swiggy.android.widget.im.cross.sell.compose.kit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f73440c;

    public /* synthetic */ b(in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar, int i2, int i3) {
        this.f73439a = i3;
        this.b = dVar;
        this.f73440c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f73439a;
        m mVar = (m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                f.a(this.b, mVar, androidx.compose.runtime.j.t(this.f73440c | 1));
                break;
            case 1:
                f.b(this.b, mVar, androidx.compose.runtime.j.t(this.f73440c | 1));
                break;
            default:
                f.a(this.b, mVar, androidx.compose.runtime.j.t(this.f73440c | 1));
                break;
        }
        return Unit.f87273a;
    }
}
