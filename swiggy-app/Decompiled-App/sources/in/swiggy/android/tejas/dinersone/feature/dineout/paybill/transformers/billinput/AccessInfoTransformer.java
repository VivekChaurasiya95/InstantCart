package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.AccessInfo;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.AccessInfoEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/AccessInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/AccessInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/AccessInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AccessInfoTransformer implements c {

    @NotNull
    private final c ctaTransformer;
    private final g textInfoV2Transformer;

    public AccessInfoTransformer(g gVar, @NotNull c cVar) {
        cVar.getClass();
        this.textInfoV2Transformer = gVar;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AccessInfoEntity transform(@NotNull AccessInfo t) {
        TextInfoV2 textInfoV2Transform;
        t.getClass();
        g gVar = this.textInfoV2Transformer;
        TextInfoV2 textInfoV2Transform2 = null;
        if (gVar != null) {
            TextInfo text = t.getText();
            if (text == null) {
                text = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            textInfoV2Transform = gVar.transform(text);
        } else {
            textInfoV2Transform = null;
        }
        g gVar2 = this.textInfoV2Transformer;
        if (gVar2 != null) {
            TextInfo subtext = t.getSubtext();
            if (subtext == null) {
                subtext = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            textInfoV2Transform2 = gVar2.transform(subtext);
        }
        c cVar = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new AccessInfoEntity(textInfoV2Transform, textInfoV2Transform2, (CTA) cVar.transform(cta));
    }
}
