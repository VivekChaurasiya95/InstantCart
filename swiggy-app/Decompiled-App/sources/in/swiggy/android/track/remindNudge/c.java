package in.swiggy.android.track.remindNudge;

import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66395a;
    public final /* synthetic */ RemindNudgeBottomSheetFragment b;

    public /* synthetic */ c(RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment, int i2) {
        this.f66395a = i2;
        this.b = remindNudgeBottomSheetFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f66395a;
        final RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment = this.b;
        Object[] objArr = 0;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                k[] kVarArr = RemindNudgeBottomSheetFragment.S;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    a aVar = (a) remindNudgeBottomSheetFragment.Q.getF87262a();
                    HalfCardInfoData halfCardInfoData = aVar.f66394e;
                    in.swiggy.android.composer.feature.remindNudge.data.a aVar2 = new in.swiggy.android.composer.feature.remindNudge.data.a(halfCardInfoData.f66388a, halfCardInfoData.b, halfCardInfoData.f66389c, halfCardInfoData.f66390d, halfCardInfoData.f66391e, halfCardInfoData.f66392f, new RemindMeNudgeViewModel$getInfoData$1(0, aVar, a.class, "sendTrackPopupBackdropClickEvent", "sendTrackPopupBackdropClickEvent()V", 0), new RemindMeNudgeViewModel$getInfoData$2(0, aVar, a.class, "sendTrackPopupCrossClickEvent", "sendTrackPopupCrossClickEvent()V", 0), new RemindMeNudgeViewModel$getInfoData$3(0, aVar, a.class, "sendTrackPopupClickEvent", "sendTrackPopupClickEvent()V", 0));
                    in.swiggy.android.track.v4.repository.e eVar = remindNudgeBottomSheetFragment.R;
                    if (eVar == null) {
                        Intrinsics.l("trackOrderIdRepository");
                        throw null;
                    }
                    ThemeColorMode themeColorMode = eVar.b == TrackOrderType.INSTAMART ? ThemeColorMode.InstamartDark : ThemeColorMode.Dark;
                    boolean zI = i0Var.i(remindNudgeBottomSheetFragment);
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new Function0() { // from class: in.swiggy.android.track.remindNudge.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                k[] kVarArr2 = RemindNudgeBottomSheetFragment.S;
                                remindNudgeBottomSheetFragment.dismiss();
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var.i(remindNudgeBottomSheetFragment);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new Function1() { // from class: in.swiggy.android.track.remindNudge.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                k[] kVarArr2 = RemindNudgeBottomSheetFragment.S;
                                ((String) obj3).getClass();
                                RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment2 = remindNudgeBottomSheetFragment;
                                remindNudgeBottomSheetFragment2.dismiss();
                                remindNudgeBottomSheetFragment2.O.getValue(remindNudgeBottomSheetFragment2, RemindNudgeBottomSheetFragment.S[0]);
                                throw new ClassCastException();
                            }
                        };
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.swiggylynx.utils.f.c(aVar2, function0, (Function1) objU2, themeColorMode, i0Var, 8);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                k[] kVarArr2 = RemindNudgeBottomSheetFragment.S;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.track.v4.repository.e eVar2 = remindNudgeBottomSheetFragment.R;
                    if (eVar2 == null) {
                        Intrinsics.l("trackOrderIdRepository");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.e(i.S(eVar2.b), g.d(-1674574880, new c(remindNudgeBottomSheetFragment, objArr == true ? 1 : 0), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
