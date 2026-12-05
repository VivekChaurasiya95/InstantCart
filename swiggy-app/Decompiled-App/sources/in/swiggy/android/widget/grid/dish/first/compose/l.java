package in.swiggy.android.widget.grid.dish.first.compose;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstValueOfferGradientDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72292a = 1;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f72293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f72294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f72295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f72296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f72297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f72298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f72299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f72300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f72301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f72302l;

    public /* synthetic */ l(in.swiggy.android.widget.menu.reorder.compose.a0 a0Var, androidx.compose.ui.q qVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function2 function8, int i2) {
        this.f72294d = a0Var;
        this.b = qVar;
        this.f72295e = function1;
        this.f72296f = function2;
        this.f72297g = function3;
        this.f72298h = function4;
        this.f72299i = function5;
        this.f72300j = function6;
        this.f72301k = function7;
        this.f72302l = function8;
        this.f72293c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72292a;
        int i3 = this.f72293c;
        Object obj3 = this.f72302l;
        Object obj4 = this.f72301k;
        Object obj5 = this.f72300j;
        Object obj6 = this.f72299i;
        Object obj7 = this.f72298h;
        Object obj8 = this.f72297g;
        Object obj9 = this.f72296f;
        Object obj10 = this.f72295e;
        Object obj11 = this.f72294d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                p.i((String) obj11, (String) obj10, (List) obj9, (GridDishFirstValueOfferGradientDirection) obj8, (TextColor) obj7, (TextColor) obj6, (TextColor) obj5, (TextStyleV2) obj4, (TextStyleV2) obj3, this.b, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.widget.menu.reorder.compose.y.b((in.swiggy.android.widget.menu.reorder.compose.a0) obj11, this.b, (Function1) obj10, (Function1) obj9, (Function1) obj8, (Function1) obj7, (Function1) obj6, (Function1) obj5, (Function1) obj4, (Function2) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(String str, String str2, List list, GridDishFirstValueOfferGradientDirection gridDishFirstValueOfferGradientDirection, TextColor textColor, TextColor textColor2, TextColor textColor3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, androidx.compose.ui.q qVar, int i2) {
        this.f72294d = str;
        this.f72295e = str2;
        this.f72296f = list;
        this.f72297g = gridDishFirstValueOfferGradientDirection;
        this.f72298h = textColor;
        this.f72299i = textColor2;
        this.f72300j = textColor3;
        this.f72301k = textStyleV2;
        this.f72302l = textStyleV3;
        this.b = qVar;
        this.f72293c = i2;
    }
}
