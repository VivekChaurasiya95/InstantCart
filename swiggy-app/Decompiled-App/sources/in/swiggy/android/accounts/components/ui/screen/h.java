package in.swiggy.android.accounts.components.ui.screen;

import in.swiggy.android.dls.button.TextButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29531a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f29532c;

    public /* synthetic */ h(Function0 function0, Function0 function1, int i2) {
        this.f29531a = i2;
        this.b = function0;
        this.f29532c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29531a;
        Function0 function0 = this.f29532c;
        Function0 function1 = this.b;
        switch (i2) {
            case 0:
                TextButton textButton = (TextButton) obj;
                textButton.getClass();
                textButton.setText(textButton.getContext().getString(in.swiggy.android.composer.d.login_with_phone_number));
                textButton.setOnClickListener(new c(0, (Object) function1, (Object) function0));
                break;
            default:
                function1.invoke();
                function0.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
