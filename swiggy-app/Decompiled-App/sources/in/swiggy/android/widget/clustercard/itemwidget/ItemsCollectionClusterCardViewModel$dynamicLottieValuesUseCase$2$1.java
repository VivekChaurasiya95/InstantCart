package in.swiggy.android.widget.clustercard.itemwidget;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.CardRefreshInfo;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.CardRefreshProgressBarConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ItemsCollectionClusterCardViewModel$dynamicLottieValuesUseCase$2$1 extends FunctionReferenceImpl implements Function1<CardRefreshInfo, Unit> {
    public final void e(CardRefreshInfo cardRefreshInfo) {
        String string;
        int iW;
        cardRefreshInfo.getClass();
        z zVar = (z) this.receiver;
        if (zVar.n2 != ItemsCollectionClusterCardViewModel$CardRefreshState.IDLE) {
            return;
        }
        zVar.o2 = cardRefreshInfo;
        if (StringsKt.T(cardRefreshInfo.getEndpoint())) {
            String imageUrl = cardRefreshInfo.getImageUrl();
            if (imageUrl == null || StringsKt.T(imageUrl)) {
                return;
            }
            zVar.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.LAST_DEAL;
            zVar.X0();
            return;
        }
        if (cardRefreshInfo.getProgressBarConfig() == null) {
            zVar.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.READY;
            zVar.u1();
            return;
        }
        CardRefreshProgressBarConfig progressBarConfig = cardRefreshInfo.getProgressBarConfig();
        ObservableField observableField = zVar.c2;
        String text = progressBarConfig != null ? progressBarConfig.getText() : null;
        if (text == null || StringsKt.T(text)) {
            string = "Unlocking\nnew deals for you";
        } else {
            string = StringsKt.u0(new Regex(" *\\n *").replace(kotlin.text.x.t(text, "\\n", "\n", false), "\n")).toString();
        }
        observableField.f(string);
        ObservableInt observableInt = zVar.d2;
        int iW2 = -16042842;
        try {
            iW = h0.W(-16042842, progressBarConfig != null ? progressBarConfig.getTextColor() : null);
        } catch (Exception unused) {
            iW = -16042842;
        }
        observableInt.f(iW);
        ObservableInt observableInt2 = zVar.g2;
        try {
            iW2 = h0.W(-16042842, progressBarConfig != null ? progressBarConfig.getProgressBarColor() : null);
        } catch (Exception unused2) {
        }
        observableInt2.f(iW2);
        ObservableInt observableInt3 = zVar.h2;
        int iW3 = 856372390;
        try {
            iW3 = h0.W(856372390, progressBarConfig != null ? progressBarConfig.getProgressBarBgColor() : null);
        } catch (Exception unused3) {
        }
        observableInt3.f(iW3);
        if (!zVar.p2 || !zVar.q2) {
            zVar.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.READY;
            return;
        }
        u1 u1Var = zVar.m2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        zVar.n2 = ItemsCollectionClusterCardViewModel$CardRefreshState.STAGGERING;
        zVar.f2.f(0);
        zVar.x1();
        Random.Default r8 = Random.f87473a;
        long jU = com.facebook.appevents.j.U(30L, "30");
        dagger.a aVar = zVar.A1;
        if (aVar != null) {
            if (aVar == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            jU = com.facebook.appevents.j.U(jU, ((IFeatureFlags) aVar.get()).getValue("staggered_refresh_time"));
        }
        long jMax = Math.max(jU, 1L);
        r8.getClass();
        zVar.m2 = kotlinx.coroutines.n.w(zVar.l2, null, null, new ItemsCollectionClusterCardViewModel$startStagger$1(zVar, Random.b.f(jMax) * 1000, null), 3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((CardRefreshInfo) obj);
        return Unit.f87273a;
    }
}
