package in.swiggy.android.tejas.im.pdp.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.im.v1.LoudCallout;
import com.swiggy.im.v1.LoudCalloutCard;
import in.swiggy.android.instamart_base.obd.a;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.pdp.data.LoudCalloutEntity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/transformer/LoudCalloutTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/LoudCalloutCard;", "Lin/swiggy/android/tejas/im/pdp/data/LoudCalloutEntity;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/im/v1/LoudCalloutCard;)Lin/swiggy/android/tejas/im/pdp/data/LoudCalloutEntity;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoudCalloutTransformer implements c {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LoudCalloutEntity transform(@NotNull LoudCalloutCard t) {
        StylizedText text;
        t.getClass();
        LoudCallout loud_callout = t.getLoud_callout();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (t.equals(new LoudCalloutCard(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0)) || loud_callout == null || (text = loud_callout.getText()) == null) {
            return null;
        }
        ImItemTransformer imItemTransformer = ImItemTransformer.INSTANCE;
        in.swiggy.android.instamart_base.product.StylizedText stylizedTextTransformStylizedText = imItemTransformer.transformStylizedText(text);
        String end_image_id = loud_callout.getEnd_image_id();
        String background_color = loud_callout.getBackground_color();
        Analytics analytics = text.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new LoudCalloutEntity(objArr2 == true ? 1 : 0, new a(end_image_id, background_color, stylizedTextTransformStylizedText, imItemTransformer.transformAnalytics(analytics)), 1, objArr == true ? 1 : 0);
    }
}
