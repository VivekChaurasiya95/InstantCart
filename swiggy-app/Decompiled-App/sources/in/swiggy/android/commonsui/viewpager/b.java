package in.swiggy.android.commonsui.viewpager;

import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.i;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SparseArray f33013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f33014m;
    public final LinkedHashMap n;

    public b(CollectionViewPagerFragment collectionViewPagerFragment) {
        super(collectionViewPagerFragment.getChildFragmentManager(), collectionViewPagerFragment.getLifecycle());
        this.f33013l = new SparseArray();
        this.f33014m = new HashMap();
        this.n = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    public final void D(String str, Function0 function0, Function1 function1) {
        boolean z;
        WeakReference weakReference;
        Fragment fragment;
        function0.getClass();
        HashMap map = this.f33014m;
        Integer num = (Integer) map.get(str);
        if (num != null && (weakReference = (WeakReference) this.n.get(num)) != null && (fragment = (Fragment) weakReference.get()) != null) {
            z = in.swiggy.android.dodineoutwidgets.di.a.A(fragment);
        }
        if (!z) {
            SparseArray sparseArray = this.f33013l;
            int size = sparseArray.size();
            sparseArray.put(size, function0);
            map.put(str, Integer.valueOf(size));
            i(size);
        }
        function1.invoke(Boolean.valueOf(z));
    }

    public final Fragment E(int i2) {
        WeakReference weakReference = (WeakReference) this.n.get(Integer.valueOf(i2));
        Fragment fragment = weakReference != null ? (Fragment) weakReference.get() : null;
        if (fragment == null || in.swiggy.android.dodineoutwidgets.di.a.y(fragment)) {
            return null;
        }
        return fragment;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f33013l.size();
    }

    @Override // androidx.viewpager2.adapter.i
    public final Fragment y(int i2) {
        Fragment fragment;
        Integer numValueOf = Integer.valueOf(i2);
        LinkedHashMap linkedHashMap = this.n;
        WeakReference weakReference = (WeakReference) linkedHashMap.get(numValueOf);
        if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null && in.swiggy.android.dodineoutwidgets.di.a.A(fragment)) {
            return fragment;
        }
        Fragment fragment2 = (Fragment) ((Function0) this.f33013l.get(i2)).invoke();
        linkedHashMap.put(Integer.valueOf(i2), new WeakReference(fragment2));
        return fragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(HomeActivity homeActivity) {
        super(homeActivity);
        homeActivity.getClass();
        this.f33013l = new SparseArray();
        this.f33014m = new HashMap();
        this.n = new LinkedHashMap();
    }
}
