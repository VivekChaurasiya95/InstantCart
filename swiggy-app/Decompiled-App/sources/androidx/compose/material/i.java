package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5640a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f5641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f5642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.z0 f5643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f5644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f5645g;

    public i(androidx.compose.runtime.internal.f fVar, androidx.compose.ui.q qVar, Function2 function2, Function2 function3, androidx.compose.ui.graphics.z0 z0Var, long j2, long j3) {
        this.f5640a = fVar;
        this.b = qVar;
        this.f5641c = function2;
        this.f5642d = function3;
        this.f5643e = z0Var;
        this.f5644f = j2;
        this.f5645g = j3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
            j.b(this.f5640a, this.b, this.f5641c, this.f5642d, this.f5643e, this.f5644f, this.f5645g, i0Var, 0);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
