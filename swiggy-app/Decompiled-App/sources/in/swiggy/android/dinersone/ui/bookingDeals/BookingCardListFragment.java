package in.swiggy.android.dinersone.ui.bookingDeals;

import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.exoplayer2.ui.b0;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dobookinglist.c;
import in.swiggy.android.dobookinglist.databinding.b;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.utils.g0;
import in.swiggy.android.view.DineoutToolbar;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dinersone/ui/bookingDeals/BookingCardListFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dobookinglist/viewmodels/a;", "Lin/swiggy/android/dobookinglist/databinding/b;", "<init>", "()V", "androidx/camera/core/c", "do-booking-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BookingCardListFragment extends BaseFragment {
    public static final /* synthetic */ int A0 = 0;
    public in.swiggy.android.discovery.services.a c0;
    public d0 p0;

    public BookingCardListFragment() {
        super(c.fragment_booking_card_list, q.a(in.swiggy.android.dobookinglist.viewmodels.a.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        in.swiggy.android.dobookinglist.viewmodels.a aVar = (in.swiggy.android.dobookinglist.viewmodels.a) u1();
        Bundle arguments = getArguments();
        LinkedHashMap linkedHashMap = aVar.s;
        if (arguments != null) {
            Uri uri = Uri.parse(String.valueOf(arguments.getString("deeplink")));
            String queryParameter = uri.getQueryParameter("subPage");
            if (queryParameter == null) {
                queryParameter = "";
            }
            aVar.H = queryParameter;
            if (queryParameter.length() > 0) {
                linkedHashMap.put("subPage", aVar.H);
            }
            String queryParameter2 = uri.getQueryParameter("dealCategory");
            if (Intrinsics.e(queryParameter2 != null ? StringsKt.n0(queryParameter2, '?') : null, "EVENTS")) {
                aVar.D = BusinessLine.Events;
            }
            aVar.V3();
            linkedHashMap.put("dealCategory", aVar.D.name());
            String queryParameter3 = uri.getQueryParameter("source");
            aVar.G = queryParameter3 != null ? queryParameter3 : "";
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        d0 d0Var = this.p0;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(requireContext(), d0.d(d0Var, ((in.swiggy.android.dobookinglist.viewmodels.a) u1()).f45360d, ((in.swiggy.android.dobookinglist.viewmodels.a) u1()).D)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((b) t1()).Z(((in.swiggy.android.dobookinglist.viewmodels.a) u1()).T3());
        ((in.swiggy.android.dobookinglist.viewmodels.a) u1()).T3().f47370e.observe(getViewLifecycleOwner(), new l(6, new a(this, 0)));
        d0 d0Var = this.p0;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zW = s.w(d0Var.e(((in.swiggy.android.dobookinglist.viewmodels.a) u1()).D, null, ((in.swiggy.android.dobookinglist.viewmodels.a) u1()).f45360d));
        int i2 = zW ? -16777216 : -1;
        LayoutInflater.Factory activity = getActivity();
        g0 g0Var = activity instanceof g0 ? (g0) activity : null;
        if (g0Var != null) {
            g0Var.a(i2, zW);
        }
        DineoutToolbar dineoutToolbar = ((b) t1()).E;
        dineoutToolbar.getClass();
        dineoutToolbar.setNavigationOnClickListener(new b0(this, 16));
        d0 d0Var2 = this.p0;
        if (d0Var2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var2.e(((in.swiggy.android.dobookinglist.viewmodels.a) u1()).D, null, ((in.swiggy.android.dobookinglist.viewmodels.a) u1()).f45360d);
        DineoutToolbar dineoutToolbar2 = ((b) t1()).E;
        dineoutToolbar2.C(i.dls_generic_nav_arrow_back_20dp);
        dineoutToolbar2.setNavigationUpImageBg(in.swiggy.android.track.i.bg_track_v4_status_card_transparent);
        dineoutToolbar2.setTitleColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        dineoutToolbar2.setSubtitleColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        boolean zW2 = s.w(themeTypeE);
        in.swiggy.android.doutils.databinding.a aVar = dineoutToolbar2.U;
        if (zW2) {
            if (aVar != null && (appCompatImageView2 = aVar.y) != null) {
                appCompatImageView2.setColorFilter(-1);
            }
        } else if (aVar != null && (appCompatImageView = aVar.y) != null) {
            appCompatImageView.clearColorFilter();
        }
        p pVar = ((in.swiggy.android.dobookinglist.viewmodels.a) u1()).A;
        if (pVar != null) {
            pVar.f().observe(getViewLifecycleOwner(), new m(new a(this, 1)));
        } else {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
    }
}
