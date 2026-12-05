package in.swiggy.android.blpathways;

import in.swiggy.android.commons.utils.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f30611a;
    public static final in.swiggy.android.mvvm.recyclerview.adapter.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.mvvm.recyclerview.adapter.a f30612c;

    static {
        d dVar = new d(1);
        Lazy lazy = p.f32020a;
        f30611a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) dVar);
        b = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.layout_bl_pathways_item_view);
        f30612c = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.layout_vertical_bl_pathways_item_view);
    }
}
