package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f3949a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r1 f3950c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3953f;
    public final org.jose4j.jwa.e b = new org.jose4j.jwa.e(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3951d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3952e = -1;

    public c1(Function1 function1) {
        this.f3949a = function1;
    }

    public final b1 a(int i2, long j2, boolean z, Function1 function1) {
        r1 r1Var = this.f3950c;
        if (r1Var == null) {
            return k.f4010a;
        }
        s1 s1Var = (s1) r1Var.f4071e;
        boolean z2 = s1Var instanceof a;
        q1 q1Var = new q1(r1Var, i2, this.b, function1);
        q1Var.f4055d = new androidx.compose.ui.unit.b(j2);
        if (!z2) {
            s1Var.a(q1Var);
        } else if (z) {
            a aVar = (a) s1Var;
            aVar.b.add(new v1(1, q1Var));
            if (!aVar.f3934c) {
                aVar.f3934c = true;
                aVar.f3933a.post(aVar);
            }
        } else {
            a aVar2 = (a) s1Var;
            aVar2.b.add(new v1(0, q1Var));
            if (!aVar2.f3934c) {
                aVar2.f3934c = true;
                aVar2.f3933a.post(aVar2);
            }
        }
        androidx.camera.camera2.internal.compat.a.v(i2, "compose:lazy:schedule_prefetch:index");
        return q1Var;
    }
}
