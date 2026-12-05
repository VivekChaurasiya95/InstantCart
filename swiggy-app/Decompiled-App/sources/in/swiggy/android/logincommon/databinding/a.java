package in.swiggy.android.logincommon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.work.impl.model.m;
import com.bumptech.glide.d;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.nux_kit.c;
import in.swiggy.android.view.FlowLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public in.swiggy.android.logincommon.viewmodels.b B;
    public long C;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.logincommon.b.tv_policy_consent_description, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        FlowLayout flowLayout = (FlowLayout) objArrX[0];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = dlsTextView4;
        this.A = dlsTextView5;
        this.C = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        flowLayout.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.logincommon.viewmodels.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.logincommon.viewmodels.b bVar) {
        this.B = bVar;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Function0 function0;
        String string;
        String str;
        Function0 function1;
        Function0 function2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        final in.swiggy.android.logincommon.viewmodels.b bVar = this.B;
        long j3 = j2 & 3;
        boolean z = false;
        z = false;
        String string2 = null;
        Function0 function3 = null;
        if (j3 != 0) {
            if (bVar != null) {
                final int i2 = 1;
                function3 = new Function0() { // from class: in.swiggy.android.logincommon.viewmodels.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String strConcat;
                        int i3 = i2;
                        b bVar2 = bVar;
                        switch (i3) {
                            case 0:
                                bVar2.b.invoke(((in.swiggy.android.feature.web.a) bVar2.f55593a).w);
                                break;
                            case 1:
                                Function1 function4 = bVar2.b;
                                androidx.work.impl.model.c cVar = ((in.swiggy.android.feature.web.a) bVar2.f55593a).v;
                                k kVar = in.swiggy.android.feature.web.a.O[1];
                                cVar.getClass();
                                kVar.getClass();
                                in.swiggy.android.differentialapps.b bVar3 = (in.swiggy.android.differentialapps.b) cVar.b;
                                String str2 = (String) cVar.f12620a;
                                ((in.swiggy.android.differentialapps.c) bVar3).getClass();
                                function4.invoke(str2.concat("/terms-and-conditions"));
                                break;
                            default:
                                Integer num = bVar2.f55594c;
                                if (num != null && num.intValue() == 91) {
                                    m mVar = ((in.swiggy.android.feature.web.a) bVar2.f55593a).x;
                                    k kVar2 = in.swiggy.android.feature.web.a.O[2];
                                    mVar.getClass();
                                    kVar2.getClass();
                                    in.swiggy.android.differentialapps.b bVar4 = (in.swiggy.android.differentialapps.b) mVar.b;
                                    String str3 = (String) mVar.f12634a;
                                    ((in.swiggy.android.differentialapps.c) bVar4).getClass();
                                    strConcat = str3.concat("/privacy-policy");
                                } else {
                                    strConcat = "https://webviews.swiggy.com/portal-static-page/privacy_policy_international";
                                }
                                bVar2.b.invoke(strConcat);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                final int i3 = 2;
                function1 = new Function0() { // from class: in.swiggy.android.logincommon.viewmodels.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String strConcat;
                        int i4 = i3;
                        b bVar2 = bVar;
                        switch (i4) {
                            case 0:
                                bVar2.b.invoke(((in.swiggy.android.feature.web.a) bVar2.f55593a).w);
                                break;
                            case 1:
                                Function1 function4 = bVar2.b;
                                androidx.work.impl.model.c cVar = ((in.swiggy.android.feature.web.a) bVar2.f55593a).v;
                                k kVar = in.swiggy.android.feature.web.a.O[1];
                                cVar.getClass();
                                kVar.getClass();
                                in.swiggy.android.differentialapps.b bVar3 = (in.swiggy.android.differentialapps.b) cVar.b;
                                String str2 = (String) cVar.f12620a;
                                ((in.swiggy.android.differentialapps.c) bVar3).getClass();
                                function4.invoke(str2.concat("/terms-and-conditions"));
                                break;
                            default:
                                Integer num = bVar2.f55594c;
                                if (num != null && num.intValue() == 91) {
                                    m mVar = ((in.swiggy.android.feature.web.a) bVar2.f55593a).x;
                                    k kVar2 = in.swiggy.android.feature.web.a.O[2];
                                    mVar.getClass();
                                    kVar2.getClass();
                                    in.swiggy.android.differentialapps.b bVar4 = (in.swiggy.android.differentialapps.b) mVar.b;
                                    String str3 = (String) mVar.f12634a;
                                    ((in.swiggy.android.differentialapps.c) bVar4).getClass();
                                    strConcat = str3.concat("/privacy-policy");
                                } else {
                                    strConcat = "https://webviews.swiggy.com/portal-static-page/privacy_policy_international";
                                }
                                bVar2.b.invoke(strConcat);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                final int i4 = z ? 1 : 0;
                function2 = new Function0() { // from class: in.swiggy.android.logincommon.viewmodels.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String strConcat;
                        int i5 = i4;
                        b bVar2 = bVar;
                        switch (i5) {
                            case 0:
                                bVar2.b.invoke(((in.swiggy.android.feature.web.a) bVar2.f55593a).w);
                                break;
                            case 1:
                                Function1 function4 = bVar2.b;
                                androidx.work.impl.model.c cVar = ((in.swiggy.android.feature.web.a) bVar2.f55593a).v;
                                k kVar = in.swiggy.android.feature.web.a.O[1];
                                cVar.getClass();
                                kVar.getClass();
                                in.swiggy.android.differentialapps.b bVar3 = (in.swiggy.android.differentialapps.b) cVar.b;
                                String str2 = (String) cVar.f12620a;
                                ((in.swiggy.android.differentialapps.c) bVar3).getClass();
                                function4.invoke(str2.concat("/terms-and-conditions"));
                                break;
                            default:
                                Integer num = bVar2.f55594c;
                                if (num != null && num.intValue() == 91) {
                                    m mVar = ((in.swiggy.android.feature.web.a) bVar2.f55593a).x;
                                    k kVar2 = in.swiggy.android.feature.web.a.O[2];
                                    mVar.getClass();
                                    kVar2.getClass();
                                    in.swiggy.android.differentialapps.b bVar4 = (in.swiggy.android.differentialapps.b) mVar.b;
                                    String str3 = (String) mVar.f12634a;
                                    ((in.swiggy.android.differentialapps.c) bVar4).getClass();
                                    strConcat = str3.concat("/privacy-policy");
                                } else {
                                    strConcat = "https://webviews.swiggy.com/portal-static-page/privacy_policy_international";
                                }
                                bVar2.b.invoke(strConcat);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                z = true;
            } else {
                function1 = null;
                function2 = null;
            }
            if (j3 != 0) {
                j2 |= z ? 168L : 84L;
            }
            String string3 = this.A.getResources().getString(z ? c.swiggy_terms_of_service : c.terms_of_service);
            string = this.z.getResources().getString(z ? c.swiggy_privacy_policy : c.privacy_policy);
            str = string3;
            function0 = function3;
            string2 = this.w.getResources().getString(z ? c.separator_symbol_between_spaces : c.and_between_spaces);
        } else {
            function0 = null;
            string = null;
            str = null;
            function1 = null;
            function2 = null;
        }
        if ((3 & j2) != 0) {
            d.y0(this.w, string2);
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.o0(this.y, function2);
            com.facebook.appevents.c.z0(this.y, z);
            com.facebook.appevents.c.o0(this.z, function1);
            d.y0(this.z, string);
            com.facebook.appevents.c.o0(this.A, function0);
            d.y0(this.A, str);
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.cloudbridge.c.F(this.y);
            DlsTextView dlsTextView = this.y;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(c.action_read_tnc_content_description), this.y.getResources().getString(c.accessibility_role_link), null, null, null);
            com.facebook.appevents.cloudbridge.c.F(this.z);
            DlsTextView dlsTextView2 = this.z;
            com.facebook.appevents.c.W(dlsTextView2, dlsTextView2.getResources().getString(c.action_read_privacy_policy_content_description), this.z.getResources().getString(c.accessibility_role_link), null, null, null);
            com.facebook.appevents.cloudbridge.c.F(this.A);
            DlsTextView dlsTextView3 = this.A;
            com.facebook.appevents.c.W(dlsTextView3, dlsTextView3.getResources().getString(c.action_read_tnc_content_description), this.A.getResources().getString(c.accessibility_role_link), null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2L;
        }
        C();
    }
}
