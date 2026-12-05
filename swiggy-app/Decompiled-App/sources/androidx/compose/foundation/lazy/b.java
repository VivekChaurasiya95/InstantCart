package androidx.compose.foundation.lazy;

import androidx.compose.foundation.layout.a2;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.compose.GridContentAlignmentUi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3732a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3740j;

    public /* synthetic */ b(androidx.compose.ui.q qVar, d0 d0Var, a2 a2Var, androidx.compose.foundation.layout.g gVar, androidx.compose.ui.f fVar, androidx.compose.foundation.gestures.c0 c0Var, boolean z, Function1 function1, int i2) {
        this.f3734d = qVar;
        this.f3736f = d0Var;
        this.f3737g = a2Var;
        this.f3738h = gVar;
        this.f3739i = fVar;
        this.f3740j = c0Var;
        this.b = z;
        this.f3733c = function1;
        this.f3735e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f3732a;
        int i3 = this.f3735e;
        Object obj3 = this.f3734d;
        Object obj4 = this.f3733c;
        Object obj5 = this.f3740j;
        Object obj6 = this.f3739i;
        Object obj7 = this.f3738h;
        Object obj8 = this.f3737g;
        Object obj9 = this.f3736f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1 | i3);
                s.d((androidx.compose.ui.q) obj3, (d0) obj9, (a2) obj8, (androidx.compose.foundation.layout.g) obj7, (androidx.compose.ui.f) obj6, (androidx.compose.foundation.gestures.c0) obj5, this.b, (Function1) obj4, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1 | i3);
                in.swiggy.android.compose.search.result.filters.z.b((in.swiggy.android.compose.search.result.filters.u) obj9, (Function0) obj8, (Function2) obj7, (in.swiggy.android.compose.search.result.filters.n) obj6, this.b, (Function0) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.dls.compose.filterchip.dropdown.n.c((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj3, (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj9, this.b, (FilterChipShape) obj8, (androidx.compose.ui.window.u) obj7, (Function1) obj4, (Function0) obj6, (Function0) obj5, (androidx.compose.runtime.m) obj, iT3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.commons.utils.c.g((String) obj9, (String) obj8, (String) obj7, (TextStyleV2) obj6, (TextColor) obj5, (GridContentAlignmentUi) obj4, this.b, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT4, this.f3735e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(in.swiggy.android.compose.search.result.filters.u uVar, Function0 function0, Function2 function2, in.swiggy.android.compose.search.result.filters.n nVar, boolean z, Function0 function1, Function1 function3, androidx.compose.ui.q qVar, int i2) {
        this.f3736f = uVar;
        this.f3737g = function0;
        this.f3738h = function2;
        this.f3739i = nVar;
        this.b = z;
        this.f3740j = function1;
        this.f3733c = function3;
        this.f3734d = qVar;
        this.f3735e = i2;
    }

    public /* synthetic */ b(in.swiggy.android.dls.compose.filterchip.dropdown.h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, boolean z, FilterChipShape filterChipShape, androidx.compose.ui.window.u uVar, Function1 function1, Function0 function0, Function0 function2, int i2) {
        this.f3734d = hVar;
        this.f3736f = aVar;
        this.b = z;
        this.f3737g = filterChipShape;
        this.f3738h = uVar;
        this.f3733c = function1;
        this.f3739i = function0;
        this.f3740j = function2;
        this.f3735e = i2;
    }

    public /* synthetic */ b(String str, String str2, String str3, TextStyleV2 textStyleV2, TextColor textColor, GridContentAlignmentUi gridContentAlignmentUi, boolean z, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f3736f = str;
        this.f3737g = str2;
        this.f3738h = str3;
        this.f3739i = textStyleV2;
        this.f3740j = textColor;
        this.f3733c = gridContentAlignmentUi;
        this.b = z;
        this.f3734d = qVar;
        this.f3735e = i3;
    }
}
