package in.swiggy.android.track.addressUpdate;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.swiggy.pos.service.grpc.v1.AddressEditState;
import com.swiggy.pos.service.grpc.v1.AddressEditStateDetails;
import com.swiggy.pos.service.grpc.v1.AddressEditStateResponse;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.addressUpdate.handlers.APIFailureCase;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.android.track.n;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.addressUpdate.UpdateAddressHalfCardLauncher$launch$1", f = "UpdateAddressHalfCardLauncher.kt", l = {71}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UpdateAddressHalfCardLauncher$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66168a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f66169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f66170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Address f66171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f66172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ OrderType f66173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.compose.filterchip.dropdown.a f66174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f66175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f66176j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAddressHalfCardLauncher$launch$1(m mVar, String str, AppCompatActivity appCompatActivity, Address address, String str2, OrderType orderType, in.swiggy.android.dls.compose.filterchip.dropdown.a aVar, String str3, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mVar;
        this.f66169c = str;
        this.f66170d = appCompatActivity;
        this.f66171e = address;
        this.f66172f = str2;
        this.f66173g = orderType;
        this.f66174h = aVar;
        this.f66175i = str3;
        this.f66176j = z;
    }

    public static final void g(m mVar, AppCompatActivity appCompatActivity, String str, String str2, boolean z, String str3, in.swiggy.android.dls.compose.filterchip.dropdown.a aVar, String str4) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (str4 == null) {
            str4 = appCompatActivity.getString(n.address_change_generic_message);
            str4.getClass();
        }
        String str5 = str4;
        APIFailureCase aPIFailureCase = z ? APIFailureCase.EDIT_NOT_ELIGIBLE_DE_ASSIGNED : APIFailureCase.EDIT_NOT_ELIGIBLE_FROM_API;
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar = AddressChangeDeclineBottomFragment.g2;
        in.swiggy.android.tejas.feature.tracking.a aVar2 = new in.swiggy.android.tejas.feature.tracking.a(11);
        fVar.getClass();
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.O(supportFragmentManager, str, str5, aPIFailureCase, aVar2, str2, str3);
        aVar.invoke(Boolean.FALSE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UpdateAddressHalfCardLauncher$launch$1(this.b, this.f66169c, this.f66170d, this.f66171e, this.f66172f, this.f66173g, this.f66174h, this.f66175i, this.f66176j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UpdateAddressHalfCardLauncher$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String edit_state_message;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66168a;
        m mVar = this.b;
        in.swiggy.android.dls.compose.filterchip.dropdown.a aVar = this.f66174h;
        try {
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    in.swiggy.android.track.addressUpdate.usecase.a aVar2 = (in.swiggy.android.track.addressUpdate.usecase.a) mVar.f66221a;
                    String str = this.f66169c;
                    this.f66168a = 1;
                    obj = aVar2.a(str, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    AddressEditStateDetails info = ((AddressEditStateResponse) ((in.swiggy.android.tejas.h) fVar).c()).getInfo();
                    AddressEditState address_edit_state = info != null ? info.getAddress_edit_state() : null;
                    Float f2 = info != null ? new Float((float) info.getPermitted_distance_in_km()) : null;
                    String str2 = (info == null || (edit_state_message = info.getEdit_state_message()) == null || edit_state_message.length() <= 0) ? null : edit_state_message;
                    boolean zE = Intrinsics.e(address_edit_state, AddressEditState.ADDRESS_EDIT_STATE_UNEDITED.INSTANCE);
                    Float f3 = f2;
                    AppCompatActivity appCompatActivity = this.f66170d;
                    if (zE) {
                        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        String str3 = this.f66169c;
                        Address address = this.f66171e;
                        float fFloatValue = f3 != null ? f3.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        String str4 = this.f66172f;
                        OrderType orderType = this.f66173g;
                        in.swiggy.android.mxn_common.helpers.b bVar = TrackAddressHalfCardFragment.A0;
                        in.swiggy.android.tejas.im.feature.model.localinstamartitem.a aVar3 = new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(24);
                        try {
                            in.swiggy.android.tejas.feature.tracking.a aVar4 = new in.swiggy.android.tejas.feature.tracking.a(12);
                            bVar.getClass();
                            if (!in.swiggy.android.mxn_common.helpers.b.K(supportFragmentManager, str3, address, fFloatValue, aVar3, aVar4, str4, aVar, orderType)) {
                                aVar.invoke(Boolean.FALSE);
                            }
                        } catch (Exception unused) {
                            aVar = aVar;
                            g(mVar, this.f66170d, this.f66169c, this.f66175i, this.f66176j, this.f66172f, aVar, null);
                        }
                    } else {
                        g(mVar, appCompatActivity, this.f66169c, this.f66175i, this.f66176j, this.f66172f, aVar, str2);
                    }
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    g(mVar, this.f66170d, this.f66169c, this.f66175i, this.f66176j, this.f66172f, aVar, null);
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Exception unused2) {
        }
        return Unit.f87273a;
    }
}
