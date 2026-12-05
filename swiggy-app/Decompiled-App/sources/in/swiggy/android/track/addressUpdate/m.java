package in.swiggy.android.track.addressUpdate;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f66221a;
    public Object b;

    public m(LifecycleOwner lifecycleOwner, TrackAddressHalfCardFragment trackAddressHalfCardFragment) {
        lifecycleOwner.getClass();
        this.f66221a = lifecycleOwner;
        this.b = trackAddressHalfCardFragment;
    }

    public void a(String str, String str2, double d2, double d3, String str3, boolean z, OrderType orderType, AppCompatActivity appCompatActivity, in.swiggy.android.dls.compose.filterchip.dropdown.a aVar) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        orderType.getClass();
        appCompatActivity.getClass();
        if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed() || appCompatActivity.getSupportFragmentManager().isStateSaved() || appCompatActivity.getSupportFragmentManager().findFragmentByTag("TrackAddressHalfCardFragment") != null) {
            aVar.invoke(Boolean.FALSE);
            return;
        }
        Address address = new Address();
        address.Q0(str2);
        address.T0(d2);
        address.U0(d3);
        u1 u1Var = (u1) this.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1VarW = n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new UpdateAddressHalfCardLauncher$launch$1(this, str, appCompatActivity, address, str3, orderType, aVar, str2, z, null), 3);
        u1VarW.E(new in.swiggy.android.swiggylynx.webchromeclient.a(aVar, 9));
        this.b = u1VarW;
    }

    public m(in.swiggy.android.track.addressUpdate.usecase.a aVar) {
        this.f66221a = aVar;
    }
}
