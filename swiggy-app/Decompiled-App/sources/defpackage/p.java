package defpackage;

import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.layout.a2;
import androidx.compose.material.j0;
import androidx.compose.material.l0;
import androidx.compose.material.r0;
import androidx.compose.material.x4;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90835a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f90836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f90837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f90838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f90839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f90840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f90841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f90842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f90843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f90844k;

    public /* synthetic */ p(x4 x4Var, String str, Function2 function2, boolean z, a aVar, l lVar, z0 z0Var, r0 r0Var, a2 a2Var, int i2) {
        this.f90840g = x4Var;
        this.f90841h = str;
        this.f90842i = function2;
        this.b = z;
        this.f90843j = aVar;
        this.f90836c = lVar;
        this.f90837d = z0Var;
        this.f90844k = r0Var;
        this.f90838e = a2Var;
        this.f90839f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f90835a;
        int i3 = this.f90839f;
        Object obj3 = this.f90844k;
        Object obj4 = this.f90843j;
        Object obj5 = this.f90842i;
        Object obj6 = this.f90841h;
        Object obj7 = this.f90840g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(i3 | 1);
                i.c((Function0) obj7, (q) obj6, this.f90836c, (l0) obj5, this.f90837d, (j0) obj4, this.b, this.f90838e, (f) obj3, (m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = j.t(i3 | 1);
                ((x4) obj7).c((String) obj6, (Function2) obj5, this.b, (a) obj4, this.f90836c, this.f90837d, (r0) obj3, this.f90838e, (m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ p(Function0 function0, q qVar, l lVar, l0 l0Var, z0 z0Var, j0 j0Var, boolean z, a2 a2Var, f fVar, int i2) {
        this.f90840g = function0;
        this.f90841h = qVar;
        this.f90836c = lVar;
        this.f90842i = l0Var;
        this.f90837d = z0Var;
        this.f90843j = j0Var;
        this.b = z;
        this.f90838e = a2Var;
        this.f90844k = fVar;
        this.f90839f = i2;
    }
}
