package in.swiggy.android.listingkit;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.mvvm.recyclerview.adapter.d {
    @Override // in.swiggy.android.mvvm.recyclerview.adapter.d
    public final void a(int i2, Object obj) {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
        aVar.getClass();
        if (aVar instanceof in.swiggy.android.listingkit.interfaces.d) {
            ((in.swiggy.android.listingkit.interfaces.d) aVar).onClick();
        }
    }
}
