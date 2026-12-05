package in.swiggy.android.nux.loginsignup.phonenumber;

import in.swiggy.android.nux.onboarding.e0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60779a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f60779a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.nux.onboarding.d dVar;
        int i2;
        String strA;
        int i3 = this.f60779a;
        Object obj2 = null;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                String str = (String) obj;
                int i4 = PhoneNumberFragmentV3.y1;
                str.getClass();
                k kVar = (k) ((i) ((PhoneNumberFragmentV3) obj3).u1());
                kVar.getClass();
                for (Object obj4 : kVar.n2.values()) {
                    int i5 = ((in.swiggy.android.nux.onboarding.d) obj4).f60874a;
                    Integer num = kVar.r2;
                    if (num != null && i5 == num.intValue()) {
                        obj2 = obj4;
                        dVar = (in.swiggy.android.nux.onboarding.d) obj2;
                        if (dVar != null) {
                            i2 = dVar.f60876d;
                        } else {
                            i2 = 10;
                        }
                        strA = e0.a(i2, kVar.Y3(), str, false);
                        if (kVar.G.b(strA)) {
                            kVar.C.f(strA);
                            kVar.A1.f(true);
                        } else {
                            in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar = kVar.f60786e;
                            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.b;
                            aVar2.a(aVar2.q(aVar.f60645a, "impression-phone-number-hint-incorrect-format", str, "-", "-"));
                        }
                        return Unit.f87273a;
                    }
                }
                dVar = (in.swiggy.android.nux.onboarding.d) obj2;
                if (dVar != null) {
                    i2 = dVar.f60876d;
                } else {
                    i2 = 10;
                }
                strA = e0.a(i2, kVar.Y3(), str, false);
                if (kVar.G.b(strA)) {
                    kVar.C.f(strA);
                    kVar.A1.f(true);
                } else {
                    in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar3 = kVar.f60786e;
                    in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.b;
                    aVar4.a(aVar4.q(aVar3.f60645a, "impression-phone-number-hint-incorrect-format", str, "-", "-"));
                }
                return Unit.f87273a;
            case 1:
                PhoneNumberFragmentV3 phoneNumberFragmentV3 = (PhoneNumberFragmentV3) obj3;
                int i6 = PhoneNumberFragmentV3.y1;
                if (((Boolean) obj).booleanValue()) {
                    in.swiggy.android.permission.gps.d dVar2 = phoneNumberFragmentV3.g1;
                    if (dVar2 == null) {
                        Intrinsics.l("gpsRequest");
                        throw null;
                    }
                    dVar2.c();
                }
                return Unit.f87273a;
            default:
                i iVar = (i) obj3;
                String str2 = (String) obj;
                if (str2 != null) {
                    iVar.R.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.g(str2)));
                }
                return Unit.f87273a;
        }
    }
}
