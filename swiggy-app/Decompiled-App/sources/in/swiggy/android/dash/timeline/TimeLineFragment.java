package in.swiggy.android.dash.timeline;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonsui.ui.databinding.n;
import in.swiggy.android.commonsui.ui.fragment.DataBindingFragment;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.dash.databinding.s;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/dash/timeline/TimeLineFragment;", "Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Lin/swiggy/android/dash/databinding/s;", "Lin/swiggy/android/dash/timeline/j;", "Lin/swiggy/android/commonsui/view/toolbar/a;", "Lin/swiggy/android/dash/fragment/behavior/b;", "", "Lin/swiggy/android/commonsui/ui/fragment/j;", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimeLineFragment extends DataBindingFragment<s, j> implements in.swiggy.android.commonsui.view.toolbar.a, in.swiggy.android.dash.fragment.behavior.b, in.swiggy.android.commonsui.ui.fragment.j {
    public j P;
    public int Q;
    public AdvancedToolbar S;
    public io.reactivex.disposables.a T;
    public MenuItem U;
    public final int R = in.swiggy.android.commonsui.ui.f.white100;
    public final d V = new d(this, 1);
    public final d W = new d(this, 2);

    @Override // in.swiggy.android.commonsui.view.toolbar.a
    /* JADX INFO: renamed from: U, reason: from getter */
    public final AdvancedToolbar getS() {
        return this.S;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: U0, reason: from getter */
    public final int getQ() {
        return this.Q;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    public final void W0(int i2) {
        this.Q = i2;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: i1, reason: from getter */
    public final int getR() {
        return this.R;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        j jVarW1 = w1();
        int i4 = 2;
        if (i2 == 1) {
            if (i3 == -1) {
                jVarW1.t(true);
                c.k(1, jVarW1, new f(jVarW1, i4));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 289 && i3 == -1) {
                jVarW1.t(true);
                c.k(1, jVarW1, new f(jVarW1, 3));
                return;
            }
            return;
        }
        if (i3 == -1) {
            jVarW1.i();
            TimelineResponseData timelineResponseData = (TimelineResponseData) (intent != null ? intent.getParcelableArrayExtra("TIMELINE_STATES") : null);
            if (timelineResponseData != null) {
                jVarW1.d(timelineResponseData);
            }
        }
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        super.onAttach(context);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.j
    public final boolean onBackPress() {
        return w1().q();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.google.android.gms.maps.h.b(activity);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        w1().x = System.currentTimeMillis();
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        io.reactivex.disposables.a aVar = this.T;
        if (aVar == null) {
            Intrinsics.l("subscriptions");
            throw null;
        }
        aVar.e();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        super.onDetach();
        in.swiggy.android.widget.grid.rxcards.view.di.b.A(this.Q, getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        w1().l();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        w1().m();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Menu menu;
        Menu menu2;
        view.getClass();
        this.S = (AdvancedToolbar) view.findViewById(in.swiggy.android.dash.h.toolbar);
        int i2 = in.swiggy.android.commonsui.ui.f.white100;
        AdvancedToolbar s = getS();
        if (s != null) {
            s.setBackgroundColor(s.getContext().getColor(i2));
        }
        O(in.swiggy.android.dash.j.menu_timeline, p0.g(new Pair(Integer.valueOf(in.swiggy.android.dash.h.order_help), this.V), new Pair(Integer.valueOf(in.swiggy.android.dash.h.order_share), this.W)));
        AdvancedToolbar advancedToolbar = this.S;
        this.U = (advancedToolbar == null || (menu2 = advancedToolbar.getMenu()) == null) ? null : menu2.findItem(in.swiggy.android.dash.h.order_share);
        AdvancedToolbar advancedToolbar2 = this.S;
        if (advancedToolbar2 != null && (menu = advancedToolbar2.getMenu()) != null) {
            menu.findItem(in.swiggy.android.dash.h.order_help);
        }
        MenuItem menuItem = this.U;
        int i3 = 0;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
        k1(new d(this, i3));
        Context context = getF30397e();
        if (context != null) {
            AdvancedToolbar advancedToolbar3 = this.S;
            if (advancedToolbar3 != null) {
                Font font = Font.SemiBold;
                font.getClass();
                n nVar = advancedToolbar3.U;
                if (nVar == null) {
                    Intrinsics.l("toolbarBinding");
                    throw null;
                }
                nVar.x.setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(context, font));
            }
            AdvancedToolbar advancedToolbar4 = this.S;
            if (advancedToolbar4 != null) {
                advancedToolbar4.setSubtitleTextColor(context.getColor(in.swiggy.android.commonsui.ui.f.dark_peach));
            }
        }
        i iVar = w1().b0;
        AdvancedToolbar advancedToolbar5 = this.S;
        if (advancedToolbar5 != null) {
            advancedToolbar5.setTitleClickAction(iVar);
        }
        AdvancedToolbar advancedToolbar6 = this.S;
        if (advancedToolbar6 != null) {
            advancedToolbar6.setSubtitleClickAction(iVar);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return in.swiggy.android.dash.i.fragment_timeline;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        return w1();
    }

    public final j w1() {
        j jVar = this.P;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("timelineFragmentViewModel");
        throw null;
    }
}
