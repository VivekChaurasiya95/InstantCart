package in.swiggy.dls.componentkit.orderitemcard.ui;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.dls.componentkit.orderitemcard.models.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81419a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f81420c;

    public /* synthetic */ d(k kVar, int i2, int i3) {
        this.f81419a = i3;
        this.b = kVar;
        this.f81420c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f81419a;
        int i3 = this.f81420c;
        k kVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                in.swiggy.android.widget.list.label.di.a.g(kVar, mVar, j.t(i3 | 1));
                break;
            default:
                coil3.svg.internal.a.c(kVar, mVar, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
