package in.swiggy.android.nux;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.y;
import in.swiggy.android.nux.databinding.c0;
import in.swiggy.android.nux.databinding.d0;
import in.swiggy.android.nux.databinding.j;
import in.swiggy.android.nux.databinding.l;
import in.swiggy.android.nux.databinding.m;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.nux.databinding.o;
import in.swiggy.android.nux.databinding.p;
import in.swiggy.android.nux.databinding.r;
import in.swiggy.android.nux.databinding.s;
import in.swiggy.android.nux.databinding.u;
import in.swiggy.android.nux.databinding.x;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f60545a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(24);
        f60545a = sparseIntArray;
        sparseIntArray.put(g.activity_forgot_password_otp_layout_v2, 1);
        sparseIntArray.put(g.activity_login, 2);
        sparseIntArray.put(g.activity_login_limit_error, 3);
        sparseIntArray.put(g.activity_login_v2, 4);
        sparseIntArray.put(g.activity_sign_up_layout_v2, 5);
        sparseIntArray.put(g.button_otp_request_mode, 6);
        sparseIntArray.put(g.country_code_item, 7);
        sparseIntArray.put(g.frag_gift_intrigue_normal_flow, 8);
        sparseIntArray.put(g.frag_shimmer_gift_reveal_loading, 9);
        sparseIntArray.put(g.fragment_gift_intrigue_onboarding, 10);
        sparseIntArray.put(g.fragment_gift_reveal_onboarding, 11);
        sparseIntArray.put(g.fragment_login, 12);
        sparseIntArray.put(g.fragment_notification_permission, 13);
        sparseIntArray.put(g.fragment_otp_v3, 14);
        sparseIntArray.put(g.fragment_shared_login_onboarding, 15);
        sparseIntArray.put(g.gift_reveal_error_screen, 16);
        sparseIntArray.put(g.onboarding_categories_layout, 17);
        sparseIntArray.put(g.phone_number_fragment_v3, 18);
        sparseIntArray.put(g.retry_options_layout, 19);
        sparseIntArray.put(g.shimmer_gift_intrigue_loading, 20);
        sparseIntArray.put(g.signup_fragment_v3, 21);
        sparseIntArray.put(g.v2_fragment_forgot_password_otp_layout, 22);
        sparseIntArray.put(g.v2_fragment_sign_up, 23);
        sparseIntArray.put(g.v3_error_layout, 24);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(21);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.logincommon.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.networkutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.systemcheck.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f60545a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_forgot_password_otp_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_forgot_password_otp_layout_v2 is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/activity_login_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_login is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/activity_login_limit_error_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_login_limit_error is invalid. Received: "));
                        return null;
                    case 4:
                        if (!"layout/activity_login_v2_0".equals(tag)) {
                            com.google.gson.internal.c.t(w.j(tag, "The tag for activity_login_v2 is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrX = z.x(gVar, view, 2, null, in.swiggy.android.nux.databinding.d.x);
                        in.swiggy.android.nux.databinding.d dVar = new in.swiggy.android.nux.databinding.d(1, view, gVar);
                        dVar.w = -1L;
                        ((ConstraintLayout) objArrX[0]).setTag(null);
                        dVar.K(view);
                        dVar.t();
                        return dVar;
                    case 5:
                        if ("layout/activity_sign_up_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_sign_up_layout_v2 is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/button_otp_request_mode_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for button_otp_request_mode is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/country_code_item_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for country_code_item is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/frag_gift_intrigue_normal_flow_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for frag_gift_intrigue_normal_flow is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/frag_shimmer_gift_reveal_loading_0".equals(tag)) {
                            return new j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for frag_shimmer_gift_reveal_loading is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/fragment_gift_intrigue_onboarding_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_gift_intrigue_onboarding is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/fragment_gift_reveal_onboarding_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_gift_reveal_onboarding is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/fragment_login_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_login is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/fragment_notification_permission_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_notification_permission is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/fragment_otp_v3_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_otp_v3 is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/fragment_shared_login_onboarding_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_shared_login_onboarding is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/gift_reveal_error_screen_0".equals(tag)) {
                            return new y(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for gift_reveal_error_screen is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/onboarding_categories_layout_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for onboarding_categories_layout is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/phone_number_fragment_v3_0".equals(tag)) {
                            return new u(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for phone_number_fragment_v3 is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/retry_options_layout_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.w(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for retry_options_layout is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/shimmer_gift_intrigue_loading_0".equals(tag)) {
                            return new x(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for shimmer_gift_intrigue_loading is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/signup_fragment_v3_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.y(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for signup_fragment_v3 is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/v2_fragment_forgot_password_otp_layout_0".equals(tag)) {
                            return new in.swiggy.android.nux.databinding.z(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for v2_fragment_forgot_password_otp_layout is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/v2_fragment_sign_up_0".equals(tag)) {
                            return new c0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for v2_fragment_sign_up is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/v3_error_layout_0".equals(tag)) {
                            return new d0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for v3_error_layout is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f60545a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f60546a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
