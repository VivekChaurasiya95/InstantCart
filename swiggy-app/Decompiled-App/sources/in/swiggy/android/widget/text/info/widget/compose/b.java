package in.swiggy.android.widget.text.info.widget.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.tooltip.compose.n;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.models.o;
import in.swiggy.dls.componentkit.orderitemcard.models.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78810a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f78811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f78812d;

    public /* synthetic */ b(q qVar, in.swiggy.dls.componentkit.orderitemcard.models.b bVar, Haptic haptic, int i2) {
        this.f78810a = 5;
        this.f78812d = qVar;
        this.b = bVar;
        this.f78811c = haptic;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78810a;
        Object obj3 = this.f78812d;
        Object obj4 = this.f78811c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.d((in.swiggy.android.widget.text.info.widget.compose.kit.b) obj5, (y) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) obj5;
                in.swiggy.android.widget.tooltip.compose.kit.e eVar = (in.swiggy.android.widget.tooltip.compose.kit.e) obj4;
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    n.e(cVar, eVar.f78922a.b, eVar.f78923c, eVar.f78924d, eVar.f78925e, dVar.v0(eVar.f78926f), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.g((in.swiggy.android.widget.unserviceable.restaurant.compose.c) obj5, (Function0) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 3:
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) obj4;
                o oVar = (o) obj3;
                in.swiggy.android.dls.span.e eVar2 = (in.swiggy.android.dls.span.e) obj;
                String str = (String) obj2;
                int i3 = OrderTrackingStatusCardView.N;
                eVar2.getClass();
                str.getClass();
                in.swiggy.android.dls.imageloading.a aVar = ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f) obj5).f81314c;
                h hVar = aVar.f45171a;
                in.swiggy.android.dls.imageloading.c cVar2 = aVar.b;
                int i4 = orderTrackingStatusCardView.f81251d;
                String strB = hVar.b(i4, i4, str);
                Drawable drawable = orderTrackingStatusCardView.x;
                if (drawable == null && orderTrackingStatusCardView.y == null) {
                    orderTrackingStatusCardView.y = str;
                    cVar2.R(strB, new in.swiggy.android.menupage.utils.cart.j(new in.swiggy.android.widget.dish.compose.factory.j(22, orderTrackingStatusCardView, eVar2, oVar)));
                    return Unit.f87273a;
                }
                if (drawable == null) {
                    return null;
                }
                DlsTextView dlsTextView = orderTrackingStatusCardView.binding.v;
                orderTrackingStatusCardView.p(drawable, eVar2, (ImageSpan) oVar.b.invoke(drawable), i4);
                Context context = orderTrackingStatusCardView.getContext();
                context.getClass();
                dlsTextView.setText(eVar2.a(context));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                com.bumptech.glide.f.b((k) obj5, (Haptic) obj4, (ThemeType) obj3, (m) obj, j.t(9));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                com.google.android.gms.ads.y.b((q) obj3, (in.swiggy.dls.componentkit.orderitemcard.models.b) obj5, (Haptic) obj4, (m) obj, j.t(7));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                androidx.camera.core.c.a((in.swiggy.grouporder.states.a) obj5, (in.swiggy.grouporder.states.a) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            default:
                in.swiggy.koordinates.addressDefaulting.impl.b bVar = (in.swiggy.koordinates.addressDefaulting.impl.b) obj5;
                in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) obj4;
                in.swiggy.koordinates.core.b bVar2 = (in.swiggy.koordinates.core.b) obj3;
                in.swiggy.koordinates.core.a aVar2 = (in.swiggy.koordinates.core.a) obj;
                in.swiggy.koordinates.core.a aVar3 = (in.swiggy.koordinates.core.a) obj2;
                aVar2.getClass();
                double dC = bVar.c(eVar3, aVar2, bVar2);
                aVar3.getClass();
                return Integer.valueOf(Double.compare(dC, bVar.c(eVar3, aVar3, bVar2)));
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2, Object obj3) {
        this.f78810a = i2;
        this.b = obj;
        this.f78811c = obj2;
        this.f78812d = obj3;
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f78810a = i3;
        this.b = obj;
        this.f78811c = obj2;
        this.f78812d = obj3;
    }
}
