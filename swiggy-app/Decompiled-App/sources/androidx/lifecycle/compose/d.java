package androidx.lifecycle.compose;

import androidx.compose.runtime.m;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10853a;
    public final /* synthetic */ Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f10854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f10855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10857f;

    public /* synthetic */ d(Object[] objArr, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, int i4) {
        this.f10853a = i4;
        this.b = objArr;
        this.f10854c = lifecycleOwner;
        this.f10855d = function1;
        this.f10856e = i2;
        this.f10857f = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10853a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$7(this.b, this.f10854c, this.f10855d, this.f10856e, this.f10857f, (m) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$7(this.b, this.f10854c, this.f10855d, this.f10856e, this.f10857f, (m) obj, iIntValue2);
        }
    }
}
