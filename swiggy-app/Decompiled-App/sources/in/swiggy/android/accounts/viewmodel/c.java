package in.swiggy.android.accounts.viewmodel;

import android.content.Context;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29717a;
    public final /* synthetic */ m b;

    public /* synthetic */ c(m mVar, int i2) {
        this.f29717a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29717a;
        int i3 = 3;
        int i4 = 6;
        int i5 = 13;
        m mVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                fVar.getClass();
                try {
                    fVar.H();
                    in.swiggy.android.mvvm.services.m mVar2 = fVar.f29601l;
                    mVar2.getClass();
                    Context context = mVar2.getF30397e();
                    context.getClass();
                    mVar2.startActivity(com.google.common.util.concurrent.c.q(context, str));
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("f", e2);
                }
                break;
            case 1:
                in.swiggy.android.accounts.components.data.header.i iVar = (in.swiggy.android.accounts.components.data.header.i) obj;
                iVar.getClass();
                mVar.M.a().D(iVar.b, mVar.M4(), mVar.I4());
                break;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                mVar.T1.f(8);
                ObservableInt observableInt = mVar.p1;
                if (zBooleanValue) {
                    observableInt.f(0);
                } else {
                    observableInt.f(4);
                }
                in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D;
                in.swiggy.android.mvvm.services.m mVar3 = fVar2.f29601l;
                boolean Z = ((in.swiggy.android.repositories.saveablecontexts.f) fVar2.R()).Z();
                int i6 = PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE;
                if ((Z && ((in.swiggy.android.repositories.saveablecontexts.f) fVar2.R()).X().booleanValue()) || ((in.swiggy.android.repositories.saveablecontexts.f) fVar2.R()).Q().booleanValue()) {
                    if (!zBooleanValue) {
                        i6 = PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE;
                    }
                    mVar3.g0(i6);
                } else {
                    mVar3.g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
                }
                break;
            case 3:
                in.swiggy.android.accounts.components.data.header.i iVar2 = (in.swiggy.android.accounts.components.data.header.i) obj;
                iVar2.getClass();
                mVar.M.a().D(iVar2.b, mVar.M4(), mVar.I4());
                break;
            case 4:
                ((in.swiggy.android.accounts.components.data.header.i) obj).getClass();
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new com.moengage.richnotification.internal.builder.a(mVar.L4(), i4));
                break;
            case 5:
                ((in.swiggy.android.accounts.components.data.header.i) obj).getClass();
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new com.moengage.richnotification.internal.builder.a(mVar.L4(), i5));
                break;
            case 6:
                in.swiggy.android.accounts.components.data.header.i iVar3 = (in.swiggy.android.accounts.components.data.header.i) obj;
                iVar3.getClass();
                mVar.M.a().D(iVar3.b, mVar.M4(), mVar.I4());
                break;
            case 7:
                in.swiggy.android.accounts.components.data.header.i iVar4 = (in.swiggy.android.accounts.components.data.header.i) obj;
                iVar4.getClass();
                mVar.M.a().C(iVar4.b, mVar.M4(), mVar.I4());
                break;
            case 8:
                if (((in.swiggy.android.repositories.saveablecontexts.f) mVar.d4()).T()) {
                    mVar.v3.f(Boolean.TRUE);
                    mVar.a4().edit().remove("saved_corporate_ids").apply();
                    mVar.o5();
                    mVar.t5();
                    mVar.r5();
                    mVar.s5();
                    mVar.d5();
                    mVar.q5();
                    mVar.S4();
                    mVar.x4();
                    mVar.B3.invoke();
                }
                break;
            case 9:
                if (((Boolean) obj).booleanValue()) {
                    mVar.B3.invoke();
                }
                break;
            case 10:
                in.swiggy.android.accounts.components.data.header.p pVar = (in.swiggy.android.accounts.components.data.header.p) obj;
                pVar.getClass();
                mVar.M.a().D(pVar.b, mVar.M4(), mVar.I4());
                break;
            case 11:
                in.swiggy.android.accounts.components.data.header.p pVar2 = (in.swiggy.android.accounts.components.data.header.p) obj;
                pVar2.getClass();
                mVar.M.a().D(pVar2.b, mVar.M4(), mVar.I4());
                break;
            case 12:
                ((in.swiggy.android.accounts.components.data.header.p) obj).getClass();
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new com.moengage.richnotification.internal.builder.a(mVar.L4(), i4));
                break;
            case 13:
                ((in.swiggy.android.accounts.components.data.header.p) obj).getClass();
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new com.moengage.richnotification.internal.builder.a(mVar.L4(), i5));
                break;
            case 14:
                in.swiggy.android.accounts.components.data.header.p pVar3 = (in.swiggy.android.accounts.components.data.header.p) obj;
                pVar3.getClass();
                mVar.M.a().D(pVar3.b, mVar.M4(), mVar.I4());
                break;
            case 15:
                in.swiggy.android.accounts.components.data.header.p pVar4 = (in.swiggy.android.accounts.components.data.header.p) obj;
                pVar4.getClass();
                mVar.M.a().C(pVar4.b, mVar.M4(), mVar.I4());
                break;
            case 16:
                in.swiggy.android.accounts.components.data.header.k kVar = (in.swiggy.android.accounts.components.data.header.k) obj;
                kVar.getClass();
                com.google.android.material.internal.l lVarA = mVar.M.a();
                String str2 = kVar.b;
                String strM4 = mVar.M4();
                String strI4 = mVar.I4();
                str2.getClass();
                strM4.getClass();
                strI4.getClass();
                lVarA.x(new in.swiggy.android.analytics_sdk.event.senders.kmm.b(strM4, strI4, str2, i3));
                break;
            case 17:
                in.swiggy.android.accounts.components.data.header.k kVar2 = (in.swiggy.android.accounts.components.data.header.k) obj;
                kVar2.getClass();
                com.google.android.material.internal.l lVarA2 = mVar.M.a();
                String str3 = kVar2.b;
                String strM5 = mVar.M4();
                String strI5 = mVar.I4();
                str3.getClass();
                strM5.getClass();
                strI5.getClass();
                lVarA2.x(new in.swiggy.android.analytics_sdk.event.senders.kmm.b(strM5, strI5, str3, i3));
                break;
            case 18:
                ((in.swiggy.android.accounts.components.data.header.k) obj).getClass();
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new com.moengage.richnotification.internal.builder.a(mVar.L4(), i4));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.accounts.components.data.header.k) obj).getClass();
                ((in.swiggy.android.analytics_sdk.d) mVar.M.a().b).a(new com.moengage.richnotification.internal.builder.a(mVar.L4(), i5));
                break;
            case 20:
                in.swiggy.android.accounts.components.data.header.k kVar3 = (in.swiggy.android.accounts.components.data.header.k) obj;
                kVar3.getClass();
                mVar.M.a().D(kVar3.b, mVar.M4(), mVar.I4());
                break;
            default:
                in.swiggy.android.accounts.components.data.header.k kVar4 = (in.swiggy.android.accounts.components.data.header.k) obj;
                kVar4.getClass();
                mVar.M.a().C(kVar4.b, mVar.M4(), mVar.I4());
                break;
        }
        return Unit.f87273a;
    }
}
