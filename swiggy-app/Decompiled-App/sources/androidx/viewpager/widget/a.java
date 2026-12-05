package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataSetObservable f12244a = new DataSetObservable();
    public DataSetObserver b;

    public abstract void a(ViewPager viewPager, Object obj);

    public abstract int b();

    public int c() {
        return -1;
    }

    public abstract Object d(ViewPager viewPager, int i2);

    public abstract boolean e(View view, Object obj);
}
