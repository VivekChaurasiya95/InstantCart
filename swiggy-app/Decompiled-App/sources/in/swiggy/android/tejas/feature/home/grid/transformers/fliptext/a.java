package in.swiggy.android.tejas.feature.home.grid.transformers.fliptext;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LotteCardInfo;
import com.swiggy.gandalf.widgets.v2.MxNFlipTextCardInfo;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicFlipTextLottieTransformer;

    public a(b bVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.dynamicFlipTextLottieTransformer = bVar;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MxNFlipTextCardInfo.FlipTextCardInfo flipTextCardInfo = (MxNFlipTextCardInfo.FlipTextCardInfo) obj;
        flipTextCardInfo.getClass();
        if (flipTextCardInfo.equals(new MxNFlipTextCardInfo.FlipTextCardInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.dynamicFlipTextLottieTransformer;
        LotteCardInfo logo_lottie = flipTextCardInfo.getLogo_lottie();
        if (logo_lottie == null) {
            logo_lottie = new LotteCardInfo(null, null, null, null, null, null, null, false, null, null, 1023, null);
        }
        RemoteLottieItem remoteLottieItem = (RemoteLottieItem) cVar.transform(logo_lottie);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.dynamicFlipTextLottieTransformer;
        LotteCardInfo secondary_logo_lottie = flipTextCardInfo.getSecondary_logo_lottie();
        if (secondary_logo_lottie == null) {
            secondary_logo_lottie = new LotteCardInfo(null, null, null, null, null, null, null, false, null, null, 1023, null);
        }
        RemoteLottieItem remoteLottieItem2 = (RemoteLottieItem) cVar2.transform(secondary_logo_lottie);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta cta = flipTextCardInfo.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.fliptext.a(new in.swiggy.android.tejas.feature.home.grid.model.fliptext.b(flipTextCardInfo.getBanner_id(), remoteLottieItem, flipTextCardInfo.getLogo_image(), remoteLottieItem2, flipTextCardInfo.getSecondary_logo_image(), flipTextCardInfo.getBg_image(), flipTextCardInfo.getText(), flipTextCardInfo.getText_color(), (CTA) cVar3.transform(cta), flipTextCardInfo.getText_alignment()));
    }
}
