package kotlinx.serialization.modules;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f88707a;

    public b(Function1 function1) {
        function1.getClass();
        this.f88707a = function1;
    }

    @Override // kotlinx.serialization.modules.c
    public final KSerializer a(List list) {
        list.getClass();
        return (KSerializer) this.f88707a.invoke(list);
    }

    public final Function1 b() {
        return this.f88707a;
    }
}
