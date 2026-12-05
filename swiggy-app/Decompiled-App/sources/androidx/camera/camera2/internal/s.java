package androidx.camera.camera2.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1206a;
    public final /* synthetic */ g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1207c;

    public /* synthetic */ s(g0 g0Var, ArrayList arrayList, int i2) {
        this.f1206a = i2;
        this.b = g0Var;
        this.f1207c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.ktor.client.plugins.api.c cVar;
        switch (this.f1206a) {
            case 0:
                g0 g0Var = this.b;
                ArrayList<b> arrayList = this.f1207c;
                ArrayList arrayList2 = new ArrayList();
                boolean z = false;
                boolean z2 = false;
                for (b bVar : arrayList) {
                    if (g0Var.f1076a.C(bVar.f931a)) {
                        ((LinkedHashMap) g0Var.f1076a.b).remove(bVar.f931a);
                        arrayList2.add(bVar.f931a);
                        if (bVar.b == androidx.camera.core.g1.class) {
                            z2 = true;
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                g0Var.u("Use cases [" + TextUtils.join(", ", arrayList2) + "] now DETACHED for camera", null);
                if (z2) {
                    g0Var.f1082h.f1173h.f922e = null;
                }
                g0Var.q();
                if (g0Var.f1076a.x().isEmpty()) {
                    g0Var.f1082h.f1177l.f1241c = false;
                } else {
                    g0Var.M();
                }
                if (!g0Var.f1076a.w().isEmpty()) {
                    g0Var.L();
                    g0Var.E();
                    if (g0Var.f1079e == Camera2CameraImpl$InternalState.OPENED) {
                        g0Var.C();
                        return;
                    }
                    return;
                }
                g0Var.f1082h.n();
                g0Var.E();
                g0Var.f1082h.v(false);
                g0Var.f1087m = g0Var.A();
                g0Var.u("Closing camera.", null);
                switch (g0Var.f1079e.ordinal()) {
                    case 3:
                        in.swiggy.android.feature.logout.a.o(g0Var.f1085k == null, null);
                        g0Var.F(Camera2CameraImpl$InternalState.INITIALIZED);
                        return;
                    case 4:
                    default:
                        g0Var.u("close() ignored due to being in state: " + g0Var.f1079e, null);
                        return;
                    case 5:
                    case 6:
                    case 7:
                        if (g0Var.f1083i.a() || ((cVar = (io.ktor.client.plugins.api.c) g0Var.H.f1055a) != null && !((AtomicBoolean) cVar.f85983c).get())) {
                            z = true;
                        }
                        g0Var.H.d();
                        g0Var.F(Camera2CameraImpl$InternalState.CLOSING);
                        if (z) {
                            in.swiggy.android.feature.logout.a.o(g0Var.n.isEmpty(), null);
                            g0Var.s();
                            return;
                        }
                        return;
                    case 8:
                    case 9:
                        g0Var.F(Camera2CameraImpl$InternalState.CLOSING);
                        g0Var.r();
                        return;
                }
            default:
                g0 g0Var2 = this.b;
                ArrayList arrayList3 = this.f1207c;
                q qVar = g0Var2.f1082h;
                try {
                    g0Var2.I(arrayList3);
                    return;
                } finally {
                    qVar.n();
                }
        }
    }
}
