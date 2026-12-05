package in.swiggy.android.track.relay;

import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.databinding.f;
import in.swiggy.android.track.j;
import in.swiggy.android.track.k;
import in.swiggy.android.track.o;
import in.swiggy.android.track.v4.repository.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/relay/TrackRelayInfoBottomFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/track/relay/b;", "Lin/swiggy/android/track/databinding/f;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackRelayInfoBottomFragment extends BaseBottomSheetDialogFragment<b, f> {
    public static final /* synthetic */ int b2 = 0;
    public boolean Z1;
    public e a2;

    public TrackRelayInfoBottomFragment() {
        super(k.fragment_relay_info_half_card, q.a(b.class));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        RelayInfo relayInfo;
        String screenName;
        String impressionObjectName;
        String value;
        String context;
        super.onCreate(bundle);
        setStyle(0, o.BottomSheetDialogStyle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("orderId") : null;
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                relayInfo = (RelayInfo) arguments2.getParcelable("relayInfo", RelayInfo.class);
            } else {
                relayInfo = null;
            }
        } else {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                relayInfo = (RelayInfo) arguments3.getParcelable("relayInfo");
            } else {
                relayInfo = null;
            }
        }
        if (relayInfo == null) {
            dismiss();
            return;
        }
        if (string != null) {
            b bVar = (b) E1();
            bVar.getClass();
            bVar.f66387f = relayInfo;
            bVar.f66386e = string;
            in.swiggy.android.analytics.interfaces.a aVar = bVar.f66385d;
            AnalyticsData analyticsData = relayInfo.f66383e;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "track_v3";
            }
            String str = screenName;
            AnalyticsData analyticsData2 = bVar.f66387f.f66383e;
            if (analyticsData2 == null || (impressionObjectName = analyticsData2.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-track-half-card";
            }
            String str2 = impressionObjectName;
            AnalyticsData analyticsData3 = bVar.f66387f.f66383e;
            if ((analyticsData3 == null || (value = analyticsData3.getValue()) == null) && (value = bVar.f66386e) == null) {
                Intrinsics.l("orderID");
                throw null;
            }
            String str3 = value;
            AnalyticsData analyticsData4 = bVar.f66387f.f66383e;
            if (analyticsData4 == null || (context = analyticsData4.getContext()) == null) {
                context = "-";
            }
            aVar.a(aVar.f(9999, str, str2, str3, context));
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        String screenName;
        String value;
        String context;
        String clickObjectName;
        dialogInterface.getClass();
        b bVar = (b) E1();
        String str = this.Z1 ? "click-half-card" : "click-dismiss-half-card";
        bVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f66385d;
        AnalyticsData analyticsData = bVar.f66387f.f66383e;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "track_v3";
        }
        String str2 = screenName;
        AnalyticsData analyticsData2 = bVar.f66387f.f66383e;
        String str3 = (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) ? str : clickObjectName;
        AnalyticsData analyticsData3 = bVar.f66387f.f66383e;
        if ((analyticsData3 == null || (value = analyticsData3.getValue()) == null) && (value = bVar.f66386e) == null) {
            Intrinsics.l("orderID");
            throw null;
        }
        String str4 = value;
        AnalyticsData analyticsData4 = bVar.f66387f.f66383e;
        if (analyticsData4 == null || (context = analyticsData4.getContext()) == null) {
            context = "-";
        }
        aVar.d(aVar.f(9999, str2, str3, str4, context));
        this.Z1 = false;
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ComposeView composeView = (ComposeView) view.findViewById(j.half_card_container);
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new a(this, 1), true, -338048027));
    }
}
