package in.swiggy.android.dls.span;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StrikethroughSpan;
import android.text.style.UnderlineSpan;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45190a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f45190a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f45190a;
        e eVar = this.b;
        Context context = (Context) obj;
        switch (i2) {
            case 0:
                context.getClass();
                SpannableStringBuilder spannableStringBuilder = eVar.b;
                spannableStringBuilder.setSpan(new UnderlineSpan(), eVar.f45195a, spannableStringBuilder.length(), 33);
                break;
            default:
                context.getClass();
                SpannableStringBuilder spannableStringBuilder2 = eVar.b;
                spannableStringBuilder2.setSpan(new StrikethroughSpan(), eVar.f45195a, spannableStringBuilder2.length(), 33);
                break;
        }
        return Unit.f87273a;
    }
}
