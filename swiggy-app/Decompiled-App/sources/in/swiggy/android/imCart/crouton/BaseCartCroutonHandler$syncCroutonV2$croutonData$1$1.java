package in.swiggy.android.imCart.crouton;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import in.swiggy.android.commonsui.view.fonts.Font;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseCartCroutonHandler$syncCroutonV2$croutonData$1$1 extends FunctionReferenceImpl implements Function2<String, Integer, Spannable> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        str.getClass();
        b bVar = (b) this.receiver;
        bVar.getClass();
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str, "<b>", "</b>");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            in.swiggy.android.commonsui.view.fonts.d dVar = bVar.f52039e;
            int length = spannableStringBuilder.length();
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                spannableStringBuilder.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.DLSGilroyBold)), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iIntValue), length, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) hVar.a());
                spannableStringBuilder.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.DLSGilroyBold)), length, spannableStringBuilder.length(), 33);
            }
        }
        return SpannableString.valueOf(spannableStringBuilder);
    }
}
