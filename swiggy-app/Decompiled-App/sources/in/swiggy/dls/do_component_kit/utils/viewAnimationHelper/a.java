package in.swiggy.dls.do_component_kit.utils.viewAnimationHelper;

import android.animation.ValueAnimator;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueAnimator f83272a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewOutlineProvider f83273c;

    public a(ValueAnimator valueAnimator, d dVar, ViewOutlineProvider viewOutlineProvider) {
        this.f83272a = valueAnimator;
        this.b = dVar;
        this.f83273c = viewOutlineProvider;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f83272a.equals(aVar.f83272a) && this.b == aVar.b && Intrinsics.e(this.f83273c, aVar.f83273c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f83272a.hashCode() * 31)) * 31;
        ViewOutlineProvider viewOutlineProvider = this.f83273c;
        return iHashCode + (viewOutlineProvider == null ? 0 : viewOutlineProvider.hashCode());
    }

    public final String toString() {
        return "AnimationState(animator=" + this.f83272a + ", outlineProvider=" + this.b + ", originalOutlineProvider=" + this.f83273c + ")";
    }
}
