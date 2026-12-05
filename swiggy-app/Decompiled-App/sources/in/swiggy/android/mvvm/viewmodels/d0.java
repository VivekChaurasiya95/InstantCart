package in.swiggy.android.mvvm.viewmodels;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateType;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.permission.PermissionRequest;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58094a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ d0(f0 f0Var, int i2) {
        this.f58094a = i2;
        this.b = f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.Throwable, kotlin.coroutines.d] */
    /* JADX WARN: Type inference failed for: r1v2, types: [in.swiggy.android.tejas.feature.address.model.Address] */
    /* JADX WARN: Type inference failed for: r1v3, types: [in.swiggy.android.tejas.feature.address.model.Address] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        kotlinx.coroutines.flow.g gVarB;
        String string;
        int i2;
        int i3 = this.f58094a;
        Object obj = null;
        f0 f0Var = this.b;
        switch (i3) {
            case 0:
                MutableLiveData mutableLiveData = f0Var.y;
                MutableLiveData mutableLiveData2 = f0Var.u;
                in.swiggy.android.commons.validation.d dVar = f0Var.z;
                MutableLiveData mutableLiveData3 = f0Var.v;
                androidx.camera.core.imagecapture.k kVar = f0Var.f58107d;
                MutableLiveData mutableLiveData4 = f0Var.D;
                MutableLiveData mutableLiveData5 = f0Var.r;
                String str = "";
                mutableLiveData5.setValue("");
                MutableLiveData mutableLiveData6 = f0Var.s;
                Boolean bool = Boolean.FALSE;
                mutableLiveData6.setValue(bool);
                MutableLiveData mutableLiveData7 = f0Var.w;
                mutableLiveData7.setValue("");
                MutableLiveData mutableLiveData8 = f0Var.x;
                mutableLiveData8.setValue(bool);
                MutableLiveData mutableLiveData9 = f0Var.q;
                String str2 = (String) mutableLiveData9.getValue();
                if (str2 != null && (string = StringsKt.u0(str2).toString()) != null) {
                    str = string;
                }
                if (com.bumptech.glide.d.a0(str)) {
                    mutableLiveData5.setValue(kVar.t().getString(in.swiggy.android.commonapp.m.required_field));
                    mutableLiveData4.setValue(kVar.t().getString(in.swiggy.android.commonapp.m.required_field));
                    mutableLiveData6.setValue(Boolean.TRUE);
                } else {
                    String str3 = (String) mutableLiveData3.getValue();
                    if (com.bumptech.glide.d.a0(str3 != null ? StringsKt.u0(str3).toString() : null)) {
                        mutableLiveData7.setValue(kVar.t().getString(in.swiggy.android.commonapp.m.required_field));
                        mutableLiveData4.setValue(kVar.t().getString(in.swiggy.android.commonapp.m.required_field));
                        mutableLiveData8.setValue(Boolean.TRUE);
                    } else {
                        String str4 = (String) mutableLiveData3.getValue();
                        if (!dVar.b(str4 != null ? StringsKt.u0(str4).toString() : null)) {
                            mutableLiveData7.setValue(dVar.f32045a);
                            mutableLiveData4.setValue(dVar.f32045a);
                            mutableLiveData8.setValue(Boolean.TRUE);
                            f0.Z3(mutableLiveData);
                        } else if (str.equalsIgnoreCase(((in.swiggy.android.dataencryption.userdetails.g) f0Var.V3().get()).e())) {
                            mutableLiveData4.setValue(kVar.t().d(in.swiggy.android.commonapp.m.name_cant_be_same_as_registered_s, ((in.swiggy.android.dataencryption.userdetails.g) f0Var.V3().get()).e()));
                            mutableLiveData6.setValue(Boolean.TRUE);
                            f0.Z3(mutableLiveData2);
                        } else if (str.length() > 40) {
                            mutableLiveData4.setValue("Receiver name cannot exceed 40 characters");
                            mutableLiveData6.setValue(Boolean.TRUE);
                            f0.Z3(mutableLiveData2);
                        } else {
                            int length = str.length();
                            int i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i4));
                                    Object obj2 = obj;
                                    if (!Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) && !Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                                        i4++;
                                        obj = obj2;
                                    }
                                } else {
                                    ?? r16 = obj;
                                    if (in.swiggy.address.formV2.utils.a.b.f(str)) {
                                        if (((in.swiggy.android.dataencryption.userdetails.g) f0Var.V3().get()).f().equals(mutableLiveData3.getValue())) {
                                            mutableLiveData4.setValue(kVar.t().getString(in.swiggy.android.commonapp.m.number_cant_be_same_as_registered));
                                            mutableLiveData8.setValue(Boolean.TRUE);
                                            f0.Z3(mutableLiveData);
                                        } else {
                                            ?? R3 = f0Var.R3();
                                            String str5 = (String) mutableLiveData9.getValue();
                                            R3.Z0(str5 != null ? StringsKt.u0(str5).toString() : r16);
                                            ?? R4 = f0Var.R3();
                                            String str6 = (String) mutableLiveData3.getValue();
                                            R4.B0(str6 != null ? StringsKt.u0(str6).toString() : r16);
                                            if (!f0Var.A) {
                                                u1 u1Var = f0Var.B;
                                                if (!Intrinsics.e(u1Var != null ? Boolean.valueOf(u1Var.a()) : r16, Boolean.TRUE)) {
                                                    int iP = f0Var.R3().p();
                                                    if (iP == 1 || iP == 2) {
                                                        in.swiggy.android.tejas.feature.address.v2.usecase.a aVar = f0Var.J;
                                                        if (aVar == null) {
                                                            Intrinsics.l("addAddressUseCase");
                                                            throw r16;
                                                        }
                                                        Address addressR3 = f0Var.R3();
                                                        addressR3.y0(4);
                                                        if (addressR3.getUserIntentAddressCategory() == null) {
                                                            addressR3.x0("Friends and Family");
                                                        }
                                                        addressR3.q0("Friends and Family");
                                                        in.swiggy.android.tejas.feature.address.model.i iVarB = addressR3.b();
                                                        iVarB.S(((in.swiggy.android.repositories.saveablecontexts.f) kVar.v()).t());
                                                        iVarB.v("Friends and Family");
                                                        iVarB.I("ofo_edit_address_on_cart_screen");
                                                        gVarB = aVar.b(iVarB);
                                                    } else {
                                                        in.swiggy.android.tejas.feature.address.v2.usecase.g gVar = f0Var.I;
                                                        if (gVar == null) {
                                                            Intrinsics.l("updateAddressUseCase");
                                                            throw r16;
                                                        }
                                                        Address addressR4 = f0Var.R3();
                                                        addressR4.y0(4);
                                                        if (addressR4.getUserIntentAddressCategory() == null) {
                                                            addressR4.x0("Friends and Family");
                                                        }
                                                        addressR4.q0("Friends and Family");
                                                        in.swiggy.android.tejas.feature.address.model.k kVarE = addressR4.e();
                                                        kVarE.U(((in.swiggy.android.repositories.saveablecontexts.f) kVar.v()).t());
                                                        kVarE.v("Friends and Family");
                                                        kVarE.I("ofo_edit_address_on_cart_screen");
                                                        gVarB = gVar.d(new in.swiggy.android.tejas.feature.address.model.l(kVarE, UpdateType.UPDATE_TYPE_INVALID.INSTANCE));
                                                    }
                                                    f0Var.B = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.q(new SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$1(f0Var, r16), gVarB), new SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2(f0Var, r16), 3), new SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$3(f0Var, r16), 0), ViewModelKt.getViewModelScope(f0Var));
                                                }
                                            }
                                        }
                                    }
                                }
                                mutableLiveData4.setValue("Only alphabets and - ' are allowed");
                                mutableLiveData6.setValue(Boolean.TRUE);
                                f0.Z3(mutableLiveData2);
                            }
                        }
                    }
                }
                f0Var.X3("click-save-ph-number");
                return Unit.f87273a;
            case 1:
                kotlin.jvm.functions.c cVar = f0Var.F;
                if (cVar != null) {
                    cVar.invoke(f0Var.R3(), (OperationType) f0Var.f58112i.getValue(f0Var, f0.M[1]), 2);
                }
                MutableLiveData mutableLiveData10 = f0Var.G;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData10 != null) {
                        mutableLiveData10.setValue(bool2);
                    }
                } else if (mutableLiveData10 != null) {
                    mutableLiveData10.postValue(bool2);
                }
                f0Var.X3("click-use-my-number");
                return Unit.f87273a;
            case 2:
                return new MutableLiveData((in.swiggy.android.dls.button.c) f0Var.E.getF87262a());
            case 3:
                return new MutableLiveData((in.swiggy.android.dls.button.c) f0Var.E.getF87262a());
            case 4:
                in.swiggy.android.commons.utils.a aVar2 = f0Var.f58109f;
                if (aVar2 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                androidx.camera.core.imagecapture.k kVar2 = f0Var.f58107d;
                if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) aVar2).a()) || ((BusinessLine) f0Var.f58114k.getValue(f0Var, f0.M[3])) == BusinessLine.Instamart) {
                    return kVar2.t().f(in.swiggy.android.commonapp.g.ic_ofo_info_card_line_2_im);
                }
                in.swiggy.android.commons.utils.a aVar3 = f0Var.f58109f;
                if (aVar3 != null) {
                    return com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar3).a()) ? kVar2.t().f(in.swiggy.android.commonapp.g.ic_ofo_info_card_line_2_toing) : kVar2.t().f(in.swiggy.android.commonapp.g.ic_ofo_info_card_line_2);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 5:
                in.swiggy.android.mvvm.services.k kVarT = f0Var.f58107d.t();
                int i5 = in.swiggy.android.dls.f.cornerRadiusS;
                in.swiggy.android.commons.utils.a aVar4 = f0Var.f58109f;
                if (aVar4 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar4).a();
                appTypeA.getClass();
                if (com.bumptech.glide.d.c0(appTypeA)) {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                } else {
                    i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                }
                return Float.valueOf(kVarT.i(i5, i2));
            default:
                MutableLiveData mutableLiveData11 = f0Var.H;
                PermissionRequest permissionRequest = (PermissionRequest) mutableLiveData11.getValue();
                mutableLiveData11.setValue((permissionRequest == null ? -1 : e0.b[permissionRequest.ordinal()]) == 1 ? PermissionRequest.INIT : PermissionRequest.INIT);
                return Unit.f87273a;
        }
    }
}
