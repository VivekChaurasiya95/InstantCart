package in.swiggy.android.widget.quick.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.widget.quick.item.compose.kit.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76493a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f76494c;

    public /* synthetic */ c(l lVar, int i2, int i3) {
        this.f76493a = i3;
        this.b = lVar;
        this.f76494c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76493a;
        m mVar = (m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                e.h(this.b, mVar, j.t(this.f76494c | 1));
                break;
            case 1:
                e.h(this.b, mVar, j.t(this.f76494c | 1));
                break;
            case 2:
                e.g(this.b, mVar, j.t(this.f76494c | 1));
                break;
            case 3:
                e.g(this.b, mVar, j.t(this.f76494c | 1));
                break;
            case 4:
                e.g(this.b, mVar, j.t(this.f76494c | 1));
                break;
            case 5:
                e.j(this.b, mVar, j.t(this.f76494c | 1));
                break;
            default:
                e.j(this.b, mVar, j.t(this.f76494c | 1));
                break;
        }
        return Unit.f87273a;
    }
}
