package in.swiggy.android.widget.presearchquery.compose.factory;

import android.graphics.Rect;
import android.text.TextPaint;
import androidx.work.impl.model.p;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryPresentation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PreSearchQueryRuntimeFactory$create$1 extends FunctionReferenceImpl implements Function2<String, PreSearchQueryPresentation, Integer> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Font font;
        float f2;
        String str = (String) obj;
        PreSearchQueryPresentation preSearchQueryPresentation = (PreSearchQueryPresentation) obj2;
        str.getClass();
        preSearchQueryPresentation.getClass();
        k kVar = (k) this.receiver;
        kVar.getClass();
        Rect rect = new Rect();
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(13.0f);
        in.swiggy.android.commonsui.view.fonts.d dVar = kVar.f76208d;
        int[] iArr = j.f76205a;
        int i2 = iArr[preSearchQueryPresentation.ordinal()];
        if (i2 == 1) {
            font = Font.Medium;
        } else {
            if (i2 != 2) {
                p.j();
                return null;
            }
            font = Font.DLSGilroyMedium;
        }
        textPaint.setTypeface(dVar.a(font));
        int i3 = iArr[preSearchQueryPresentation.ordinal()];
        if (i3 == 1) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            if (i3 != 2) {
                p.j();
                return null;
            }
            f2 = -0.02f;
        }
        textPaint.setLetterSpacing(f2);
        textPaint.getTextBounds(str, 0, str.length(), rect);
        return Integer.valueOf(rect.width());
    }
}
