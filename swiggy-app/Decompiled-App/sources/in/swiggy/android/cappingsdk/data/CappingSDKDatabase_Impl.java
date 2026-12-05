package in.swiggy.android.cappingsdk.data;

import androidx.recyclerview.widget.n0;
import androidx.room.i;
import in.swiggy.android.cappingsdk.data.dao.d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/cappingsdk/data/CappingSDKDatabase_Impl;", "Lin/swiggy/android/cappingsdk/data/CappingSDKDatabase;", "<init>", "()V", "frequency-capping"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CappingSDKDatabase_Impl extends CappingSDKDatabase {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f30865l = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 10));

    @Override // androidx.room.u
    public final List d(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // androidx.room.u
    public final i e() {
        return new i(this, new LinkedHashMap(), new LinkedHashMap(), "capped_data");
    }

    @Override // androidx.room.u
    public final n0 f() {
        return new a(this);
    }

    @Override // androidx.room.u
    public final Set l() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.u
    public final LinkedHashMap n() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(q.a(d.class), EmptyList.f87280a);
        return linkedHashMap;
    }

    @Override // in.swiggy.android.cappingsdk.data.CappingSDKDatabase
    public final d x() {
        return (d) this.f30865l.getF87262a();
    }
}
