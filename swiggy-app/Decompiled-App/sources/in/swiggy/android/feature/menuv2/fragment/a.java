package in.swiggy.android.feature.menuv2.fragment;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.deeplink.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49574a;
    public final /* synthetic */ MenuItemDetailsBottomSheetFragmentV2 b;

    public /* synthetic */ a(MenuItemDetailsBottomSheetFragmentV2 menuItemDetailsBottomSheetFragmentV2, int i2) {
        this.f49574a = i2;
        this.b = menuItemDetailsBottomSheetFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49574a;
        MenuItemDetailsBottomSheetFragmentV2 menuItemDetailsBottomSheetFragmentV2 = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.feature.home.viewmodel.delegates.a) menuItemDetailsBottomSheetFragmentV2.X1.getF87262a();
            case 1:
                in.swiggy.android.feature.web.a aVar = menuItemDetailsBottomSheetFragmentV2.c1;
                if (aVar == null) {
                    Intrinsics.l("webConstants");
                    throw null;
                }
                AppCompatActivity appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(menuItemDetailsBottomSheetFragmentV2);
                c cVar = menuItemDetailsBottomSheetFragmentV2.e1;
                if (cVar == null) {
                    Intrinsics.l("deepLinkHandler");
                    throw null;
                }
                SharedPreferences sharedPreferences = menuItemDetailsBottomSheetFragmentV2.g1;
                if (sharedPreferences != null) {
                    return new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivityO, cVar, sharedPreferences, "SEARCH_MENU_ITEM_BOTTOM_SHEET_FRAGMENT", null, null, 96);
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            default:
                return new in.swiggy.android.feature.home.viewmodel.delegates.a((in.swiggy.android.fragmentservices.interfaces.a) menuItemDetailsBottomSheetFragmentV2.W1.getF87262a());
        }
    }
}
