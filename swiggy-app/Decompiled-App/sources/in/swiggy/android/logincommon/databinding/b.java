package in.swiggy.android.logincommon.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.work.impl.model.m;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.logincommon.viewmodels.d;
import in.swiggy.android.nux_kit.c;
import in.swiggy.android.view.FlowLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends z {
    public final DlsTextView A;
    public final DlsTextView B;
    public d C;
    public long D;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        FlowLayout flowLayout = (FlowLayout) objArrX[0];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[4];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = dlsTextView4;
        this.A = dlsTextView5;
        this.B = dlsTextView6;
        this.D = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        flowLayout.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((d) obj);
        return true;
    }

    public final void Z(d dVar) {
        this.C = dVar;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        Function0 function0;
        String string;
        String string2;
        Function0 function1;
        Function0 function2;
        boolean z;
        String string3;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        final d dVar = this.C;
        long j4 = 7;
        boolean z2 = false;
        Object[] objArr = 0;
        String str2 = null;
        if ((j2 & 7) != 0) {
            long j5 = j2 & 6;
            if (j5 != 0) {
                if (dVar != null) {
                    final int i2 = 1;
                    function1 = new Function0() { // from class: in.swiggy.android.logincommon.viewmodels.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String strConcat;
                            int i3 = i2;
                            d dVar2 = dVar;
                            switch (i3) {
                                case 0:
                                    Integer num = dVar2.f55598d;
                                    if (num != null && num.intValue() == 91) {
                                        m mVar = ((in.swiggy.android.feature.web.a) dVar2.f55596a).x;
                                        k kVar = in.swiggy.android.feature.web.a.O[2];
                                        mVar.getClass();
                                        kVar.getClass();
                                        in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) mVar.b;
                                        String str3 = (String) mVar.f12634a;
                                        ((in.swiggy.android.differentialapps.c) bVar).getClass();
                                        strConcat = str3.concat("/privacy-policy");
                                    } else {
                                        strConcat = "https://webviews.swiggy.com/portal-static-page/privacy_policy_international";
                                    }
                                    dVar2.f55597c.invoke(strConcat);
                                    break;
                                case 1:
                                    Function1 function3 = dVar2.f55597c;
                                    androidx.work.impl.model.c cVar = ((in.swiggy.android.feature.web.a) dVar2.f55596a).v;
                                    k kVar2 = in.swiggy.android.feature.web.a.O[1];
                                    cVar.getClass();
                                    kVar2.getClass();
                                    in.swiggy.android.differentialapps.b bVar2 = (in.swiggy.android.differentialapps.b) cVar.b;
                                    String str4 = (String) cVar.f12620a;
                                    ((in.swiggy.android.differentialapps.c) bVar2).getClass();
                                    function3.invoke(str4.concat("/terms-and-conditions"));
                                    break;
                                default:
                                    dVar2.f55597c.invoke(((in.swiggy.android.feature.web.a) dVar2.f55596a).w);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    function2 = new Function0() { // from class: in.swiggy.android.logincommon.viewmodels.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String strConcat;
                            int i3 = objArr2;
                            d dVar2 = dVar;
                            switch (i3) {
                                case 0:
                                    Integer num = dVar2.f55598d;
                                    if (num != null && num.intValue() == 91) {
                                        m mVar = ((in.swiggy.android.feature.web.a) dVar2.f55596a).x;
                                        k kVar = in.swiggy.android.feature.web.a.O[2];
                                        mVar.getClass();
                                        kVar.getClass();
                                        in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) mVar.b;
                                        String str3 = (String) mVar.f12634a;
                                        ((in.swiggy.android.differentialapps.c) bVar).getClass();
                                        strConcat = str3.concat("/privacy-policy");
                                    } else {
                                        strConcat = "https://webviews.swiggy.com/portal-static-page/privacy_policy_international";
                                    }
                                    dVar2.f55597c.invoke(strConcat);
                                    break;
                                case 1:
                                    Function1 function3 = dVar2.f55597c;
                                    androidx.work.impl.model.c cVar = ((in.swiggy.android.feature.web.a) dVar2.f55596a).v;
                                    k kVar2 = in.swiggy.android.feature.web.a.O[1];
                                    cVar.getClass();
                                    kVar2.getClass();
                                    in.swiggy.android.differentialapps.b bVar2 = (in.swiggy.android.differentialapps.b) cVar.b;
                                    String str4 = (String) cVar.f12620a;
                                    ((in.swiggy.android.differentialapps.c) bVar2).getClass();
                                    function3.invoke(str4.concat("/terms-and-conditions"));
                                    break;
                                default:
                                    dVar2.f55597c.invoke(((in.swiggy.android.feature.web.a) dVar2.f55596a).w);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    z = dVar.b;
                    final int i3 = 2;
                    function0 = new Function0() { // from class: in.swiggy.android.logincommon.viewmodels.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String strConcat;
                            int i4 = i3;
                            d dVar2 = dVar;
                            switch (i4) {
                                case 0:
                                    Integer num = dVar2.f55598d;
                                    if (num != null && num.intValue() == 91) {
                                        m mVar = ((in.swiggy.android.feature.web.a) dVar2.f55596a).x;
                                        k kVar = in.swiggy.android.feature.web.a.O[2];
                                        mVar.getClass();
                                        kVar.getClass();
                                        in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) mVar.b;
                                        String str3 = (String) mVar.f12634a;
                                        ((in.swiggy.android.differentialapps.c) bVar).getClass();
                                        strConcat = str3.concat("/privacy-policy");
                                    } else {
                                        strConcat = "https://webviews.swiggy.com/portal-static-page/privacy_policy_international";
                                    }
                                    dVar2.f55597c.invoke(strConcat);
                                    break;
                                case 1:
                                    Function1 function3 = dVar2.f55597c;
                                    androidx.work.impl.model.c cVar = ((in.swiggy.android.feature.web.a) dVar2.f55596a).v;
                                    k kVar2 = in.swiggy.android.feature.web.a.O[1];
                                    cVar.getClass();
                                    kVar2.getClass();
                                    in.swiggy.android.differentialapps.b bVar2 = (in.swiggy.android.differentialapps.b) cVar.b;
                                    String str4 = (String) cVar.f12620a;
                                    ((in.swiggy.android.differentialapps.c) bVar2).getClass();
                                    function3.invoke(str4.concat("/terms-and-conditions"));
                                    break;
                                default:
                                    dVar2.f55597c.invoke(((in.swiggy.android.feature.web.a) dVar2.f55596a).w);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else {
                    z = false;
                    function0 = null;
                    function1 = null;
                    function2 = null;
                }
                if (j5 != 0) {
                    j2 |= z ? 336L : 168L;
                }
                string = this.B.getResources().getString(z ? c.swiggy_terms_of_service : c.terms_of_service);
                DlsTextView dlsTextView = this.A;
                string2 = z ? dlsTextView.getResources().getString(c.swiggy_privacy_policy) : dlsTextView.getResources().getString(c.privacy_policy);
                string3 = this.w.getResources().getString(z ? c.separator_symbol_between_spaces : c.and_between_spaces);
            } else {
                j3 = 0;
                j4 = 7;
                z = false;
                function0 = null;
                string = null;
                string2 = null;
                string3 = null;
                function1 = null;
                function2 = null;
            }
            ObservableField observableField = dVar != null ? dVar.f55599e : null;
            R(0, observableField);
            str = observableField != null ? (String) observableField.e() : null;
            z2 = z;
            str2 = string3;
        } else {
            j3 = 0;
            j4 = 7;
            str = null;
            function0 = null;
            string = null;
            string2 = null;
            function1 = null;
            function2 = null;
        }
        if ((j2 & 6) != j3) {
            com.bumptech.glide.d.y0(this.w, str2);
            com.facebook.appevents.c.z0(this.x, z2);
            com.facebook.appevents.c.o0(this.y, function0);
            com.facebook.appevents.c.z0(this.y, z2);
            com.facebook.appevents.c.o0(this.A, function2);
            com.bumptech.glide.d.y0(this.A, string2);
            com.facebook.appevents.c.o0(this.B, function1);
            com.bumptech.glide.d.y0(this.B, string);
        }
        if ((4 & j2) != j3) {
            com.facebook.appevents.cloudbridge.c.F(this.y);
            DlsTextView dlsTextView2 = this.y;
            com.facebook.appevents.c.W(dlsTextView2, dlsTextView2.getResources().getString(c.action_read_tnc_content_description), this.y.getResources().getString(c.accessibility_role_link), null, null, null);
            com.facebook.appevents.cloudbridge.c.F(this.A);
            DlsTextView dlsTextView3 = this.A;
            com.facebook.appevents.c.W(dlsTextView3, dlsTextView3.getResources().getString(c.action_read_privacy_policy_content_description), this.A.getResources().getString(c.accessibility_role_link), null, null, null);
            com.facebook.appevents.cloudbridge.c.F(this.B);
            DlsTextView dlsTextView4 = this.B;
            com.facebook.appevents.c.W(dlsTextView4, dlsTextView4.getResources().getString(c.action_read_tnc_content_description), this.B.getResources().getString(c.accessibility_role_link), null, null, null);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.z, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 4L;
        }
        C();
    }
}
