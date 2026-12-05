package in.swiggy.android.tejas.feature.home.grid.transformers.swiggyonenba;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.LotteCardInfo;
import com.swiggy.gandalf.widgets.v2.SwiggyOneNBAWidget;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final c swiggyOneNBAILottieTransformer;

    public a(in.swiggy.android.tejas.feature.home.grid.transformers.fliptext.b bVar, c cVar, c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.swiggyOneNBAILottieTransformer = bVar;
        this.frequencyCappingTransformer = cVar;
        this.ctaTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SwiggyOneNBAWidget swiggyOneNBAWidget = (SwiggyOneNBAWidget) obj;
        swiggyOneNBAWidget.getClass();
        if (swiggyOneNBAWidget.equals(new SwiggyOneNBAWidget(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null))) {
            return null;
        }
        c cVar = this.swiggyOneNBAILottieTransformer;
        LotteCardInfo logo_lottie = swiggyOneNBAWidget.getLogo_lottie();
        if (logo_lottie == null) {
            logo_lottie = new LotteCardInfo(null, null, null, null, null, null, null, false, null, null, 1023, null);
        }
        RemoteLottieItem remoteLottieItem = (RemoteLottieItem) cVar.transform(logo_lottie);
        c cVar2 = this.ctaTransformer;
        Cta cta = swiggyOneNBAWidget.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        String logo_image = swiggyOneNBAWidget.getLogo_image();
        String header_text = swiggyOneNBAWidget.getHeader_text();
        String header_text_color = swiggyOneNBAWidget.getHeader_text_color();
        String bg_color = swiggyOneNBAWidget.getBg_color();
        String sub_text = swiggyOneNBAWidget.getSub_text();
        String sub_text_color = swiggyOneNBAWidget.getSub_text_color();
        String image_button = swiggyOneNBAWidget.getImage_button();
        String banner_id = swiggyOneNBAWidget.getBanner_id();
        String bg_image = swiggyOneNBAWidget.getBg_image();
        c cVar3 = this.frequencyCappingTransformer;
        FrequencyCappingInfo frequency_capping_info = swiggyOneNBAWidget.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a(new in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.b(banner_id, remoteLottieItem, logo_image, header_text, header_text_color, bg_color, bg_image, sub_text, sub_text_color, image_button, (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar3.transform(frequency_capping_info), cta2));
    }
}
