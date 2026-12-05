package in.swiggy.android.compose.mrocart;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33775a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f33776c;

    public /* synthetic */ d(Context context, x xVar, int i2) {
        this.f33775a = i2;
        this.b = context;
        this.f33776c = xVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f33775a;
        Context context = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) obj;
                AppCompatActivity appCompatActivityB = h.b(context);
                if (appCompatActivityB != null && appCompatActivityB.getSupportFragmentManager().findFragmentByTag("mro_delete_cart_dialog") == null) {
                    String string = appCompatActivityB.getString(in.swiggy.android.mrocrouton.f.mro_clear_single_cart_title);
                    string.getClass();
                    String string2 = appCompatActivityB.getString(in.swiggy.android.mrocrouton.f.mro_dialog_yes);
                    string2.getClass();
                    String string3 = appCompatActivityB.getString(in.swiggy.android.mrocrouton.f.mro_dialog_no);
                    string3.getClass();
                    CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, null, string2, string3, null, 960);
                    customDialogV4N.y1(TextUtils.expandTemplate(appCompatActivityB.getText(in.swiggy.android.mrocrouton.f.mro_clear_single_cart_message), aVar.b));
                    x xVar = this.f33776c;
                    customDialogV4N.getLifecycle().addObserver(new g(0, new in.swiggy.android.accounts.components.ui.header.m(16, xVar, string, aVar)));
                    customDialogV4N.Q = new f(xVar, string2, string, aVar, string3);
                    customDialogV4N.show(appCompatActivityB.getSupportFragmentManager(), "mro_delete_cart_dialog");
                }
                break;
            default:
                int iIntValue = ((Number) obj).intValue();
                AppCompatActivity appCompatActivityB2 = h.b(context);
                if (appCompatActivityB2 != null && appCompatActivityB2.getSupportFragmentManager().findFragmentByTag("mro_clear_all_dialog") == null) {
                    String string4 = appCompatActivityB2.getString(in.swiggy.android.mrocrouton.f.mro_clear_all_carts_title, Integer.valueOf(iIntValue));
                    string4.getClass();
                    String string5 = appCompatActivityB2.getString(in.swiggy.android.mrocrouton.f.mro_dialog_yes);
                    string5.getClass();
                    String string6 = appCompatActivityB2.getString(in.swiggy.android.mrocrouton.f.mro_dialog_no);
                    string6.getClass();
                    CustomDialogV4 customDialogV4N2 = in.swiggy.android.commonsui.ui.fragment.e.N(string4, appCompatActivityB2.getString(in.swiggy.android.mrocrouton.f.mro_clear_all_carts_message), string5, string6, null, 960);
                    x xVar2 = this.f33776c;
                    customDialogV4N2.getLifecycle().addObserver(new g(0, new in.swiggy.android.commonapp.search.compose.result.r(6, xVar2, string4)));
                    customDialogV4N2.Q = new e(xVar2, string5, string4, string6);
                    customDialogV4N2.show(appCompatActivityB2.getSupportFragmentManager(), "mro_clear_all_dialog");
                }
                break;
        }
        return Unit.f87273a;
    }
}
