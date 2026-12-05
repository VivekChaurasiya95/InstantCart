package in.swiggy.android.widget.collection.masthead.compose.kit;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f69504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f69505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f69506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f69507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CollectionMastheadDisplayType f69508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f69509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f69510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f69511l;

    public a(String str, String str2, int i2, String str3, String str4, float f2, CollectionMastheadDisplayType collectionMastheadDisplayType) {
        k2 k2Var = new k2(1.0f);
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f69502c = str;
        this.f69503d = str2;
        this.f69504e = i2;
        this.f69505f = str3;
        this.f69506g = str4;
        this.f69507h = f2;
        this.f69508i = collectionMastheadDisplayType;
        this.f69509j = k2Var;
        this.f69510k = l2.b;
        this.f69511l = "collection_masthead";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f69502c, aVar.f69502c) && Intrinsics.e(this.f69503d, aVar.f69503d) && this.f69504e == aVar.f69504e && Intrinsics.e(this.f69505f, aVar.f69505f) && Intrinsics.e(this.f69506g, aVar.f69506g) && Float.compare(this.f69507h, aVar.f69507h) == 0 && this.f69508i == aVar.f69508i && Intrinsics.e(this.f69509j, aVar.f69509j) && Intrinsics.e(this.f69510k, aVar.f69510k);
    }

    public final int hashCode() {
        return this.f69510k.hashCode() + h.c(this.f69509j, (this.f69508i.hashCode() + a1.c(this.f69507h, w.b(w.b(l.b(this.f69504e, w.b(this.f69502c.hashCode() * 31, 31, this.f69503d), 31), 31, this.f69505f), 31, this.f69506g), 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f69511l;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f69510k;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f69502c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f69509j;
    }

    public final String toString() {
        StringBuilder sbW = w.w("CollectionMastheadUiItem(id=", this.f69502c, ", imageUrl=", this.f69503d, ", placeholderRes=");
        androidx.compose.ui.unit.a.x(sbW, this.f69504e, ", title=", this.f69505f, ", description=");
        sbW.append(this.f69506g);
        sbW.append(", imageAspectRatio=");
        sbW.append(this.f69507h);
        sbW.append(", displayType=");
        sbW.append(this.f69508i);
        sbW.append(", widthDimension=");
        sbW.append(this.f69509j);
        sbW.append(", heightDimension=");
        sbW.append(this.f69510k);
        sbW.append(")");
        return sbW.toString();
    }
}
