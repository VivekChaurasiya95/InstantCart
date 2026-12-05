package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5205a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5208e;

    public /* synthetic */ q0(Object obj, Object obj2, boolean z, int i2, int i3) {
        this.f5205a = i3;
        this.f5207d = obj;
        this.f5208e = obj2;
        this.b = z;
        this.f5206c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5205a;
        int i3 = this.f5206c;
        Object obj3 = this.f5208e;
        boolean z = this.b;
        Object obj4 = this.f5207d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                y.b(z, (ResolvedTextDirection) obj4, (p0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.screen.host.s0.h((in.swiggy.android.widget.menu.header.compose.kit.a) obj4, (androidx.compose.ui.q) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                com.google.android.gms.ads.y.d(z, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.services.b0.d((in.swiggy.android.floatingcta.g) obj4, z, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.nudge.callout.compose.internal.d.a((in.swiggy.dls.common_component_kit.model.k) obj4, (androidx.compose.ui.q) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.c.a((in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c) obj4, z, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.d((in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj4, z, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.z((String) obj4, (String) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.restaurant.card.compose.u0) obj4).g((in.swiggy.android.widget.restaurant.card.compose.v0) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.tooltip.compose.n.a(z, (Function0) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.e.g((String) obj4, z, (TextColor) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.e.c((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) obj4, z, (Boolean) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).intValue();
                androidx.camera.core.impl.utils.p.e((in.swiggy.grouporder.states.s) obj4, z, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                com.facebook.appevents.ml.g.e((in.swiggy.grouporder.states.n) obj4, z, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ q0(Object obj, boolean z, Object obj2, int i2, int i3) {
        this.f5205a = i3;
        this.f5207d = obj;
        this.b = z;
        this.f5208e = obj2;
        this.f5206c = i2;
    }

    public /* synthetic */ q0(boolean z, Object obj, Object obj2, int i2, int i3) {
        this.f5205a = i3;
        this.b = z;
        this.f5207d = obj;
        this.f5208e = obj2;
        this.f5206c = i2;
    }
}
