package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.im.feedback.data.IMFeedback;

/* JADX INFO: loaded from: classes6.dex */
public final class e2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMFeedback f57256a;

    public e2(IMFeedback iMFeedback) {
        this.f57256a = iMFeedback;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e2) && this.f57256a.equals(((e2) obj).f57256a);
    }

    public final int hashCode() {
        return this.f57256a.hashCode();
    }

    public final String toString() {
        return "OpenIMFeedBackFragment(data=" + this.f57256a + ")";
    }
}
