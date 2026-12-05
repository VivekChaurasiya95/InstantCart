package in.swiggy.android.widget.lottie.compose;

import androidx.compose.ui.focus.r;
import androidx.compose.ui.q;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.overlays.o;
import in.swiggy.android.widget.compose.kit.y;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74760a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f74761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f74762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f74763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f74765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f74766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f74767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f74769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f74770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f74771m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ int q;

    public /* synthetic */ e(String str, String str2, String str3, int i2, boolean z, String str4, y yVar, q qVar, boolean z2, String str5, Float f2, Map map, Map map2, Float f3, BusinessLine businessLine, int i3, int i4) {
        this.f74760a = i4;
        this.b = str;
        this.f74761c = str2;
        this.f74762d = str3;
        this.f74763e = i2;
        this.f74764f = z;
        this.f74765g = str4;
        this.f74766h = yVar;
        this.f74767i = qVar;
        this.f74768j = z2;
        this.f74769k = str5;
        this.f74770l = f2;
        this.f74771m = map;
        this.n = map2;
        this.o = f3;
        this.p = businessLine;
        this.q = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f74760a;
        int i3 = this.q;
        Object obj3 = this.p;
        Object obj4 = this.n;
        Object obj5 = this.f74771m;
        Object obj6 = this.o;
        Object obj7 = this.f74770l;
        Object obj8 = this.f74767i;
        Object obj9 = this.f74766h;
        Object obj10 = this.f74769k;
        Object obj11 = this.f74765g;
        Object obj12 = this.f74762d;
        Object obj13 = this.f74761c;
        Object obj14 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                f.b((String) obj14, (String) obj13, (String) obj12, this.f74763e, this.f74764f, (String) obj11, (y) obj9, (q) obj8, this.f74768j, (String) obj10, (Float) obj7, (Map) obj5, (Map) obj4, (Float) obj6, (BusinessLine) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                f.b((String) obj14, (String) obj13, (String) obj12, this.f74763e, this.f74764f, (String) obj11, (y) obj9, (q) obj8, this.f74768j, (String) obj10, (Float) obj7, (Map) obj5, (Map) obj4, (Float) obj6, (BusinessLine) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(this.f74763e | 1);
                int iT4 = androidx.compose.runtime.j.t(i3);
                in.swiggy.android.compose.search.screen.a.i((f1) obj14, this.f74764f, (in.swiggy.android.compose.search.result.loading.g) obj13, this.f74768j, (r) obj12, (Function1) obj11, (Function1) obj10, (o) obj9, (Function0) obj8, (Function0) obj7, (in.swiggy.android.compose.search.result.veg.f) obj6, (Function0) obj5, (Function1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, iT3, iT4);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(f1 f1Var, boolean z, in.swiggy.android.compose.search.result.loading.g gVar, boolean z2, r rVar, Function1 function1, Function1 function2, o oVar, Function0 function0, Function0 function3, in.swiggy.android.compose.search.result.veg.f fVar, Function0 function4, Function1 function5, Function0 function6, int i2, int i3) {
        this.f74760a = 2;
        this.b = f1Var;
        this.f74764f = z;
        this.f74761c = gVar;
        this.f74768j = z2;
        this.f74762d = rVar;
        this.f74765g = function1;
        this.f74769k = function2;
        this.f74766h = oVar;
        this.f74767i = function0;
        this.f74770l = function3;
        this.o = fVar;
        this.f74771m = function4;
        this.n = function5;
        this.p = function6;
        this.f74763e = i2;
        this.q = i3;
    }
}
