package in.swiggy.android.docamerapaybill.fragments;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.viewpager2.widget.k;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.foodcart.partialcart.j;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements com.google.android.gms.tasks.e, x, io.reactivex.functions.b, k, in.swiggy.android.commons.utils.videoutil.a, in.swiggy.android.tejas.oldapi.d, in.swiggy.android.notificationkit.pushnotification.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45383a;

    public /* synthetic */ a(int i2) {
        this.f45383a = i2;
    }

    @Override // in.swiggy.android.commons.utils.videoutil.a
    public Uri a(Uri uri) {
        return uri;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        switch (this.f45383a) {
            case 3:
                break;
            case 4:
                break;
            case 5:
            case 12:
            case 15:
            case 16:
            case 17:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            default:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 13:
                break;
            case 14:
                break;
            case 18:
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            case 20:
                break;
            case 26:
                w.l("HomeActUICompService", (Throwable) obj);
                break;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public void c(View view, float f2) {
        int i2 = CollectionViewPagerFragment.U1;
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        switch (this.f45383a) {
            case 2:
                view.getClass();
                androidx.core.graphics.c cVarG = k2Var.f9964a.g(519);
                cVarG.getClass();
                view.setTag(in.swiggy.dls.dodigitalmenu.c.tag_status_bar_height, Integer.valueOf(cVarG.b));
                Object tag = view.getTag(in.swiggy.dls.dodigitalmenu.c.tag_apply_top_inset);
                Float f2 = tag instanceof Float ? (Float) tag : null;
                in.swiggy.android.dodigitalmenu.bindings.d.a(view, f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return k2Var;
            case 15:
                view.getClass();
                j.n(view, j.u(k2Var));
                return k2Var;
            case 16:
                view.getClass();
                androidx.core.graphics.c cVarG2 = k2Var.f9964a.g(519);
                cVarG2.getClass();
                view.setPadding(cVarG2.f9751a, 0, cVarG2.f9752c, cVarG2.f9753d);
                return k2.b;
            case 17:
                int i2 = ShoppingListSearchActivity.w;
                view.getClass();
                androidx.core.graphics.c cVarG3 = k2Var.f9964a.g(2);
                cVarG3.getClass();
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), cVarG3.f9753d);
                return k2Var;
            default:
                in.swiggy.android.commonapp.navigator.e eVar = SplitPageOverlayFragment.W1;
                view.getClass();
                int i3 = k2Var.f9964a.g(2).f9753d;
                if (i3 > 0) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.height = i3;
                    view.setLayoutParams(layoutParams);
                }
                return k2Var;
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        switch (this.f45383a) {
            case 0:
                int i2 = CameraFragment.g1;
                w.i("CameraFragment", "Model load failed", exc);
                break;
            case 1:
                w.i("CameraFragment", "QR analysis failed", exc);
                break;
            case 24:
                w.h("HomeActUICompService", "Failed to get the token : " + exc.getLocalizedMessage());
                break;
            default:
                w.e("LoginSignupServices", "LISTENING_FAILURE");
                w.l("LoginSignupServices", new Exception("SmsRetrieverClient startSmsUserConsent failed"));
                break;
        }
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.e
    public int resolve(String str) {
        int[] iArr = in.swiggy.android.notificationkit.pushnotification.f.f60405d;
        return 0;
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f45383a = i2;
    }
}
