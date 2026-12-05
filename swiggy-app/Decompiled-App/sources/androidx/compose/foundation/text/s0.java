package androidx.compose.foundation.text;

import android.view.InputDevice;
import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5034a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5035c;

    public s0(androidx.compose.ui.focus.j jVar, i1 i1Var) {
        this.f5034a = 1;
        this.f5035c = jVar;
        this.b = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j2;
        boolean zJ = false;
        switch (this.f5034a) {
            case 0:
                KeyEvent keyEventB = ((androidx.compose.ui.input.key.b) obj).b();
                if (((i1) this.b).a() == HandleState.Selection && in.swiggy.android.utils.toolargetool.d.j(keyEventB)) {
                    ((androidx.compose.foundation.text.selection.p0) this.f5035c).g(null);
                    zJ = true;
                }
                return Boolean.valueOf(zJ);
            case 1:
                KeyEvent keyEventB2 = ((androidx.compose.ui.input.key.b) obj).b();
                androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) this.f5035c;
                InputDevice device = keyEventB2.getDevice();
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEventB2.getSource() == 33554433) && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(in.swiggy.android.feature.fingerprint.e.Q(keyEventB2), 2) && keyEventB2.getSource() != 257)) {
                    if (t0.k(19, keyEventB2)) {
                        zJ = ((androidx.compose.ui.focus.m) jVar).j(5, true);
                    } else if (t0.k(20, keyEventB2)) {
                        zJ = ((androidx.compose.ui.focus.m) jVar).j(6, true);
                    } else if (t0.k(21, keyEventB2)) {
                        zJ = ((androidx.compose.ui.focus.m) jVar).j(3, true);
                    } else if (t0.k(22, keyEventB2)) {
                        zJ = ((androidx.compose.ui.focus.m) jVar).j(4, true);
                    } else if (t0.k(23, keyEventB2)) {
                        androidx.compose.ui.platform.f2 f2Var = ((i1) this.b).f4757c;
                        if (f2Var != null) {
                            ((androidx.compose.ui.platform.j1) f2Var).b();
                        }
                        zJ = true;
                    }
                }
                return Boolean.valueOf(zJ);
            default:
                androidx.compose.runtime.snapshots.j jVar2 = (androidx.compose.runtime.snapshots.j) obj;
                synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                    j2 = androidx.compose.runtime.snapshots.m.f6751e;
                    androidx.compose.runtime.snapshots.m.f6751e = 1 + j2;
                }
                return new androidx.compose.runtime.snapshots.b(j2, jVar2, (Function1) this.b, (Function1) this.f5035c);
        }
    }

    public /* synthetic */ s0(int i2, Object obj, Object obj2) {
        this.f5034a = i2;
        this.b = obj;
        this.f5035c = obj2;
    }
}
