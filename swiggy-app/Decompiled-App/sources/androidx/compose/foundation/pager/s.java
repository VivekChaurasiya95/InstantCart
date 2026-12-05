package androidx.compose.foundation.pager;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.material.m3;
import androidx.compose.material.p3;
import in.swiggy.android.compose.screen.host.z7;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroRetainedState;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.grid.compose.h1;
import in.swiggy.android.widget.grid.compose.i1;
import in.swiggy.dls.componentkit.reminderWidgetV2.ui.ReminderWidgetV2Item;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4408a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4410d;

    public /* synthetic */ s(MroCartService mroCartService, String str, boolean z) {
        this.f4408a = 4;
        this.f4409c = mroCartService;
        this.f4410d = str;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c2 c2Var;
        int i2 = this.f4408a;
        int i3 = 2;
        Object objValueOf = null;
        int i4 = 0;
        Object obj2 = this.f4410d;
        boolean z = this.b;
        Object obj3 = this.f4409c;
        switch (i2) {
            case 0:
                f0 f0Var = (f0) obj3;
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj2;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                if (z) {
                    t tVar = new t(f0Var, d0Var, i4);
                    kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                    b0Var.a(androidx.compose.ui.semantics.m.y, new androidx.compose.ui.semantics.a(null, tVar));
                    b0Var.a(androidx.compose.ui.semantics.m.A, new androidx.compose.ui.semantics.a(null, new t(f0Var, d0Var, 1)));
                } else {
                    t tVar2 = new t(f0Var, d0Var, i3);
                    kotlin.reflect.k[] kVarArr2 = androidx.compose.ui.semantics.y.f8268a;
                    b0Var.a(androidx.compose.ui.semantics.m.z, new androidx.compose.ui.semantics.a(null, tVar2));
                    b0Var.a(androidx.compose.ui.semantics.m.B, new androidx.compose.ui.semantics.a(null, new t(f0Var, d0Var, 3)));
                }
                return Unit.f87273a;
            case 1:
                String str = (String) obj3;
                p3 p3Var = (p3) obj2;
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                if (z) {
                    androidx.compose.ui.semantics.y.k(b0Var2, 0);
                }
                kotlin.reflect.k[] kVarArr3 = androidx.compose.ui.semantics.y.f8268a;
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8257d;
                kotlin.reflect.k kVar = androidx.compose.ui.semantics.y.f8268a[2];
                b0Var2.a(a0Var, str);
                androidx.compose.ui.semantics.y.a(b0Var2, new m3(p3Var, 0));
                return Unit.f87273a;
            case 2:
                Restaurant restaurant = (Restaurant) obj3;
                z7 z7Var = (z7) obj2;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar.getClass();
                if (!z || restaurant == null || !z7.e(restaurant) || aVar.isEmpty() || aVar.d() <= 0 || !Intrinsics.e(restaurant.mId, aVar.g0()) || z7Var.C) {
                    z7Var.i(aVar, false);
                    return Unit.f87273a;
                }
                z7Var.u = restaurant.mId;
                z7Var.m(restaurant);
                return Unit.f87273a;
            case 3:
                Context context = (Context) obj3;
                Function0 function0 = (Function0) obj2;
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                String string = context.getString(in.swiggy.android.dls.p.decrement_button_description);
                string.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, string);
                if (z) {
                    androidx.compose.ui.semantics.y.e(b0Var3, context.getString(in.swiggy.android.dls.p.decrement_button_description), new in.swiggy.android.composer.feature.voiceSearch.ui.f(9, function0));
                }
                return Unit.f87273a;
            case 4:
                return MroCartService.retainShouldRefreshPageMetadata$lambda$0((MroCartService) obj3, (String) obj2, z, (MroRetainedState) obj);
            case 5:
                List list = (List) obj3;
                i1 i1Var = (i1) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int iC = z ? h1.c(iIntValue, list.size()) : iIntValue;
                for (in.swiggy.android.widget.grid.compose.l lVar : (Iterable) list.get(iC)) {
                    String strK = (lVar == null || (c2Var = lVar.b) == null) ? null : c2Var.k();
                    if (strK != null) {
                        objValueOf = strK;
                        if (objValueOf == null) {
                            objValueOf = Integer.valueOf(iC);
                        }
                        return i1Var.f71619c + "_" + iIntValue + "_" + objValueOf;
                    }
                }
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(iC);
                }
                return i1Var.f71619c + "_" + iIntValue + "_" + objValueOf;
            default:
                in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b bVar = (in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b) obj3;
                ReminderWidgetV2Item reminderWidgetV2Item = (ReminderWidgetV2Item) obj;
                reminderWidgetV2Item.getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.b bVar2 = new in.swiggy.android.widget.menu.filter.badge.compose.b(7, reminderWidgetV2Item, (in.swiggy.android.widget.compose.kit.y) obj2);
                ViewGroup.LayoutParams layoutParams = reminderWidgetV2Item.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-1, z ? -1 : -2);
                }
                layoutParams.height = z ? -1 : -2;
                reminderWidgetV2Item.setLayoutParams(layoutParams);
                float f2 = reminderWidgetV2Item.getResources().getDisplayMetrics().density;
                reminderWidgetV2Item.setPadding(reminderWidgetV2Item.getPaddingLeft(), (int) (12.0f * f2), reminderWidgetV2Item.getPaddingRight(), (int) (16.0f * f2));
                reminderWidgetV2Item.setDataModel(bVar.f76739f);
                reminderWidgetV2Item.setProductImageValue(bVar.f76740g);
                reminderWidgetV2Item.setHeaderImageDataValue(bVar.f76741h);
                reminderWidgetV2Item.setCtaMetaImageDataValue(bVar.f76742i);
                reminderWidgetV2Item.setHeaderTitleColorValue(bVar.f76743j);
                reminderWidgetV2Item.setSubTitleColorValue(bVar.f76744k);
                reminderWidgetV2Item.setLeftCtaTextColor(bVar.f76745l);
                reminderWidgetV2Item.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(bVar2, 20));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ s(Object obj, boolean z, Object obj2, int i2) {
        this.f4408a = i2;
        this.f4409c = obj;
        this.b = z;
        this.f4410d = obj2;
    }

    public /* synthetic */ s(boolean z, Object obj, Object obj2, int i2) {
        this.f4408a = i2;
        this.b = z;
        this.f4409c = obj;
        this.f4410d = obj2;
    }
}
