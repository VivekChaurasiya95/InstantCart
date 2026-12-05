package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.q;
import in.swiggy.android.commonsFeature.utils.FloatyOrderType;
import in.swiggy.android.compose.screen.host.ag;
import in.swiggy.android.compose.screen.host.bg;
import in.swiggy.android.compose.screen.host.pc;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33407a = 3;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f33412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f33413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f33414i;

    public /* synthetic */ b(q qVar, z0 z0Var, int i2, boolean z, String str, Function1 function1, in.swiggy.android.dls.icon.compose.b bVar, in.swiggy.android.dls.icon.compose.b bVar2, int i3) {
        this.f33411f = qVar;
        this.f33413h = z0Var;
        this.f33412g = i2;
        this.b = z;
        this.f33414i = str;
        this.f33410e = function1;
        this.f33409d = bVar;
        this.f33408c = bVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33407a;
        int i3 = this.f33412g;
        Object obj3 = this.f33408c;
        Object obj4 = this.f33409d;
        Object obj5 = this.f33411f;
        Object obj6 = this.f33410e;
        Object obj7 = this.f33414i;
        Object obj8 = this.f33413h;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                d.b((in.swiggy.android.compose.instamart.giftcard.orders.data.h) obj8, this.b, (Function2) obj7, (Function1) obj6, (t) obj4, (in.swiggy.android.compose.instamart.giftcard.orders.data.c) obj3, (q) obj5, (m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                d.a((in.swiggy.android.compose.instamart.giftcard.orders.data.g) obj8, this.b, (in.swiggy.android.compose.instamart.giftcard.orders.data.c) obj3, (t) obj4, (Function1) obj6, (Function1) obj7, (q) obj5, (m) obj, iT2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                ag.a((bg) obj8, (pc) obj7, this.b, (Function0) obj6, (Function0) obj4, (Function0) obj3, (Function0) obj5, (m) obj, iT3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.widget.grid.rxcards.view.di.b.d((q) obj5, (z0) obj8, this.f33412g, this.b, (String) obj7, (Function1) obj6, (in.swiggy.android.dls.icon.compose.b) obj4, (in.swiggy.android.dls.icon.compose.b) obj3, (m) obj, iT4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iT5 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.widget.instamart.grid.di.a.b((in.swiggy.android.dls.compose.filterchip.active.a) obj8, (q) obj5, (Haptic) obj7, this.b, (FilterUiSize) obj6, (FilterChipShape) obj4, (Function0) obj3, (m) obj, iT5);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT6 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.feature.chatbubble.v2.ui.c.b((String) obj8, (String) obj7, (String) obj6, this.f33412g, this.b, (q) obj5, (FloatyOrderType) obj4, (Function0) obj3, (m) obj, iT6);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(in.swiggy.android.compose.instamart.giftcard.orders.data.g gVar, boolean z, in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar, t tVar, Function1 function1, Function1 function2, q qVar, int i2) {
        this.f33413h = gVar;
        this.b = z;
        this.f33408c = cVar;
        this.f33409d = tVar;
        this.f33410e = function1;
        this.f33414i = function2;
        this.f33411f = qVar;
        this.f33412g = i2;
    }

    public /* synthetic */ b(in.swiggy.android.compose.instamart.giftcard.orders.data.h hVar, boolean z, Function2 function2, Function1 function1, t tVar, in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar, q qVar, int i2) {
        this.f33413h = hVar;
        this.b = z;
        this.f33414i = function2;
        this.f33410e = function1;
        this.f33409d = tVar;
        this.f33408c = cVar;
        this.f33411f = qVar;
        this.f33412g = i2;
    }

    public /* synthetic */ b(bg bgVar, pc pcVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i2) {
        this.f33413h = bgVar;
        this.f33414i = pcVar;
        this.b = z;
        this.f33410e = function0;
        this.f33409d = function1;
        this.f33408c = function2;
        this.f33411f = function3;
        this.f33412g = i2;
    }

    public /* synthetic */ b(in.swiggy.android.dls.compose.filterchip.active.a aVar, q qVar, Haptic haptic, boolean z, FilterUiSize filterUiSize, FilterChipShape filterChipShape, Function0 function0, int i2) {
        this.f33413h = aVar;
        this.f33411f = qVar;
        this.f33414i = haptic;
        this.b = z;
        this.f33410e = filterUiSize;
        this.f33409d = filterChipShape;
        this.f33408c = function0;
        this.f33412g = i2;
    }

    public /* synthetic */ b(String str, String str2, String str3, int i2, boolean z, q qVar, FloatyOrderType floatyOrderType, Function0 function0, int i3) {
        this.f33413h = str;
        this.f33414i = str2;
        this.f33410e = str3;
        this.f33412g = i2;
        this.b = z;
        this.f33411f = qVar;
        this.f33409d = floatyOrderType;
        this.f33408c = function0;
    }
}
