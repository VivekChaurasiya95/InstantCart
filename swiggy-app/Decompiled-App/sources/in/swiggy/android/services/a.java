package in.swiggy.android.services;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64324a;
    public final /* synthetic */ ChatBubbleServiceV2 b;

    public /* synthetic */ a(ChatBubbleServiceV2 chatBubbleServiceV2, int i2) {
        this.f64324a = i2;
        this.b = chatBubbleServiceV2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f64324a;
        ChatBubbleServiceV2 chatBubbleServiceV2 = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i4 = ChatBubbleServiceV2.w;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(523750473, new a(chatBubbleServiceV2, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                int i5 = ChatBubbleServiceV2.w;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = i0Var2.i(chatBubbleServiceV2);
                    Object objU = i0Var2.U();
                    if (zI || objU == l.f6605a) {
                        objU = new in.swiggy.android.searchresults.shimmer.a(chatBubbleServiceV2, 2);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.feature.chatbubble.v2.ui.c.e(0, i0Var2, null, (Function0) objU);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
