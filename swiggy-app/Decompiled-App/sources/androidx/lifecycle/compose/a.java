package androidx.lifecycle.compose;

import androidx.compose.runtime.m;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10843a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f10844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f10845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10847f;

    public /* synthetic */ a(Object obj, LifecycleOwner lifecycleOwner, Function1 function1, int i2, int i3, int i4) {
        this.f10843a = i4;
        this.b = obj;
        this.f10844c = lifecycleOwner;
        this.f10845d = function1;
        this.f10846e = i2;
        this.f10847f = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10843a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$1(this.b, this.f10844c, this.f10845d, this.f10846e, this.f10847f, (m) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$1(this.b, this.f10844c, this.f10845d, this.f10846e, this.f10847f, (m) obj, iIntValue2);
        }
    }
}
