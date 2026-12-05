package in.swiggy.address.formV2.ui;

import in.swiggy.android.compose.search.result.filters.q0;
import in.swiggy.android.compose.search.result.filters.t0;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.image.compose.ImageScaleType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28274a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f28276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f28277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f28279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f28280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f28281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f28282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f28283k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f28284l;

    public /* synthetic */ n(androidx.compose.ui.q qVar, in.swiggy.address.formV2.statemanagers.f fVar, in.swiggy.address.formV2.statemanagers.p pVar, boolean z, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function0, boolean z2, int i2) {
        this.f28278f = qVar;
        this.f28279g = fVar;
        this.f28280h = pVar;
        this.f28275c = z;
        this.b = function1;
        this.f28281i = function2;
        this.f28282j = function3;
        this.f28283k = function4;
        this.f28284l = function0;
        this.f28276d = z2;
        this.f28277e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28274a;
        int i3 = this.f28277e;
        Object obj3 = this.f28278f;
        Object obj4 = this.f28284l;
        Object obj5 = this.f28283k;
        Object obj6 = this.f28282j;
        Object obj7 = this.f28281i;
        Object obj8 = this.b;
        Object obj9 = this.f28280h;
        Object obj10 = this.f28279g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                j.b((androidx.compose.ui.q) obj3, (in.swiggy.address.formV2.statemanagers.f) obj10, (in.swiggy.address.formV2.statemanagers.p) obj9, this.f28275c, (Function1) obj8, (Function1) obj7, (Function1) obj6, (Function1) obj5, (Function0) obj4, this.f28276d, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.compose.search.screen.v.d((in.swiggy.android.compose.search.result.f0) obj3, (in.swiggy.android.compose.search.screen.w) obj10, (in.swiggy.android.compose.search.result.filters.a) obj9, (Function1) obj8, (q0) obj7, (t0) obj6, (h0) obj5, (in.swiggy.android.widget.compose.factory.a) obj4, this.f28275c, this.f28276d, (androidx.compose.runtime.m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                com.facebook.appevents.ml.g.c((String) obj10, (Integer) obj9, (String) obj8, (String) obj7, this.f28275c, (in.swiggy.android.widget.compose.kit.y) obj6, (ImageScaleType) obj5, this.f28276d, (in.swiggy.android.widget.image.compose.c) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n(in.swiggy.android.compose.search.result.f0 f0Var, in.swiggy.android.compose.search.screen.w wVar, in.swiggy.android.compose.search.result.filters.a aVar, Function1 function1, q0 q0Var, t0 t0Var, h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar2, boolean z, boolean z2, int i2) {
        this.f28278f = f0Var;
        this.f28279g = wVar;
        this.f28280h = aVar;
        this.b = function1;
        this.f28281i = q0Var;
        this.f28282j = t0Var;
        this.f28283k = h0Var;
        this.f28284l = aVar2;
        this.f28275c = z;
        this.f28276d = z2;
        this.f28277e = i2;
    }

    public /* synthetic */ n(String str, Integer num, String str2, String str3, boolean z, in.swiggy.android.widget.compose.kit.y yVar, ImageScaleType imageScaleType, boolean z2, in.swiggy.android.widget.image.compose.c cVar, androidx.compose.ui.q qVar, int i2) {
        this.f28279g = str;
        this.f28280h = num;
        this.b = str2;
        this.f28281i = str3;
        this.f28275c = z;
        this.f28282j = yVar;
        this.f28283k = imageScaleType;
        this.f28276d = z2;
        this.f28284l = cVar;
        this.f28278f = qVar;
        this.f28277e = i2;
    }
}
