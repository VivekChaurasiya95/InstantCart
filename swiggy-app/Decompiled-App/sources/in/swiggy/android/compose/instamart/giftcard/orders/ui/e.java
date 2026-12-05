package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33421a = 0;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f33422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f33426g;

    public /* synthetic */ e(float f2, Float f3, androidx.compose.ui.unit.g gVar, q qVar, int i2, int i3) {
        this.f33422c = f2;
        this.f33425f = f3;
        this.f33426g = gVar;
        this.b = qVar;
        this.f33423d = i2;
        this.f33424e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33421a;
        int i3 = this.f33423d;
        Object obj3 = this.f33426g;
        Object obj4 = this.f33425f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                float f2 = this.f33422c;
                k.e(f2, (Float) obj4, (androidx.compose.ui.unit.g) obj3, this.b, (m) obj, iT, this.f33424e);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.header_widget.ui.q.a((in.swiggy.android.header_widget.data.a) obj4, (Function0) obj3, this.b, this.f33422c, (m) obj, androidx.compose.runtime.j.t(i3 | 1), this.f33424e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(in.swiggy.android.header_widget.data.a aVar, Function0 function0, q qVar, float f2, int i2, int i3) {
        this.f33425f = aVar;
        this.f33426g = function0;
        this.b = qVar;
        this.f33422c = f2;
        this.f33423d = i2;
        this.f33424e = i3;
    }
}
