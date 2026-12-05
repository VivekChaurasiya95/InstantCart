package in.swiggy.android.mvvm.viewmodels.account;

import android.content.Intent;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.fragments.NPSFragment;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58012a;
    public final /* synthetic */ in.swiggy.android.base.h b;

    public /* synthetic */ j(in.swiggy.android.base.h hVar, int i2) {
        this.f58012a = i2;
        this.b = hVar;
    }

    @Override // io.reactivex.functions.a
    public final void run() {
        String str;
        String id;
        String context;
        int i2 = this.f58012a;
        in.swiggy.android.base.h hVar = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) hVar;
                com.google.android.gms.dynamic.d dVar = kVar.w;
                if (dVar != null) {
                    Address address = kVar.v;
                    address.getClass();
                    i iVar = (i) dVar.b;
                    T value = iVar.S.getValue();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.e(value, bool) && ((in.swiggy.android.repositories.saveablecontexts.f) iVar.d4()).T()) {
                        u1 u1Var = iVar.R;
                        if (!Intrinsics.e(u1Var != null ? Boolean.valueOf(u1Var.a()) : null, bool) && (id = address.getId()) != null) {
                            in.swiggy.android.tejas.shareaddress.usecase.a aVar = iVar.J;
                            if (aVar == null) {
                                Intrinsics.l("getAddressDeepLinkUseCase");
                                throw null;
                            }
                            iVar.R = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new q(new q(new AddressFragmentViewModel$invokeShareAddress$1$1(iVar, null), aVar.b(id)), new AddressFragmentViewModel$invokeShareAddress$1$2(iVar, null), 3), new AddressFragmentViewModel$invokeShareAddress$1$3(iVar, null), 0), ViewModelKt.getViewModelScope(iVar));
                        }
                    }
                    String id2 = address.getId();
                    str = id2 != null ? id2 : "";
                    iVar.r4();
                    iVar.u4("click-share-address", str, address.z());
                    return;
                }
                return;
            case 1:
                k kVar2 = (k) hVar;
                com.google.android.gms.dynamic.d dVar2 = kVar2.w;
                if (dVar2 != null) {
                    Address address2 = kVar2.v;
                    address2.getClass();
                    i iVar2 = (i) dVar2.b;
                    String id3 = address2.getId();
                    str = id3 != null ? id3 : "";
                    iVar2.r4();
                    iVar2.u4("click-edit-address", str, address2.z());
                    in.swiggy.android.activityservices.impl.b bVar = iVar2.D;
                    bVar.getClass();
                    in.swiggy.android.utils.c.n(bVar.f29885e, new AddressTwoStepScreen1Configuration(false, true, false, "manage-address", null, null, 1008), kotlin.jvm.internal.m.t().c(address2));
                    return;
                }
                return;
            case 2:
                k kVar3 = (k) hVar;
                com.google.android.gms.dynamic.d dVar3 = kVar3.w;
                if (dVar3 != null) {
                    Address address3 = kVar3.v;
                    address3.getClass();
                    i iVar3 = (i) dVar3.b;
                    String id4 = address3.getId();
                    str = id4 != null ? id4 : "";
                    iVar3.r4();
                    iVar3.u4("click-delete-address", str, address3.z());
                    iVar3.e1.setValue(new in.swiggy.android.composer.feature.manageAddress.state.c(iVar3.f4().getString(in.swiggy.android.commonapp.m.delete_address_alert), iVar3.f4().getString(in.swiggy.android.commonapp.m.delete_address_alert_description), iVar3.f4().getString(in.swiggy.android.commonapp.m.yes), iVar3.f4().getString(in.swiggy.android.commonapp.m.no), new g(iVar3, address3, 0), new g(iVar3, address3, 1)));
                    if (iVar3.U) {
                        return;
                    }
                    in.swiggy.android.activityservices.impl.b bVar2 = iVar3.D;
                    h hVar2 = (h) iVar3.Y.getF87262a();
                    bVar2.getClass();
                    hVar2.getClass();
                    in.swiggy.android.mvvm.services.m mVar = bVar2.f29885e;
                    CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(2, mVar.getF30397e().getString(in.swiggy.android.commonapp.m.delete_address_alert), mVar.getF30397e().getString(in.swiggy.android.commonapp.m.delete_address_alert_description), mVar.getF30397e().getString(in.swiggy.android.commonapp.m.yes), mVar.getF30397e().getString(in.swiggy.android.commonapp.m.no), null, bVar2.f29887g, BusinessLine.Food);
                    try {
                        in.swiggy.android.dodineoutwidgets.di.a.M(customDialogU, mVar.getSupportFragmentManager(), in.swiggy.android.activityservices.impl.b.f29884h, false);
                        customDialogU.Z = new in.swiggy.android.mndutils.m(15, hVar2, address3);
                        return;
                    } catch (Exception e2) {
                        w.e("AddressFragmentService", "showLoginDialog: Exception found : " + e2.getMessage());
                        w.l("AddressFragmentService", e2);
                        return;
                    }
                }
                return;
            default:
                a aVar2 = (a) hVar;
                in.swiggy.android.fragmentservices.impl.f fVar = aVar2.D;
                in.swiggy.android.mvvm.services.m mVar2 = (in.swiggy.android.mvvm.services.m) fVar.f12629a;
                String string = mVar2.getF30397e().getString(in.swiggy.android.commonapp.m.nps_redirect_url);
                String string2 = com.bumptech.glide.d.e0(fVar.f51563f.getString("android_cta_hyperlink", "")) ? fVar.f51563f.getString("android_cta_hyperlink", "") : mVar2.getF30397e().getString(in.swiggy.android.commonapp.m.nps_redirect_url);
                int i3 = WebviewActivity.L;
                CallerContext callerContext = CallerContext.NPS;
                Intent intent = new Intent(mVar2.getActivity(), (Class<?>) WebviewActivity.class);
                if (callerContext == null || (context = callerContext.getContext()) == null) {
                    context = CallerContext.OTHER.getContext();
                }
                intent.putExtra("WebviewActivity.callerName", context);
                if (com.bumptech.glide.d.e0(string2)) {
                    intent.putExtra("WebviewActivity.loadUrl", string2);
                }
                if (com.bumptech.glide.d.e0(string)) {
                    intent.putExtra("WebviewActivity.endUrl", string);
                }
                if (com.bumptech.glide.d.e0(CLConstants.LABEL_ACCOUNT)) {
                    intent.putExtra("WebviewActivity.launchedFrom", CLConstants.LABEL_ACCOUNT);
                }
                if (com.bumptech.glide.d.e0("")) {
                    intent.putExtra("WebviewActivity.orderId", "");
                }
                mVar2.q0(intent);
                NPSFragment nPSFragment = fVar.f51562e;
                if (nPSFragment != null) {
                    nPSFragment.dismiss();
                }
                aVar2.n.d(aVar2.n.t(CLConstants.LABEL_ACCOUNT, "click-nps-cta", "-", 9999));
                return;
        }
    }
}
