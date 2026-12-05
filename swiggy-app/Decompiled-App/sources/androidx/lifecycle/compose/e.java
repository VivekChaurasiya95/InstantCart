package androidx.lifecycle.compose;

import androidx.compose.runtime.m;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10858a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f10860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f10861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10863g;

    public /* synthetic */ e(Object obj, Object obj2, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, int i4) {
        this.f10858a = i4;
        this.b = obj;
        this.f10859c = obj2;
        this.f10860d = lifecycleOwner;
        this.f10861e = function1;
        this.f10862f = i2;
        this.f10863g = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10858a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$3(this.b, this.f10859c, this.f10860d, this.f10861e, this.f10862f, this.f10863g, (m) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$3(this.b, this.f10859c, this.f10860d, this.f10861e, this.f10862f, this.f10863g, (m) obj, iIntValue2);
        }
    }
}
