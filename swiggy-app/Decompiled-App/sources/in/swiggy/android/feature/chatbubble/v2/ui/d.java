package in.swiggy.android.feature.chatbubble.v2.ui;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import com.facebook.appevents.internal.e;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.feature.chatbubble.v2.manager.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47956a;
    public final /* synthetic */ MultiChatV2BottomSheetFragment b;

    public /* synthetic */ d(MultiChatV2BottomSheetFragment multiChatV2BottomSheetFragment, int i2) {
        this.f47956a = i2;
        this.b = multiChatV2BottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f47956a;
        MultiChatV2BottomSheetFragment multiChatV2BottomSheetFragment = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i4 = MultiChatV2BottomSheetFragment.a2;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(ThemeColorMode.Light, g.d(1105708264, new d(multiChatV2BottomSheetFragment, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                int i5 = MultiChatV2BottomSheetFragment.a2;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dagger.a aVar = ((in.swiggy.android.feature.chatbubble.v2.viewmodel.b) multiChatV2BottomSheetFragment.E1()).f47966d;
                    if (aVar == null) {
                        Intrinsics.l("chatConversationsManager");
                        throw null;
                    }
                    q0 q0Var = ((f) aVar.get()).f47925f;
                    boolean zI = i0Var2.i(multiChatV2BottomSheetFragment);
                    Object objU = i0Var2.U();
                    if (zI || objU == l.f6605a) {
                        objU = new in.swiggy.android.dodigitalmenu.navigator.b(multiChatV2BottomSheetFragment, 14);
                        i0Var2.t0(objU);
                    }
                    a.a(null, q0Var, (Function1) objU, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
