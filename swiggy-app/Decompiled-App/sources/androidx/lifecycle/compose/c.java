package androidx.lifecycle.compose;

import androidx.compose.runtime.m;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10849a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f10850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10852e;

    public /* synthetic */ c(LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, int i4) {
        this.f10849a = i4;
        this.b = lifecycleOwner;
        this.f10850c = function1;
        this.f10851d = i2;
        this.f10852e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10849a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$8(this.b, this.f10850c, this.f10851d, this.f10852e, (m) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$8(this.b, this.f10850c, this.f10851d, this.f10852e, (m) obj, iIntValue2);
        }
    }
}
