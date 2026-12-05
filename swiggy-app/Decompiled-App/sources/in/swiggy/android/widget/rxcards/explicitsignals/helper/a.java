package in.swiggy.android.widget.rxcards.explicitsignals.helper;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.widget.restaurant.commons.services.d;
import in.swiggy.android.widget.restaurant.commons.services.e;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowSize;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f77932a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f77932a = cVar;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = (View) obj;
        view.getClass();
        c cVar = this.f77932a;
        boolean z = cVar.w;
        RestaurantEntity restaurantEntity = cVar.f77937e;
        if (z) {
            return Unit.f87273a;
        }
        in.swiggy.android.analytics.interfaces.a aVar = cVar.f77936d;
        aVar.d(aVar.v(cVar.f77939g, cVar.f77938f, "click-explicit-icon", restaurantEntity.getData().mId, cVar.f77944l));
        in.swiggy.android.analytics.interfaces.a aVar2 = cVar.f77936d;
        aVar2.a(aVar2.v(cVar.f77939g, cVar.f77938f, "impression-explicit-half-card", restaurantEntity.getData().mId, cVar.f77944l));
        k kVar = cVar.f77934a;
        com.google.android.material.datepicker.c cVar2 = cVar.x;
        if (cVar2 != null) {
            PopupWindow popupWindow = (PopupWindow) cVar2.f22073d;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            cVar2.f22073d = null;
            cVar.x = null;
            cVar.v.f(false);
        }
        in.swiggy.android.widget.restaurant.commons.services.b bVar = cVar.p;
        e eVar = cVar.q;
        in.swiggy.android.widget.restaurant.commons.services.a aVar3 = cVar.n;
        d dVar = cVar.o;
        String str = cVar.f77938f;
        ArrayList arrayListL = a0.l(cVar.b ? dVar : aVar3, Intrinsics.e(str, "collection-hidden") ? eVar : bVar);
        if (Intrinsics.e(str, "collection-hidden")) {
            arrayListL.remove(aVar3);
            arrayListL.remove(dVar);
            arrayListL.remove(bVar);
            if (!arrayListL.contains(eVar)) {
                arrayListL.add(eVar);
            }
        } else if (cVar.b) {
            arrayListL.clear();
            arrayListL.add(dVar);
        } else {
            arrayListL.clear();
            arrayListL.add(aVar3);
            if (Intrinsics.e(str, "food-page")) {
                arrayListL.add(bVar);
            } else {
                Boolean boolValueOf = str != null ? Boolean.valueOf(StringsKt.K(str, "collection", false)) : null;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(boolValueOf, bool)) {
                    arrayListL.add(bVar);
                } else {
                    if (Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, "landing-page-", false)) : null, bool)) {
                        arrayListL.add(bVar);
                    }
                }
            }
        }
        if (cVar.y) {
            arrayListL.add(0, cVar.r);
        }
        in.swiggy.dls.componentkit.overflow.datamodels.e eVar2 = new in.swiggy.dls.componentkit.overflow.datamodels.e(arrayListL, OverflowSize.SMALL, new b(cVar, 1), new ExplicitSignalRestoHelper$showOverflow$2(1, cVar, c.class, "processActionItem", "processActionItem(Lin/swiggy/dls/componentkit/overflow/datamodels/ActionItem;)V", 0), new ExplicitSignalRestoHelper$showOverflow$3(2, cVar, c.class, "overflowShown", "overflowShown(Ljava/util/List;Z)V", 0), null, null, 192);
        Context context = view.getContext();
        context.getClass();
        com.google.android.material.datepicker.c cVarD = in.swiggy.android.accounts.utils.b.d(eVar2, context);
        cVar.x = cVarD;
        cVarD.c(kVar.m(g.dimen_20dp), kVar.m(this.b), view, true);
        return Unit.f87273a;
    }
}
