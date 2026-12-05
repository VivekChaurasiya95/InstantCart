package in.swiggy.android.widget.dish.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.compose.runtime.i0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.dish.compose.kit.j0;
import in.swiggy.android.widget.grid.dish.first.compose.d0;
import in.swiggy.android.widget.restaurant.card.compose.t1;
import in.swiggy.android.widget.restaurant.card.compose.x1;
import in.swiggy.android.widget.rig.compose.kit.u0;
import in.swiggy.android.widget.rig.compose.t0;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.util.DlsWordEllipsisTextView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71045a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f71046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f71047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f71048e;

    public /* synthetic */ v(in.swiggy.android.widget.staggered.grid.compose.a aVar, BusinessLine businessLine, ThemeColorMode themeColorMode, Function0 function0, int i2) {
        this.f71045a = 10;
        this.f71047d = aVar;
        this.f71048e = businessLine;
        this.f71046c = themeColorMode;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.dls.imageloading.a aVar;
        int i2 = this.f71045a;
        Object obj3 = this.f71046c;
        Object obj4 = this.b;
        Object obj5 = this.f71048e;
        Object obj6 = this.f71047d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                com.facebook.appevents.iap.t.g((j0) obj6, (androidx.compose.ui.q) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                com.google.common.util.concurrent.c.c((in.swiggy.android.widget.faq.compose.g) obj6, (Function0) obj4, (Function0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                Function0 function0 = (Function0) obj4;
                in.swiggy.android.widget.grid.compose.l lVar = (in.swiggy.android.widget.grid.compose.l) obj6;
                k0 k0Var = (k0) obj5;
                in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((in.swiggy.android.widget.compose.factory.a) function0.invoke()).b(lVar.b).a(lVar.b, k0Var, yVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                d0.c((String) obj6, (TextStyleV2) obj4, (TextColor) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(224641));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.restaurant.collection.item.compose.c.b((in.swiggy.android.widget.grid.restaurant.collection.item.compose.f) obj6, (androidx.compose.ui.q) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.clustercard.di.a.c((in.swiggy.android.widget.paybill.generation.compose.p) obj6, (in.swiggy.android.widget.compose.kit.y) obj4, (ThemeColorMode) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(3073));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.instamart.item.kit.marker.c.f((String) obj6, (in.swiggy.android.widget.quick.item.compose.kit.j) obj3, (androidx.compose.ui.q) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 7:
                in.swiggy.android.widget.compose.factory.a aVar2 = (in.swiggy.android.widget.compose.factory.a) obj6;
                in.swiggy.android.widget.rdg.compose.kit.h hVar = (in.swiggy.android.widget.rdg.compose.kit.h) obj5;
                k0 k0Var2 = (k0) obj4;
                in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    aVar2.b(hVar).a(hVar, k0Var2, yVar2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                ((t1) obj6).j((x1) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 9:
                List list = (List) obj6;
                u0 u0Var = (u0) obj5;
                Function0 function1 = (Function0) obj4;
                Function2 function2 = (Function2) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    t0.n(list, u0Var.f77822a.size(), u0Var.b, u0Var.f77823c, function1, function2, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                androidx.transition.h.q((in.swiggy.android.widget.staggered.grid.compose.a) obj6, (BusinessLine) obj5, (ThemeColorMode) obj3, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.tooltip.compose.n.c((in.swiggy.android.widget.tooltip.compose.kit.e) obj6, androidx.compose.ui.n.b, (Function0) obj4, (Function0) obj3, (Function1) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(196609));
                return Unit.f87273a;
            case 12:
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f) obj6;
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) obj5;
                androidx.camera.core.c cVar = (androidx.camera.core.c) obj4;
                DlsWordEllipsisTextView dlsWordEllipsisTextView = (DlsWordEllipsisTextView) obj3;
                String str = (String) obj;
                in.swiggy.android.dls.span.e eVar = (in.swiggy.android.dls.span.e) obj2;
                int i3 = OrderTrackingStatusCardView.N;
                str.getClass();
                eVar.getClass();
                if (fVar == null || (aVar = fVar.f81314c) == null) {
                    return Unit.f87273a;
                }
                in.swiggy.android.dls.imageloading.h hVar2 = aVar.f45171a;
                in.swiggy.android.dls.imageloading.c cVar2 = aVar.b;
                int i4 = orderTrackingStatusCardView.o;
                String strB = hVar2.b(i4, i4, str);
                Drawable drawable = orderTrackingStatusCardView.p;
                if (drawable == null && orderTrackingStatusCardView.q == null) {
                    orderTrackingStatusCardView.q = str;
                    cVar2.R(strB, new in.swiggy.android.menupage.utils.cart.j(new in.swiggy.android.widget.grid.dish.first.compose.factory.j(orderTrackingStatusCardView, eVar, cVar, dlsWordEllipsisTextView, 11)));
                } else if (drawable != null) {
                    orderTrackingStatusCardView.p(drawable, eVar, (ImageSpan) ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i) cVar).f81325e.invoke(drawable), orderTrackingStatusCardView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                    Context context = dlsWordEllipsisTextView.getContext();
                    context.getClass();
                    dlsWordEllipsisTextView.setPlainEllipsisText(eVar.a(context));
                }
                return Unit.f87273a;
            default:
                OrderTrackingStatusCardView orderTrackingStatusCardView2 = (OrderTrackingStatusCardView) obj5;
                DlsTextView dlsTextView = (DlsTextView) obj4;
                androidx.camera.core.c cVar3 = (androidx.camera.core.c) obj3;
                String str2 = (String) obj;
                in.swiggy.android.dls.span.e eVar2 = (in.swiggy.android.dls.span.e) obj2;
                int i5 = OrderTrackingStatusCardView.N;
                str2.getClass();
                eVar2.getClass();
                in.swiggy.android.dls.imageloading.a aVar3 = ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f) obj6).f81314c;
                in.swiggy.android.dls.imageloading.h hVar3 = aVar3.f45171a;
                in.swiggy.android.dls.imageloading.c cVar4 = aVar3.b;
                int i6 = orderTrackingStatusCardView2.o;
                String strB2 = hVar3.b(i6, i6, str2);
                Drawable drawable2 = orderTrackingStatusCardView2.r;
                if (drawable2 == null && orderTrackingStatusCardView2.s == null) {
                    orderTrackingStatusCardView2.s = str2;
                    cVar4.R(strB2, new in.swiggy.android.menupage.utils.cart.j(new in.swiggy.dls.componentkit.orderTracking.orderStatus.o(orderTrackingStatusCardView2, dlsTextView, eVar2, cVar3, 2)));
                    return Unit.f87273a;
                }
                if (drawable2 == null) {
                    return null;
                }
                orderTrackingStatusCardView2.p(drawable2, eVar2, (ImageSpan) ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h) cVar3).f81322e.invoke(drawable2), orderTrackingStatusCardView2.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                Context context2 = dlsTextView.getContext();
                context2.getClass();
                dlsTextView.setText(eVar2.a(context2));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ v(int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f71045a = i3;
        this.f71047d = obj;
        this.b = obj2;
        this.f71046c = obj3;
        this.f71048e = obj4;
    }

    public /* synthetic */ v(Object obj, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, int i2, int i3) {
        this.f71045a = i3;
        this.f71047d = obj;
        this.f71048e = qVar;
        this.b = function0;
        this.f71046c = function1;
    }

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f71045a = i2;
        this.f71047d = obj;
        this.f71048e = obj2;
        this.b = obj3;
        this.f71046c = obj4;
    }

    public /* synthetic */ v(String str, in.swiggy.android.widget.quick.item.compose.kit.j jVar, androidx.compose.ui.q qVar, Function0 function0, int i2) {
        this.f71045a = 6;
        this.f71047d = str;
        this.f71046c = jVar;
        this.f71048e = qVar;
        this.b = function0;
    }

    public /* synthetic */ v(Function0 function0, in.swiggy.android.widget.grid.compose.l lVar, k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar) {
        this.f71045a = 2;
        this.b = function0;
        this.f71047d = lVar;
        this.f71048e = k0Var;
        this.f71046c = yVar;
    }
}
