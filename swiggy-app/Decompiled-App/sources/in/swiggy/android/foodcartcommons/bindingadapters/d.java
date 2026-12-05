package in.swiggy.android.foodcartcommons.bindingadapters;

import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.imagecapture.k;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.compose.mrocart.g;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.mrocrouton.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51301a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f51302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f51303d;

    public /* synthetic */ d(View view, AppCompatActivity appCompatActivity, k0 k0Var, int i2) {
        this.f51301a = i2;
        this.b = view;
        this.f51302c = appCompatActivity;
        this.f51303d = k0Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f51301a;
        AppCompatActivity appCompatActivity = this.f51302c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) obj;
                if (view.isShown() && appCompatActivity.getSupportFragmentManager().findFragmentByTag("mro_delete_cart_dialog") == null) {
                    String string = appCompatActivity.getString(f.mro_clear_single_cart_title);
                    string.getClass();
                    String string2 = appCompatActivity.getString(f.mro_dialog_yes);
                    string2.getClass();
                    String string3 = appCompatActivity.getString(f.mro_dialog_no);
                    string3.getClass();
                    CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, null, string2, string3, null, 960);
                    customDialogV4N.y1(TextUtils.expandTemplate(appCompatActivity.getText(f.mro_clear_single_cart_message), aVar.b));
                    k0 k0Var = this.f51303d;
                    customDialogV4N.getLifecycle().addObserver(new g(1, new in.swiggy.android.feature.collection.compose.b(13, k0Var, string, aVar)));
                    customDialogV4N.Q = new k(k0Var, string2, string, aVar, string3, 26);
                    customDialogV4N.show(appCompatActivity.getSupportFragmentManager(), "mro_delete_cart_dialog");
                }
                break;
            default:
                int iIntValue = ((Number) obj).intValue();
                if (view.isShown() && appCompatActivity.getSupportFragmentManager().findFragmentByTag("mro_clear_all_dialog") == null) {
                    final String string4 = appCompatActivity.getString(f.mro_clear_all_carts_title, Integer.valueOf(iIntValue));
                    string4.getClass();
                    String string5 = appCompatActivity.getString(f.mro_dialog_yes);
                    string5.getClass();
                    String string6 = appCompatActivity.getString(f.mro_dialog_no);
                    string6.getClass();
                    CustomDialogV4 customDialogV4N2 = in.swiggy.android.commonsui.ui.fragment.e.N(string4, appCompatActivity.getString(f.mro_clear_all_carts_message), string5, string6, null, 960);
                    final k0 k0Var2 = this.f51303d;
                    customDialogV4N2.getLifecycle().addObserver(new g(1, new Function0() { // from class: in.swiggy.android.foodcartcommons.bindingadapters.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            k0 k0Var3 = k0Var2;
                            k0Var3.getClass();
                            String str = string4;
                            str.getClass();
                            ((in.swiggy.android.analytics.interfaces.a) k0Var3.w().get()).a(((in.swiggy.android.analytics.interfaces.a) k0Var3.w().get()).f(9999, k0Var3.v(), "impression-clear-cart-crouton", "impression-popup", k0.z(str, null, true)));
                            return Unit.f87273a;
                        }
                    }));
                    customDialogV4N2.Q = new in.swiggy.android.accounts.fragmentservices.impl.e(k0Var2, string5, string4, string6, 14);
                    customDialogV4N2.show(appCompatActivity.getSupportFragmentManager(), "mro_clear_all_dialog");
                }
                break;
        }
        return Unit.f87273a;
    }
}
