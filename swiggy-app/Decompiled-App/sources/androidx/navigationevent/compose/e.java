package androidx.navigationevent.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import coil3.compose.o;
import in.swiggy.android.compose.search.result.filters.z;
import in.swiggy.android.dls.compose.filterchip.dropdown.g;
import in.swiggy.android.dls.haptics.Haptic;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11237a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f11239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f11243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f11244i;

    public /* synthetic */ e(f fVar, boolean z, Function0 function0, Function0 function1, boolean z2, Function0 function2, Function0 function3, int i2) {
        this.f11241f = fVar;
        this.b = z;
        this.f11239d = function0;
        this.f11242g = function1;
        this.f11238c = z2;
        this.f11243h = function2;
        this.f11244i = function3;
        this.f11240e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f11237a;
        int i3 = this.f11240e;
        Object obj3 = this.f11242g;
        Object obj4 = this.f11244i;
        Object obj5 = this.f11243h;
        Object obj6 = this.f11241f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(i3 | 1);
                in.swiggy.android.widget.list.label.di.a.f((f) obj6, this.b, this.f11239d, (Function0) obj3, this.f11238c, (Function0) obj5, (Function0) obj4, (m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = j.t(i3 | 1);
                z.a((List) obj6, this.b, this.f11238c, (o) obj3, (Function1) obj5, this.f11239d, (q) obj4, (m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = j.t(i3 | 1);
                com.payu.otpparser.d.q((g) obj6, this.b, this.f11238c, this.f11239d, (q) obj5, (Haptic) obj4, (Function0) obj3, (m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(g gVar, boolean z, boolean z2, Function0 function0, q qVar, Haptic haptic, Function0 function1, int i2) {
        this.f11241f = gVar;
        this.b = z;
        this.f11238c = z2;
        this.f11239d = function0;
        this.f11243h = qVar;
        this.f11244i = haptic;
        this.f11242g = function1;
        this.f11240e = i2;
    }

    public /* synthetic */ e(List list, boolean z, boolean z2, o oVar, Function1 function1, Function0 function0, q qVar, int i2) {
        this.f11241f = list;
        this.b = z;
        this.f11238c = z2;
        this.f11242g = oVar;
        this.f11243h = function1;
        this.f11239d = function0;
        this.f11244i = qVar;
        this.f11240e = i2;
    }
}
