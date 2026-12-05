package in.swiggy.android.feature.address.smartNudges;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.apputils.models.g;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.NudgeTargetScreen;
import in.swiggy.android.nudgeFramework.network.models.NudgeCta;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public final b A;
    public final b B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.nudgeFramework.d f47650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f47651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f47652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f47653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f47654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f47655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f47656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f47657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f47658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f47659m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public Nudge t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final MutableLiveData y;
    public final MutableLiveData z;

    /* JADX WARN: Type inference failed for: r1v10, types: [in.swiggy.android.feature.address.smartNudges.b] */
    /* JADX WARN: Type inference failed for: r1v9, types: [in.swiggy.android.feature.address.smartNudges.b] */
    public c(in.swiggy.android.nudgeFramework.d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, k kVar, in.swiggy.android.commonapp.navigator.d dVar2, in.swiggy.android.swiggylocation.base.a aVar3) {
        dVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.f47650d = dVar;
        this.f47651e = aVar;
        this.f47652f = aVar2;
        this.f47653g = kVar;
        this.f47654h = dVar2;
        this.f47655i = aVar3;
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.f47656j = mutableLiveData;
        this.f47657k = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(bool);
        this.f47658l = mutableLiveData2;
        this.f47659m = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData("");
        this.n = mutableLiveData3;
        this.o = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData("");
        this.p = mutableLiveData4;
        this.q = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this.r = mutableLiveData5;
        this.s = mutableLiveData5;
        final int i2 = 1;
        MutableLiveData mutableLiveData6 = new MutableLiveData(in.swiggy.android.swiggylocation.base.a.a(aVar3, null, 1));
        this.u = mutableLiveData6;
        this.v = mutableLiveData6;
        MutableLiveData mutableLiveData7 = new MutableLiveData("");
        this.w = mutableLiveData7;
        this.x = mutableLiveData7;
        MutableLiveData mutableLiveData8 = new MutableLiveData("");
        this.y = mutableLiveData8;
        this.z = mutableLiveData8;
        final int i3 = 0;
        this.A = new Function0(this) { // from class: in.swiggy.android.feature.address.smartNudges.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str2;
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar4 = cVar.f47651e;
                        Nudge nudge = cVar.t;
                        String str3 = "";
                        String str4 = (nudge == null || (str2 = nudge.f60502h) == null) ? "" : str2;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = cVar.t;
                        if (nudge2 == null || (str = nudge2.f60499e) == null) {
                            str = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str3 = strName;
                        }
                        aVar4.d(aVar4.f(9999, "smart-nudges-hc", "click-cta-loud-nudge", str4, dVarA.c(new g(str, str3))));
                        cVar.f47656j.setValue(Boolean.TRUE);
                        break;
                    default:
                        cVar.f47658l.setValue(Boolean.TRUE);
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.B = new Function0(this) { // from class: in.swiggy.android.feature.address.smartNudges.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                NudgeTargetScreen nudgeTargetScreen;
                String strName;
                String str2;
                int i4 = i2;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar4 = cVar.f47651e;
                        Nudge nudge = cVar.t;
                        String str3 = "";
                        String str4 = (nudge == null || (str2 = nudge.f60502h) == null) ? "" : str2;
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        Nudge nudge2 = cVar.t;
                        if (nudge2 == null || (str = nudge2.f60499e) == null) {
                            str = "";
                        }
                        if (nudge2 != null && (nudgeTargetScreen = nudge2.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
                            str3 = strName;
                        }
                        aVar4.d(aVar4.f(9999, "smart-nudges-hc", "click-cta-loud-nudge", str4, dVarA.c(new g(str, str3))));
                        cVar.f47656j.setValue(Boolean.TRUE);
                        break;
                    default:
                        cVar.f47658l.setValue(Boolean.TRUE);
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public final MutableLiveData R3() {
        return this.f47659m;
    }

    public final MutableLiveData S3() {
        return this.f47657k;
    }

    public final void T3() {
        String str;
        Nudge nudge = this.t;
        if (nudge == null || (str = nudge.f60496a) == null) {
            return;
        }
        this.f47650d.d(str);
    }

    public final void U3(Nudge nudge) {
        String str;
        NudgeTargetScreen nudgeTargetScreen;
        String strName;
        String str2;
        Object next;
        String strConcat;
        String ctaText;
        nudge.getClass();
        this.t = nudge;
        String str3 = nudge.f60497c;
        String str4 = "";
        String str5 = str3 == null ? "" : str3;
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_80dp;
        k kVar = this.f47653g;
        int iN = kVar.n(i2);
        int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_74dp);
        this.f47654h.getClass();
        this.n.setValue(in.swiggy.android.commons.utils.imageutil.g.m(iN2, iN, 480, null, str5, false, true, false, false));
        String str6 = nudge.b;
        if (str6 == null) {
            str6 = "";
        }
        this.p.setValue(str6);
        ButtonType buttonType = ButtonType.Tertiary;
        NudgeCta nudgeCta = nudge.f60503i;
        this.r.setValue(new in.swiggy.android.dls.button.c(buttonType, (nudgeCta == null || (ctaText = nudgeCta.getCtaText()) == null) ? "" : ctaText, null, Integer.valueOf(i.dls_ic_forward_arrow_20dp), true, null, 224));
        String str7 = nudge.f60499e;
        if (str7 != null) {
            List listP = ((f) this.f47652f).p();
            listP.getClass();
            Iterator it = listP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), str7));
            Address address = (Address) next;
            if (address != null) {
                this.u.setValue(in.swiggy.android.swiggylocation.base.a.b(this.f47655i, address, null, 2));
                String annotationString = address.getAnnotationString();
                if (annotationString == null || annotationString.length() == 0) {
                    strConcat = "";
                } else {
                    strConcat = annotationString.length() < 15 ? annotationString.concat(" |") : annotationString.substring(0, 13).concat("... |");
                }
                this.w.setValue(strConcat);
                this.y.setValue(address.J());
            }
        }
        Nudge nudge2 = this.t;
        String str8 = (nudge2 == null || (str2 = nudge2.f60502h) == null) ? "" : str2;
        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        Nudge nudge3 = this.t;
        if (nudge3 == null || (str = nudge3.f60499e) == null) {
            str = "";
        }
        if (nudge3 != null && (nudgeTargetScreen = nudge3.f60501g) != null && (strName = nudgeTargetScreen.name()) != null) {
            str4 = strName;
        }
        String strC = dVarA.c(new g(str, str4));
        in.swiggy.android.analytics.interfaces.a aVar = this.f47651e;
        aVar.a(aVar.f(9999, "smart-nudges-hc", "impression-loud-nudge", str8, strC));
    }
}
