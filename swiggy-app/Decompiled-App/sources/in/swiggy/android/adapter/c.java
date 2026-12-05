package in.swiggy.android.adapter;

import androidx.recyclerview.widget.t;
import in.swiggy.android.view.filtergroup.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends t {
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f29933c;

    public c(ArrayList arrayList, List list) {
        list.getClass();
        this.b = list;
        this.f29933c = arrayList;
    }

    @Override // androidx.recyclerview.widget.t
    public final boolean a(int i2, int i3) {
        return Intrinsics.e(this.b.get(i2), this.f29933c.get(i3));
    }

    @Override // androidx.recyclerview.widget.t
    public final boolean b(int i2, int i3) {
        return Intrinsics.e(((r) this.b.get(i2)).b(), ((r) this.f29933c.get(i3)).b());
    }

    @Override // androidx.recyclerview.widget.t
    public final int h() {
        return this.f29933c.size();
    }

    @Override // androidx.recyclerview.widget.t
    public final int i() {
        return this.b.size();
    }
}
