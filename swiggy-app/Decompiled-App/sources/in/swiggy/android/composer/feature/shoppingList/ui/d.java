package in.swiggy.android.composer.feature.shoppingList.ui;

import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38923a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f38924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38925d;

    public /* synthetic */ d(int i2, boolean z, int i3) {
        this.b = i2;
        this.f38924c = z;
        this.f38925d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (this.f38923a) {
            case 0:
                num.getClass();
                a.e(this.f38924c, mVar, this.b, androidx.compose.runtime.j.t(this.f38925d | 1));
                break;
            default:
                num.intValue();
                in.swiggy.dls.im.componentkit.addbutton.compose.f.a(this.f38924c, mVar, this.b, androidx.compose.runtime.j.t(this.f38925d | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(boolean z, int i2, int i3) {
        this.f38924c = z;
        this.b = i2;
        this.f38925d = i3;
    }
}
