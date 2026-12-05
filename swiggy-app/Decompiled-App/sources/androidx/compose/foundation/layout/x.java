package androidx.compose.foundation.layout;

import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3667a = 3;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3672g;

    public /* synthetic */ x(String str, boolean z, Integer num, TextColor textColor, int i2, int i3) {
        this.b = str;
        this.f3668c = z;
        this.f3672g = num;
        this.f3669d = textColor;
        this.f3670e = i2;
        this.f3671f = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f3667a;
        int i3 = this.f3671f;
        int i4 = this.f3670e;
        Object obj3 = this.f3669d;
        Object obj4 = this.f3672g;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1 | i4);
                z2.a((androidx.compose.ui.q) obj5, (androidx.compose.ui.c) obj4, this.f3668c, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, iT, this.f3671f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1 | i4);
                androidx.compose.material.f0.h((Function0) obj4, (androidx.compose.ui.q) obj5, this.f3668c, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, iT2, this.f3671f);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(1 | i4);
                in.swiggy.android.composer.feature.referral.ui.pop.m.i((androidx.compose.ui.q) obj5, (String) obj4, (in.swiggy.android.composer.feature.referral.ui.pop.g) obj3, this.f3668c, (androidx.compose.runtime.m) obj, iT3, this.f3671f);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.dls.compose.addbutton.p.c(this.f3670e, (androidx.compose.ui.q) obj5, (ItemButtonSize) obj4, this.f3668c, (TextColor) obj3, (androidx.compose.runtime.m) obj, iT4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iT5 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.dls.compose.addbutton.n.k(this.f3668c, this.f3670e, (in.swiggy.android.dls.addbutton.g) obj4, (in.swiggy.android.dls.addbutton.w) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, iT5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iT6 = androidx.compose.runtime.j.t(1 | i4);
                in.swiggy.android.widget.griddishfirst.view.di.a.c((in.swiggy.android.dls.compose.filterchip.model.d) obj4, this.f3668c, (androidx.compose.ui.q) obj5, (Haptic) obj3, (androidx.compose.runtime.m) obj, iT6, this.f3671f);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iT7 = androidx.compose.runtime.j.t(1 | i3);
                in.swiggy.android.instamart.discovery.landing.compose.screen.v0.i((String) obj5, (TextStyleV2) obj4, (TextColor) obj3, this.f3670e, this.f3668c, (androidx.compose.runtime.m) obj, iT7);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iT8 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.widget.grid.dish.first.compose.z.d((String) obj4, (in.swiggy.android.dls.imageloading.a) obj3, this.f3670e, this.f3671f, this.f3668c, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, iT8);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT9 = androidx.compose.runtime.j.t(i4 | 1);
                in.swiggy.android.widget.grid.open.item.v4.compose.y.y((String) obj5, this.f3668c, (Integer) obj4, (TextColor) obj3, (androidx.compose.runtime.m) obj, iT9, this.f3671f);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ x(androidx.compose.ui.q qVar, androidx.compose.ui.c cVar, boolean z, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.b = qVar;
        this.f3672g = cVar;
        this.f3668c = z;
        this.f3669d = fVar;
        this.f3670e = i2;
        this.f3671f = i3;
    }

    public /* synthetic */ x(androidx.compose.ui.q qVar, String str, in.swiggy.android.composer.feature.referral.ui.pop.g gVar, boolean z, int i2, int i3) {
        this.b = qVar;
        this.f3672g = str;
        this.f3669d = gVar;
        this.f3668c = z;
        this.f3670e = i2;
        this.f3671f = i3;
    }

    public /* synthetic */ x(in.swiggy.android.dls.compose.filterchip.model.d dVar, boolean z, androidx.compose.ui.q qVar, Haptic haptic, int i2, int i3) {
        this.f3672g = dVar;
        this.f3668c = z;
        this.b = qVar;
        this.f3669d = haptic;
        this.f3670e = i2;
        this.f3671f = i3;
    }

    public /* synthetic */ x(String str, in.swiggy.android.dls.imageloading.a aVar, int i2, int i3, boolean z, androidx.compose.ui.q qVar, int i4) {
        this.f3672g = str;
        this.f3669d = aVar;
        this.f3670e = i2;
        this.f3671f = i3;
        this.f3668c = z;
        this.b = qVar;
    }

    public /* synthetic */ x(String str, TextStyleV2 textStyleV2, TextColor textColor, int i2, boolean z, int i3) {
        this.b = str;
        this.f3672g = textStyleV2;
        this.f3669d = textColor;
        this.f3670e = i2;
        this.f3668c = z;
        this.f3671f = i3;
    }

    public /* synthetic */ x(int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, boolean z, TextColor textColor, int i3) {
        this.f3670e = i2;
        this.b = qVar;
        this.f3672g = itemButtonSize;
        this.f3668c = z;
        this.f3669d = textColor;
        this.f3671f = i3;
    }

    public /* synthetic */ x(Function0 function0, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.f3672g = function0;
        this.b = qVar;
        this.f3668c = z;
        this.f3669d = fVar;
        this.f3670e = i2;
        this.f3671f = i3;
    }

    public /* synthetic */ x(boolean z, int i2, in.swiggy.android.dls.addbutton.g gVar, in.swiggy.android.dls.addbutton.w wVar, androidx.compose.ui.q qVar, int i3) {
        this.f3668c = z;
        this.f3670e = i2;
        this.f3672g = gVar;
        this.f3669d = wVar;
        this.b = qVar;
        this.f3671f = i3;
    }
}
