package in.swiggy.android.track.relay;

import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.android.track.v4.repository.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.f;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66384a;
    public final /* synthetic */ TrackRelayInfoBottomFragment b;

    public /* synthetic */ a(TrackRelayInfoBottomFragment trackRelayInfoBottomFragment, int i2) {
        this.f66384a = i2;
        this.b = trackRelayInfoBottomFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f66384a;
        Object[] objArr = 0;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i3 = TrackRelayInfoBottomFragment.b2;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    TrackRelayInfoBottomFragment trackRelayInfoBottomFragment = this.b;
                    RelayInfo relayInfo = ((b) trackRelayInfoBottomFragment.E1()).f66387f;
                    String str = relayInfo.f66380a;
                    String str2 = relayInfo.b;
                    String str3 = relayInfo.f66381c;
                    String str4 = relayInfo.f66382d;
                    boolean zI = i0Var.i(trackRelayInfoBottomFragment);
                    Object objU = i0Var.U();
                    if (zI || objU == l.f6605a) {
                        Object trackRelayInfoBottomFragment$onViewCreated$1$1$1$1$1$1 = new TrackRelayInfoBottomFragment$onViewCreated$1$1$1$1$1$1(0, trackRelayInfoBottomFragment, TrackRelayInfoBottomFragment.class, "onButtonClick", "onButtonClick()V", 0);
                        i0Var.t0(trackRelayInfoBottomFragment$onViewCreated$1$1$1$1$1$1);
                        objU = trackRelayInfoBottomFragment$onViewCreated$1$1$1$1$1$1;
                    }
                    h.g(str, str2, str3, str4, (Function0) ((f) objU), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                int i4 = TrackRelayInfoBottomFragment.b2;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    TrackRelayInfoBottomFragment trackRelayInfoBottomFragment2 = this.b;
                    e eVar = trackRelayInfoBottomFragment2.a2;
                    if (eVar == null) {
                        Intrinsics.l("trackOrderIdRepository");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.e(i.S(eVar.b), g.d(2006104218, new a(trackRelayInfoBottomFragment2, objArr == true ? 1 : 0), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
