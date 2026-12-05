package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.discovery.usecases.a1;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/imPdp/viewmodels/PdpContentItems;", "Landroidx/databinding/ObservableArrayList;", "Lin/swiggy/android/mvvm/base/a;", "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PdpContentItems extends ObservableArrayList<in.swiggy.android.mvvm.base.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f52825e = 0;
    public final in.swiggy.android.mvvm.base.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableArrayList f52826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f52827d;

    public PdpContentItems(in.swiggy.android.mvvm.base.a aVar, ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        this.b = aVar;
        this.f52826c = observableArrayList;
        a1 a1Var = new a1(this, 2);
        this.f52827d = a1Var;
        d();
        observableArrayList.a(a1Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof in.swiggy.android.mvvm.base.a) {
            return super.contains((in.swiggy.android.mvvm.base.a) obj);
        }
        return false;
    }

    public final void d() {
        clear();
        add(this.b);
        addAll(this.f52826c);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof in.swiggy.android.mvvm.base.a) {
            return super.indexOf((in.swiggy.android.mvvm.base.a) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof in.swiggy.android.mvvm.base.a) {
            return super.lastIndexOf((in.swiggy.android.mvvm.base.a) obj);
        }
        return -1;
    }

    @Override // androidx.databinding.ObservableArrayList, java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof in.swiggy.android.mvvm.base.a) {
            return super.remove((in.swiggy.android.mvvm.base.a) obj);
        }
        return false;
    }
}
