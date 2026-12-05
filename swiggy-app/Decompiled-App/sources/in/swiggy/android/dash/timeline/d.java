package in.swiggy.android.dash.timeline;

import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.tejas.feature.timeline.model.BulletTextDialogueData;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40959a;
    public final /* synthetic */ TimeLineFragment b;

    public /* synthetic */ d(TimeLineFragment timeLineFragment, int i2) {
        this.f40959a = i2;
        this.b = timeLineFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f40959a;
        TimeLineFragment timeLineFragment = this.b;
        switch (i2) {
            case 0:
                FragmentActivity activity = timeLineFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                timeLineFragment.w1().q();
                return Unit.f87273a;
            case 1:
                j jVarW1 = timeLineFragment.w1();
                in.swiggy.android.analytics.interfaces.a aVar = jVarW1.B;
                if (Intrinsics.e(jVarW1.o, "GUEST")) {
                    BulletTextDialogueData bulletTextDialogueData = jVarW1.Y;
                    String title = bulletTextDialogueData != null ? bulletTextDialogueData.getTitle() : null;
                    BulletTextDialogueData bulletTextDialogueData2 = jVarW1.Y;
                    ArrayList bulletTextList = bulletTextDialogueData2 != null ? bulletTextDialogueData2.getBulletTextList() : null;
                    in.swiggy.android.commonsui.ui.view.quickfilter.d dVar = new in.swiggy.android.commonsui.ui.view.quickfilter.d(jVarW1, 27);
                    if (title != null && bulletTextList != null) {
                        dVar.invoke(title, bulletTextList);
                    }
                    aVar.d(aVar.t("go-guest-timeline", "share_help_clicked", jVarW1.n, 9999));
                } else {
                    String str = jVarW1.n;
                    if (str != null) {
                        k kVar = jVarW1.z;
                        kVar.getClass();
                        in.swiggy.android.navigation.a aVar2 = kVar.f40972c;
                        if (aVar2 == null) {
                            Intrinsics.l("navigationContext");
                            throw null;
                        }
                        FragmentActivity fragmentActivityRequireActivity = kVar.f40971a.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        aVar2.h(fragmentActivityRequireActivity, str, Boolean.FALSE);
                    }
                    in.swiggy.android.analytics.interfaces.a aVar3 = jVarW1.B;
                    OrderInfo orderInfo = jVarW1.V;
                    aVar.d(aVar3.f(9999, c.c(orderInfo != null ? orderInfo.getOrderType() : null), "click-help", jVarW1.n, jVarW1.n()));
                }
                return Unit.f87273a;
            default:
                timeLineFragment.w1().W.invoke();
                return Unit.f87273a;
        }
    }
}
