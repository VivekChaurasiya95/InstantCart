package in.swiggy.android.commonsui.utils;

import androidx.databinding.ObservableField;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/commonsui/utils/TrackableObservableField;", "T", "Landroidx/databinding/ObservableField;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackableObservableField<T> extends ObservableField<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32547c;

    public TrackableObservableField() {
        super(null);
        this.f32547c = new ArrayList();
    }

    public final void g() {
        ArrayList arrayList = this.f32547c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            super.y3((androidx.databinding.m) it.next());
        }
        arrayList.clear();
    }

    @Override // androidx.databinding.a, androidx.databinding.n
    public final void y3(androidx.databinding.m mVar) {
        mVar.getClass();
        this.f32547c.remove(mVar);
        super.y3(mVar);
    }

    @Override // androidx.databinding.a, androidx.databinding.n
    public final void z(androidx.databinding.m mVar) {
        mVar.getClass();
        this.f32547c.add(mVar);
        super.z(mVar);
    }
}
