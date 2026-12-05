package androidx.compose.foundation.lazy;

import androidx.compose.foundation.layout.a2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3743a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f3744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f3745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.gestures.c0 f3746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.e f3748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f3749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3753l;

    public /* synthetic */ c(androidx.compose.ui.q qVar, d0 d0Var, a2 a2Var, Object obj, Object obj2, androidx.compose.foundation.gestures.c0 c0Var, boolean z, androidx.compose.foundation.e eVar, Function1 function1, int i2, int i3, int i4) {
        this.f3743a = i4;
        this.b = qVar;
        this.f3744c = d0Var;
        this.f3745d = a2Var;
        this.f3752k = obj;
        this.f3753l = obj2;
        this.f3746e = c0Var;
        this.f3747f = z;
        this.f3748g = eVar;
        this.f3749h = function1;
        this.f3750i = i2;
        this.f3751j = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3743a) {
            case 0:
                ((Integer) obj2).getClass();
                s.a(this.b, this.f3744c, this.f3745d, (androidx.compose.foundation.layout.j) this.f3752k, (androidx.compose.ui.e) this.f3753l, this.f3746e, this.f3747f, this.f3748g, this.f3749h, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f3750i | 1), this.f3751j);
                break;
            default:
                ((Integer) obj2).getClass();
                s.c(this.b, this.f3744c, this.f3745d, (androidx.compose.foundation.layout.g) this.f3752k, (androidx.compose.ui.f) this.f3753l, this.f3746e, this.f3747f, this.f3748g, this.f3749h, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f3750i | 1), this.f3751j);
                break;
        }
        return Unit.f87273a;
    }
}
