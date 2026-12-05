package in.swiggy.android.feature.chatbubble.v2.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonapp.databinding.z1;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.feature.chatbubble.v2.manager.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/feature/chatbubble/v2/ui/MultiChatV2BottomSheetFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/chatbubble/v2/viewmodel/b;", "Lin/swiggy/android/commonapp/databinding/z1;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiChatV2BottomSheetFragment extends BaseBottomSheetDialogFragment<in.swiggy.android.feature.chatbubble.v2.viewmodel.b, z1> {
    public static final /* synthetic */ int a2 = 0;
    public in.swiggy.android.deeplink.c Z1;

    public MultiChatV2BottomSheetFragment() {
        super(i.fragment_multi_chat_v2, q.a(in.swiggy.android.feature.chatbubble.v2.viewmodel.b.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final void A1() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        dagger.a aVar = ((in.swiggy.android.feature.chatbubble.v2.viewmodel.b) E1()).f47966d;
        if (aVar == null) {
            Intrinsics.l("chatConversationsManager");
            throw null;
        }
        ((f) aVar.get()).f47923d = false;
        ((z1) D1()).w.setContent(new androidx.compose.runtime.internal.f(new d(this, 0), true, 1567890163));
    }
}
