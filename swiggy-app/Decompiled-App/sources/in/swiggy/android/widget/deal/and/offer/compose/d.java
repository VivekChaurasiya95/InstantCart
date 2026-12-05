package in.swiggy.android.widget.deal.and.offer.compose;

import in.swiggy.android.widget.compose.kit.y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70044a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.deal.and.offer.compose.kit.s f70045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f70046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f70048f;

    public /* synthetic */ d(List list, in.swiggy.android.widget.deal.and.offer.compose.kit.s sVar, float f2, int i2, y yVar, int i3, int i4) {
        this.f70044a = i4;
        this.b = list;
        this.f70045c = sVar;
        this.f70046d = f2;
        this.f70047e = i2;
        this.f70048f = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f70044a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                r.u(this.b, this.f70045c, this.f70046d, this.f70047e, this.f70048f, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                r.v(this.b, this.f70045c, this.f70046d, this.f70047e, this.f70048f, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
