package in.swiggy.android.widget.menu.filter.badge.compose;

import in.swiggy.android.widget.menu.header.compose.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75208a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f75209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f75210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f75211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f75212f;

    public /* synthetic */ f(String str, boolean z, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f75208a = i3;
        this.b = str;
        this.f75209c = z;
        this.f75210d = function0;
        this.f75211e = function1;
        this.f75212f = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f75208a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(24577);
                p.h(this.b, this.f75209c, this.f75210d, this.f75211e, this.f75212f, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                h0.c(this.b, this.f75209c, this.f75210d, this.f75211e, this.f75212f, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
