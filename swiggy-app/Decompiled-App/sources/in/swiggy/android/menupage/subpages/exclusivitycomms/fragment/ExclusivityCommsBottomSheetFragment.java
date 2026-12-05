package in.swiggy.android.menupage.subpages.exclusivitycomms.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.f;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.menupage.databinding.g;
import in.swiggy.android.menupage.j;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardSectionInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/menupage/subpages/exclusivitycomms/fragment/ExclusivityCommsBottomSheetFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/menupage/subpages/exclusivitycomms/fragment/c;", "Lin/swiggy/android/menupage/databinding/g;", "<init>", "()V", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExclusivityCommsBottomSheetFragment extends BaseBottomSheetDialogFragment<c, g> {
    public static final /* synthetic */ int Z1 = 0;

    public ExclusivityCommsBottomSheetFragment() {
        super(j.fragment_bottom_sheet_exclusivity_comms, q.a(c.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        ((c) E1()).f56589f = arguments != null ? arguments.getString("restaurant") : null;
        setStyle(0, in.swiggy.android.foodcommons.j.BottomSheetDialogStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String message;
        HalfCardSectionInfoData halfCardPopUpHeader;
        view.getClass();
        super.onViewCreated(view, bundle);
        c cVar = (c) E1();
        in.swiggy.android.analytics.interfaces.a aVar = cVar.f56593j;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        Restaurant restaurant = cVar.f56588e;
        String str = restaurant != null ? restaurant.mId : null;
        HalfCardPopUpInfoData halfCardPopUpInfoData = (HalfCardPopUpInfoData) cVar.f56595l.getValue();
        if (halfCardPopUpInfoData == null || (halfCardPopUpHeader = halfCardPopUpInfoData.getHalfCardPopUpHeader()) == null || (message = halfCardPopUpHeader.getMessage()) == null) {
            message = "";
        }
        aVar.a(aVar.q("menu", "impression-es-comms-half-card", str, "", c.R3(cVar, message)));
        in.swiggy.android.commons.utils.a aVar2 = ((c) E1()).f56591h;
        if (aVar2 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((d) aVar2).a();
        ComposeView composeView = ((g) D1()).w;
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new f(new a(appTypeA, this, 0), true, 997618729));
    }
}
