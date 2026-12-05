package in.swiggy.android.widget.menu.combo.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import com.google.android.play.core.splitinstall.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74910a;
    public final /* synthetic */ in.swiggy.android.widget.menu.combo.item.compose.kit.c b;

    public /* synthetic */ a(in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar, int i2, int i3) {
        this.f74910a = i3;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f74910a;
        in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                o.j(cVar, mVar, j.t(1));
                break;
            default:
                in.swiggy.android.feature.fingerprint.e.l(cVar, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
