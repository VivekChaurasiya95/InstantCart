package in.swiggy.android.widget.deal.and.offer.compose;

import in.swiggy.android.widget.menu.header.compose.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70189a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f70190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f70191d;

    public /* synthetic */ o(Object obj, long j2, int i2, int i3) {
        this.f70189a = i3;
        this.b = j2;
        this.f70191d = obj;
        this.f70190c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70189a;
        int i3 = this.f70190c;
        Object obj3 = this.f70191d;
        long j2 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                r.r(j2, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                k.a.a(j2, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                h0.F(j2, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
