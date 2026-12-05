package in.swiggy.android.feature.scratchCards.ui;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.discountgateway.reward.v1.RewardOffer;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements in.swiggy.dls.componentkit.view.scratchView.ui.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f50122a;

    public o(p pVar) {
        this.f50122a = pVar;
    }

    @Override // in.swiggy.dls.componentkit.view.scratchView.ui.a
    public final void a() {
        this.f50122a.E.f(true);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    @Override // in.swiggy.dls.componentkit.view.scratchView.ui.a
    public final void b() {
        RewardOffer.State stateA;
        String str;
        p pVar = this.f50122a;
        ObservableField observableField = pVar.R;
        ObservableField observableField2 = pVar.U;
        if (pVar.f50132m) {
            SharedPreferences.Editor editorEdit = pVar.f50130k.edit();
            editorEdit.putBoolean("scratch_card_coupon_scratched", true);
            editorEdit.commit();
        }
        pVar.X.f(true);
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar = (in.swiggy.dls.componentkit.coupons.datamodels.a) observableField2.b;
        if (aVar == null || !aVar.f80296e) {
            pVar.A.f(true);
        } else {
            pVar.C.f(true);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), null, null, new ScratchCardsViewModel$setScratchViewListener$listener$1$onScratchComplete$2(pVar, null), 3);
        }
        observableField.f(null);
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar2 = (in.swiggy.dls.componentkit.coupons.datamodels.a) observableField2.b;
        if (aVar2 != null && (aVar2.f80296e || aVar2.f80295d)) {
            String str2 = pVar.o;
            if (aVar2 != null) {
                int i2 = aVar2.f80294c;
                ProtoAdapter<RewardOffer.State> protoAdapter = RewardOffer.State.ADAPTER;
                stateA = RewardOffer.State.Companion.a(i2);
                if (stateA == null) {
                    stateA = RewardOffer.State.STATE_INVALID.INSTANCE;
                }
            } else {
                stateA = RewardOffer.State.STATE_INVALID.INSTANCE;
            }
            str2.getClass();
            stateA.getClass();
            in.swiggy.android.feature.scratchCards.b bVar = pVar.f50129j;
            bVar.getClass();
            if (!((Boolean) bVar.f50069e.getF87262a()).booleanValue() && stateA.equals(RewardOffer.State.STATE_ASSIGNED.INSTANCE)) {
                ((Map) bVar.f50070f.getF87262a()).put(str2, a.a(stateA));
                bVar.c();
            }
            u1 u1Var = pVar.S;
            if (u1Var != null) {
                in.swiggy.android.commons.utils.p.c(u1Var);
            }
            pVar.S = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ScratchCardsViewModel$unlockCouponOffer$$inlined$ioScope$1(null, pVar, str2), 2);
            if (pVar.f50132m && (str = pVar.Y) != null) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), null, null, new ScratchCardsViewModel$sendPortalUIUpdateCallback$1$1(str, null), 3);
            }
        }
        observableField.f(null);
        pVar.W3("click-scratch-card-item", pVar.S3(), (MapBuilder) pVar.T3());
        String strS3 = pVar.S3();
        MapBuilder mapBuilder = (MapBuilder) pVar.T3();
        strS3.getClass();
        in.swiggy.android.analytics.interfaces.a aVar3 = pVar.f50128i;
        aVar3.a(aVar3.v(9999, pVar.q, "impression-scratch-card-item-pop", strS3, mapBuilder));
    }
}
