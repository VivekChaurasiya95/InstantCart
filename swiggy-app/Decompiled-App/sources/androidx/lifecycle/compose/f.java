package androidx.lifecycle.compose;

import androidx.compose.runtime.m;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10864a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f10867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f10868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f10870h;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, int i4) {
        this.f10864a = i4;
        this.b = obj;
        this.f10865c = obj2;
        this.f10866d = obj3;
        this.f10867e = lifecycleOwner;
        this.f10868f = function1;
        this.f10869g = i2;
        this.f10870h = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10864a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$5(this.b, this.f10865c, this.f10866d, this.f10867e, this.f10868f, this.f10869g, this.f10870h, (m) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$5(this.b, this.f10865c, this.f10866d, this.f10867e, this.f10868f, this.f10869g, this.f10870h, (m) obj, iIntValue2);
        }
    }
}
