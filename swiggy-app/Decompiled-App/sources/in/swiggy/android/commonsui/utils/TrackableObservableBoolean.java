package in.swiggy.android.commonsui.utils;

import androidx.databinding.ObservableBoolean;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commonsui/utils/TrackableObservableBoolean;", "Landroidx/databinding/ObservableBoolean;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackableObservableBoolean extends ObservableBoolean {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32546c;

    public TrackableObservableBoolean() {
        super(false);
        this.f32546c = new ArrayList();
    }

    public final void g() {
        ArrayList arrayList = this.f32546c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            super.y3((androidx.databinding.m) it.next());
        }
        arrayList.clear();
    }

    @Override // androidx.databinding.a, androidx.databinding.n
    public final void y3(androidx.databinding.m mVar) {
        mVar.getClass();
        this.f32546c.remove(mVar);
        super.y3(mVar);
    }

    @Override // androidx.databinding.a, androidx.databinding.n
    public final void z(androidx.databinding.m mVar) {
        mVar.getClass();
        this.f32546c.add(mVar);
        super.z(mVar);
    }
}
