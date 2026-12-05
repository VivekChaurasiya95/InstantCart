package in.swiggy.android.dls.span;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45191a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextColor f45192c;

    public /* synthetic */ c(e eVar, TextColor textColor, int i2) {
        this.f45191a = i2;
        this.b = eVar;
        this.f45192c = textColor;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f45191a;
        TextColor textColor = this.f45192c;
        e eVar = this.b;
        Context context = (Context) obj;
        switch (i2) {
            case 0:
                context.getClass();
                SpannableStringBuilder spannableStringBuilder = eVar.b;
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{textColor.getColorAttr()});
                typedArrayObtainStyledAttributes.getClass();
                int color = (typedArrayObtainStyledAttributes.getColor(0, 0) & 16777215) | (-1728053248);
                typedArrayObtainStyledAttributes.recycle();
                spannableStringBuilder.setSpan(new DlsTextColorSpanWithOpacity(color), eVar.f45195a, spannableStringBuilder.length(), 18);
                break;
            default:
                context.getClass();
                eVar.e(context, textColor, null);
                break;
        }
        return Unit.f87273a;
    }
}
