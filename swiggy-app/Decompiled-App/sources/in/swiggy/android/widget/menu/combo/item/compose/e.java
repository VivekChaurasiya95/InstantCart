package in.swiggy.android.widget.menu.combo.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.widget.menu.combo.item.compose.kit.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74925a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f74926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f74927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f74928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f74929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f74930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f74931h;

    public /* synthetic */ e(k kVar, g gVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i2, int i3) {
        this.f74925a = i3;
        this.b = kVar;
        this.f74926c = gVar;
        this.f74927d = function0;
        this.f74928e = function1;
        this.f74929f = function2;
        this.f74930g = function3;
        this.f74931h = function4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f74925a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(1);
                in.swiggy.android.feature.fingerprint.e.c(this.b, this.f74926c, this.f74927d, this.f74928e, this.f74929f, this.f74930g, this.f74931h, (m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = j.t(1);
                in.swiggy.android.feature.fingerprint.e.p(this.b, this.f74926c, this.f74927d, this.f74928e, this.f74929f, this.f74930g, this.f74931h, (m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
