package in.swiggy.android.composer.feature.referral.ui.pop;

import androidx.compose.runtime.h1;
import in.swiggy.android.composer.feature.referral.data.c1;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38511a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38512c;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f38511a = i2;
        this.b = obj;
        this.f38512c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38511a;
        Object obj = this.f38512c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Function1 function1 = (Function1) obj2;
                in.swiggy.android.composer.feature.referral.data.a aVar = (in.swiggy.android.composer.feature.referral.data.a) obj;
                String str = aVar.f38135d.f38144j;
                if (str == null) {
                    str = "";
                }
                function1.invoke(str);
                aVar.f38135d.f38138d.invoke();
                break;
            case 1:
                ((Function1) obj2).invoke(Boolean.FALSE);
                ((Function2) obj).invoke("referral-landing", "CONTACTS_LIST");
                break;
            case 2:
                h1 h1Var = (h1) obj;
                ((in.swiggy.android.composer.feature.referral.data.m) obj2).f38252c.invoke();
                h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                break;
            case 3:
                ((Function0) obj2).invoke();
                ((in.swiggy.android.composer.feature.referral.data.a) obj).f38135d.f38140f.invoke();
                break;
            case 4:
                c1 c1Var = (c1) obj2;
                c1Var.f38172e = MastheadContactSynWidget.EXPANDED;
                ((h1) obj).setValue(Boolean.TRUE);
                c1Var.f38177j.invoke(c1Var.b);
                break;
            case 5:
                ((Function1) obj2).invoke(Boolean.TRUE);
                ((Function0) obj).invoke();
                break;
            default:
                ((Function0) obj2).invoke();
                ((in.swiggy.android.composer.feature.referral.data.l) obj).f38249e.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
