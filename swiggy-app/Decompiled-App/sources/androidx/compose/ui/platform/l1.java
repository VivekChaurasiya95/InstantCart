package androidx.compose.ui.platform;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class l1 implements androidx.compose.runtime.saveable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.saveable.g f8081a;
    public final Function0 b;

    public l1(androidx.compose.runtime.saveable.g gVar, Function0 function0) {
        this.f8081a = gVar;
        this.b = function0;
    }

    @Override // androidx.compose.runtime.saveable.f
    public final androidx.compose.runtime.saveable.e a(String str, Function0 function0) {
        return this.f8081a.a(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.f
    public final Map c() {
        return this.f8081a.c();
    }

    @Override // androidx.compose.runtime.saveable.f
    public final boolean canBeSaved(Object obj) {
        return this.f8081a.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.f
    public final Object d(String str) {
        return this.f8081a.d(str);
    }
}
