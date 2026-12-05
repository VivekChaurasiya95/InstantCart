package in.swiggy.android.widget.inlineFilters.viewmodels;

import android.content.Context;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73602a = 1;
    public final /* synthetic */ Object b;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f73602a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj2;
                Context context = (Context) obj;
                context.getClass();
                str.getClass();
                DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
                dlsTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                dlsTextView.setText(str);
                dlsTextView.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
                dlsTextView.setTextColor(TextColor.TEXT_COLOR_BUTTON_SECONDARY);
                return dlsTextView;
            default:
                ((c) obj2).f73597m.f(((Integer) obj).intValue());
                return Unit.f87273a;
        }
    }

    public /* synthetic */ e(g gVar, String str) {
        this.b = str;
    }
}
