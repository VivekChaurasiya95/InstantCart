package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.view.View;
import in.swiggy.android.track.v4.data.immersiveads.model.TrackImmersiveMapTransition;
import in.swiggy.android.track.v4.data.popups.TrackPopupState;
import in.swiggy.android.track.v4.data.statuswidget.model.StatusWidgetMetaKeys;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackStatusWidgetViewModel$getPrimaryBottomCTAConfig$2 extends FunctionReferenceImpl implements Function2<WeakReference<View>, Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.track.v4.viewmodels.m mVar;
        WeakReference weakReference = (WeakReference) obj;
        Boolean bool = (Boolean) obj2;
        bool.getClass();
        weakReference.getClass();
        d0 d0Var = (d0) this.receiver;
        kotlinx.coroutines.flow.c0 c0Var = d0Var.e1;
        if (c0Var == null) {
            Intrinsics.l("trackPopupState");
            throw null;
        }
        if (!((List) ((q0) c0Var).getValue()).contains(TrackPopupState.FULL_VISIBLE)) {
            kotlinx.coroutines.flow.c0 c0Var2 = d0Var.g1;
            if (c0Var2 == null) {
                Intrinsics.l("trackImmersiveMapTransitionState");
                throw null;
            }
            if (((q0) c0Var2).getValue() != TrackImmersiveMapTransition.IN_PROGRESS) {
                Map map = d0Var.f67670d.f66666m;
                if (com.facebook.appevents.j.O(map != null ? (String) map.get(StatusWidgetMetaKeys.UNIFY_ACTIONS_ENABLED.getKey()) : null, false) && ((Boolean) d0Var.x1.getF87262a()).booleanValue() && (mVar = d0Var.r) != null) {
                    mVar.invoke(weakReference, bool);
                }
            }
        }
        return Unit.f87273a;
    }
}
