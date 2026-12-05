package in.swiggy.android.dash.timeline.list.viewModel;

import android.text.SpannableString;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.feature.timeline.model.DashAction;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends b {
    public final Function0 D;
    public final Function0 E;
    public final in.swiggy.android.dash.tracking.k F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableInt I;
    public final ObservableInt J;
    public final ObservableInt K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableInt N;
    public final ObservableInt O;
    public final ObservableInt P;
    public final ObservableField Q;

    public y(TimelineState timelineState, Function0 function0, Function0 function1, in.swiggy.android.dash.tracking.k kVar, in.swiggy.android.dash.tracking.j jVar) {
        super(timelineState, jVar);
        this.D = function0;
        this.E = function1;
        this.F = kVar;
        this.G = new ObservableField();
        this.H = new ObservableField();
        this.I = new ObservableInt(8);
        int i2 = in.swiggy.android.commonsui.ui.h.transparent_rectangle_with_blackgrape100_border;
        this.J = new ObservableInt(i2);
        int i3 = in.swiggy.android.commonsui.ui.o.TextBold12spBlackGrape100Caps;
        this.K = new ObservableInt(i3);
        this.L = new ObservableField();
        this.M = new ObservableField();
        this.N = new ObservableInt(8);
        this.O = new ObservableInt(i2);
        this.P = new ObservableInt(i3);
        this.Q = new ObservableField();
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        MetaInfo meta;
        super.d(aVar);
        TimelineState timelineState = this.x;
        List actionList = (timelineState == null || (meta = timelineState.getMeta()) == null) ? null : meta.getActionList();
        int size = actionList != null ? actionList.size() : 0;
        ObservableInt observableInt = this.I;
        ObservableField observableField = this.H;
        ObservableField observableField2 = this.G;
        if (size > 1) {
            DashAction dashAction = actionList != null ? (DashAction) actionList.get(0) : null;
            observableField2.f(g(dashAction != null ? dashAction.getTitle() : null));
            observableField.f(f(dashAction != null ? dashAction.getDescription() : null));
            observableInt.f(0);
            DashAction dashAction2 = actionList != null ? (DashAction) actionList.get(1) : null;
            this.L.f(g(dashAction2 != null ? dashAction2.getTitle() : null));
            this.M.f(f(dashAction2 != null ? dashAction2.getDescription() : null));
            this.N.f(0);
        } else {
            if ((actionList != null ? actionList.size() : 0) == 1) {
                DashAction dashAction3 = actionList != null ? (DashAction) actionList.get(0) : null;
                observableField2.f(g(dashAction3 != null ? dashAction3.getTitle() : null));
                observableField.f(f(dashAction3 != null ? dashAction3.getDescription() : null));
                observableInt.f(0);
            }
        }
        SpannableString spannableString = new SpannableString(c().getString(in.swiggy.android.dash.l.terminal_state_contact_us));
        androidx.compose.ui.text.platform.g gVar = new androidx.compose.ui.text.platform.g(this, 1);
        androidx.compose.ui.text.android.style.l lVar = new androidx.compose.ui.text.android.style.l(b().a(Font.Bold));
        int length = spannableString.length() - 11;
        int i2 = new IntRange(length, spannableString.length(), 1).b;
        spannableString.setSpan(gVar, length, i2, 17);
        spannableString.setSpan(lVar, length, i2, 17);
        this.Q.f(spannableString);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String f(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -116948947:
                    if (str.equals(DashAction.SUB_TITLE_DEFAULT_1)) {
                        return c().getString(in.swiggy.android.dash.l.track_call_delivery_executive);
                    }
                    break;
                case -116948946:
                    if (str.equals(DashAction.SUB_TITLE_DEFAULT_2)) {
                        return c().getString(in.swiggy.android.dash.l.keep_ordering);
                    }
                    break;
                case -116948945:
                    if (str.equals(DashAction.SUB_TITLE_DEFAULT_3)) {
                        return null;
                    }
                    break;
            }
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String g(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2056443828:
                    if (str.equals(DashAction.TITLE_DEFAULT_1)) {
                        return c().getString(in.swiggy.android.dash.l.track_order_not_delivered);
                    }
                    break;
                case -2056443827:
                    if (str.equals(DashAction.TITLE_DEFAULT_2)) {
                        return c().getString(in.swiggy.android.dash.l.track_ok_got_it);
                    }
                    break;
                case -2056443826:
                    if (str.equals(DashAction.TITLE_DEFAULT_3)) {
                        return c().getString(in.swiggy.android.dash.l.track_close);
                    }
                    break;
            }
        }
        return str;
    }
}
