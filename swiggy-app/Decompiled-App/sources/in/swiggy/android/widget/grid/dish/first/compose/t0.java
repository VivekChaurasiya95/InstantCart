package in.swiggy.android.widget.grid.dish.first.compose;

import androidx.compose.foundation.l2;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72339a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f72340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f72341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f72342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f72343f;

    public /* synthetic */ t0(in.swiggy.android.widget.compose.kit.m mVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, GridDishFirstSection gridDishFirstSection, int i2, GridLayout gridLayout) {
        this.f72339a = 1;
        this.f72340c = mVar;
        this.f72341d = aVar;
        this.f72342e = gridDishFirstSection;
        this.b = i2;
        this.f72343f = gridLayout;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72339a;
        int i3 = this.b;
        Object obj3 = this.f72343f;
        Object obj4 = this.f72342e;
        Object obj5 = this.f72341d;
        Object obj6 = this.f72340c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                ((b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                in.swiggy.android.widget.compose.kit.m mVar = (in.swiggy.android.widget.compose.kit.m) obj6;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj5;
                GridDishFirstSection gridDishFirstSection = (GridDishFirstSection) obj4;
                GridLayout gridLayout = (GridLayout) obj3;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                in.swiggy.android.widget.compose.kit.h hVar = mVar.f69926a;
                Function1 function1 = hVar.p;
                String str = aVar.getMenuItem().getMenuItem().mId;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                String id = mVar.b.getData().getId();
                String menuCategoryIdentifier = gridDishFirstSection.getMenuCategoryIdentifier();
                int i4 = hVar.f69877a;
                int columns = gridLayout.getColumns();
                function1.invoke(new in.swiggy.android.widget.dish.compose.kit.d(str2, id, iIntValue, iIntValue2, menuCategoryIdentifier, i4, this.b, columns < 1 ? 1 : columns, (Intrinsics.e(gridDishFirstSection.getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE) || Intrinsics.e(gridDishFirstSection.getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_TOPPICKS.INSTANCE)) ? false : true, aVar.getMenuItem().getMenuItem().mName, false, 1024));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.im.cross.sell.compose.g) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.widget.instamart.tooltip.compose.b.d(iT, (androidx.compose.runtime.m) obj, (androidx.compose.ui.q) obj3, (String) obj6, (String) obj5, (String) obj4);
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.masthead.compose.a) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.cross.sell.compose.i.b((List) obj6, (l2) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.discovery.facets.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.p.f((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj6, (in.swiggy.android.dls.imageloading.a) obj5, (Function1) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.menu.header.compose.c) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) obj6).a((c2) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ t0(int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f72339a = i3;
        this.f72340c = obj;
        this.f72341d = obj2;
        this.f72342e = obj3;
        this.f72343f = obj4;
        this.b = i2;
    }
}
