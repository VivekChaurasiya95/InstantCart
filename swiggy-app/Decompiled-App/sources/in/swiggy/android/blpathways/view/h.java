package in.swiggy.android.blpathways.view;

import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.textview.MaterialTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatImageView f30690a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MaterialTextView f30691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewStub f30692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewStub f30693e;

    public h(AppCompatImageView appCompatImageView, View view, MaterialTextView materialTextView, ViewStub viewStub, ViewStub viewStub2) {
        this.f30690a = appCompatImageView;
        this.b = view;
        this.f30691c = materialTextView;
        this.f30692d = viewStub;
        this.f30693e = viewStub2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f30690a.equals(hVar.f30690a) && this.b.equals(hVar.b) && this.f30691c.equals(hVar.f30691c) && Intrinsics.e(this.f30692d, hVar.f30692d) && Intrinsics.e(this.f30693e, hVar.f30693e);
    }

    public final int hashCode() {
        int iHashCode = (this.f30691c.hashCode() + ((this.b.hashCode() + (this.f30690a.hashCode() * 31)) * 31)) * 31;
        ViewStub viewStub = this.f30692d;
        int iHashCode2 = (iHashCode + (viewStub == null ? 0 : viewStub.hashCode())) * 31;
        ViewStub viewStub2 = this.f30693e;
        return iHashCode2 + (viewStub2 != null ? viewStub2.hashCode() : 0);
    }

    public final String toString() {
        return "ContentBinding(prefixAsset=" + this.f30690a + ", prefixAssetContainer=" + this.b + ", title=" + this.f30691c + ", suffixAssetLottieStub=" + this.f30692d + ", suffixAssetImageStub=" + this.f30693e + ")";
    }
}
