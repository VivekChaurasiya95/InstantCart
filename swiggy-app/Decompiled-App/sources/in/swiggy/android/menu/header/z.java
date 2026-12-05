package in.swiggy.android.menu.header;

import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56021a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z(Object obj, int i2) {
        this.f56021a = i2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f56021a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((a0) obj).L = true;
                break;
            case 1:
                ((d0) obj).M = true;
                break;
            case 2:
                ((h0) obj).O.f(true);
                break;
            default:
                ((l0) obj).C0.f(true);
                break;
        }
        return Unit.f87273a;
    }
}
