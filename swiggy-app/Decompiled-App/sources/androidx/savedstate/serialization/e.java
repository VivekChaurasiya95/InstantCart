package androidx.savedstate.serialization;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.compose.ui.text.r0;
import androidx.savedstate.serialization.serializers.j;
import androidx.savedstate.serialization.serializers.k;
import androidx.savedstate.serialization.serializers.l;
import com.google.android.gms.common.api.internal.e0;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.c0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f11962a;

    static {
        kotlinx.serialization.modules.d dVar = new kotlinx.serialization.modules.d();
        kotlinx.serialization.modules.d.h(dVar, q.a(Bundle.class), new kotlinx.serialization.modules.a(j.f11980a));
        dVar.g(q.a(c0.class), new r0(22));
        e0 e0VarA = dVar.a();
        kotlinx.serialization.modules.d dVar2 = new kotlinx.serialization.modules.d();
        kotlinx.serialization.modules.d.h(dVar2, q.a(Size.class), new kotlinx.serialization.modules.a(l.f11982a));
        kotlinx.serialization.modules.d.h(dVar2, q.a(SizeF.class), new kotlinx.serialization.modules.a(k.f11981a));
        dVar2.g(q.a(SparseArray.class), new r0(23));
        e0 e0VarA2 = dVar2.a();
        e0 e0Var = kotlinx.serialization.modules.f.f88713a;
        kotlinx.serialization.modules.d dVar3 = new kotlinx.serialization.modules.d();
        e0VarA.a(dVar3);
        e0VarA2.a(dVar3);
        f11962a = dVar3.a();
    }
}
