package in.swiggy.android.partialcart;

import android.content.Intent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public interface z {
    void a(int i2, ChangeWebViewHeightType changeWebViewHeightType, Function0 function0);

    void b(a0 a0Var, w wVar);

    boolean c();

    void d(String str);

    void dismiss();

    boolean e();

    void f(boolean z);

    boolean g();

    void h();

    void i();

    void j(b0 b0Var);

    default void k(FrameLayout frameLayout, FragmentManager fragmentManager) {
        frameLayout.getClass();
        fragmentManager.getClass();
    }

    boolean l();

    void m();

    void onActivityResult(int i2, int i3, Intent intent);
}
