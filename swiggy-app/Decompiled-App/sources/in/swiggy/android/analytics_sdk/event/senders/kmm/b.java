package in.swiggy.android.analytics_sdk.event.senders.kmm;

import in.swiggy.klytics.model.common.f;
import kotlin.jvm.functions.Function1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30153a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f30155d;

    public /* synthetic */ b(String str, String str2, String str3, int i2) {
        this.f30153a = i2;
        this.b = str;
        this.f30154c = str2;
        this.f30155d = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f30153a;
        String str = this.f30154c;
        String str2 = this.b;
        in.swiggy.klytics.eventObjects.mysuper.a aVar = (in.swiggy.klytics.eventObjects.mysuper.a) obj;
        aVar.getClass();
        switch (i2) {
            case 0:
                return aVar.f84596a.e(new f("click", CLConstants.LABEL_ACCOUNT, "click-super-section", this.f30155d, 9999L, aVar.a(str2, str), new in.swiggy.klytics.model.input.e()));
            case 1:
                return aVar.f84596a.e(new f("click", CLConstants.LABEL_ACCOUNT, "click-exclusive-blck-invite", this.f30155d, 9999L, aVar.a(str2, str), new in.swiggy.klytics.model.input.e()));
            case 2:
                String strA = aVar.a(str2, str);
                String str3 = this.f30155d;
                str3.getClass();
                return aVar.f84596a.e(new f("click", CLConstants.LABEL_ACCOUNT, "click-explore-other-membership", str3, 9999L, strA, new in.swiggy.klytics.model.input.e()));
            case 3:
                String strA2 = aVar.a(str2, str);
                String str4 = this.f30155d;
                str4.getClass();
                return aVar.f84596a.e(new f("impression", CLConstants.LABEL_ACCOUNT, "impression-my-blck", str4, 9999L, strA2, new in.swiggy.klytics.model.input.e()));
            case 4:
                String strA3 = aVar.a(str2, str);
                String str5 = this.f30155d;
                str5.getClass();
                return aVar.f84596a.e(new f("impression", CLConstants.LABEL_ACCOUNT, "impression-explore-other-membership", str5, 9999L, strA3, new in.swiggy.klytics.model.input.e()));
            default:
                return aVar.f84596a.e(new f("impression", CLConstants.LABEL_ACCOUNT, "impression-exclusive-blck-invite", this.f30155d, 9999L, aVar.a(str2, str), new in.swiggy.klytics.model.input.e()));
        }
    }
}
