package in.swiggy.android.menupage.subpages.couponcard.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.menupage.databinding.c;
import in.swiggy.android.menupage.j;
import in.swiggy.android.mndutils.m;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/menupage/subpages/couponcard/fragment/MenuV4CouponCardBottomSheetFragment;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/menupage/subpages/couponcard/fragment/b;", "Lin/swiggy/android/menupage/databinding/c;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuV4CouponCardBottomSheetFragment extends MenuNavEntryBottomSheetDialogFragment<b, c> {
    public static final in.swiggy.android.commonapp.navigator.a a2;
    public static final /* synthetic */ k[] b2;
    public final in.swiggy.android.commonapp.navigator.a Z1;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MenuV4CouponCardBottomSheetFragment.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        b2 = new k[]{mutablePropertyReference1Impl};
        a2 = new in.swiggy.android.commonapp.navigator.a(26);
    }

    public MenuV4CouponCardBottomSheetFragment() {
        super(j.bottom_sheet_menu_v4_coupon_card, q.a(b.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        view.getClass();
        super.onViewCreated(view, bundle);
        new m(20, this, this).o(((b) E1()).S3());
        ((b) E1()).R3().f(Integer.valueOf(this.P ? 4 : 0));
        Context context = getF30397e();
        if (context != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(context.getColor(f.transparent));
        }
        if (this.P) {
            ((c) D1()).w.setVisibility(4);
        }
    }
}
