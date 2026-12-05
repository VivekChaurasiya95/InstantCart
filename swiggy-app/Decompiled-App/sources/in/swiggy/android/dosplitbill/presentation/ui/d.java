package in.swiggy.android.dosplitbill.presentation.ui;

import in.swiggy.android.dosplitbill.data.model.Contact;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47331a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Contact f47332c;

    public /* synthetic */ d(Function1 function1, Contact contact, int i2) {
        this.f47331a = i2;
        this.b = function1;
        this.f47332c = contact;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f47331a;
        Contact contact = this.f47332c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(new in.swiggy.android.dosplitbill.presentation.mvi.e(contact));
                break;
            default:
                function1.invoke(contact);
                break;
        }
        return Unit.f87273a;
    }
}
