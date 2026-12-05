package androidx.camera.camera2.internal;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1224a;
    public final /* synthetic */ g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.impl.o1 f1226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.impl.w1 f1227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.impl.g f1228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f1229g;

    public /* synthetic */ t(g0 g0Var, String str, androidx.camera.core.impl.o1 o1Var, androidx.camera.core.impl.w1 w1Var, androidx.camera.core.impl.g gVar, List list, int i2) {
        this.f1224a = i2;
        this.b = g0Var;
        this.f1225c = str;
        this.f1226d = o1Var;
        this.f1227e = w1Var;
        this.f1228f = gVar;
        this.f1229g = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1224a) {
            case 0:
                g0 g0Var = this.b;
                String str = this.f1225c;
                androidx.camera.core.impl.o1 o1Var = this.f1226d;
                androidx.camera.core.impl.w1 w1Var = this.f1227e;
                androidx.camera.core.impl.g gVar = this.f1228f;
                List list = this.f1229g;
                g0Var.u("Use case " + str + " RESET", null);
                g0Var.f1076a.F(str, o1Var, w1Var, gVar, list);
                g0Var.q();
                g0Var.E();
                g0Var.L();
                if (g0Var.f1079e == Camera2CameraImpl$InternalState.OPENED) {
                    g0Var.C();
                }
                break;
            case 1:
                g0 g0Var2 = this.b;
                String str2 = this.f1225c;
                androidx.camera.core.impl.o1 o1Var2 = this.f1226d;
                androidx.camera.core.impl.w1 w1Var2 = this.f1227e;
                androidx.camera.core.impl.g gVar2 = this.f1228f;
                List list2 = this.f1229g;
                g0Var2.u("Use case " + str2 + " UPDATED", null);
                g0Var2.f1076a.F(str2, o1Var2, w1Var2, gVar2, list2);
                g0Var2.L();
                break;
            default:
                g0 g0Var3 = this.b;
                String str3 = this.f1225c;
                androidx.camera.core.impl.o1 o1Var3 = this.f1226d;
                androidx.camera.core.impl.w1 w1Var3 = this.f1227e;
                androidx.camera.core.impl.g gVar3 = this.f1228f;
                List list3 = this.f1229g;
                g0Var3.u("Use case " + str3 + " ACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) g0Var3.f1076a.b;
                androidx.camera.core.impl.u1 u1Var = (androidx.camera.core.impl.u1) linkedHashMap.get(str3);
                if (u1Var == null) {
                    u1Var = new androidx.camera.core.impl.u1(o1Var3, w1Var3, gVar3, list3);
                    linkedHashMap.put(str3, u1Var);
                }
                u1Var.f1544f = true;
                g0Var3.f1076a.F(str3, o1Var3, w1Var3, gVar3, list3);
                g0Var3.L();
                break;
        }
    }
}
