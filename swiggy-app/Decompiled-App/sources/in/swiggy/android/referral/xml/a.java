package in.swiggy.android.referral.xml;

import androidx.compose.ui.graphics.i0;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.model.p;
import in.swiggy.android.composer.feature.referral.data.d1;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.composer.feature.referral.data.r;
import in.swiggy.android.composer.feature.referral.data.s;
import in.swiggy.android.composer.feature.referral.data.t;
import in.swiggy.android.composer.feature.referral.data.t0;
import in.swiggy.android.composer.feature.referral.data.u;
import in.swiggy.android.composer.feature.referral.data.u0;
import in.swiggy.android.dls.q;
import in.swiggy.android.referral.ContactPermissionState;
import in.swiggy.android.referral.xml.models.e;
import in.swiggy.android.referral.xml.models.f;
import in.swiggy.android.referral.xml.views.ReferralErrorView;
import in.swiggy.android.referral.xml.views.ReferralShimmerView;
import in.swiggy.android.referral.xml.views.ReferralTopBarView;
import in.swiggy.android.repositories.saveablecontexts.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62679a;
    public final /* synthetic */ ReferralXMLActivity b;

    public /* synthetic */ a(ReferralXMLActivity referralXMLActivity, int i2) {
        this.f62679a = i2;
        this.b = referralXMLActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.mvvm.base.a cVar;
        int i2;
        int i3 = this.f62679a;
        ReferralXMLActivity referralXMLActivity = this.b;
        switch (i3) {
            case 0:
                Lazy lazy = referralXMLActivity.t;
                t tVar = (t) obj;
                int i4 = 1;
                if (tVar instanceof r) {
                    in.swiggy.android.referral.databinding.a aVar = referralXMLActivity.s;
                    if (aVar == null) {
                        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                        throw null;
                    }
                    ReferralShimmerView referralShimmerView = aVar.z;
                    Integer num = (Integer) lazy.getF87262a();
                    num.getClass();
                    referralShimmerView.b(num.intValue(), new c(referralXMLActivity, i4));
                    in.swiggy.android.referral.databinding.a aVar2 = referralXMLActivity.s;
                    if (aVar2 == null) {
                        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                        throw null;
                    }
                    aVar2.x.setVisibility(8);
                    in.swiggy.android.referral.databinding.a aVar3 = referralXMLActivity.s;
                    if (aVar3 == null) {
                        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                        throw null;
                    }
                    aVar3.w.setVisibility(8);
                    in.swiggy.android.referral.databinding.a aVar4 = referralXMLActivity.s;
                    if (aVar4 == null) {
                        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                        throw null;
                    }
                    aVar4.A.setVisibility(8);
                    referralXMLActivity.D0(false);
                } else {
                    int i5 = ReferralXMLActivity.F;
                    int i6 = 2;
                    if (tVar instanceof s) {
                        s sVar = (s) tVar;
                        List list = sVar.f38280a;
                        n0 n0Var = sVar.b;
                        in.swiggy.android.referral.xml.models.d dVar = referralXMLActivity.y;
                        c cVar2 = referralXMLActivity.D;
                        c cVar3 = referralXMLActivity.C;
                        c cVar4 = referralXMLActivity.B;
                        in.swiggy.android.referral.databinding.a aVar5 = referralXMLActivity.s;
                        if (aVar5 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        aVar5.z.a();
                        in.swiggy.android.referral.databinding.a aVar6 = referralXMLActivity.s;
                        if (aVar6 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        aVar6.x.setVisibility(0);
                        in.swiggy.android.referral.databinding.a aVar7 = referralXMLActivity.s;
                        if (aVar7 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        aVar7.w.setVisibility(8);
                        if (n0Var != null) {
                            referralXMLActivity.x = n0Var;
                            int i7 = d.f62684a[n0Var.b.ordinal()];
                            if (i7 == 1) {
                                i2 = q.Theme_Swiggy_Storefront_Toing;
                            } else if (i7 == 2) {
                                i2 = q.Theme_Swiggy_Storefront_Pop;
                            } else if (i7 != 3) {
                                i2 = i7 != 4 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Instamart_Light;
                            } else {
                                i2 = q.Theme_Swiggy_Storefront_Dark;
                            }
                            referralXMLActivity.getTheme().applyStyle(i2, true);
                            in.swiggy.android.referral.databinding.a aVar8 = referralXMLActivity.s;
                            if (aVar8 == null) {
                                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                                throw null;
                            }
                            aVar8.x.setBackgroundColor(i0.o(n0Var.f38255c));
                            in.swiggy.android.referral.databinding.a aVar9 = referralXMLActivity.s;
                            if (aVar9 == null) {
                                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                                throw null;
                            }
                            ReferralTopBarView referralTopBarView = aVar9.A;
                            u0 u0Var = new u0(n0Var.f38254a);
                            Integer num2 = (Integer) lazy.getF87262a();
                            num2.getClass();
                            referralTopBarView.setDataModel(new f(u0Var, cVar4, cVar3, cVar2, num2.intValue(), referralXMLActivity.x, true));
                        }
                        dVar.f62690a.clear();
                        ObservableArrayList observableArrayList = dVar.f62690a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (obj2 instanceof u0) {
                                u0 u0Var2 = (u0) obj2;
                                Integer num3 = (Integer) lazy.getF87262a();
                                num3.getClass();
                                cVar = new f(u0Var2, cVar4, cVar3, cVar2, num3.intValue(), null, false);
                            } else if (obj2 instanceof t0) {
                                t0 t0Var = (t0) obj2;
                                cVar = new e(t0Var.f38281a, t0Var.b, t0Var.f38282c);
                            } else if (obj2 instanceof u) {
                                u uVar = (u) obj2;
                                cVar = new in.swiggy.android.referral.xml.models.a(uVar.f38283a, uVar.b);
                            } else {
                                cVar = obj2 instanceof h0 ? new in.swiggy.android.referral.xml.models.c((h0) obj2, referralXMLActivity.E, LifecycleOwnerKt.getLifecycleScope(referralXMLActivity)) : null;
                            }
                            if (cVar != null) {
                                arrayList.add(cVar);
                            }
                        }
                        observableArrayList.addAll(arrayList);
                        in.swiggy.android.repositories.interfaces.b bVar = referralXMLActivity.p;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        if (((h) bVar).b("enable_contacts_permission_on_landing_referrer", "default").equals("true") && referralXMLActivity.C0().v == ContactPermissionState.NOT_REQUESTED) {
                            referralXMLActivity.w = true;
                            in.swiggy.android.permission.b bVar2 = referralXMLActivity.v;
                            if (referralXMLActivity.f62677l == null) {
                                Intrinsics.l("buildConfigDataProvider");
                                throw null;
                            }
                            bVar2.getClass();
                            referralXMLActivity.f62676k.c(referralXMLActivity, bVar2);
                            if (!bVar2.a()) {
                                referralXMLActivity.C0().u4();
                            }
                        }
                    } else {
                        if (!(tVar instanceof in.swiggy.android.composer.feature.referral.data.q)) {
                            p.j();
                            return null;
                        }
                        d1 d1Var = ((in.swiggy.android.composer.feature.referral.data.q) tVar).f38276a;
                        in.swiggy.android.referral.databinding.a aVar10 = referralXMLActivity.s;
                        if (aVar10 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        aVar10.z.a();
                        in.swiggy.android.referral.databinding.a aVar11 = referralXMLActivity.s;
                        if (aVar11 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        aVar11.x.setVisibility(8);
                        in.swiggy.android.referral.databinding.a aVar12 = referralXMLActivity.s;
                        if (aVar12 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        aVar12.A.setVisibility(8);
                        referralXMLActivity.D0(true);
                        in.swiggy.android.referral.databinding.a aVar13 = referralXMLActivity.s;
                        if (aVar13 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        ReferralErrorView referralErrorView = aVar13.w;
                        c cVar5 = new c(referralXMLActivity, i6);
                        Integer num4 = (Integer) lazy.getF87262a();
                        num4.getClass();
                        referralErrorView.setDataModel(new in.swiggy.android.referral.xml.models.b(d1Var, cVar5, num4.intValue()));
                        in.swiggy.android.referral.databinding.a aVar14 = referralXMLActivity.s;
                        if (aVar14 == null) {
                            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                            throw null;
                        }
                        aVar14.w.setVisibility(0);
                    }
                }
                return Unit.f87273a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i8 = ReferralXMLActivity.F;
                referralXMLActivity.D0(zBooleanValue);
                return Unit.f87273a;
            default:
                String str = (String) obj;
                int i9 = ReferralXMLActivity.F;
                str.getClass();
                ((Function1) referralXMLActivity.z.getF87262a()).invoke(str);
                return Unit.f87273a;
        }
    }
}
