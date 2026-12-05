package in.swiggy.android.composer.feature.referral.ui.toing;

import app.rive.RiveInitializationException;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.referral.i0;
import in.swiggy.android.referral.k0;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38636a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.rive.p f38637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaReferralData f38639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f38640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f38641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f38642h;

    public /* synthetic */ f(float f2, in.swiggy.android.rive.p pVar, Object obj, MediaReferralData mediaReferralData, Function1 function1, Function0 function0, int i2, int i3) {
        this.f38636a = i3;
        this.b = f2;
        this.f38637c = pVar;
        this.f38638d = obj;
        this.f38639e = mediaReferralData;
        this.f38640f = function1;
        this.f38641g = function0;
        this.f38642h = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws RiveInitializationException {
        int i2 = this.f38636a;
        Function0 function0 = this.f38641g;
        int i3 = this.f38642h;
        Object obj3 = this.f38638d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                float f2 = this.b;
                in.swiggy.android.rive.p pVar = this.f38637c;
                l.g(f2, pVar, (h0) obj3, this.f38639e, this.f38640f, (i0) function0, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                float f3 = this.b;
                in.swiggy.android.rive.p pVar2 = this.f38637c;
                l.f(f3, pVar2, (h0) obj3, this.f38639e, this.f38640f, (i0) function0, (androidx.compose.runtime.m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                float f4 = this.b;
                in.swiggy.android.rive.p pVar3 = this.f38637c;
                l.h(f4, pVar3, (k0) obj3, this.f38639e, this.f38640f, this.f38641g, (androidx.compose.runtime.m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }
}
