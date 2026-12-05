package in.swiggy.android.searchresults.aisearchloader;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import in.swiggy.android.swiggylynx.model.address.contacts.ContactData$$serializer;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListResponsePayload;
import in.swiggy.android.swiggylynx.model.address.edit.AddressFormComponent;
import in.swiggy.android.swiggylynx.model.address.edit.AddressFormLynxConfig;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressResponsePayload;
import in.swiggy.android.swiggylynx.model.address.edit.FormField;
import in.swiggy.android.swiggylynx.model.address.edit.LynxAddressData;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.swiggylynx.model.gifting.GiftingProfilingMetaData;
import in.swiggy.android.swiggylynx.model.gifting.GiftingProfilingMetaData$Answer$$serializer;
import in.swiggy.android.swiggylynx.model.gifting.GiftingProfilingMetaData$Value$$serializer;
import in.swiggy.android.swiggylynx.plugin.addressSorting.AddressSortingPluginResponsePayload;
import in.swiggy.android.swiggylynx.plugin.addressSorting.SortedAddress$$serializer;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressResponsePayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.UserContext;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightPayload;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartAddon$$serializer;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupVariation2$$serializer;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63930a;

    public /* synthetic */ b(int i2) {
        this.f63930a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f63930a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return Unit.f87273a;
            case 2:
                return Unit.f87273a;
            case 3:
                return new Handler(Looper.getMainLooper());
            case 4:
                return new kotlinx.serialization.internal.e(in.swiggy.android.splashcommon.models.b.f64523a, 0);
            case 5:
                return kotlinx.coroutines.sync.d.a();
            case 6:
                int i2 = SuggesterFragment.c2;
                return EmptyList.f87280a;
            case 7:
                return Unit.f87273a;
            case 8:
                w.e("LOCRES", "awaitClose");
                return Unit.f87273a;
            case 9:
                GetContactsListRequestPayload.Companion companion = GetContactsListRequestPayload.INSTANCE;
                return new kotlinx.serialization.internal.e(ContactData$$serializer.INSTANCE, 0);
            case 10:
                GetContactsListResponsePayload.Companion companion2 = GetContactsListResponsePayload.Companion;
                return new kotlinx.serialization.internal.e(ContactData$$serializer.INSTANCE, 0);
            case 11:
                return AddressFormComponent._init_$_anonymous_();
            case 12:
                AddressFormLynxConfig.Companion companion3 = AddressFormLynxConfig.Companion;
                return AddressFormComponent.INSTANCE.serializer();
            case 13:
                EditAddressRequestPayload.Companion companion4 = EditAddressRequestPayload.Companion;
                FormField[] formFieldArrValues = FormField.values();
                formFieldArrValues.getClass();
                return new kotlinx.serialization.internal.e(new b0("in.swiggy.android.swiggylynx.model.address.edit.FormField", formFieldArrValues), 0);
            case 14:
                EditAddressRequestPayload.Companion companion5 = EditAddressRequestPayload.Companion;
                FormField[] formFieldArrValues2 = FormField.values();
                formFieldArrValues2.getClass();
                return new b0("in.swiggy.android.swiggylynx.model.address.edit.FormField", formFieldArrValues2);
            case 15:
                EditAddressRequestPayload.Companion companion6 = EditAddressRequestPayload.Companion;
                OperationType[] operationTypeArrValues = OperationType.values();
                operationTypeArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.model.address.edit.OperationType", operationTypeArrValues);
            case 16:
                EditAddressRequestPayload.Companion companion7 = EditAddressRequestPayload.Companion;
                z1 z1Var = z1.f88597a;
                return new r0(z1Var, z1Var);
            case 17:
                EditAddressResponsePayload.Companion companion8 = EditAddressResponsePayload.Companion;
                OperationType[] operationTypeArrValues2 = OperationType.values();
                operationTypeArrValues2.getClass();
                return new b0("in.swiggy.android.swiggylynx.model.address.edit.OperationType", operationTypeArrValues2);
            case 18:
                LynxAddressData.Companion companion9 = LynxAddressData.Companion;
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                GiftingProfilingMetaData.Companion companion10 = GiftingProfilingMetaData.INSTANCE;
                z1 z1Var2 = z1.f88597a;
                return new r0(z1Var2, z1Var2);
            case 20:
                GiftingProfilingMetaData.Companion companion11 = GiftingProfilingMetaData.INSTANCE;
                return new kotlinx.serialization.internal.e(GiftingProfilingMetaData$Answer$$serializer.INSTANCE, 0);
            case 21:
                GiftingProfilingMetaData.Answer.Companion companion12 = GiftingProfilingMetaData.Answer.INSTANCE;
                return new kotlinx.serialization.internal.e(GiftingProfilingMetaData$Value$$serializer.INSTANCE, 0);
            case 22:
                AddressSortingPluginResponsePayload.Companion companion13 = AddressSortingPluginResponsePayload.Companion;
                return new kotlinx.serialization.internal.e(SortedAddress$$serializer.INSTANCE, 0);
            case 23:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 24:
                AddNewAddressRequestPayload.Companion companion14 = AddNewAddressRequestPayload.Companion;
                UserContext[] userContextArrValues = UserContext.values();
                userContextArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.cart.address.add.UserContext", userContextArrValues);
            case 25:
                AddNewAddressRequestPayload.Companion companion15 = AddNewAddressRequestPayload.Companion;
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 26:
                AddNewAddressResponsePayload.Companion companion16 = AddNewAddressResponsePayload.Companion;
                UserContext[] userContextArrValues2 = UserContext.values();
                userContextArrValues2.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.cart.address.add.UserContext", userContextArrValues2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ChangeWebViewHeightPayload.Companion companion17 = ChangeWebViewHeightPayload.Companion;
                ChangeWebViewHeightType[] changeWebViewHeightTypeArrValues = ChangeWebViewHeightType.values();
                changeWebViewHeightTypeArrValues.getClass();
                return new b0("in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType", changeWebViewHeightTypeArrValues);
            case 28:
                CartItem.Companion companion18 = CartItem.Companion;
                return new kotlinx.serialization.internal.e(GroupVariation2$$serializer.INSTANCE, 0);
            default:
                CartItem.Companion companion19 = CartItem.Companion;
                return new kotlinx.serialization.internal.e(CartAddon$$serializer.INSTANCE, 0);
        }
    }
}
