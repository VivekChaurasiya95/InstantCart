package in.swiggy.android.commonsui.utils;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.functions.c f32548a;
    public final LinkedHashMap b = new LinkedHashMap();

    public a(kotlin.jvm.functions.c cVar) {
        this.f32548a = cVar;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        this.f32548a.invoke(recyclerView, Integer.valueOf(recyclerView.computeVerticalScrollOffset()), Integer.valueOf(i3));
    }
}
