package in.swiggy.android.widget.menu.filter.badge.compose;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.MenuFilterChipKind;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75242a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f75243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f75244d;

    public k(View view, Function2 function2, in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar) {
        this.f75242a = 1;
        this.b = view;
        this.f75243c = function2;
        this.f75244d = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f75242a;
        Object obj2 = this.f75243c;
        Object obj3 = this.b;
        Object obj4 = this.f75244d;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj4;
                MenuFilterChipKind menuFilterChipKind = lVar.f75274g;
                if (menuFilterChipKind == MenuFilterChipKind.VEG || menuFilterChipKind == MenuFilterChipKind.NON_VEG) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                }
                ((Function2) obj2).invoke(lVar.f75269a, bool);
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((Function2) obj2).invoke(((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj4).f75269a, str);
                break;
            default:
                List list = (List) obj;
                list.getClass();
                ((kotlin.jvm.functions.c) obj4).invoke(((in.swiggy.android.widget.discovery.facets.compose.kit.k) obj3).f70684a, ((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2).f70641a, list);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(int i2, Object obj, Object obj2, Object obj3) {
        this.f75242a = i2;
        this.f75244d = obj;
        this.b = obj2;
        this.f75243c = obj3;
    }
}
