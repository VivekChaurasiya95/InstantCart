package in.swiggy.android.screenshotcapture.internal.store.db;

import androidx.recyclerview.widget.n0;
import androidx.room.i;
import in.swiggy.android.commons.room.e;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/screenshotcapture/internal/store/db/ScreenshotDatabase_Impl;", "Lin/swiggy/android/screenshotcapture/internal/store/db/ScreenshotDatabase;", "<init>", "()V", "screenshot-capture"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScreenshotDatabase_Impl extends ScreenshotDatabase {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f63189l = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 28));

    @Override // androidx.room.u
    public final List d(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // androidx.room.u
    public final i e() {
        return new i(this, new LinkedHashMap(), new LinkedHashMap(), "screenshot_queue");
    }

    @Override // androidx.room.u
    public final n0 f() {
        return new e(this);
    }

    @Override // androidx.room.u
    public final Set l() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.u
    public final LinkedHashMap n() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(q.a(c.class), EmptyList.f87280a);
        return linkedHashMap;
    }

    @Override // in.swiggy.android.screenshotcapture.internal.store.db.ScreenshotDatabase
    public final c x() {
        return (c) this.f63189l.getF87262a();
    }
}
