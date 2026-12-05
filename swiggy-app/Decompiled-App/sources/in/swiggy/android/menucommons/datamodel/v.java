package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.feature.menu.header.model.FasterOutletNudgeBundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FasterOutletNudgeBundle f56103a;
    public final in.swiggy.android.menucommons.intefaces.d b;

    public v(FasterOutletNudgeBundle fasterOutletNudgeBundle, in.swiggy.android.dochatbot.databinding.b bVar) {
        bVar.getClass();
        this.f56103a = fasterOutletNudgeBundle;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f56103a.equals(vVar.f56103a) && Intrinsics.e(this.b, vVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.f56103a.hashCode() + 1215356747) * 31);
    }

    public final String toString() {
        return "LaunchFasterOutletHalfCard(tag=MenuFragmentViewModel, bundle=" + this.f56103a + ", clickListener=" + this.b + ")";
    }
}
