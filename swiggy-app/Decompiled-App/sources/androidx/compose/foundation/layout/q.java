package androidx.compose.foundation.layout;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q implements androidx.compose.ui.layout.z0 {
    public static final q b = new q(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f3619c = new q(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3620a;

    public /* synthetic */ q(int i2) {
        this.f3620a = i2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        switch (this.f3620a) {
            case 0:
                return b1Var.c0(androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.j(j2), kotlin.collections.p0.c(), new androidx.activity.m0(16));
            default:
                return b1Var.c0(androidx.compose.ui.unit.b.g(j2) ? androidx.compose.ui.unit.b.i(j2) : 0, androidx.compose.ui.unit.b.f(j2) ? androidx.compose.ui.unit.b.h(j2) : 0, kotlin.collections.p0.c(), new androidx.activity.n0(27));
        }
    }
}
